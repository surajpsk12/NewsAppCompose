package com.surajvanshsv.thenewsappcompose.screens

import androidx.compose.runtime.Composable
import com.surajvanshsv.thenewsappcompose.viewmodel.PostViewModel

@Composable
fun PostScreens(viewModel: PostViewModel){
    val post =  viewModel.posts
    PostLists(post)
}