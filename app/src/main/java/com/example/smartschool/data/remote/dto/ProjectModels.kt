package com.example.smartschool.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ProjectDto(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("title") val title: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("deadline") val deadline: String? = null,
    @SerializedName("students") val students: List<ProjectStudentDto>? = null,
    @SerializedName("tasks") val tasks: List<TaskDto>? = null,
    @SerializedName("tasksCount") val tasksCount: Int? = null,
    @SerializedName("teacher") val teacherName: String? = null,
    @SerializedName("teacherProfile") val teacherProfile: ProfileDto? = null
)

data class ProjectStudentDto(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("studentId") val studentId: Int? = null,
    @SerializedName("student") val student: UserDto? = null
)

