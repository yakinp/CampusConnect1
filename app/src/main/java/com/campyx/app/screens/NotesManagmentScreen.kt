package com.campyx.app.screens

import android.widget.Toast

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.OpenInNew

import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.lifecycle.viewmodel.compose.viewModel

import com.campyx.app.viewmodel.SubjectsViewModel
import com.campyx.app.viewmodel.AuthViewModel


// ============================================================
// NOTES MANAGEMENT SCREEN
// ============================================================

@Composable
fun NotesManagementScreen(
    onSubjectClick: (String, String, String) -> Unit
) {

    val context = LocalContext.current

    val viewModel: SubjectsViewModel = viewModel()

    val authViewModel: AuthViewModel = viewModel()


    // ========================================================
    // COLORS
    // ========================================================

    val green = Color(0xFF00C98B)

    val backgroundColor =
        MaterialTheme.colorScheme.background

    val surfaceColor =
        MaterialTheme.colorScheme.surface

    val primaryText =
        MaterialTheme.colorScheme.onSurface

    val secondaryText =
        MaterialTheme.colorScheme.onSurfaceVariant


    // ========================================================
    // STATES
    // ========================================================

    var subjectName by remember {
        mutableStateOf("")
    }

    var branch by remember {
        mutableStateOf("")
    }

    var semester by remember {
        mutableStateOf("")
    }


    // --------------------------------------------
    // Loading
    // --------------------------------------------

    var isLoading by remember {
        mutableStateOf(true)
    }

    var isCreating by remember {
        mutableStateOf(false)
    }

    var isDeleting by remember {
        mutableStateOf(false)
    }


    // --------------------------------------------
    // Delete dialog
    // --------------------------------------------

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    var selectedSubject by remember {
        mutableStateOf<com.campyx.app.model.Subject?>(null)
    }


    // ========================================================
    // LOAD USER + SUBJECTS
    // ========================================================

    LaunchedEffect(Unit) {

        isLoading = true

        authViewModel.getCurrentUserDetails(

            onSuccess = { userBranch, userSemester, _ ->

                branch = userBranch

                semester = userSemester

                viewModel.loadSubjects(

                    branch = branch,

                    semester = semester,

                    onFailure = {

                        isLoading = false

                        Toast.makeText(
                            context,
                            it,
                            Toast.LENGTH_LONG
                        ).show()
                    }
                )

                isLoading = false
            },

            onFailure = {

                isLoading = false

                Toast.makeText(
                    context,
                    it,
                    Toast.LENGTH_LONG
                ).show()
            }
        )
    }


    // ========================================================
    // MAIN SCREEN
    // ========================================================

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(horizontal = 24.dp)

    ) {


        // ====================================================
        // TOP SPACING
        // ====================================================

        Spacer(
            modifier = Modifier.height(30.dp)
        )


        // ====================================================
        // HEADER
        // ====================================================

        // ===============================
// PREMIUM HEADER
// ===============================

        Spacer(modifier = Modifier.height(28.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = "Notes Management",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    lineHeight = 38.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Manage your subjects and study materials.",
                    color = Color(0xFFAEB6C7),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 21.sp
                )
            }

            // Small book badge
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .background(
                        color = Color(0xFF00C98B).copy(alpha = 0.14f),
                        shape = RoundedCornerShape(18.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.MenuBook,
                    contentDescription = "Notes",
                    tint = Color(0xFF00C98B),
                    modifier = Modifier.size(30.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))


        Spacer(
            modifier = Modifier.height(6.dp)
        )


        Text(

            text = "Manage your subjects and study materials.",

            color = secondaryText,

            fontSize = 16.sp,

            fontWeight = FontWeight.Medium
        )


        Spacer(
            modifier = Modifier.height(22.dp)
        )


        // ====================================================
        // SUBJECT OVERVIEW CARD
        // ====================================================

        Card(

            modifier =
                Modifier.fillMaxWidth(),

            shape =
                RoundedCornerShape(26.dp),

            colors =
                CardDefaults.cardColors(
                    containerColor =
                        surfaceColor
                ),

            elevation =
                CardDefaults.cardElevation(
                    defaultElevation = 0.dp
                )

        ) {

            Row(

                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(20.dp),

                verticalAlignment =
                    Alignment.CenterVertically

            ) {


                // --------------------------------------------
                // ICON
                // --------------------------------------------

                Box(

                    modifier = Modifier
                        .size(58.dp)
                        .background(
                            color =
                                green.copy(
                                    alpha = 0.14f
                                ),
                            shape =
                                RoundedCornerShape(18.dp)
                        ),

                    contentAlignment =
                        Alignment.Center

                ) {

                    Icon(

                        imageVector =
                            Icons.Default.MenuBook,

                        contentDescription =
                            "Subjects",

                        tint = green,

                        modifier =
                            Modifier.size(30.dp)
                    )
                }


                Spacer(
                    modifier =
                        Modifier.width(16.dp)
                )


                // --------------------------------------------
                // INFO
                // --------------------------------------------

                Column(
                    modifier =
                        Modifier.weight(1f)
                ) {

                    Text(

                        text =
                            "${viewModel.subjects.size} Subjects",

                        color =
                            primaryText,

                        fontSize = 19.sp,

                        fontWeight =
                            FontWeight.ExtraBold
                    )


                    Spacer(
                        modifier =
                            Modifier.height(3.dp)
                    )


                    Text(

                        text =
                            "Branch: $branch",

                        color =
                            secondaryText,

                        fontSize = 13.sp,

                        maxLines = 1
                    )


                    Text(

                        text =
                            "Semester: $semester",

                        color =
                            secondaryText,

                        fontSize = 13.sp
                    )
                }
            }
        }


        Spacer(
            modifier =
                Modifier.height(24.dp)
        )


        // ====================================================
        // CREATE SUBJECT SECTION
        // ====================================================

        Text(

            text = "Add Subject",

            color = primaryText,

            fontSize = 23.sp,

            fontWeight =
                FontWeight.ExtraBold
        )


        Spacer(
            modifier =
                Modifier.height(12.dp)
        )


        // ====================================================
        // SUBJECT INPUT
        // ====================================================

        OutlinedTextField(

            value =
                subjectName,

            onValueChange = {

                subjectName = it
            },

            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(62.dp),

            placeholder = {

                Text(

                    text = "Subject Name",

                    color =
                        secondaryText
                )
            },

            leadingIcon = {

                Icon(

                    imageVector =
                        Icons.Default.MenuBook,

                    contentDescription =
                        "Subject",

                    tint =
                        secondaryText
                )
            },

            singleLine = true,

            shape =
                RoundedCornerShape(18.dp),

            colors =
                OutlinedTextFieldDefaults.colors(

                    focusedTextColor =
                        primaryText,

                    unfocusedTextColor =
                        primaryText,

                    focusedContainerColor =
                        surfaceColor,

                    unfocusedContainerColor =
                        surfaceColor,

                    focusedBorderColor =
                        green,

                    unfocusedBorderColor =
                        MaterialTheme
                            .colorScheme
                            .outline,

                    cursorColor =
                        green
                )
        )


        Spacer(
            modifier =
                Modifier.height(12.dp)
        )


        // ====================================================
        // CREATE BUTTON
        // ====================================================

        Button(

            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(56.dp),

            enabled =
                !isCreating &&
                        subjectName.isNotBlank() &&
                        branch.isNotBlank() &&
                        semester.isNotBlank(),

            onClick = {

                if (isCreating) {
                    return@Button
                }

                isCreating = true

                viewModel.addSubject(

                    subjectName =
                        subjectName.trim(),

                    branch =
                        branch,

                    semester =
                        semester,

                    onSuccess = {

                        isCreating = false

                        Toast.makeText(
                            context,
                            "Subject Added",
                            Toast.LENGTH_SHORT
                        ).show()

                        subjectName = ""

                        viewModel.loadSubjects(

                            branch,

                            semester,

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

                        isCreating = false

                        Toast.makeText(
                            context,
                            it,
                            Toast.LENGTH_LONG
                        ).show()
                    }
                )
            },

            shape =
                RoundedCornerShape(18.dp),

            colors =
                ButtonDefaults.buttonColors(

                    containerColor =
                        green,

                    contentColor =
                        Color.White,

                    disabledContainerColor =
                        green.copy(
                            alpha = 0.35f
                        ),

                    disabledContentColor =
                        Color.White.copy(
                            alpha = 0.7f
                        )
                )

        ) {

            if (isCreating) {

                CircularProgressIndicator(

                    modifier =
                        Modifier.size(22.dp),

                    strokeWidth = 2.5.dp,

                    color =
                        Color.White
                )

            } else {

                Icon(

                    imageVector =
                        Icons.Default.Add,

                    contentDescription =
                        "Create",

                    tint =
                        Color.White
                )

                Spacer(
                    modifier =
                        Modifier.width(8.dp)
                )

                Text(

                    text =
                        "Create Subject",

                    color =
                        Color.White,

                    fontSize = 16.sp,

                    fontWeight =
                        FontWeight.Bold
                )
            }
        }


        Spacer(
            modifier =
                Modifier.height(28.dp)
        )


        // ====================================================
        // SUBJECT LIST HEADER
        // ====================================================

        Row(

            modifier =
                Modifier.fillMaxWidth(),

            verticalAlignment =
                Alignment.CenterVertically,

            horizontalArrangement =
                Arrangement.SpaceBetween

        ) {

            Text(

                text =
                    "Your Subjects",

                color =
                    primaryText,

                fontSize = 24.sp,

                fontWeight =
                    FontWeight.ExtraBold
            )


            if (!isLoading) {

                Surface(

                    shape =
                        RoundedCornerShape(10.dp),

                    color =
                        green.copy(
                            alpha = 0.12f
                        )

                ) {

                    Text(

                        text =
                            "${viewModel.subjects.size}",

                        color =
                            green,

                        fontSize = 13.sp,

                        fontWeight =
                            FontWeight.Bold,

                        modifier =
                            Modifier.padding(
                                horizontal = 11.dp,
                                vertical = 6.dp
                            )
                    )
                }
            }
        }


        Spacer(
            modifier =
                Modifier.height(12.dp)
        )


        // ====================================================
        // LOADING UI
        // ====================================================

        if (isLoading) {

            Box(

                modifier =
                    Modifier
                        .fillMaxWidth()
                        .weight(1f),

                contentAlignment =
                    Alignment.Center

            ) {

                Column(

                    horizontalAlignment =
                        Alignment.CenterHorizontally

                ) {

                    CircularProgressIndicator(

                        color =
                            green,

                        strokeWidth = 3.dp
                    )

                    Spacer(
                        modifier =
                            Modifier.height(14.dp)
                    )

                    Text(

                        text =
                            "Loading subjects...",

                        color =
                            secondaryText,

                        fontSize = 14.sp
                    )
                }
            }

        } else if (viewModel.subjects.isEmpty()) {


            // =================================================
            // EMPTY STATE
            // =================================================

            Box(

                modifier =
                    Modifier
                        .fillMaxWidth()
                        .weight(1f),

                contentAlignment =
                    Alignment.Center

            ) {

                Column(

                    horizontalAlignment =
                        Alignment.CenterHorizontally

                ) {

                    Box(

                        modifier =
                            Modifier
                                .size(72.dp)
                                .background(
                                    green.copy(
                                        alpha = 0.12f
                                    ),
                                    RoundedCornerShape(22.dp)
                                ),

                        contentAlignment =
                            Alignment.Center

                    ) {

                        Icon(

                            imageVector =
                                Icons.Default.MenuBook,

                            contentDescription =
                                null,

                            tint =
                                green,

                            modifier =
                                Modifier.size(36.dp)
                        )
                    }


                    Spacer(
                        modifier =
                            Modifier.height(16.dp)
                    )


                    Text(

                        text =
                            "No subjects yet",

                        color =
                            primaryText,

                        fontSize = 20.sp,

                        fontWeight =
                            FontWeight.Bold
                    )


                    Spacer(
                        modifier =
                            Modifier.height(5.dp)
                    )


                    Text(

                        text =
                            "Create your first subject above.",

                        color =
                            secondaryText,

                        fontSize = 14.sp
                    )
                }
            }

        } else {


            // =================================================
            // SUBJECT LIST
            // =================================================

            LazyColumn(

                modifier =
                    Modifier
                        .fillMaxWidth()
                        .weight(1f),

                verticalArrangement =
                    Arrangement.spacedBy(12.dp),

                contentPadding =
                    PaddingValues(
                        bottom = 30.dp
                    )

            ) {

                items(

                    items =
                        viewModel.subjects,

                    key = {
                        it.id
                    }

                ) { subject ->


                    // =========================================
                    // SUBJECT CARD
                    // =========================================

                    Card(

                        modifier =
                            Modifier.fillMaxWidth(),

                        shape =
                            RoundedCornerShape(22.dp),

                        colors =
                            CardDefaults.cardColors(
                                containerColor =
                                    surfaceColor
                            ),

                        elevation =
                            CardDefaults.cardElevation(
                                defaultElevation = 0.dp
                            ),

                        onClick = {

                            if (!isDeleting) {

                                onSubjectClick(

                                    subject.subjectName,

                                    subject.branch,

                                    subject.semester
                                )
                            }
                        }

                    ) {

                        Row(

                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),

                            verticalAlignment =
                                Alignment.CenterVertically

                        ) {


                            // ---------------------------------
                            // SUBJECT ICON
                            // ---------------------------------

                            Box(

                                modifier =
                                    Modifier
                                        .size(56.dp)
                                        .background(
                                            green.copy(
                                                alpha = 0.13f
                                            ),
                                            RoundedCornerShape(
                                                17.dp
                                            )
                                        ),

                                contentAlignment =
                                    Alignment.Center

                            ) {

                                Icon(

                                    imageVector =
                                        Icons.Default.MenuBook,

                                    contentDescription =
                                        "Subject",

                                    tint =
                                        green,

                                    modifier =
                                        Modifier.size(29.dp)
                                )
                            }


                            Spacer(
                                modifier =
                                    Modifier.width(15.dp)
                            )


                            // ---------------------------------
                            // SUBJECT INFO
                            // ---------------------------------

                            Column(

                                modifier =
                                    Modifier.weight(1f)

                            ) {

                                Text(

                                    text =
                                        subject.subjectName,

                                    color =
                                        primaryText,

                                    fontSize = 18.sp,

                                    fontWeight =
                                        FontWeight.ExtraBold,

                                    maxLines = 2
                                )


                                Spacer(
                                    modifier =
                                        Modifier.height(4.dp)
                                )


                                Text(

                                    text =
                                        "Semester ${subject.semester}",

                                    color =
                                        secondaryText,

                                    fontSize = 13.sp
                                )
                            }


                            // ---------------------------------
                            // OPEN ARROW
                            // ---------------------------------

                            Icon(

                                imageVector =
                                    Icons.Default.OpenInNew,

                                contentDescription =
                                    "Open Subject",

                                tint =
                                    secondaryText,

                                modifier =
                                    Modifier.size(19.dp)
                            )


                            Spacer(
                                modifier =
                                    Modifier.width(6.dp)
                            )


                            // ---------------------------------
                            // DELETE BUTTON
                            // ---------------------------------

                            IconButton(

                                enabled =
                                    !isDeleting,

                                onClick = {

                                    selectedSubject =
                                        subject

                                    showDeleteDialog =
                                        true
                                }

                            ) {

                                Icon(

                                    imageVector =
                                        Icons.Default.Delete,

                                    contentDescription =
                                        "Delete Subject",

                                    tint =
                                        Color(0xFFFF6B5A)
                                )
                            }
                        }
                    }
                }
            }
        }
    }


    // ========================================================
    // DELETE CONFIRMATION DIALOG
    // ========================================================

    if (
        showDeleteDialog &&
        selectedSubject != null
    ) {

        AlertDialog(

            onDismissRequest = {

                if (!isDeleting) {

                    showDeleteDialog =
                        false

                    selectedSubject =
                        null
                }
            },

            containerColor =
                surfaceColor,

            title = {

                Text(

                    text =
                        "Delete Subject",

                    color =
                        primaryText,

                    fontWeight =
                        FontWeight.Bold
                )
            },

            text = {

                Text(

                    text =
                        "Delete \"${selectedSubject!!.subjectName}\"?\n\nIf the subject still contains notes, you must delete those notes first.",

                    color =
                        secondaryText
                )
            },

            confirmButton = {

                Button(

                    enabled =
                        !isDeleting,

                    onClick = {

                        if (isDeleting) {
                            return@Button
                        }

                        isDeleting = true

                        viewModel.deleteSubject(

                            subject =
                                selectedSubject!!,

                            onSuccess = {

                                isDeleting = false

                                Toast.makeText(

                                    context,

                                    "Subject Deleted",

                                    Toast.LENGTH_SHORT

                                ).show()

                                showDeleteDialog =
                                    false

                                selectedSubject =
                                    null
                            },

                            onFailure = {

                                isDeleting = false

                                Toast.makeText(

                                    context,

                                    it,

                                    Toast.LENGTH_LONG

                                ).show()

                                showDeleteDialog =
                                    false

                                selectedSubject =
                                    null
                            }
                        )
                    },

                    colors =
                        ButtonDefaults.buttonColors(

                            containerColor =
                                Color(0xFFFF5C5C),

                            contentColor =
                                Color.White
                        ),

                    shape =
                        RoundedCornerShape(14.dp)

                ) {

                    if (isDeleting) {

                        CircularProgressIndicator(

                            modifier =
                                Modifier.size(20.dp),

                            strokeWidth = 2.dp,

                            color =
                                Color.White
                        )

                    } else {

                        Text(

                            text =
                                "Delete",

                            color =
                                Color.White,

                            fontWeight =
                                FontWeight.Bold
                        )
                    }
                }
            },

            dismissButton = {

                OutlinedButton(

                    enabled =
                        !isDeleting,

                    onClick = {

                        showDeleteDialog =
                            false

                        selectedSubject =
                            null
                    },

                    colors =
                        ButtonDefaults.outlinedButtonColors(

                            contentColor =
                                primaryText
                        ),

                    shape =
                        RoundedCornerShape(14.dp)

                ) {

                    Text(

                        text =
                            "Cancel",

                        color =
                            primaryText,

                        fontWeight =
                            FontWeight.Bold
                    )
                }
            }
        )
    }
}