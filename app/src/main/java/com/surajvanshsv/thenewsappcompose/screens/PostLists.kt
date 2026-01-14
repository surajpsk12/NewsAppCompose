package com.surajvanshsv.thenewsappcompose.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.surajvanshsv.thenewsappcompose.retrofit.Post

@Composable
fun PostLists(posts : List<Post>){
    LazyColumn {
        items(posts){
            post -> PostItem(post = post)
        }
    }
}