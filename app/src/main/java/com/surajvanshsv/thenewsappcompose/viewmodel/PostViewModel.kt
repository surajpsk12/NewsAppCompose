package com.surajvanshsv.thenewsappcompose.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.surajvanshsv.thenewsappcompose.retrofit.Post
import com.surajvanshsv.thenewsappcompose.retrofit.repository.PostRepository
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {
    private val repository = PostRepository()

    var posts by mutableStateOf<List<Post>>(emptyList())
        private  set


    init {

        viewModelScope.launch {
            val fetchedPosts = repository.getPosts()

            posts = fetchedPosts
        }

    }


}