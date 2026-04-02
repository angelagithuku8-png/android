package com.samuel.screens.demo

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.samuel.firstapp.R
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.Button


@Composable
fun FirstScreen(){
    Column(modifier = Modifier.fillMaxSize()
        .background(Color.White)
        .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){
        Text(
            text = "Welcome to my app",
            fontSize = 24.sp,
            fontFamily = FontFamily.Cursive



        )
        Image(
            painter = painterResource(id = R.drawable.companylogo),
            contentDescription = "company logo",
            modifier = Modifier
                .height(200.dp)
        )
        Spacer(modifier = Modifier.height(40.dp))

        //row
        Row(modifier = Modifier
            .fillMaxSize()
            .background(Color.Gray),
            horizontalArrangement = Alignment.CenterHorizontally as Arrangement.Horizontal,
            verticalAlignment = Arrangement.Center as Alignment.Vertical

        ){
            //two buttons
            Button(onClick = {}) {
                Text("LOGIN")
            }
            Button(onClick = {}) {
                Text("register")
            }

        }
    }

}
@Preview(showBackground = true)
@Composable
fun firstscreen(){
    FirstScreen()
}