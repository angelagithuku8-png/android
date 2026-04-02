package com.samuel.screens.demo

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.samuel.firstapp.R
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.Image
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import java.nio.file.WatchEvent


@Composable
fun BoxScreen(){
    Box(modifier = Modifier
        .fillMaxSize()
    ){
        Image(
            painter = painterResource(id=R.drawable.company),
            contentDescription = "company",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop


        )
        Text(
            text = "Welcome to my app",
            color = Color.Magenta,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center)

        )
    }

}
@Preview
@Composable
fun boxscreenpreview(){
    BoxScreen()

}