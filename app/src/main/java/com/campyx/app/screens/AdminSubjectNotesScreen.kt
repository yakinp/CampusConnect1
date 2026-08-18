package com.campyx.app.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.UploadFile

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

import com.campyx.app.viewmodel.NotesViewModel


// ============================================================
// ADMIN SUBJECT NOTES SCREEN
// ============================================================

@Composable
fun AdminSubjectNotesScreen(

    subject: String,

    branch: String,

    semester: String,

    onUploadNote: (String, String, String) -> Unit

) {

    val context = LocalContext.current

    val notesViewModel: NotesViewModel = viewModel()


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

    var showEditDialog by remember {
        mutableStateOf(false)
    }

    var editTitle by remember {
        mutableStateOf("")
    }

    var editDescription by remember {
        mutableStateOf("")
    }

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    var selectedNote by remember {
        mutableStateOf<com.campyx.app.model.Note?>(null)
    }


    // ========================================================
    // LOAD NOTES
    // ========================================================

    LaunchedEffect(
        branch,
        semester,
        subject
    ) {

        notesViewModel.loadNotesBySubject(

            branch = branch,

            semester = semester,

            subject = subject,

            onFailure = {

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
        // TOP SPACE
        // ====================================================

        Spacer(
            modifier = Modifier.height(28.dp)
        )


        // ====================================================
        // SUBJECT HEADER CARD
        // ====================================================

        Card(

            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp),

            shape = RoundedCornerShape(28.dp),

            colors = CardDefaults.cardColors(
                containerColor = surfaceColor
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 0.dp
            )

        ) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(22.dp)
            ) {


                // --------------------------------------------
                // SUBJECT INFORMATION
                // --------------------------------------------

                Column(

                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .fillMaxWidth()
                        .padding(end = 100.dp)

                ) {

                    Row(
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Box(

                            modifier = Modifier
                                .size(54.dp)
                                .background(
                                    color = green.copy(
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
                                    "Subject",

                                tint = green,

                                modifier =
                                    Modifier.size(30.dp)

                            )
                        }


                        Spacer(
                            modifier = Modifier.width(14.dp)
                        )


                        Column {

                            Text(

                                text = subject,

                                color = primaryText,

                                fontSize = 24.sp,

                                fontWeight =
                                    FontWeight.ExtraBold,

                                maxLines = 2
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(3.dp)
                            )

                            Text(

                                text = "Study Materials",

                                color = secondaryText,

                                fontSize = 14.sp,

                                fontWeight =
                                    FontWeight.Medium
                            )
                        }
                    }


                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )


                    // ----------------------------------------
                    // ACCENT LINE
                    // ----------------------------------------

                    Box(

                        modifier = Modifier
                            .width(90.dp)
                            .height(3.dp)
                            .background(
                                green,
                                RoundedCornerShape(10.dp)
                            )
                    )


                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )


                    // ----------------------------------------
                    // BRANCH + SEMESTER
                    // ----------------------------------------

                    Row(
                        horizontalArrangement =
                            Arrangement.spacedBy(8.dp)
                    ) {

                        InfoBadge(
                            text = branch,
                            color = green
                        )

                        InfoBadge(
                            text = "Semester $semester",
                            color = green
                        )
                    }
                }
            }
        }


        Spacer(
            modifier = Modifier.height(24.dp)
        )


        // ====================================================
        // UPLOAD BUTTON
        // ====================================================

        Button(

            onClick = {

                onUploadNote(
                    subject,
                    branch,
                    semester
                )

            },

            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),

            shape = RoundedCornerShape(18.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = green,
                contentColor = Color.White
            )

        ) {

            Icon(

                imageVector =
                    Icons.Default.UploadFile,

                contentDescription = "Upload",

                modifier =
                    Modifier.size(22.dp),

                tint = Color.White

            )

            Spacer(
                modifier = Modifier.width(10.dp)
            )

            Text(

                text = "Upload New Note",

                color = Color.White,

                fontSize = 16.sp,

                fontWeight =
                    FontWeight.Bold
            )
        }


        Spacer(
            modifier = Modifier.height(28.dp)
        )


        // ====================================================
        // NOTES HEADER
        // ====================================================

        Row(

            modifier = Modifier.fillMaxWidth(),

            verticalAlignment =
                Alignment.CenterVertically,

            horizontalArrangement =
                Arrangement.SpaceBetween

        ) {

            Text(

                text = "Notes",

                color = primaryText,

                fontSize = 26.sp,

                fontWeight =
                    FontWeight.ExtraBold
            )


            Text(

                text = "${notesViewModel.notes.size} files",

                color = secondaryText,

                fontSize = 14.sp,

                fontWeight =
                    FontWeight.Medium
            )
        }


        Spacer(
            modifier = Modifier.height(14.dp)
        )


        // ====================================================
        // NOTES LIST
        // ====================================================

        LazyColumn(

            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),

            verticalArrangement =
                Arrangement.spacedBy(14.dp),

            contentPadding =
                PaddingValues(
                    bottom = 24.dp
                )

        ) {

            items(

                items = notesViewModel.notes,

                key = {
                    it.id
                }

            ) { note ->


                // ============================================
                // NOTE CARD
                // ============================================

                Card(

                    modifier =
                        Modifier.fillMaxWidth(),

                    shape =
                        RoundedCornerShape(24.dp),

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

                    Column(

                        modifier =
                            Modifier.padding(18.dp)

                    ) {


                        // ------------------------------------
                        // TITLE ROW
                        // ------------------------------------

                        Row(

                            modifier =
                                Modifier.fillMaxWidth(),

                            verticalAlignment =
                                Alignment.CenterVertically

                        ) {

                            Box(

                                modifier = Modifier
                                    .size(46.dp)
                                    .background(
                                        green.copy(
                                            alpha = 0.12f
                                        ),
                                        RoundedCornerShape(
                                            14.dp
                                        )
                                    ),

                                contentAlignment =
                                    Alignment.Center

                            ) {

                                Icon(

                                    imageVector =
                                        Icons.Default.Description,

                                    contentDescription =
                                        "Note",

                                    tint = green,

                                    modifier =
                                        Modifier.size(25.dp)
                                )
                            }


                            Spacer(
                                modifier =
                                    Modifier.width(12.dp)
                            )


                            Column(
                                modifier =
                                    Modifier.weight(1f)
                            ) {

                                Text(

                                    text =
                                        note.title,

                                    color =
                                        primaryText,

                                    fontSize = 18.sp,

                                    fontWeight =
                                        FontWeight.Bold,

                                    maxLines = 2
                                )

                                Spacer(
                                    modifier =
                                        Modifier.height(3.dp)
                                )

                                Text(

                                    text =
                                        "PDF Document",

                                    color =
                                        secondaryText,

                                    fontSize = 13.sp
                                )
                            }
                        }


                        Spacer(
                            modifier =
                                Modifier.height(14.dp)
                        )


                        // ------------------------------------
                        // DESCRIPTION
                        // ------------------------------------

                        if (
                            note.description.isNotBlank()
                        ) {

                            Text(

                                text =
                                    note.description,

                                color =
                                    secondaryText,

                                fontSize = 14.sp,

                                lineHeight =
                                    20.sp,

                                maxLines = 3
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(16.dp)
                            )
                        }


                        // ------------------------------------
                        // OPEN PDF BUTTON
                        // ------------------------------------

                        Button(

                            onClick = {

                                try {

                                    val intent =
                                        Intent(
                                            Intent.ACTION_VIEW,
                                            Uri.parse(
                                                note.pdfUrl
                                            )
                                        )

                                    context.startActivity(
                                        intent
                                    )

                                } catch (
                                    e: Exception
                                ) {

                                    Toast.makeText(

                                        context,

                                        "Unable to open PDF.",

                                        Toast.LENGTH_SHORT

                                    ).show()
                                }

                            },

                            modifier =
                                Modifier.fillMaxWidth(),

                            shape =
                                RoundedCornerShape(16.dp),

                            colors =
                                ButtonDefaults.buttonColors(
                                    containerColor =
                                        green.copy(
                                            alpha = 0.14f
                                        ),
                                    contentColor =
                                        green
                                )

                        ) {

                            Icon(

                                imageVector =
                                    Icons.Default.OpenInNew,

                                contentDescription =
                                    "Open PDF",

                                tint = green,

                                modifier =
                                    Modifier.size(20.dp)
                            )

                            Spacer(
                                modifier =
                                    Modifier.width(8.dp)
                            )

                            Text(

                                text =
                                    "Open PDF",

                                color = green,

                                fontWeight =
                                    FontWeight.Bold
                            )
                        }


                        Spacer(
                            modifier =
                                Modifier.height(10.dp)
                        )


                        // ------------------------------------
                        // EDIT + DELETE
                        // ------------------------------------

                        Row(

                            modifier =
                                Modifier.fillMaxWidth(),

                            horizontalArrangement =
                                Arrangement.spacedBy(10.dp)

                        ) {

                            OutlinedButton(

                                onClick = {

                                    selectedNote = note

                                    editTitle =
                                        note.title

                                    editDescription =
                                        note.description

                                    showEditDialog =
                                        true

                                },

                                modifier =
                                    Modifier.weight(1f),

                                shape =
                                    RoundedCornerShape(16.dp),

                                colors =
                                    ButtonDefaults.outlinedButtonColors(
                                        contentColor =
                                            primaryText
                                    )

                            ) {

                                Icon(

                                    imageVector =
                                        Icons.Default.Edit,

                                    contentDescription =
                                        "Edit",

                                    tint =
                                        primaryText,

                                    modifier =
                                        Modifier.size(18.dp)
                                )

                                Spacer(
                                    modifier =
                                        Modifier.width(6.dp)
                                )

                                Text(

                                    text = "Edit",

                                    color =
                                        primaryText,

                                    fontWeight =
                                        FontWeight.Bold
                                )
                            }


                            OutlinedButton(

                                onClick = {

                                    selectedNote =
                                        note

                                    showDeleteDialog =
                                        true

                                },

                                modifier =
                                    Modifier.weight(1f),

                                shape =
                                    RoundedCornerShape(16.dp),

                                colors =
                                    ButtonDefaults.outlinedButtonColors(
                                        contentColor =
                                            Color(0xFFFF6B5A)
                                    )

                            ) {

                                Icon(

                                    imageVector =
                                        Icons.Default.Delete,

                                    contentDescription =
                                        "Delete",

                                    tint =
                                        Color(0xFFFF6B5A),

                                    modifier =
                                        Modifier.size(18.dp)
                                )

                                Spacer(
                                    modifier =
                                        Modifier.width(6.dp)
                                )

                                Text(

                                    text = "Delete",

                                    color =
                                        Color(0xFFFF6B5A),

                                    fontWeight =
                                        FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }


    // ========================================================
    // DELETE DIALOG
    // ========================================================

    if (
        showDeleteDialog &&
        selectedNote != null
    ) {

        AlertDialog(

            onDismissRequest = {

                showDeleteDialog = false
            },

            containerColor =
                MaterialTheme.colorScheme.surface,

            title = {

                Text(

                    text = "Delete Note",

                    color = primaryText,

                    fontWeight =
                        FontWeight.Bold
                )
            },

            text = {

                Text(

                    text =
                        "Are you sure you want to delete this note? This action cannot be undone.",

                    color = secondaryText
                )
            },

            confirmButton = {

                Button(

                    onClick = {

                        selectedNote?.let { note ->

                            notesViewModel.deleteNote(

                                note = note,

                                onSuccess = {

                                    Toast.makeText(

                                        context,

                                        "Note Deleted",

                                        Toast.LENGTH_SHORT

                                    ).show()

                                    showDeleteDialog =
                                        false

                                    selectedNote =
                                        null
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

                    Text(

                        text = "Delete",

                        color = Color.White,

                        fontWeight =
                            FontWeight.Bold
                    )
                }
            },

            dismissButton = {

                OutlinedButton(

                    onClick = {

                        showDeleteDialog =
                            false

                        selectedNote =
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

                        text = "Cancel",

                        color =
                            primaryText,

                        fontWeight =
                            FontWeight.Bold
                    )
                }
            }
        )
    }


    // ========================================================
    // EDIT DIALOG
    // ========================================================

    if (
        showEditDialog &&
        selectedNote != null
    ) {

        AlertDialog(

            onDismissRequest = {

                showEditDialog =
                    false
            },

            containerColor =
                MaterialTheme.colorScheme.surface,

            title = {

                Text(

                    text = "Edit Note",

                    color = primaryText,

                    fontWeight =
                        FontWeight.Bold
                )
            },

            text = {

                Column {

                    OutlinedTextField(

                        value = editTitle,

                        onValueChange = {

                            editTitle = it
                        },

                        modifier =
                            Modifier.fillMaxWidth(),

                        label = {

                            Text(
                                "Title",
                                color = secondaryText
                            )
                        },

                        textStyle =
                            LocalTextStyle.current.copy(
                                color = primaryText
                            ),

                        colors =
                            OutlinedTextFieldDefaults.colors(

                                focusedTextColor =
                                    primaryText,

                                unfocusedTextColor =
                                    primaryText,

                                focusedLabelColor =
                                    green,

                                unfocusedLabelColor =
                                    secondaryText,

                                focusedBorderColor =
                                    green,

                                unfocusedBorderColor =
                                    MaterialTheme
                                        .colorScheme
                                        .outline
                            )
                    )


                    Spacer(
                        modifier =
                            Modifier.height(12.dp)
                    )


                    OutlinedTextField(

                        value =
                            editDescription,

                        onValueChange = {

                            editDescription =
                                it
                        },

                        modifier =
                            Modifier.fillMaxWidth(),

                        label = {

                            Text(
                                "Description",
                                color =
                                    secondaryText
                            )
                        },

                        minLines = 3,

                        textStyle =
                            LocalTextStyle.current.copy(
                                color = primaryText
                            ),

                        colors =
                            OutlinedTextFieldDefaults.colors(

                                focusedTextColor =
                                    primaryText,

                                unfocusedTextColor =
                                    primaryText,

                                focusedLabelColor =
                                    green,

                                unfocusedLabelColor =
                                    secondaryText,

                                focusedBorderColor =
                                    green,

                                unfocusedBorderColor =
                                    MaterialTheme
                                        .colorScheme
                                        .outline
                            )
                    )
                }
            },

            confirmButton = {

                Button(

                    onClick = {

                        selectedNote?.let { note ->

                            val updatedNote =
                                note.copy(

                                    title =
                                        editTitle,

                                    description =
                                        editDescription
                                )


                            notesViewModel.updateNote(

                                note =
                                    updatedNote,

                                onSuccess = {

                                    Toast.makeText(

                                        context,

                                        "Note Updated",

                                        Toast.LENGTH_SHORT

                                    ).show()

                                    selectedNote =
                                        null

                                    showEditDialog =
                                        false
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

                    },

                    colors =
                        ButtonDefaults.buttonColors(
                            containerColor =
                                green,
                            contentColor =
                                Color.White
                        ),

                    shape =
                        RoundedCornerShape(14.dp)

                ) {

                    Text(

                        text = "Save",

                        color = Color.White,

                        fontWeight =
                            FontWeight.Bold
                    )
                }
            },

            dismissButton = {

                OutlinedButton(

                    onClick = {

                        showEditDialog =
                            false

                        selectedNote =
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

                        text = "Cancel",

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


// ============================================================
// INFO BADGE
// ============================================================

@Composable
private fun InfoBadge(

    text: String,

    color: Color

) {

    Surface(

        shape =
            RoundedCornerShape(10.dp),

        color =
            color.copy(alpha = 0.12f)

    ) {

        Text(

            text = text,

            color = color,

            fontSize = 11.sp,

            fontWeight =
                FontWeight.Bold,

            maxLines = 1,

            modifier =
                Modifier.padding(
                    horizontal = 10.dp,
                    vertical = 6.dp
                )
        )
    }
}