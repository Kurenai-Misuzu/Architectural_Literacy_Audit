package com.example.week4.repository_room_refactor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.room.Room
import com.example.week4.repository_room_refactor.data.SNSPostRepositoryInterface
import com.example.week4.repository_room_refactor.data.SnsPostRepositoryInterfaceImpl
import com.example.week4.repository_room_refactor.ui.SnsPostViewModelFactory
import SnsPostViewModel
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.week4.repository_room_refactor.data.SnsPostDatabase
import kotlin.getValue
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
class MainActivity : ComponentActivity() {

    private val database by lazy {
        Room.databaseBuilder(
            applicationContext,
            SnsPostDatabase::class.java,
            "sns_post_database"
        ).build()
    }

    private val repository by lazy {
        //SNSPostRepositoryImplementation(database.SNSPostDao())
        SnsPostRepositoryInterfaceImpl(database.snsPostDao())
    }

    private val viewModel: SnsPostViewModel by viewModels {
        SnsPostViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SnsPostScreen(viewModel)
        }
    }
}


// UI COMPOSABLE
@Composable
fun SnsPostScreen(
    viewModel: SnsPostViewModel
) {
    val uiState by viewModel.uiState.collectAsState()

    var user by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        OutlinedTextField(
            value = user,
            onValueChange = { user = it },
            label = { Text("User") }
        )

        OutlinedTextField(
            value = content,
            onValueChange = { content = it },
            label = { Text("Post content") }
        )

        Button(
            onClick = {
                viewModel.insertPost(
                    content = content,
                    user = user
                )
                content = ""
            }
        ) {
            Text("Insert Post")
        }

        LazyColumn {
            items(uiState.posts) { post ->
                Text(text = "${post.user}: ${post.content}")
            }
        }
    }
}