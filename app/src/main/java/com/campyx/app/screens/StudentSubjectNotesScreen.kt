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

import com.campyx.app.components.NoteCard
import com.campyx.app.viewmodel.NotesViewModel


@Composable
fun StudentSubjectNotesScreen(

    subject: String,

    branch: String,

    semester: String

) {

    val context = LocalContext.current

    val notesViewModel: NotesViewModel = viewModel()

    // ---------------------------------------------------------
    // COLORS
    // ---------------------------------------------------------

    val green = Color(0xFF00C98B)

    val backgroundColor =
        MaterialTheme.colorScheme.background

    val surfaceColor =
        MaterialTheme.colorScheme.surface

    val primaryText =
        MaterialTheme.colorScheme.onBackground

    val secondaryText =
        MaterialTheme.colorScheme.onSurfaceVariant


    // ---------------------------------------------------------
    // LOAD NOTES
    // ---------------------------------------------------------

    LaunchedEffect(
        subject,
        branch,
        semester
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


    // ---------------------------------------------------------
    // MAIN SCREEN
    // ---------------------------------------------------------

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(horizontal = 20.dp)

    ) {

        Spacer(
            modifier = Modifier.height(28.dp)
        )


        // =====================================================
        // HEADER
        // =====================================================

        Text(

            text = subject,

            color = primaryText,

            fontSize = 32.sp,

            fontWeight = FontWeight.ExtraBold,

            maxLines = 2

        )

        Spacer(
            modifier = Modifier.height(6.dp)
        )

        Text(

            text = "Study materials and notes",

            color = secondaryText,

            fontSize = 16.sp,

            fontWeight = FontWeight.Medium

        )


        Spacer(
            modifier = Modifier.height(22.dp)
        )


        // =====================================================
        // SUBJECT INFORMATION CARD
        // =====================================================

        Card(

            modifier = Modifier
                .fillMaxWidth(),

            shape = RoundedCornerShape(26.dp),

            colors = CardDefaults.cardColors(
                containerColor = surfaceColor
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 0.dp
            )

        ) {

            Row(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),

                verticalAlignment =
                    Alignment.CenterVertically

            ) {

                // ---------------------------------------------
                // ICON
                // ---------------------------------------------

                Box(

                    modifier = Modifier
                        .size(64.dp)
                        .background(
                            green.copy(alpha = 0.14f),
                            RoundedCornerShape(20.dp)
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
                            Modifier.size(34.dp)

                    )

                }


                Spacer(
                    modifier = Modifier.width(16.dp)
                )


                // ---------------------------------------------
                // SUBJECT DETAILS
                // ---------------------------------------------

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(

                        text = subject,

                        color = primaryText,

                        fontSize = 19.sp,

                        fontWeight =
                            FontWeight.Bold,

                        maxLines = 2

                    )

                    Spacer(
                        modifier =
                            Modifier.height(6.dp)
                    )

                    Text(

                        text =
                            "$branch • Semester $semester",

                        color = secondaryText,

                        fontSize = 14.sp,

                        fontWeight =
                            FontWeight.Medium

                    )

                }

            }

        }


        Spacer(
            modifier = Modifier.height(28.dp)
        )


        // =====================================================
        // NOTES HEADER
        // =====================================================

        Row(

            modifier =
                Modifier.fillMaxWidth(),

            verticalAlignment =
                Alignment.CenterVertically,

            horizontalArrangement =
                Arrangement.SpaceBetween

        ) {

            Text(

                text = "Study Notes",

                color = primaryText,

                fontSize = 25.sp,

                fontWeight =
                    FontWeight.ExtraBold

            )


            Surface(

                shape =
                    RoundedCornerShape(12.dp),

                color =
                    green.copy(alpha = 0.12f)

            ) {

                Text(

                    text =
                        "${notesViewModel.notes.size} files",

                    color = green,

                    fontSize = 13.sp,

                    fontWeight =
                        FontWeight.Bold,

                    modifier =
                        Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 7.dp
                        )

                )

            }

        }


        Spacer(
            modifier = Modifier.height(14.dp)
        )


        // =====================================================
        // NOTES LIST
        // =====================================================

        if (notesViewModel.notes.isEmpty()) {

            Box(

                modifier = Modifier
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

                        modifier = Modifier
                            .size(72.dp)
                            .background(
                                green.copy(alpha = 0.12f),
                                RoundedCornerShape(22.dp)
                            ),

                        contentAlignment =
                            Alignment.Center

                    ) {

                        Icon(

                            imageVector =
                                Icons.Default.MenuBook,

                            contentDescription =
                                "No Notes",

                            tint = green,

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
                            "No notes available",

                        color = primaryText,

                        fontSize = 19.sp,

                        fontWeight =
                            FontWeight.Bold

                    )

                    Spacer(
                        modifier =
                            Modifier.height(5.dp)
                    )

                    Text(

                        text =
                            "Study materials will appear here.",

                        color = secondaryText,

                        fontSize = 14.sp

                    )

                }

            }

        } else {

            LazyColumn(

                modifier =
                    Modifier.fillMaxWidth(),

                verticalArrangement =
                    Arrangement.spacedBy(14.dp),

                contentPadding =
                    PaddingValues(
                        bottom = 24.dp
                    )

            ) {

                items(

                    items =
                        notesViewModel.notes,

                    key = {
                        it.id
                    }

                ) { note ->


                    // =========================================
                    // NOTE CARD
                    // =========================================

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

                            // ---------------------------------
                            // NOTE CONTENT
                            // ---------------------------------

                            NoteCard(

                                note = note,

                                onOpenPdf = {

                                    try {

                                        val pdfUri =
                                            Uri.parse(
                                                note.pdfUrl
                                            )

                                        val intent =
                                            Intent(
                                                Intent.ACTION_VIEW
                                            ).apply {

                                                data =
                                                    pdfUri

                                                setDataAndType(
                                                    pdfUri,
                                                    "application/pdf"
                                                )

                                                addFlags(
                                                    Intent.FLAG_ACTIVITY_NEW_TASK
                                                )

                                            }

                                        val chooser =
                                            Intent.createChooser(
                                                intent,
                                                "Open PDF with"
                                            )

                                        context.startActivity(
                                            chooser
                                        )

                                    } catch (
                                        e: Exception
                                    ) {

                                        Toast.makeText(

                                            context,

                                            "No PDF viewer found.",

                                            Toast.LENGTH_SHORT

                                        ).show()

                                    }

                                }

                            )

                        }

                    }

                }

            }

        }

    }

}