package com.surajvanshsv.thenewsappcompose.retrofit.repository

import com.surajvanshsv.thenewsappcompose.retrofit.Post
import com.surajvanshsv.thenewsappcompose.retrofit.RetrofitInstance

class PostRepository {

    // instance of api from database or retrofit
    private val apiService = RetrofitInstance.api

    //call the interface function with body
    suspend fun getPosts() : List<Post>{
        return apiService.getPosts()
    }


}