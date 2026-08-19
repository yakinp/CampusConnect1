package com.campyx.app.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.campyx.app.model.CampusNews
import com.campyx.app.viewmodel.CampusNewsViewModel
import com.campyx.app.viewmodel.AuthViewModel
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.clickable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color

@Composable
fun AdminCampusNewsScreen() {

    val context = LocalContext.current

    val campusNewsViewModel: CampusNewsViewModel = viewModel()
    val authViewModel: AuthViewModel = viewModel()

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var pinned by remember { mutableStateOf(false) }

    var department by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("") }

    var newsList by remember {
        mutableStateOf(listOf<CampusNews>())
    }

    var showDeleteDialog by remember { mutableStateOf(false) }

    var newsToDelete by remember {
        mutableStateOf<CampusNews?>(null)
    }

    var isEditing by remember { mutableStateOf(false) }

    var editingNews by remember {
        mutableStateOf<CampusNews?>(null)
    }

    var selectedNews by remember {
        mutableStateOf<CampusNews?>(null)
    }

    var showBottomSheet by remember {
        mutableStateOf(false)
    }

    var isPublishing by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {

        authViewModel.getCurrentUserDetails(

            onSuccess = { dept, _, userRole ->

                department = dept
                role = userRole

                campusNewsViewModel.getNews(

                    onSuccess = {
                        newsList = it
                    },

                    onFailure = {
                        Toast.makeText(
                            context,
                            it,
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                )

            },

            onFailure = {

                Toast.makeText(
                    context,
                    it,
                    Toast.LENGTH_LONG
                ).show()

            }

        )

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Campus News",
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Title") }
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            label = { Text("Description") }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = pinned,
                onCheckedChange = {
                    pinned = it
                }
            )

            Spacer(modifier = Modifier.width(4.dp))

            Text(
                text = "Pin this news",
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        Spacer(modifier = Modifier.height(20.dp))


        Button(

            enabled = !isPublishing,

            modifier = Modifier.fillMaxWidth(),

            onClick = {

                isPublishing = true

                if (isEditing) {

                    val updatedNews = CampusNews(

                        id = editingNews!!.id,

                        title = title,

                        description = description,

                        department = if (role == "super_admin") {
                            "ALL"
                        } else {
                            department
                        },

                        pinned = pinned,

                        createdBy = if (role == "super_admin") {
                            "Admin"
                        } else {
                            "$department Admin"
                        },

                        createdAt = editingNews!!.createdAt

                    )

                    campusNewsViewModel.updateNews(

                        news = updatedNews,

                        onSuccess = {

                            isPublishing = false

                            Toast.makeText(
                                context,
                                "News Updated",
                                Toast.LENGTH_SHORT
                            ).show()

                            isEditing = false
                            editingNews = null

                            title = ""
                            description = ""
                            pinned = false

                            campusNewsViewModel.getNews(

                                onSuccess = {
                                    newsList = it
                                },

                                onFailure = {}

                            )

                        },

                        onFailure = {

                            isPublishing = false

                            Toast.makeText(
                                context,
                                it,
                                Toast.LENGTH_LONG
                            ).show()

                        }

                    )

                } else {

                    val news = CampusNews(

                        title = title,

                        description = description,

                        department = if (role == "super_admin") {
                            "ALL"
                        } else {
                            department
                        },

                        pinned = pinned,

                        createdBy = if (role == "super_admin") {
                            "Admin"
                        } else {
                            "$department Admin"
                        }

                    )

                    campusNewsViewModel.addNews(

                        news = news,

                        onSuccess = {

                            isPublishing = false

                            Toast.makeText(
                                context,
                                "News Published",
                                Toast.LENGTH_SHORT
                            ).show()

                            title = ""
                            description = ""
                            pinned = false

                            campusNewsViewModel.getNews(

                                onSuccess = {
                                    newsList = it
                                },

                                onFailure = {}

                            )

                        },

                        onFailure = {

                            isPublishing = false

                            Toast.makeText(
                                context,
                                it,
                                Toast.LENGTH_LONG
                            ).show()

                        }

                    )

                }

            }

        ) {

            if (isPublishing) {

                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    strokeWidth = 2.dp,
                    color = MaterialTheme.colorScheme.onPrimary
                )

            } else {

                Text(
                    if (isEditing)
                        "Update"
                    else
                        "Publish"
                )

            }

        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Campus News",
            style = MaterialTheme.typography.titleLarge,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn {

            items(newsList) { news ->
                Card(
                    modifier = Modifier
                        .width(250.dp)
                        .padding(end = 12.dp)
                        .clickable {

                            selectedNews = news
                            showBottomSheet = true

                            Toast.makeText(
                                context,
                                "Clicked: ${news.title}",
                                Toast.LENGTH_SHORT
                            ).show()

                        }
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = news.title,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Posted by: ${news.createdBy}"
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row {

                            if (role == "super_admin" || news.department == department) {

                                TextButton(
                                    onClick = {

                                        isEditing = true
                                        editingNews = news

                                        title = news.title
                                        description = news.description
                                        pinned = news.pinned

                                    }
                                ) {
                                    Text("Edit")
                                }

                                TextButton(
                                    onClick = {

                                        newsToDelete = news
                                        showDeleteDialog = true

                                    }
                                ) {
                                    Text("Delete")
                                }
                            }

                        }

                    }

                }

            }

        }

    }

    if (showDeleteDialog) {

        AlertDialog(

            onDismissRequest = {

                showDeleteDialog = false

            },

            title = {

                Text("Delete News")

            },

            text = {

                Text("Are you sure you want to delete this News ?")

            },

            confirmButton = {

                TextButton(

                    onClick = {

                        newsToDelete?.let {

                            campusNewsViewModel.deleteNews(

                                id = it.id,

                                onSuccess = {

                                    showDeleteDialog = false

                                    campusNewsViewModel.getNews(

                                        onSuccess = {
                                            newsList = it
                                        },

                                        onFailure = {}

                                    )

                                    Toast.makeText(
                                        context,
                                        "News Deleted",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                },

                                onFailure = {

                                    Toast.makeText(
                                        context,
                                        it,
                                        Toast.LENGTH_LONG
                                    ).show()

                                }

                            )

                        }

                    }

                ) {

                    Text("Delete")

                }

            },

            dismissButton = {

                TextButton(

                    onClick = {

                        showDeleteDialog = false

                    }

                ) {

                    Text("Cancel")

                }

            }

        )

    }

}