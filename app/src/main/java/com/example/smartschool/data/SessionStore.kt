package com.example.smartschool.data

import android.content.Context
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.smartschool.data.remote.dto.UserDto
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.sessionDataStore by preferencesDataStore(name = "smartschool_session")

data class SessionState(
    val accessToken: String? = null,
    val refreshToken: String? = null,
    val user: UserDto? = null
)

class SessionStore(
    private val context: Context,
    private val gson: Gson = Gson()
) {
    private val accessKey = stringPreferencesKey("access_token")
    private val refreshKey = stringPreferencesKey("refresh_token")
    private val userKey = stringPreferencesKey("user_json")

    val sessionFlow: Flow<SessionState> = context.sessionDataStore.data.map { prefs ->
        SessionState(
            accessToken = prefs[accessKey],
            refreshToken = prefs[refreshKey],
            user = prefs[userKey]?.let { gson.fromJson(it, UserDto::class.java) }
        )
    }

    suspend fun saveSession(access: String?, refresh: String?, user: UserDto?) {
        context.sessionDataStore.edit { prefs ->
            putOrRemove(prefs, accessKey, access)
            putOrRemove(prefs, refreshKey, refresh)
            putOrRemove(prefs, userKey, user?.let { gson.toJson(it) })
        }
    }

    suspend fun updateUser(user: UserDto?) {
        context.sessionDataStore.edit { prefs ->
            putOrRemove(prefs, userKey, user?.let { gson.toJson(it) })
        }
    }

    suspend fun clear() {
        context.sessionDataStore.edit { it.clear() }
    }

    suspend fun getAccessToken(): String? =
        context.sessionDataStore.data.first()[accessKey]

    suspend fun getUser(): UserDto? =
        context.sessionDataStore.data.first()[userKey]?.let { gson.fromJson(it, UserDto::class.java) }

    private fun putOrRemove(
        prefs: MutablePreferences,
        key: Preferences.Key<String>,
        value: String?
    ) {
        if (value == null) {
            prefs.remove(key)
        } else {
            prefs[key] = value
        }
    }
}
