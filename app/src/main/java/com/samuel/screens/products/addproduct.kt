package com.samuel.screens.products

import android.R
import android.R.attr.contentDescription
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.input.InputTransformation.Companion.keyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


//Addproduct screen
//scaffold-topbar
//Text-addproduct
//textfield -name,price,description,imagepicker
//button-addproduct
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddProductScreen(){
    Scaffold(
        topBar = {
            TopAppBar(
                title =  {Text("Add product")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFD0BCFF),
                    titleContentColor = Color.Blue
                ),
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Settings,
                            contentDescription = "icon"

                        )
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Person,
                            contentDescription = "icon"


                        )
                    }
                }
            )
        }
    ) {innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = "Add product",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            var name by remember { mutableStateOf("") }
            var price by remember { mutableStateOf("") }
            var description by remember { mutableStateOf("") }
            var imageUri by remember { mutableStateOf<Uri?>(null) }
            //imagepicker launcher
            val imagepickerlauncher= rememberLauncherForActivityResult(
                contract = ActivityResultContracts.GetContent()
            ){
                uri: Uri? ->
                imageUri=uri
            }

            OutlinedTextField(
                value = name,
                onValueChange = {name= it},
                label = {Text("product name")},
                modifier = Modifier.fillMaxSize()


            )
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedTextField(
                value = price,
                onValueChange = {price= it},
                label = {Text("price")},
                modifier = Modifier.fillMaxSize(),



            )
            OutlinedTextField(
                value = description,
                onValueChange = {description= it},
                label = {Text("description")},
                modifier = Modifier.fillMaxSize()


            )
            //product image picker+ preview
            Card(
                shape = CircleShape,
                modifier = Modifier.size(140.dp)
                    .clickable{imagepickerlauncher.launch("image/*")}
            ) {
                AsyncImage(
                    model= imageUri ?: R.drawable.logo,
                    contentDescription = "product"
                )


            }
            OutlinedButton(onClick = {imagepickerlauncher.launch("image")}) {
                Text("choose image")
            }


        }
    }

}


@Preview
@Composable
fun addproductpreview(){
    AddProductScreen()
}