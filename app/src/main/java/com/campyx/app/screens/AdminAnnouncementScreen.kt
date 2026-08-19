package com.campyx.app.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.campyx.app.model.Announcement
import com.campyx.app.viewmodel.AnnouncementViewModel
import com.campyx.app.viewmodel.AuthViewModel
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.clickable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Alignment



@Composable
fun AdminAnnouncementScreen() {

    val context = LocalContext.current

    val announcementViewModel: AnnouncementViewModel = viewModel()
    val authViewModel: AuthViewModel = viewModel()

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var pinned by remember { mutableStateOf(false) }

    var department by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("") }
    var semester by remember { mutableStateOf("ALL") }

    var announcements by remember {
        mutableStateOf(listOf<Announcement>())
    }
    var showDeleteDialog by remember { mutableStateOf(false) }


    var isPublishing by remember { mutableStateOf(false) }

    var announcementToDelete by remember {
        mutableStateOf<Announcement?>(null)
    }
    var isEditing by remember { mutableStateOf(false) }

    var editingAnnouncement by remember {
        mutableStateOf<Announcement?>(null)
    }
    val semesterOptions = listOf(
        "ALL",
        "1",
        "2",
        "3",
        "4",
        "5",
        "6",
        "7",
        "8"
    )

    var expanded by remember { mutableStateOf(false) }

    var selectedAnnouncement by remember {
        mutableStateOf<Announcement?>(null)
    }

    var showBottomSheet by remember {
        mutableStateOf(false)
    }


    LaunchedEffect(Unit) {

        authViewModel.getCurrentUserDetails(

            onSuccess = { dept, sem, userRole ->

                department = dept
                semester = sem
                role = userRole

                announcementViewModel.getAnnouncements(
                    studentDepartment = department,
                    studentSemester = semester,
                    onSuccess = {
                        announcements = it
                    },
                    onFailure = {
                        Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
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

        Text(
            text = "New Announcement",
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
            label = {
                Text(
                    "Description",
                    color = Color.White
                )
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth(),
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
                text = "Pin this announcement",
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                expanded = true
            }
        ) {
            Text("Semester : $semester")
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            }
        ) {

            semesterOptions.forEach {

                DropdownMenuItem(
                    text = {
                        Text(it)
                    },
                    onClick = {

                        semester = it
                        expanded = false

                    }
                )

            }

        }

        Button(
            enabled = !isPublishing,

            modifier = Modifier.fillMaxWidth(),

            onClick = {

                val cleanTitle = title.trim()
                val cleanDescription = description.trim()

                when {

                    cleanTitle.isEmpty() && cleanDescription.isEmpty() -> {

                        Toast.makeText(
                            context,
                            "Title and description are not written",
                            Toast.LENGTH_SHORT
                        ).show()

                    }

                    cleanTitle.isEmpty() -> {

                        Toast.makeText(
                            context,
                            "Title is not written",
                            Toast.LENGTH_SHORT
                        ).show()

                    }

                    cleanDescription.isEmpty() -> {

                        Toast.makeText(
                            context,
                            "Description is not written",
                            Toast.LENGTH_SHORT
                        ).show()

                    }

                    else -> {

                        isPublishing = true

                        if (isEditing) {

                            val updatedAnnouncement = Announcement(

                                id = editingAnnouncement!!.id,

                                title = title,

                                description = description,

                                department = department,

                                semester = semester,

                                pinned = pinned,

                                createdBy = if (role == "super_admin") {
                                    "Admin"
                                } else {
                                    "$department Admin"
                                },

                                createdAt = editingAnnouncement!!.createdAt

                            )

                            announcementViewModel.updateAnnouncement(

                                announcement = updatedAnnouncement,

                                onSuccess = {

                                    isPublishing = false

                                    Toast.makeText(
                                        context,
                                        "Announcement Updated",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    isEditing = false
                                    editingAnnouncement = null

                                    title = ""
                                    description = ""
                                    pinned = false
                                    semester = "ALL"

                                    announcementViewModel.getAnnouncements(
                                        studentDepartment = department,
                                        studentSemester = semester,

                                        onSuccess = {
                                            announcements = it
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

                            val announcement = Announcement(

                                title = title,

                                description = description,

                                department = if (role == "super_admin") {
                                    "ALL"
                                } else {
                                    department
                                },

                                semester = semester,

                                pinned = pinned,

                                createdBy = if (role == "super_admin") {
                                    "Admin"
                                } else {
                                    "$department Admin"
                                }

                            )

                            announcementViewModel.addAnnouncement(

                                announcement = announcement,

                                onSuccess = {

                                    isPublishing = false

                                    Toast.makeText(
                                        context,
                                        "Announcement Published",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    title = ""
                                    description = ""
                                    pinned = false
                                    semester = "ALL"

                                    announcementViewModel.getAnnouncements(
                                        studentDepartment = department,
                                        studentSemester = semester,

                                        onSuccess = {
                                            announcements = it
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
            text = "Announcements",
            style = MaterialTheme.typography.titleLarge,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(announcements) { announcement ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {

                            selectedAnnouncement = announcement
                            showBottomSheet = true

                        }
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = announcement.title,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Posted by: ${announcement.createdBy}"
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row {

                            TextButton(
                                onClick = {

                                    isEditing = true

                                    editingAnnouncement = announcement

                                    title = announcement.title
                                    description = announcement.description
                                    pinned = announcement.pinned
                                    semester = announcement.semester

                                }
                            ) {
                                Text("Edit")
                            }

                            TextButton(
                                onClick = {

                                    announcementToDelete = announcement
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

    if (showDeleteDialog) {

        AlertDialog(

            onDismissRequest = {

                showDeleteDialog = false

            },

            title = {

                Text("Delete Announcement")

            },

            text = {

                Text("Are you sure you want to delete this announcement?")

            },

            confirmButton = {

                TextButton(

                    onClick = {

                        announcementToDelete?.let {

                            announcementViewModel.deleteAnnouncement(

                                id = it.id,

                                onSuccess = {

                                    showDeleteDialog = false

                                    announcementViewModel.getAnnouncements(
                                        studentDepartment = department,
                                        studentSemester = semester,
                                        onSuccess = {
                                            announcements = it
                                        },
                                        onFailure = {}
                                    )

                                    Toast.makeText(
                                        context,
                                        "Announcement Deleted",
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