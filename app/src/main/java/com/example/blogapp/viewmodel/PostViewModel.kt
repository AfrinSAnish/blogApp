package com.example.blogapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.blogapp.model.Post
import com.example.blogapp.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {

    private val repository = PostRepository()

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init { loadPosts() }

    fun loadPosts() {
        viewModelScope.launch {
            _isLoading.value = true
            repository.getPosts()
                .onSuccess { _posts.value = it }
                .onFailure { _error.value = it.message }
            _isLoading.value = false
        }
    }

    fun addPost(title: String, body: String) {
        viewModelScope.launch {
            val newPost = Post(id = 0, userId = 1, title = title, body = body)
            repository.createPost(newPost).onSuccess {
                val current = _posts.value.toMutableList()
                current.add(0, it)
                _posts.value = current
            }
        }
    }

    fun deletePost(post: Post) {
        viewModelScope.launch {
            repository.deletePost(post.id).onSuccess {
                _posts.value = _posts.value.filter { it.id != post.id }
            }
        }
    }

    fun updatePost(post: Post, newTitle: String, newBody: String) {
        viewModelScope.launch {
            val updated = post.copy(title = newTitle, body = newBody)
            repository.updatePost(post.id, updated).onSuccess {
                _posts.value = _posts.value.map { if (it.id == post.id) updated else it }
            }
        }
    }
}