package com.samuel.data

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.samuel.models.User
import com.samuel.navigation.ROUTE_LOGIN
import com.samuel.navigation.ROUTE_REGISTER

class AuthViewModel(var navController: NavHostController,var context: Context){
    var mAuth= FirebaseAuth.getInstance()
    //register function
    fun signup(fullname: String,email: String,password: String,confirmpass: String){
        if (email.isBlank()||password.isBlank()||confirmpass.isBlank()){
            Toast.makeText(context,"Email and password cannot be blank",Toast.LENGTH_LONG).show()
            return
        }else if (password !=confirmpass){
            Toast.makeText(context,"password do not match", Toast.LENGTH_LONG).show()
        }else{
            mAuth.createUserWithEmailAndPassword(email,password)
                .addOnCompleteListener {
                    if(it.isSuccessful){
                        val userdata= User(fullname,email,password,mAuth.currentUser!!.uid)
                        val regRef= FirebaseDatabase.getInstance().getReference()
                            .child("Users"+mAuth.currentUser!!.uid)
                        regRef.setValue(userdata).addOnCompleteListener {
                            if(it.isSuccessful){
                                Toast.makeText(context,"user registered successfully",Toast.LENGTH_LONG)
                                navController.navigate(ROUTE_LOGIN)
                            }else{
                                Toast.makeText(context,"${it.exception!!.message}", Toast.LENGTH_LONG)
                            }
                        }
                    }
                    else{
                        navController.navigate(ROUTE_REGISTER)
                    }
                }
        }
    }

    fun getCurrentUserName(function: () -> Unit) {
                    TODO("Not yet implemented")
    }
}

