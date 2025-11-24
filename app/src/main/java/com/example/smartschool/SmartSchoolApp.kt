package com.example.smartschool

import android.app.Application
import com.example.smartschool.data.SessionStore
import com.example.smartschool.data.SmartSchoolRepository
import com.example.smartschool.data.remote.ApiClient

class SmartSchoolApp : Application() {
    val sessionStore by lazy { SessionStore(this) }
    val repository by lazy { SmartSchoolRepository(ApiClient.create(), sessionStore) }
}

