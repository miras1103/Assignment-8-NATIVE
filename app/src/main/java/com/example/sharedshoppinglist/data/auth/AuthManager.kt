package com.example.sharedshoppinglist.data.auth

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.AuthResult

object AuthManager {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    fun signInAnonymously(onResult: (String?) -> Unit) {
        val currentUser: FirebaseUser? = auth.currentUser

        if (currentUser != null) {
            onResult(currentUser.uid)
        } else {
            auth.signInAnonymously()
                .addOnSuccessListener { result: AuthResult ->
                    onResult(result.user?.uid)
                }
                .addOnFailureListener {
                    onResult(null)
                }
        }
    }
}
