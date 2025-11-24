package com.example.smartschool.data.remote

import com.example.smartschool.data.remote.dto.AuthResponse
import com.example.smartschool.data.remote.dto.BasicResponse
import com.example.smartschool.data.remote.dto.LoginRequest
import com.example.smartschool.data.remote.dto.ProjectDto
import com.example.smartschool.data.remote.dto.RegisterRequest
import com.example.smartschool.data.remote.dto.TaskDto
import com.example.smartschool.data.remote.dto.TaskStatusRequest
import com.example.smartschool.data.remote.dto.UserResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    @POST("/api/auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("/api/auth/register")
    suspend fun register(@Body request: RegisterRequest): BasicResponse

    @POST("/api/auth/logout")
    suspend fun logout(@Header("Authorization") token: String?): BasicResponse

    @GET("/api/auth/me")
    suspend fun getCurrentUser(@Header("Authorization") token: String?): UserResponse

    @GET("/api/projects")
    suspend fun getTeacherProjects(@Header("Authorization") token: String?): List<ProjectDto>

    @GET("/api/student/projects")
    suspend fun getStudentProjects(@Header("Authorization") token: String?): List<ProjectDto>

    @GET("/api/student/tasks")
    suspend fun getStudentTasks(@Header("Authorization") token: String?): List<TaskDto>

    @PATCH("/api/student/tasks/{id}/status")
    suspend fun updateStudentTaskStatus(
        @Path("id") id: Int,
        @Header("Authorization") token: String?,
        @Body request: TaskStatusRequest
    ): TaskDto
}

