package com.example.hw1.model

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Storage(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    suspend fun isOnboardingCompleted(): Boolean = withContext(Dispatchers.IO) {
        prefs.getBoolean(KEY_ONBOARDING_COMPLETED, false)
    }

    suspend fun setOnboardingCompleted(completed: Boolean) = withContext(Dispatchers.IO) {
        prefs.edit().putBoolean(KEY_ONBOARDING_COMPLETED, completed).apply()
    }

    suspend fun getSortOrder(): SortOrder = withContext(Dispatchers.IO) {
        SortOrder.fromStorageKey(prefs.getString(KEY_SORT_ORDER, null))
    }

    suspend fun setSortOrder(order: SortOrder) = withContext(Dispatchers.IO) {
        prefs.edit().putString(KEY_SORT_ORDER, order.storageKey).apply()
    }

    private companion object {
        const val PREFS_NAME = "anime_tracker_prefs"
        const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"
        const val KEY_SORT_ORDER = "sort_order"
    }
}
//
