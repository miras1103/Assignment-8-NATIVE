package com.example.sharedshoppinglist

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.sharedshoppinglist.data.auth.AuthManager
import com.example.sharedshoppinglist.ui.screen.ShoppingScreen
import com.example.sharedshoppinglist.ui.theme.SharedShoppingListTheme
import com.example.sharedshoppinglist.ui.viewmodel.ShoppingViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        AuthManager.signInAnonymously { uid ->
            if (uid == null) {
                Log.e("APP1", "Auth failed")
                return@signInAnonymously
            }

            Log.d("APP1", "UID=$uid")

            setContent {
                SharedShoppingListTheme {
                    ShoppingScreen(
                        viewModel = ShoppingViewModel(uid)
                    )
                }
            }
        }
    }
}
