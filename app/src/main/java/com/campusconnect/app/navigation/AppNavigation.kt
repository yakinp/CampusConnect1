package com.campusconnect.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.campusconnect.app.screens.AdminDashboardScreen
import com.campusconnect.app.screens.LoginScreen
import com.campusconnect.app.screens.NotesScreen
import com.campusconnect.app.screens.RegisterScreen
import com.campusconnect.app.screens.StudentDashboardScreen
import com.campusconnect.app.screens.SuperAdminDashboardScreen
import com.campusconnect.app.screens.StartupScreen
import com.campusconnect.app.screens.UploadNotesScreen
import com.campusconnect.app.screens.AdminProfileScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "startup"
    ) {

        composable("startup") {

            StartupScreen(

                onStudent = {

                    navController.navigate("student_dashboard") {
                        popUpTo("startup") {
                            inclusive = true
                        }
                    }

                },

                onAdmin = {

                    navController.navigate("admin_dashboard") {
                        popUpTo("startup") {
                            inclusive = true
                        }
                    }

                },

                onSuperAdmin = {

                    navController.navigate("super_admin_dashboard") {
                        popUpTo("startup") {
                            inclusive = true
                        }
                    }

                },

                onLogin = {

                    navController.navigate("login") {
                        popUpTo("startup") {
                            inclusive = true
                        }
                    }

                }

            )

        }

        composable("login") {

            LoginScreen(

                onRegisterClick = {
                    navController.navigate("register")
                },

                onNavigateToStudent = {
                    navController.navigate("student_dashboard") {
                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                },

                onNavigateToAdmin = {
                    navController.navigate("admin_dashboard") {
                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                },

                onNavigateToSuperAdmin = {
                    navController.navigate("super_admin_dashboard") {
                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                }

            )

        }

        composable("register") {

            RegisterScreen(

                onBackToLogin = {
                    navController.popBackStack()
                }

            )

        }

        composable("student_dashboard") {
            StudentDashboardScreen(

                onLogout = {

                    navController.navigate("login") {

                        popUpTo(0)

                    }

                }

            )
        }

        composable("admin_dashboard") {

            AdminDashboardScreen(

                onUploadNotes = {
                    navController.navigate("upload_notes")
                },

                onProfile = {
                    navController.navigate("admin_profile")
                },

                onLogout = {

                    com.google.firebase.auth.FirebaseAuth
                        .getInstance()
                        .signOut()

                    navController.navigate("login") {
                        popUpTo(0)
                    }

                }

            )

        }

        composable("super_admin_dashboard") {
            SuperAdminDashboardScreen(
                onLogout = {

                    com.google.firebase.auth.FirebaseAuth
                        .getInstance()
                        .signOut()

                    navController.navigate("login") {
                        popUpTo(0)
                    }

                }
            )
        }

        composable("upload_notes") {
            UploadNotesScreen()
        }


        composable("admin_profile") {

            AdminProfileScreen(

                onLogout = {

                    com.google.firebase.auth.FirebaseAuth
                        .getInstance()
                        .signOut()

                    navController.navigate("login") {
                        popUpTo(0)
                    }

                }

            )

        }

    }

}