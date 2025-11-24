package com.sample.storyapp1.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.sample.storyapp1.data.local.UserPreferences
import com.sample.storyapp1.data.remote.Story
import com.sample.storyapp1.data.repository.StoryRepository
import com.sample.storyapp1.utils.Result
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: StoryRepository,
    private val userPreferences: UserPreferences
) : ViewModel() {

    suspend fun getStories(): LiveData<Result<List<Story>>> {
        val token = userPreferences.getToken().first() ?: ""
        return repository.getStories(token).asLiveData()
    }

    fun getToken(): LiveData<String?> {
        return userPreferences.getToken().asLiveData()
    }

    fun logout() {
        viewModelScope.launch {
            userPreferences.clearSession()
        }
    }
}
