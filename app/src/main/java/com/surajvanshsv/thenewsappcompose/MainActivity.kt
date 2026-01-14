package com.surajvanshsv.thenewsappcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.surajvanshsv.thenewsappcompose.screens.PostScreens
import com.surajvanshsv.thenewsappcompose.ui.theme.TheNewsAppComposeTheme
import com.surajvanshsv.thenewsappcompose.viewmodel.PostViewModel

class MainActivity : ComponentActivity() {

    private val myViewModel : PostViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TheNewsAppComposeTheme {

                Column {
                    HeaderComposable()
                    PostScreens(myViewModel)
                }
            }
        }
    }
}

@Composable
fun HeaderComposable(){
    Column (modifier = Modifier.fillMaxWidth().padding(top = 52.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        Text(
            text = "The News App",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Get Latest Posts and News",
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal
        )
    }
}






@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TheNewsAppComposeTheme {
        Greeting("Android")
    }
}