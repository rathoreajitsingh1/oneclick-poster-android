package com.oneclick.poster.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.oneclick.poster.utils.SessionManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    val siteName = SessionManager.getSiteName()
    val siteUrl = SessionManager.getWpUrl()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(siteName) },
                actions = {
                    TextButton(onClick = {
                        SessionManager.clear()
                        android.os.Process.killProcess(android.os.Process.myPid())
                    }) {
                        Text("Logout")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Connected WordPress Site", style = MaterialTheme.typography.labelMedium)
                    Spacer(modifier = Modifier.height(4))
                    Text(siteUrl, style = MaterialTheme.typography.titleMedium)
                }
            }

            Button(
                onClick = { /* Open Create Post */ },
                modifier = Modifier.fillMaxWidth().height(56)
            ) {
                Text("Create New Post", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}
