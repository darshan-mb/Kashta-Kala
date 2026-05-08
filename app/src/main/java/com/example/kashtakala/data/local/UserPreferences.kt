package com.example.kashtakala.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "settings")

@Singleton
class UserPreferences @Inject constructor(@ApplicationContext context: Context) {
    private val dataStore = context.dataStore

    val onboardingComplete: Flow<Boolean> = dataStore.data.map { prefs ->
        prefs[ONBOARDING_COMPLETE] ?: false
    }

    val carpenterName: Flow<String> = dataStore.data.map { prefs ->
        prefs[CARPENTER_NAME] ?: ""
    }

    val shopName: Flow<String> = dataStore.data.map { prefs ->
        prefs[SHOP_NAME] ?: ""
    }

    suspend fun saveOnboardingData(name: String, shop: String) {
        dataStore.edit { prefs ->
            prefs[CARPENTER_NAME] = name
            prefs[SHOP_NAME] = shop
            prefs[ONBOARDING_COMPLETE] = true
        }
    }

    companion object {
        private val ONBOARDING_COMPLETE = booleanPreferencesKey("onboarding_complete")
        private val CARPENTER_NAME = stringPreferencesKey("carpenter_name")
        private val SHOP_NAME = stringPreferencesKey("shop_name")
    }
}
