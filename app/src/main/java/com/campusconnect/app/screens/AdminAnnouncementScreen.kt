package com.campusconnect.app.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.campusconnect.app.model.Announcement
import com.campusconnect.app.viewmodel.AnnouncementViewModel
import com.campusconnect.app.viewmodel.AuthViewModel
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.clickable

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
            style = MaterialTheme.typography.headlineMedium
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

        Row {

            Checkbox(
                checked = pinned,
                onCheckedChange = {
                    pinned = it
                }
            )

            Text("Pin this announcement")

        }

        Spacer(modifier = Modifier.height(20.dp))

        var expanded by remember { mutableStateOf(false) }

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

            modifier = Modifier.fillMaxWidth(),

            onClick = {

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

                        department = if (role == "super_admin") "ALL" else department,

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

                            Toast.makeText(
                                context,
                                it,
                                Toast.LENGTH_LONG
                            ).show()

                        }

                    )

                }



            }

        )



        {

            Text(
                if (isEditing)
                    "Update"
                else
                    "Publish"
            )

        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Announcements",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn {

            items(announcements) { announcement ->
                Card(
                    modifier = Modifier
                        .width(250.dp)
                        .padding(end = 12.dp)
                        .clickable {

                            selectedAnnouncement = announcement
                            showBottomSheet = true

                            Toast.makeText(
                                context,
                                "Clicked: ${announcement.title}",
                                Toast.LENGTH_SHORT
                            ).show()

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

                                    announcementToDelete = announcement

                                    showDeleteDialog = true

                                }
                            ) {
                                Text("Edit")
                            }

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