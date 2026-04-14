package com.samuel.screens.register

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.samuel.navigation.ROUTE_LOGIN


@Composable
fun RegisterScreen(navController: NavHostController){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("REGISTER",
            fontSize = 23.sp,
            fontFamily = FontFamily.Cursive,
            color = Color.Blue,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = "Already have an account, login here",
            color = Color.Black
        )

        var fullname by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("")}
        var confirmpass by remember { mutableStateOf("") }
        OutlinedTextField(
            value = fullname,
            onValueChange = {fullname=it},
            label = {Text("fullname")},
            singleLine = true,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "person icon"
                )
            }


        )
        OutlinedTextField(
            value = email,
            onValueChange = {email=it},
            label = {Text("email")},
            singleLine = true,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "email icon"
                )

            }
        )
        OutlinedTextField(
            value = password,
            onValueChange = {password=it},
            label = {Text("password")},
            singleLine = true,
            leadingIcon = {
                Icon(
                        imageVector = Icons.Default.Lock,
                       contentDescription = "password icon"
                )
            }
        )
        OutlinedTextField(
            value = confirmpass,
            onValueChange = {confirmpass=it},
            label = {Text("confirm password")},
            singleLine = true,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "password icon"
                )
            }
        )
        Spacer(modifier = Modifier.height(24.dp))



        TextButton(
            onClick = {/* TODO: Handle login */},
            modifier = Modifier.size(100.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
        ) {
            Text("Register", color = Color.Blue)

        }
        TextButton(onClick ={navController.navigate(ROUTE_LOGIN)}) {
            Text("Already have an account?login",
                color = Color.Blue,
                fontFamily = FontFamily.Serif)
        }

    }
}
@Preview(showBackground = true)
@Composable
fun registerpreview(){
    RegisterScreen(rememberNavController())
}