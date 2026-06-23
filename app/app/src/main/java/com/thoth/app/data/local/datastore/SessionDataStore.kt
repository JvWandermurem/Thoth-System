package com.thoth.app.data.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "thoth_session")

class SessionDataStore @Inject constructor(private val context: Context) {

    companion object {
        val AUTH_TOKEN    = stringPreferencesKey("auth_token")
        val USUARIO_ID    = intPreferencesKey("usuario_id")
        val USUARIO_NOME  = stringPreferencesKey("usuario_nome")
        val USUARIO_EMAIL = stringPreferencesKey("usuario_email")
    }

    val tokenFlow: Flow<String?> = context.dataStore.data.map { it[AUTH_TOKEN] }

    suspend fun getToken(): String? = context.dataStore.data.first()[AUTH_TOKEN]

    suspend fun saveSession(token: String, id: Int, nome: String, email: String) {
        context.dataStore.edit { prefs ->
            prefs[AUTH_TOKEN]    = token
            prefs[USUARIO_ID]    = id
            prefs[USUARIO_NOME]  = nome
            prefs[USUARIO_EMAIL] = email
        }
    }

    suspend fun clearSession() {
        context.dataStore.edit { it.clear() }
    }

    fun getNomeFlow(): Flow<String?> = context.dataStore.data.map { it[USUARIO_NOME] }
    fun getEmailFlow(): Flow<String?> = context.dataStore.data.map { it[USUARIO_EMAIL] }
    fun getIdFlow(): Flow<Int?> = context.dataStore.data.map { it[USUARIO_ID] }
}
