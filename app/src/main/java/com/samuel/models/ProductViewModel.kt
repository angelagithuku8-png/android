package com.samuel.models

import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.google.api.Context

class ProductViewModel(var navController: NavHostController, var context: Context){
    var cloudinaryUrl="https://api.cloudinary.com//v1_1/dgm2zgwll/image/upload"
    val uploadPresent="products"
}