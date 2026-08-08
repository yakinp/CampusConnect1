package com.campyx.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.campyx.app.screens.AdminDashboardScreen
import com.campyx.app.screens.RegisterScreen
import com.campyx.app.screens.StudentDashboardScreen
import com.campyx.app.screens.SuperAdminDashboardScreen
import com.campyx.app.screens.UploadNotesScreen
import com.campyx.app.screens.AdminProfileScreen
import com.google.firebase.auth.FirebaseAuth
import com.campyx.app.screens.SuperAdminProfileScreen
import com.campyx.app.screens.auth.LoginScreenV2
import com.campyx.app.screens.auth.ForgotPasswordScreen
import com.campyx.app.screens.NotesManagementScreen
import com.campyx.app.screens.AdminSubjectNotesScreen
import com.campyx.app.screens.StudentSubjectNotesScreen
import com.campyx.app.screens.CheckRoleScreen
import com.campyx.app.screens.UploadTimetableScreen
import com.campyx.app.screens.StudentTimetableScreen
import com.campyx.app.screens.AdminAnnouncementScreen
import com.campyx.app.screens.MarketplaceScreen
import com.campyx.app.ui.marketplace.UploadProductScreen
import com.campyx.app.screens.ProductDetailsScreen
import com.campyx.app.ui.marketplace.EditProductScreen
import com.campyx.app.ui.chat.ChatScreen
import java.net.URLDecoder
import com.campyx.app.screens.AdminCampusNewsScreen


