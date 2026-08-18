package com.campyx.app.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore


@Composable
fun ProfileScreen(
    onLogout: () -> Unit
) {

    val auth = FirebaseAuth.getInstance()
    val firestore = FirebaseFirestore.getInstance()

    val context = LocalContext.current

    // =========================================================
    // USER DATA
    // =========================================================

    var name by remember {
        mutableStateOf("")
    }

    var email by remember {
        mutableStateOf("")
    }

    var department by remember {
        mutableStateOf("")
    }

    var semester by remember {
        mutableStateOf("")
    }

    var role by remember {
        mutableStateOf("")
    }


    // =========================================================
    // DELETE STATES
    // =========================================================

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    var isDeleting by remember {
        mutableStateOf(false)
    }


    // =========================================================
    // COLORS
    // =========================================================

    val green = Color(0xFF00C98B)

    val red = Color(0xFFFF5C5C)

    val backgroundColor =
        MaterialTheme.colorScheme.background

    val surfaceColor =
        MaterialTheme.colorScheme.surface

    val primaryText =
        MaterialTheme.colorScheme.onBackground

    val secondaryText =
        MaterialTheme.colorScheme.onSurfaceVariant


    // =========================================================
    // LOAD USER
    // =========================================================

    LaunchedEffect(Unit) {

        val uid =
            auth.currentUser?.uid
                ?: return@LaunchedEffect

        firestore.collection("users")
            .document(uid)
            .get()
            .addOnSuccessListener {

                name =
                    it.getString("name")
                        ?: ""

                email =
                    it.getString("email")
                        ?: ""

                department =
                    it.getString("department")
                        ?: ""

                semester =
                    it.getString("semester")
                        ?: ""

                role =
                    it.getString("role")
                        ?: ""

            }

    }


    // =========================================================
    // MAIN SCREEN
    // =========================================================

    Column(

        modifier =
            Modifier
                .fillMaxSize()
                .background(backgroundColor)
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(horizontal = 20.dp)

    ) {

        Spacer(
            modifier =
                Modifier.height(28.dp)
        )


        // =====================================================
        // HEADER
        // =====================================================

        Text(

            text = "Profile",

            color = primaryText,

            fontSize = 32.sp,

            fontWeight =
                FontWeight.ExtraBold

        )

        Spacer(
            modifier =
                Modifier.height(6.dp)
        )

        Text(

            text =
                "Manage your CampyX account.",

            color = secondaryText,

            fontSize = 15.sp,

            fontWeight =
                FontWeight.Medium

        )


        Spacer(
            modifier =
                Modifier.height(24.dp)
        )


        // =====================================================
        // PROFILE HEADER CARD
        // =====================================================

        Card(

            modifier =
                Modifier.fillMaxWidth(),

            shape =
                RoundedCornerShape(28.dp),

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
                    Modifier
                        .fillMaxWidth()
                        .padding(22.dp),

                horizontalAlignment =
                    Alignment.CenterHorizontally

            ) {


                // ---------------------------------------------
                // PROFILE ICON
                // ---------------------------------------------

                Box(

                    modifier =
                        Modifier
                            .size(92.dp)
                            .background(
                                green.copy(
                                    alpha = 0.12f
                                ),
                                RoundedCornerShape(30.dp)
                            ),

                    contentAlignment =
                        Alignment.Center

                ) {

                    Icon(

                        imageVector =
                            Icons.Default.AccountCircle,

                        contentDescription =
                            "Profile",

                        tint =
                            green,

                        modifier =
                            Modifier.size(68.dp)

                    )

                }


                Spacer(
                    modifier =
                        Modifier.height(16.dp)
                )


                // ---------------------------------------------
                // NAME
                // ---------------------------------------------

                Text(

                    text =
                        if (name.isBlank())
                            "Loading..."
                        else
                            name,

                    color =
                        primaryText,

                    fontSize = 24.sp,

                    fontWeight =
                        FontWeight.ExtraBold

                )


                Spacer(
                    modifier =
                        Modifier.height(5.dp)
                )


                // ---------------------------------------------
                // EMAIL
                // ---------------------------------------------

                Text(

                    text =
                        email,

                    color =
                        secondaryText,

                    fontSize = 14.sp,

                    fontWeight =
                        FontWeight.Medium

                )


                Spacer(
                    modifier =
                        Modifier.height(14.dp)
                )


                // ---------------------------------------------
                // STUDENT BADGE
                // ---------------------------------------------

                Surface(

                    shape =
                        RoundedCornerShape(12.dp),

                    color =
                        green.copy(
                            alpha = 0.10f
                        )

                ) {

                    Text(

                        text =
                            if (
                                role.isNotBlank()
                            )
                                role
                                    .replaceFirstChar {
                                        it.uppercase()
                                    }
                            else
                                "Student",

                        color =
                            green,

                        fontSize = 12.sp,

                        fontWeight =
                            FontWeight.Bold,

                        modifier =
                            Modifier.padding(
                                horizontal = 14.dp,
                                vertical = 7.dp
                            )

                    )

                }

            }

        }


        Spacer(
            modifier =
                Modifier.height(26.dp)
        )


        // =====================================================
        // ACCOUNT INFORMATION
        // =====================================================

        Text(

            text =
                "Account Information",

            color =
                primaryText,

            fontSize = 22.sp,

            fontWeight =
                FontWeight.ExtraBold

        )


        Spacer(
            modifier =
                Modifier.height(12.dp)
        )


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
                    Modifier.padding(
                        horizontal = 18.dp,
                        vertical = 8.dp
                    )

            ) {


                ProfileItem(

                    icon =
                        Icons.Default.School,

                    title =
                        "Department",

                    value =
                        department,

                    iconColor =
                        green

                )


                HorizontalDivider(
                    color =
                        MaterialTheme
                            .colorScheme
                            .outline
                            .copy(
                                alpha = 0.15f
                            )
                )


                ProfileItem(

                    icon =
                        Icons.Default.CalendarMonth,

                    title =
                        "Semester",

                    value =
                        semester,

                    iconColor =
                        Color(0xFFFFB52E)

                )


                HorizontalDivider(
                    color =
                        MaterialTheme
                            .colorScheme
                            .outline
                            .copy(
                                alpha = 0.15f
                            )
                )


                ProfileItem(

                    icon =
                        Icons.Default.Person,

                    title =
                        "Role",

                    value =
                        role
                            .replaceFirstChar {
                                it.uppercase()
                            },

                    iconColor =
                        Color(0xFF9B7BFF)

                )

            }

        }


        Spacer(
            modifier =
                Modifier.height(28.dp)
        )


        // =====================================================
        // ACCOUNT ACTIONS
        // =====================================================

        Text(

            text =
                "Account Actions",

            color =
                primaryText,

            fontSize = 22.sp,

            fontWeight =
                FontWeight.ExtraBold

        )


        Spacer(
            modifier =
                Modifier.height(12.dp)
        )


        // =====================================================
        // LOGOUT
        // =====================================================

        Button(

            onClick = {

                auth.signOut()

                onLogout()

            },

            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(56.dp),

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
                    Icons.Default.Logout,

                contentDescription =
                    "Logout"

            )

            Spacer(
                modifier =
                    Modifier.width(9.dp)
            )

            Text(

                text =
                    "Logout",

                fontSize = 16.sp,

                fontWeight =
                    FontWeight.Bold

            )

        }


        Spacer(
            modifier =
                Modifier.height(12.dp)
        )


        // =====================================================
        // DELETE ACCOUNT
        // =====================================================

        OutlinedButton(

            onClick = {

                showDeleteDialog = true

            },

            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(56.dp),

            shape =
                RoundedCornerShape(17.dp),

            colors =
                ButtonDefaults.outlinedButtonColors(
                    contentColor =
                        red
                ),

            border =
                ButtonDefaults.outlinedButtonBorder(
                    enabled = true
                ).copy(
                    brush =
                        androidx.compose.ui.graphics.SolidColor(
                            red.copy(
                                alpha = 0.55f
                            )
                        )
                )

        ) {

            Icon(

                imageVector =
                    Icons.Default.Delete,

                contentDescription =
                    "Delete Account",

                tint =
                    red

            )

            Spacer(
                modifier =
                    Modifier.width(9.dp)
            )

            Text(

                text =
                    "Delete Account",

                color =
                    red,

                fontSize = 15.sp,

                fontWeight =
                    FontWeight.Bold

            )

        }


        Spacer(
            modifier =
                Modifier.height(30.dp)
        )


        // =====================================================
        // CAMPYX FOOTER
        // =====================================================

        Box(

            modifier =
                Modifier.fillMaxWidth(),

            contentAlignment =
                Alignment.Center

        ) {

            Text(

                text =
                    "CampyX • Your complete campus experience.",

                color =
                    secondaryText.copy(
                        alpha = 0.55f
                    ),

                fontSize = 12.sp,

                fontWeight =
                    FontWeight.Medium

            )

        }


        Spacer(
            modifier =
                Modifier.height(24.dp)
        )

    }


    // =========================================================
    // DELETE ACCOUNT DIALOG
    // =========================================================

    if (showDeleteDialog) {

        AlertDialog(

            onDismissRequest = {

                if (!isDeleting) {
                    showDeleteDialog = false
                }

            },

            containerColor =
                surfaceColor,

            title = {

                Text(

                    text =
                        "Delete Account",

                    color =
                        primaryText,

                    fontWeight =
                        FontWeight.Bold

                )

            },

            text = {

                Text(

                    text =
                        "This will permanently delete your account and data. This action cannot be undone.",

                    color =
                        secondaryText

                )

            },

            confirmButton = {

                Button(

                    enabled =
                        !isDeleting,

                    onClick = {

                        isDeleting = true

                        val user =
                            auth.currentUser

                        val uid =
                            user?.uid


                        if (
                            uid != null &&
                            user != null
                        ) {

                            firestore
                                .collection("users")
                                .document(uid)
                                .delete()
                                .addOnSuccessListener {

                                    user.delete()
                                        .addOnSuccessListener {

                                            Toast.makeText(

                                                context,

                                                "Account deleted successfully",

                                                Toast.LENGTH_LONG

                                            ).show()


                                            auth.signOut()

                                            isDeleting =
                                                false

                                            showDeleteDialog =
                                                false

                                            onLogout()

                                        }
                                        .addOnFailureListener {

                                            isDeleting =
                                                false

                                            Toast.makeText(

                                                context,

                                                it.message
                                                    ?: "Failed to delete account",

                                                Toast.LENGTH_LONG

                                            ).show()

                                        }

                                }
                                .addOnFailureListener {

                                    isDeleting =
                                        false

                                    Toast.makeText(

                                        context,

                                        "Failed to remove user data",

                                        Toast.LENGTH_LONG

                                    ).show()

                                }

                        } else {

                            isDeleting =
                                false

                        }

                    },

                    colors =
                        ButtonDefaults.buttonColors(
                            containerColor =
                                red,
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

                            strokeWidth =
                                2.dp,

                            color =
                                Color.White

                        )

                    } else {

                        Text(

                            text =
                                "Delete",

                            fontWeight =
                                FontWeight.Bold

                        )

                    }

                }

            },

            dismissButton = {

                TextButton(

                    enabled =
                        !isDeleting,

                    onClick = {

                        showDeleteDialog =
                            false

                    }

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


// =============================================================
// PROFILE ITEM
// =============================================================

@Composable
fun ProfileItem(

    icon:
    androidx.compose.ui.graphics.vector.ImageVector,

    title: String,

    value: String,

    iconColor: Color

) {

    Row(

        modifier =
            Modifier
                .fillMaxWidth()
                .padding(
                    vertical = 15.dp
                ),

        verticalAlignment =
            Alignment.CenterVertically

    ) {


        // =====================================================
        // ICON
        // =====================================================

        Box(

            modifier =
                Modifier
                    .size(44.dp)
                    .background(
                        iconColor.copy(
                            alpha = 0.11f
                        ),
                        RoundedCornerShape(14.dp)
                    ),

            contentAlignment =
                Alignment.Center

        ) {

            Icon(

                imageVector =
                    icon,

                contentDescription =
                    null,

                tint =
                    iconColor,

                modifier =
                    Modifier.size(22.dp)

            )

        }


        Spacer(
            modifier =
                Modifier.width(14.dp)
        )


        // =====================================================
        // TEXT
        // =====================================================

        Column(

            modifier =
                Modifier.weight(1f)

        ) {

            Text(

                text =
                    title,

                style =
                    MaterialTheme
                        .typography
                        .labelMedium,

                color =
                    MaterialTheme
                        .colorScheme
                        .onSurfaceVariant

            )

            Spacer(
                modifier =
                    Modifier.height(2.dp)
            )

            Text(

                text =
                    if (value.isBlank())
                        "Not available"
                    else
                        value,

                style =
                    MaterialTheme
                        .typography
                        .bodyLarge,

                color =
                    MaterialTheme
                        .colorScheme
                        .onSurface,

                fontWeight =
                    FontWeight.Bold

            )

        }

    }

}