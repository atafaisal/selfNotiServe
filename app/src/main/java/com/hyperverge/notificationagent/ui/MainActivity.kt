package com.hyperverge.notificationagent.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.hyperverge.notificationagent.data.NotificationEntity
import com.hyperverge.notificationagent.data.NotificationRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(title = { Text("Notification Agent") })
        val list = remember { mutableStateListOf<NotificationEntity>() }
        CoroutineScope(Dispatchers.IO).launch {
            val items = NotificationRepository.getInstance(androidx.compose.ui.platform.LocalContext.current).getAll()
            androidx.compose.ui.platform.LocalContext.current.runOnUiThread {
                list.addAll(items)
            }
        }
        NotificationList(items = list)
    }
}

@Composable
fun NotificationList(items: List<NotificationEntity>) {
    LazyColumn {
        items(items) { item ->
            NotificationItem(item)
        }
    }
}

@Composable
fun NotificationItem(entity: NotificationEntity) {
    Column {
        Text("${'$'}{entity.packageName} - ${'$'}{entity.title}")
        Text(entity.text)
        Button(onClick = {
            // Open the app that posted the notification
            // Not guaranteed to open specific chat; best-effort
            val uri = Uri.parse("package:${'$'}{entity.packageName}")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            androidx.compose.ui.platform.LocalContext.current.startActivity(intent)
        }) {
            Text("Open App")
        }
    }
}
