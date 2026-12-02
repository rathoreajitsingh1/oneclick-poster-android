package com.oneclick.poster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.oneclick.poster.ui.screens.LoginScreen
import com.oneclick.poster.ui.screens.HomeScreen
import com.oneclick.poster.utils.SessionManager
import com.oneclick.poster.ui.theme.OneClickPosterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        SessionManager.init(this)
        val isLoggedIn = SessionManager.isLoggedIn()

        setContent {
            OneClickPosterTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    if (isLoggedIn) {
                        HomeScreen()
                    } else {
                        LoginScreen(onLoginSuccess = {
                            recreate()
                        })
                    }
                }
            }
        }
    }
}
