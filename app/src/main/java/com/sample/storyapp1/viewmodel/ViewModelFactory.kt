package com.sample.storyapp1.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sample.storyapp1.data.local.UserPreferences
import com.sample.storyapp1.data.remote.ApiConfig
import com.sample.storyapp1.data.repository.StoryRepository

class ViewModelFactory private constructor(
    private val repository: StoryRepository,
    private val userPreferences: UserPreferences
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(AuthViewModel::class.java) -> {
                AuthViewModel(repository, userPreferences) as T
            }
            modelClass.isAssignableFrom(MainViewModel::class.java) -> {
                MainViewModel(repository, userPreferences) as T
            }
            modelClass.isAssignableFrom(AddStoryViewModel::class.java) -> {
                AddStoryViewModel(repository, userPreferences) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }

    companion object {
        @Volatile
        private var INSTANCE: ViewModelFactory? = null

        fun getInstance(context: Context): ViewModelFactory {
            return INSTANCE ?: synchronized(this) {
                val repository = StoryRepository(ApiConfig.getApiService())
                val userPreferences = UserPreferences.getInstance(context)
                ViewModelFactory(repository, userPreferences).also {
                    INSTANCE = it
                }
            }
        }
    }
}
