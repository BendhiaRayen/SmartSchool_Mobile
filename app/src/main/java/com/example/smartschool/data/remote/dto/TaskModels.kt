package com.example.smartschool.data.remote.dto

import com.google.gson.annotations.SerializedName

data class TaskDto(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("title") val title: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("deadline") val deadline: String? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("project") val project: ProjectDto? = null
)

data class TaskStatusRequest(
    @SerializedName("status") val status: String
)

