package com.samuel.screens.dashboard

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.samuel.screens.Homescreen.HomeCard

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
           title =  {Text("Welcome to my app")},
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
        },
        //bottom bar
        bottomBar = {
            BottomAppBar(
                containerColor =  Color(0xFFD0BCFF),
                contentColor = Color.Blue
            ) {
                Text(" bottom bar")
            }
            NavigationBar() {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = {
                        Icon(Icons.Default.Home, contentDescription = "home icon")
                    },
                    label = {Text("HOME")}
                )


                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = {
                        Icon(Icons.Default.Settings, contentDescription = "settings icon")
                    },
                    label = {Text("SETTINGS")}
                )
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = {
                        Icon(Icons.Default.Person, contentDescription = "personal icon")
                    },
                    label = {Text("PERSONAL")}
                )

            }



        },
        //floating action button
        floatingActionButton = {
            FloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Add, contentDescription = "add icon")
            }
        }
    ) { innerpadding->
        Column(modifier = Modifier.padding(innerpadding)
            .fillMaxSize()
        ){
            Row() {
            HomeCard(title = "ADD Product", background = Color.Blue)

            HomeCard(title = "Update Product",background=Color.Magenta)}

            HomeCard(title = "Product list", background=Color.Gray)

        }

        }

}
@Preview(showBackground = true)
@Composable
fun dashboardpreview(){
    DashboardScreen()
}