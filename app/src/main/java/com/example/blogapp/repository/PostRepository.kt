package com.example.blogapp.repository

import com.example.blogapp.model.Post
import com.example.blogapp.network.RetrofitClient

class PostRepository {

    suspend fun getPosts(): Result<List<Post>> {
        return try {
            val posts = RetrofitClient.api.getPosts()
            Result.success(posts)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createPost(post: Post): Result<Post> {
        return try {
            val newPost = RetrofitClient.api.createPost(post)
            Result.success(newPost)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deletePost(id: Int): Result<Unit> {
        return try {
            RetrofitClient.api.deletePost(id)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updatePost(id: Int, post: Post): Result<Post> {
        return try {
            val updated = RetrofitClient.api.updatePost(id, post)
            Result.success(updated)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}