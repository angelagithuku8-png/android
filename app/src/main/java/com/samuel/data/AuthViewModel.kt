package com.samuel.data

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.samuel.models.User
import com.samuel.navigation.ROUTE_LOGIN
import com.samuel.navigation.ROUTE_REGISTER

class AuthViewModel(var navController: NavHostController, var context: Context) {
    var mAuth = FirebaseAuth.getInstance()

    fun signup(fullname: String, email: String, password: String, confirmpass: String) {
        if (email.isBlank() || password.isBlank() || confirmpass.isBlank()) {
            Toast.makeText(context, "Email and password cannot be blank", Toast.LENGTH_LONG).show()
            return
        } else if (password != confirmpass) {
            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_LONG).show()
        } else {
            mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val userId = mAuth.currentUser?.uid ?: ""
                        val userdata = User(fullname, email, password, userId)
                        val regRef = FirebaseDatabase.getInstance().getReference()
                            .child("Users").child(userId)
                        regRef.setValue(userdata).addOnCompleteListener { innerTask ->
                            if (innerTask.isSuccessful) {
                                Toast.makeText(context, "User registered successfully", Toast.LENGTH_LONG).show()
                                navController.navigate(ROUTE_LOGIN)
                            } else {
                                Toast.makeText(context, "${innerTask.exception?.message}", Toast.LENGTH_LONG).show()
                            }
                        }
                    } else {
                        Toast.makeText(context, "${task.exception?.message}", Toast.LENGTH_LONG).show()
                        navController.navigate(ROUTE_REGISTER)
                    }
                }
        }
    }

    fun getCurrentUserName(onResult: (String) -> Unit) {
        val userId = mAuth.currentUser?.uid
        if (userId != null) {
            val userRef = FirebaseDatabase.getInstance().getReference().child("Users").child(userId)
            userRef.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val user = snapshot.getValue(User::class.java)
                    onResult(user?.fullname ?: "User")
                }

                override fun onCancelled(error: DatabaseError) {
                    onResult("User")
                }
            })
        } else {
            onResult("Guest")
        }
    }
}
