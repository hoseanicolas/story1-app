package com.sample.storyapp1.data.repository

import com.sample.storyapp1.data.remote.ApiService
import com.sample.storyapp1.utils.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import okhttp3.MultipartBody
import okhttp3.RequestBody

class StoryRepository(private val apiService: ApiService) {

    fun register(name: String, email: String, password: String) = flow {
        emit(Result.Loading)
        try {
            val response = apiService.register(name, email, password)
            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                if (!body.error) {
                    emit(Result.Success(body.message))
                } else {
                    emit(Result.Error(body.message))
                }
            } else {
                emit(Result.Error(response.message() ?: "Unknown error occurred"))
            }
        } catch (e: Exception) {
            emit(Result.Error(e.message ?: "Network error occurred"))
        }
    }.flowOn(Dispatchers.IO)

    fun login(email: String, password: String) = flow {
        emit(Result.Loading)
        try {
            val response = apiService.login(email, password)
            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                if (!body.error && body.loginResult != null) {
                    emit(Result.Success(body.loginResult))
                } else {
                    emit(Result.Error(body.message))
                }
            } else {
                emit(Result.Error(response.message() ?: "Unknown error occurred"))
            }
        } catch (e: Exception) {
            emit(Result.Error(e.message ?: "Network error occurred"))
        }
    }.flowOn(Dispatchers.IO)

    fun getStories(token: String) = flow {
        emit(Result.Loading)
        try {
            val response = apiService.getStories("Bearer $token")
            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                if (!body.error) {
                    emit(Result.Success(body.listStory))
                } else {
                    emit(Result.Error(body.message))
                }
            } else {
                emit(Result.Error(response.message() ?: "Unknown error occurred"))
            }
        } catch (e: Exception) {
            emit(Result.Error(e.message ?: "Network error occurred"))
        }
    }.flowOn(Dispatchers.IO)

    fun uploadStory(
        token: String,
        file: MultipartBody.Part,
        description: RequestBody
    ) = flow {
        emit(Result.Loading)
        try {
            val response = apiService.uploadStory("Bearer $token", file, description)
            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                if (!body.error) {
                    emit(Result.Success(body.message))
                } else {
                    emit(Result.Error(body.message))
                }
            } else {
                emit(Result.Error(response.message() ?: "Unknown error occurred"))
            }
        } catch (e: Exception) {
            emit(Result.Error(e.message ?: "Network error occurred"))
        }
    }.flowOn(Dispatchers.IO)
}
