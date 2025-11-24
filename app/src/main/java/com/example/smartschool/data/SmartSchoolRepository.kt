package com.example.smartschool.data

import com.example.smartschool.data.remote.ApiService
import com.example.smartschool.data.remote.dto.LoginRequest
import com.example.smartschool.data.remote.dto.ProjectDto
import com.example.smartschool.data.remote.dto.RegisterRequest
import com.example.smartschool.data.remote.dto.TaskDto
import com.example.smartschool.data.remote.dto.TaskStatusRequest
import com.example.smartschool.data.remote.dto.UserDto

class SmartSchoolRepository(
    private val api: ApiService,
    private val sessionStore: SessionStore
) {

    suspend fun isLoggedIn(): Boolean = !sessionStore.getAccessToken().isNullOrBlank()

    suspend fun login(email: String, password: String): UserDto? {
        val response = api.login(LoginRequest(email, password))
        val token = response.accessToken ?: response.access ?: response.token
            ?: throw IllegalStateException("Missing access token")
        sessionStore.saveSession(token, response.refreshToken, response.user)
        return response.user
    }

    suspend fun register(
        firstName: String,
        lastName: String,
        email: String,
        password: String
    ) {
        api.register(RegisterRequest(firstName, lastName, email, password))
    }

    suspend fun logout() {
        runCatching { api.logout(bearerToken()) }
        sessionStore.clear()
    }

    suspend fun getCurrentUser(forceRefresh: Boolean = false): UserDto? {
        if (!forceRefresh) {
            sessionStore.getUser()?.let { return it }
        }
        val response = api.getCurrentUser(bearerToken())
        val user = response.user
        sessionStore.updateUser(user)
        return user
    }

    suspend fun getProjects(): List<ProjectDto> {
        val role = getCurrentUser()?.role
        val token = bearerToken()
        return if (role == "TEACHER") {
            api.getTeacherProjects(token)
        } else {
            api.getStudentProjects(token)
        }
    }

    suspend fun getTasks(): List<TaskDto> = api.getStudentTasks(bearerToken())

    suspend fun updateTaskStatus(taskId: Int, status: String): TaskDto =
        api.updateStudentTaskStatus(taskId, bearerToken(), TaskStatusRequest(status))

    private suspend fun bearerToken(): String? =
        sessionStore.getAccessToken()?.let { "Bearer $it" }
}

