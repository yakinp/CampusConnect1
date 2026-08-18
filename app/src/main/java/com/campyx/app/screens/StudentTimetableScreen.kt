package com.campyx.app.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Description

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

import com.campyx.app.model.Timetable
import com.campyx.app.viewmodel.AuthViewModel
import com.campyx.app.viewmodel.TimetableViewModel


@Composable
fun StudentTimetableScreen() {

    val context = LocalContext.current

    val authViewModel: AuthViewModel = viewModel()

    val timetableViewModel: TimetableViewModel = viewModel()


    // =========================================================
    // COLORS
    // =========================================================

    val green = Color(0xFF00C98B)

    val orange = Color(0xFFFFB52E)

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

    var timetable by remember {

        mutableStateOf<Timetable?>(null)

    }

    var branch by remember {

        mutableStateOf("")

    }

    var semester by remember {

        mutableStateOf("")

    }


    // =========================================================
    // LOAD USER + TIMETABLE
    // =========================================================

    LaunchedEffect(Unit) {

        authViewModel.getCurrentUserDetails(

            onSuccess = { b, s, _ ->

                branch = b

                semester = s

                timetableViewModel.loadTimetable(

                    branch = branch,

                    semester = semester,

                    onSuccess = {

                        timetable = it

                    },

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

            text = "Timetable",

            color = primaryText,

            fontSize = 32.sp,

            fontWeight = FontWeight.ExtraBold

        )

        Spacer(
            modifier = Modifier.height(6.dp)
        )

        Text(

            text =
                "Stay organized with your class schedule.",

            color = secondaryText,

            fontSize = 16.sp,

            fontWeight = FontWeight.Medium

        )


        Spacer(
            modifier = Modifier.height(24.dp)
        )


        // =====================================================
        // TIMETABLE INFORMATION CARD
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
                // CALENDAR ICON
                // -------------------------------------------------

                Box(

                    modifier =
                        Modifier
                            .size(64.dp)
                            .background(
                                orange.copy(alpha = 0.14f),
                                RoundedCornerShape(20.dp)
                            ),

                    contentAlignment =
                        Alignment.Center

                ) {

                    Icon(

                        imageVector =
                            Icons.Default.CalendarMonth,

                        contentDescription =
                            "Timetable",

                        tint =
                            orange,

                        modifier =
                            Modifier.size(34.dp)

                    )

                }


                Spacer(
                    modifier =
                        Modifier.width(16.dp)
                )


                // -------------------------------------------------
                // DETAILS
                // -------------------------------------------------

                Column(
                    modifier =
                        Modifier.weight(1f)
                ) {

                    Text(

                        text =
                            "Class Schedule",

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
                                "Loading schedule details...",

                            color =
                                secondaryText,

                            fontSize = 14.sp

                        )

                    }

                }

            }

        }


        Spacer(
            modifier =
                Modifier.height(28.dp)
        )


        // =====================================================
        // SECTION TITLE
        // =====================================================

        Text(

            text =
                "Your Timetable",

            color =
                primaryText,

            fontSize = 25.sp,

            fontWeight =
                FontWeight.ExtraBold

        )

        Spacer(
            modifier =
                Modifier.height(14.dp)
        )


        // =====================================================
        // TIMETABLE CONTENT
        // =====================================================

        if (timetable == null) {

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
                                .size(78.dp)
                                .background(
                                    orange.copy(alpha = 0.13f),
                                    RoundedCornerShape(24.dp)
                                ),

                        contentAlignment =
                            Alignment.Center

                    ) {

                        Icon(

                            imageVector =
                                Icons.Default.Schedule,

                            contentDescription =
                                "No Timetable",

                            tint =
                                orange,

                            modifier =
                                Modifier.size(40.dp)

                        )

                    }


                    Spacer(
                        modifier =
                            Modifier.height(18.dp)
                    )


                    Text(

                        text =
                            "No timetable available",

                        color =
                            primaryText,

                        fontSize = 20.sp,

                        fontWeight =
                            FontWeight.Bold

                    )


                    Spacer(
                        modifier =
                            Modifier.height(6.dp)
                    )


                    Text(

                        text =
                            "Your timetable will appear here once uploaded.",

                        color =
                            secondaryText,

                        fontSize = 14.sp

                    )

                }

            }

        } else {

            // =================================================
            // AVAILABLE TIMETABLE
            // =================================================

            Column(

                modifier =
                    Modifier.fillMaxWidth()

            ) {

                // ---------------------------------------------
                // PDF CARD
                // ---------------------------------------------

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

                    Column(

                        modifier =
                            Modifier.padding(20.dp)

                    ) {

                        // -------------------------------------
                        // PDF HEADER
                        // -------------------------------------

                        Row(

                            verticalAlignment =
                                Alignment.CenterVertically

                        ) {

                            Box(

                                modifier =
                                    Modifier
                                        .size(56.dp)
                                        .background(
                                            green.copy(
                                                alpha = 0.13f
                                            ),
                                            RoundedCornerShape(18.dp)
                                        ),

                                contentAlignment =
                                    Alignment.Center

                            ) {

                                Icon(

                                    imageVector =
                                        Icons.Default.Description,

                                    contentDescription =
                                        "Timetable PDF",

                                    tint =
                                        green,

                                    modifier =
                                        Modifier.size(30.dp)

                                )

                            }


                            Spacer(
                                modifier =
                                    Modifier.width(14.dp)
                            )


                            Column(
                                modifier =
                                    Modifier.weight(1f)
                            ) {

                                Text(

                                    text =
                                        "Timetable PDF",

                                    color =
                                        primaryText,

                                    fontSize = 19.sp,

                                    fontWeight =
                                        FontWeight.ExtraBold

                                )

                                Spacer(
                                    modifier =
                                        Modifier.height(4.dp)
                                )

                                Text(

                                    text =
                                        "$branch • Semester $semester",

                                    color =
                                        secondaryText,

                                    fontSize = 14.sp,

                                    fontWeight =
                                        FontWeight.Medium

                                )

                            }

                        }


                        Spacer(
                            modifier =
                                Modifier.height(20.dp)
                        )


                        // -------------------------------------
                        // ACCENT DIVIDER
                        // -------------------------------------

                        Box(

                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(
                                        MaterialTheme
                                            .colorScheme
                                            .outline
                                            .copy(alpha = 0.25f)
                                    )

                        )


                        Spacer(
                            modifier =
                                Modifier.height(18.dp)
                        )


                        // -------------------------------------
                        // DESCRIPTION
                        // -------------------------------------

                        Text(

                            text =
                                "View your complete class schedule, including your lectures and daily timetable.",

                            color =
                                secondaryText,

                            fontSize = 14.sp,

                            lineHeight = 20.sp

                        )


                        Spacer(
                            modifier =
                                Modifier.height(20.dp)
                        )


                        // -------------------------------------
                        // OPEN BUTTON
                        // -------------------------------------

                        Button(

                            onClick = {

                                try {

                                    val pdfUri =
                                        Uri.parse(
                                            timetable!!.pdfUrl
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

                                        }

                                    val chooser =
                                        Intent.createChooser(
                                            intent,
                                            "Open Timetable with"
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

                            },

                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .height(54.dp),

                            shape =
                                RoundedCornerShape(17.dp),

                            colors =
                                ButtonDefaults.buttonColors(
                                    containerColor =
                                        green,
                                    contentColor =
                                        Color.White
                                )

                        ) {

                            Icon(

                                imageVector =
                                    Icons.Default.OpenInNew,

                                contentDescription =
                                    "Open Timetable",

                                modifier =
                                    Modifier.size(21.dp)

                            )

                            Spacer(
                                modifier =
                                    Modifier.width(9.dp)
                            )

                            Text(

                                text =
                                    "Open Timetable",

                                fontSize = 16.sp,

                                fontWeight =
                                    FontWeight.Bold

                            )

                        }

                    }

                }


                Spacer(
                    modifier =
                        Modifier.height(18.dp)
                )


                // ---------------------------------------------
                // SMALL INFO CARD
                // ---------------------------------------------

                Surface(

                    modifier =
                        Modifier.fillMaxWidth(),

                    shape =
                        RoundedCornerShape(18.dp),

                    color =
                        green.copy(alpha = 0.08f)

                ) {

                    Row(

                        modifier =
                            Modifier.padding(16.dp),

                        verticalAlignment =
                            Alignment.CenterVertically

                    ) {

                        Icon(

                            imageVector =
                                Icons.Default.CalendarMonth,

                            contentDescription =
                                null,

                            tint =
                                green,

                            modifier =
                                Modifier.size(22.dp)

                        )

                        Spacer(
                            modifier =
                                Modifier.width(10.dp)
                        )

                        Text(

                            text =
                                "Keep your timetable handy for your daily classes.",

                            color =
                                secondaryText,

                            fontSize = 13.sp,

                            fontWeight =
                                FontWeight.Medium

                        )

                    }

                }

            }

        }

    }

}