@Composable
fun AppNavigation(
    startDestination: String
) {

    val navController = rememberNavController()
    val auth = FirebaseAuth.getInstance()

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {


        composable("student_timetable") {

            StudentTimetableScreen()

        }




        composable("login") {

            LoginScreenV2(

                onRegisterClick = {
                    navController.navigate("register")
                },

                onForgotPassword = {
                    navController.navigate("forgot_password")
                },

                onNavigateToStudent = {
                    navController.navigate("student_dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                },

                onNavigateToAdmin = {
                    navController.navigate("admin_dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                },

                onNavigateToSuperAdmin = {
                    navController.navigate("super_admin_dashboard") {
                        popUpTo("login") { inclusive = true }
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


        composable("check_role") {

            CheckRoleScreen(

                onStudent = {

                    navController.navigate("student_dashboard") {
                        popUpTo(0)
                    }

                },

                onAdmin = {

                    navController.navigate("admin_dashboard") {
                        popUpTo(0)
                    }

                },

                onSuperAdmin = {

                    navController.navigate("super_admin_dashboard") {
                        popUpTo(0)
                    }

                },

                onLogin = {

                    navController.navigate("login") {
                        popUpTo(0)
                    }

                }

            )

        }

        composable("student_dashboard") {
            StudentDashboardScreen(

                onLogout = {

                    FirebaseAuth.getInstance().signOut()

                    navController.navigate("login") {

                        popUpTo(0)

                    }

                },
                onOpenTimetable = {

                    navController.navigate("student_timetable")

                },

                onOpenSubject = { subject, branch, semester ->

                    navController.navigate(
                        "student_subject_notes/$subject/$branch/$semester"
                    )

                },

                onOpenMarketplace = {

                    navController.navigate("marketplace")

                },

                )

        }

        composable("admin_dashboard") {

            AdminDashboardScreen(

                onUploadTimetable = {

                    navController.navigate("upload_timetable")

                },

                onUploadNotes = {

                    navController.navigate("notes_management")

                },

                onAnnouncements = {

                    navController.navigate("admin_announcements")

                },
                onCampusNews = {

                    navController.navigate("admin_campus_news")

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

        composable("upload_timetable") {

            UploadTimetableScreen()

        }

        composable("admin_announcements") {

            AdminAnnouncementScreen()

        }

        composable("admin_campus_news") {

            AdminCampusNewsScreen()

        }

        composable("super_admin_dashboard") {

            SuperAdminDashboardScreen(
                onLogout = {

                    FirebaseAuth.getInstance().signOut()

                    navController.navigate("login") {
                        popUpTo(0)
                    }

                }
            )


        }

        composable("notes_management") {

            NotesManagementScreen(

                onSubjectClick = { subject, branch, semester ->

                    navController.navigate(

                        "subject_notes/$subject/$branch/$semester"

                    )

                }

            )

        }


        composable(

            route = "subject_notes/{subject}/{branch}/{semester}"

        ) { backStackEntry ->

            val subject = backStackEntry.arguments
                ?.getString("subject") ?: ""

            val branch = backStackEntry.arguments
                ?.getString("branch") ?: ""

            val semester = backStackEntry.arguments
                ?.getString("semester") ?: ""

            AdminSubjectNotesScreen(

                subject = subject,

                branch = branch,

                semester = semester,

                onUploadNote = { sub, br, sem ->

                    navController.navigate(

                        "upload_notes/$br/$sem/$sub"

                    )

                }

            )
        }

        composable(

            route = "upload_notes/{branch}/{semester}/{subject}"

        ) { backStackEntry ->

            val branch = backStackEntry.arguments
                ?.getString("branch") ?: ""

            val semester = backStackEntry.arguments
                ?.getString("semester") ?: ""

            val subject = backStackEntry.arguments
                ?.getString("subject") ?: ""

            UploadNotesScreen(

                branch = branch,

                semester = semester,

                subject = subject

            )

        }


        composable("admin_profile") {

            AdminProfileScreen(

                onLogout = {

                    com.google.firebase.auth.FirebaseAuth
                        .getInstance()
                        .signOut()

                    navController.navigate("login") {
                        popUpTo(navController.graph.startDestinationId)
                        var inclusive = true
                    }

                }

            )

        }

        composable("forgot_password") {

            ForgotPasswordScreen(

                onBack = {

                    navController.popBackStack()

                }

            )

        }

        composable(
            "student_subject_notes/{subject}/{branch}/{semester}"
        ) { backStackEntry ->

            val subject = backStackEntry.arguments?.getString("subject") ?: ""
            val branch = backStackEntry.arguments?.getString("branch") ?: ""
            val semester = backStackEntry.arguments?.getString("semester") ?: ""

            StudentSubjectNotesScreen(
                subject = subject,
                branch = branch,
                semester = semester
            )
        }

        composable("super_admin_profile") {

            SuperAdminProfileScreen(
                onLogout = {

                    navController.navigate("login") {
                        popUpTo(navController.graph.startDestinationId) {
                             var inclusive = true
                        }
                    }

                }
            )

        }
        composable("marketplace") {

            MarketplaceScreen(

                navController = navController,

                onSellProduct = {

                    navController.navigate("upload_product")

                },

                onProductClick = { product ->

                    navController.navigate(
                        "product_details/${product.id}"
                    )

                }

            )
        }
        composable("upload_product") {

            UploadProductScreen(

                sellerName = "Student",

                department = "CSE",

                semester = "3",

                onUploadSuccess = {

                    navController.popBackStack()

                }

            )

        }
        composable(

            "product_details/{productId}"

        ) { backStackEntry ->

            val productId =

                backStackEntry.arguments

                    ?.getString("productId") ?: ""

            ProductDetailsScreen(

                productId = productId,

                navController = navController

            )

        }
        composable(
            "edit_product/{productId}"
        ) { backStackEntry ->

            val productId =
                backStackEntry.arguments
                    ?.getString("productId") ?: ""

            EditProductScreen(

                productId = productId,

                onUpdateSuccess = {

                    navController.popBackStack()

                }

            )

        }
        composable(
            "chat/{buyerUid}/{sellerUid}/{productId}/{productTitle}/{productImage}"
        ) { backStackEntry ->

            val buyerUid =
                backStackEntry.arguments?.getString("buyerUid") ?: ""

            val sellerUid =
                backStackEntry.arguments?.getString("sellerUid") ?: ""

            val productId =
                backStackEntry.arguments?.getString("productId") ?: ""

            val productTitle = URLDecoder.decode(
                backStackEntry.arguments?.getString("productTitle") ?: "",
                "UTF-8"
            )

            val productImage = URLDecoder.decode(
                backStackEntry.arguments?.getString("productImage") ?: "",
                "UTF-8"
            )

            android.util.Log.d(
                "CHAT_DEBUG",
                "Decoded = $productImage"
            )

            ChatScreen(
                buyerUid = buyerUid,
                sellerUid = sellerUid,
                productId = productId,
                productTitle = productTitle,
                productImage = productImage
            )

        }
    }
}