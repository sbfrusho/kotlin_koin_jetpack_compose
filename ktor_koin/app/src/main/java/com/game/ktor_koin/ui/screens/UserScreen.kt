package com.game.ktor_koin.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.game.ktor_koin.data.model.User
import com.game.ktor_koin.viewmodel.UserViewModel
import org.koin.androidx.compose.getViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun UserScreen(viewModel: UserViewModel = koinViewModel()) {

    val users by viewModel.users.collectAsState()

    Column(modifier = Modifier.padding(8.dp).statusBarsPadding().navigationBarsPadding()) {
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(users) { user ->
                Row(Modifier.fillMaxWidth().padding(8.dp)) {
                    Text(user.name, modifier = Modifier.weight(1f))
                    IconButton(onClick = { viewModel.deleteUser(user.id) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete")
                    }
                }
            }
        }

        // Add button at the bottom
        Button(
                    onClick = { viewModel.addUser(name = "SBF Rusho" , email = "sbfrusho@gmail.com")},
            modifier = Modifier.fillMaxWidth()
            ) {
            Text("Add User")
        }
    }
}
