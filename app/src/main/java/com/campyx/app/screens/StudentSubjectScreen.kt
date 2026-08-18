package com.campyx.app.screens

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

import com.campyx.app.viewmodel.AuthViewModel
import com.campyx.app.viewmodel.SubjectsViewModel


@Composable
fun StudentSubjectsScreen(

    onSubjectClick: (String, String, String) -> Unit

) {

    val context = LocalContext.current

    val authViewModel: AuthViewModel = viewModel()

    val subjectsViewModel: SubjectsViewModel = viewModel()


    // =========================================================
    // COLORS
    // =========================================================

    val green = Color(0xFF00C98B)

    val backgroundColor =
        MaterialTheme.colorScheme.background

    val surfaceColor =
        MaterialTheme.colorScheme.surface

    val primaryText =
        MaterialTheme.colorScheme.onBackground

    val secondaryText =
        MaterialTheme.colorScheme.onSurfaceVariant


    // =========================================================
    // STATES
    // =========================================================

    var branch by remember {
        mutableStateOf("")
    }

    var semester by remember {
        mutableStateOf("")
    }


    // =========================================================
    // LOAD USER + SUBJECTS
    // =========================================================

    LaunchedEffect(Unit) {

        authViewModel.getCurrentUserDetails(

            onSuccess = { b, s, _ ->

                branch = b

                semester = s

                subjectsViewModel.loadSubjects(

                    branch = branch,

                    semester = semester,

                    onFailure = {

                        Toast.makeText(
                            context,
                            it,
                            Toast.LENGTH_LONG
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


    // =========================================================
    // MAIN SCREEN
    // =========================================================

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

            text = "Subjects",

            color = primaryText,

            fontSize = 32.sp,

            fontWeight =
                FontWeight.ExtraBold

        )

        Spacer(
            modifier = Modifier.height(6.dp)
        )

        Text(

            text =
                "Explore your subjects and study materials.",

            color = secondaryText,

            fontSize = 16.sp,

            fontWeight =
                FontWeight.Medium

        )


        Spacer(
            modifier = Modifier.height(24.dp)
        )


        // =====================================================
        // INFORMATION CARD
        // =====================================================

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

                // -------------------------------------------------
                // ICON
                // -------------------------------------------------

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
                            "Subjects",

                        tint = green,

                        modifier =
                            Modifier.size(34.dp)

                    )

                }


                Spacer(
                    modifier = Modifier.width(16.dp)
                )


                // -------------------------------------------------
                // USER ACADEMIC DETAILS
                // -------------------------------------------------

                Column(
                    modifier =
                        Modifier.weight(1f)
                ) {

                    Text(

                        text =
                            "${subjectsViewModel.subjects.size} Subjects",

                        color =
                            primaryText,

                        fontSize = 20.sp,

                        fontWeight =
                            FontWeight.ExtraBold

                    )

                    Spacer(
                        modifier =
                            Modifier.height(5.dp)
                    )

                    if (
                        branch.isNotBlank() &&
                        semester.isNotBlank()
                    ) {

                        Text(

                            text =
                                "Branch: $branch",

                            color =
                                secondaryText,

                            fontSize = 14.sp,

                            fontWeight =
                                FontWeight.Medium

                        )

                        Text(

                            text =
                                "Semester: $semester",

                            color =
                                secondaryText,

                            fontSize = 14.sp,

                            fontWeight =
                                FontWeight.Medium

                        )

                    } else {

                        Text(

                            text =
                                "Loading academic details...",

                            color =
                                secondaryText,

                            fontSize = 14.sp

                        )

                    }

                }

            }

        }


        Spacer(
            modifier = Modifier.height(28.dp)
        )


        // =====================================================
        // SUBJECTS HEADER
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

                text = "Your Subjects",

                color =
                    primaryText,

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
                        "${subjectsViewModel.subjects.size}",

                    color =
                        green,

                    fontSize = 15.sp,

                    fontWeight =
                        FontWeight.ExtraBold,

                    modifier =
                        Modifier.padding(
                            horizontal = 13.dp,
                            vertical = 7.dp
                        )

                )

            }

        }


        Spacer(
            modifier = Modifier.height(14.dp)
        )


        // =====================================================
        // SUBJECT LIST
        // =====================================================

        if (subjectsViewModel.subjects.isEmpty()) {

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
                                .size(76.dp)
                                .background(
                                    green.copy(alpha = 0.12f),
                                    RoundedCornerShape(24.dp)
                                ),

                        contentAlignment =
                            Alignment.Center

                    ) {

                        Icon(

                            imageVector =
                                Icons.Default.MenuBook,

                            contentDescription =
                                "No Subjects",

                            tint =
                                green,

                            modifier =
                                Modifier.size(38.dp)

                        )

                    }


                    Spacer(
                        modifier =
                            Modifier.height(16.dp)
                    )


                    Text(

                        text =
                            "No subjects available",

                        color =
                            primaryText,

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
                            "Your subjects will appear here.",

                        color =
                            secondaryText,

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
                        bottom = 28.dp
                    )

            ) {

                items(

                    items =
                        subjectsViewModel.subjects,

                    key = {
                        it.subjectName
                    }

                ) { subject ->


                    // =========================================
                    // SUBJECT CARD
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
                            ),

                        onClick = {

                            onSubjectClick(

                                subject.subjectName,

                                subject.branch,

                                subject.semester

                            )

                        }

                    ) {

                        Row(

                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),

                            verticalAlignment =
                                Alignment.CenterVertically

                        ) {


                            // -------------------------------------
                            // SUBJECT ICON
                            // -------------------------------------

                            Box(

                                modifier =
                                    Modifier
                                        .size(64.dp)
                                        .background(
                                            green.copy(
                                                alpha = 0.14f
                                            ),
                                            RoundedCornerShape(
                                                20.dp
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
                                        Modifier.size(34.dp)

                                )

                            }


                            Spacer(
                                modifier =
                                    Modifier.width(16.dp)
                            )


                            // -------------------------------------
                            // SUBJECT DETAILS
                            // -------------------------------------

                            Column(

                                modifier =
                                    Modifier.weight(1f)

                            ) {

                                Text(

                                    text =
                                        subject.subjectName,

                                    color =
                                        primaryText,

                                    fontSize = 19.sp,

                                    fontWeight =
                                        FontWeight.ExtraBold,

                                    maxLines = 2

                                )

                                Spacer(
                                    modifier =
                                        Modifier.height(5.dp)
                                )

                                Text(

                                    text =
                                        "Semester ${subject.semester}",

                                    color =
                                        secondaryText,

                                    fontSize = 14.sp,

                                    fontWeight =
                                        FontWeight.Medium

                                )

                            }


                            // -------------------------------------
                            // ARROW
                            // -------------------------------------

                            Box(

                                modifier =
                                    Modifier
                                        .size(42.dp)
                                        .background(
                                            green.copy(
                                                alpha = 0.10f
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
                                        Icons.Default.OpenInNew,

                                    contentDescription =
                                        "Open Subject",

                                    tint =
                                        green,

                                    modifier =
                                        Modifier.size(21.dp)

                                )

                            }

                        }

                    }

                }

            }

        }

    }

}