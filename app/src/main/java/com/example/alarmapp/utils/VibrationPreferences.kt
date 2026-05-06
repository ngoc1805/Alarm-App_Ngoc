package com.example.alarmapp.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

@Singleton
class VibrationPreferences @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        val VIBRATE_KEY = booleanPreferencesKey("is_vibrate")
    }

    val isVibrate: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[VIBRATE_KEY] ?: true
    }

    suspend fun setVibrate(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[VIBRATE_KEY] = enabled
        }
    }
}