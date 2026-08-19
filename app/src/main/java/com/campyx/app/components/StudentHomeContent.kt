package com.campyx.app.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.filled.Search
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import com.campyx.app.viewmodel.AnnouncementViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.campyx.app.model.Announcement
import androidx.compose.runtime.LaunchedEffect
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.ModalBottomSheet
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.text.ClickableText
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import com.campyx.app.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import com.campyx.app.model.CampusNews
import com.campyx.app.viewmodel.CampusNewsViewModel
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.ui.Alignment


data class StudentDashboardItem(
    val title: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentHomeContent(
    greeting: String,
    onMenuClick: (String) -> Unit
) {

    val menu = listOf(

        StudentDashboardItem("Notes", Icons.Default.Description),

        StudentDashboardItem("Timetable", Icons.Default.DateRange),

        StudentDashboardItem("Marketplace", Icons.Default.Store),

        StudentDashboardItem("Events", Icons.Default.Event),

        StudentDashboardItem("Rent", Icons.Default.Home),

        StudentDashboardItem("Notices", Icons.Default.Notifications),

        StudentDashboardItem("Lost & Found", Icons.Default.Search)

    )

    val announcementViewModel: AnnouncementViewModel = viewModel()

    val campusNewsViewModel: CampusNewsViewModel = viewModel()

    var campusNews by remember {
        mutableStateOf(listOf<CampusNews>())
    }

    var selectedNews by remember {
        mutableStateOf<CampusNews?>(null)
    }

    var showNewsBottomSheet by remember {
        mutableStateOf(false)
    }


    var announcements by remember {
        mutableStateOf(listOf<Announcement>())

    }


    var selectedAnnouncement by remember {
        mutableStateOf<Announcement?>(null)
    }

    var showBottomSheet by remember {
        mutableStateOf(false)
    }

    var showComingSoon by remember {
        mutableStateOf(false)
    }

    var featureName by remember {
        mutableStateOf("")
    }


    val context = LocalContext.current
    val authRepository = AuthRepository()


    LaunchedEffect(Unit) {

        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return@LaunchedEffect

        authRepository.getStudentDetails(

            uid = uid,

            onSuccess = { branch, semester ->

                announcementViewModel.getAnnouncements(

                    studentDepartment = branch,

                    studentSemester = semester,

                    onSuccess = {

                        announcements = it

                    },

                    onFailure = {

                        Toast.makeText(
                            context,
                            it,
                            Toast.LENGTH_SHORT
                        ).show()

                    }

                )
                campusNewsViewModel.getNews(

                    onSuccess = {

                        campusNews = it

                    },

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

                Toast.makeText(
                    context,
                    it,
                    Toast.LENGTH_SHORT
                ).show()

            }

        )

    }
    val pagerState = rememberPagerState(
        pageCount = { announcements.take(3).size }
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        // ==================== PREMIUM HEADER ====================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            border = BorderStroke(
                1.dp,
                MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 20.dp,
                        vertical = 20.dp
                    )
            ) {

                // ==================== GREETING ====================

                Text(
                    text = greeting,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                // ==================== WELCOME + CAMPYX ====================

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "Welcome back 👋",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )

                    Spacer(
                        modifier = Modifier.weight(1f)
                    )

                    // ==================== CAMPYX BADGE ====================

                    Surface(
                        shape = RoundedCornerShape(11.dp),
                        color = MaterialTheme.colorScheme.primary.copy(
                            alpha = 0.10f
                        ),
                        border = BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.primary.copy(
                                alpha = 0.18f
                            )
                        )
                    ) {

                        Row(
                            modifier = Modifier.padding(
                                horizontal = 14.dp,
                                vertical = 8.dp
                            ),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = "🎓",
                                style = MaterialTheme.typography.titleSmall
                            )

                            Spacer(modifier = Modifier.width(6.dp))

                            Text(
                                text = buildAnnotatedString {
                                    withStyle(
                                        SpanStyle(
                                            color = MaterialTheme.colorScheme.onSurface,
                                            fontWeight = FontWeight.Bold
                                        )
                                    ) {
                                        append("Campy")
                                    }

                                    withStyle(
                                        SpanStyle(
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    ) {
                                        append("X")
                                    }
                                },
                                style = MaterialTheme.typography.titleSmall
                            )
                        }
                    }
                }

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                // ==================== ACCENT LINE ====================

                HorizontalDivider(
                    modifier = Modifier.width(120.dp),
                    color = MaterialTheme.colorScheme.primary.copy(
                        alpha = 0.35f
                    ),
                    thickness = 1.dp
                )

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                // ==================== DESCRIPTION ====================

                Text(
                    text = "Everything you need today.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "📢 Latest Announcements",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
        ) { page ->

            val announcement = announcements
                .filter { it.title.isNotBlank() }
                .take(3)[page]

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                onClick = {
                    selectedAnnouncement = announcement
                    showBottomSheet = true
                },
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                border = BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 4.dp
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {

                    val formattedDate = SimpleDateFormat(
                        "dd MMM yyyy • hh:mm a",
                        Locale.getDefault()
                    ).format(Date(announcement.createdAt))

                    Text(
                        text = announcement.title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "👤 ${announcement.createdBy}"
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "📅 $formattedDate",
                        style = MaterialTheme.typography.bodySmall
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = announcement.description,
                        maxLines = 4
                    )

                }

            }

        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp),
            horizontalArrangement = Arrangement.Center
        ) {

            repeat(announcements.take(3).size) { index ->

                Text(
                    text = if (pagerState.currentPage == index) "● " else "○ ",
                    style = MaterialTheme.typography.titleMedium
                )

            }

        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Quick Access",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.height(620.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(menu) { item ->

                HomeCard(
                    title = item.title,
                    icon = item.icon,
                    onClick = {

                        when (item.title) {

                            "Events",
                            "Rent",
                            "Notices",
                            "Lost & Found" -> {


                                featureName = item.title
                                showComingSoon = true

                            }

                            else -> {

                                onMenuClick(item.title)

                            }

                        }

                    }
                )

            }

        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "📰 Campus News",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        campusNews.forEach { news ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                onClick = {

                    selectedNews = news
                    showNewsBottomSheet = true

                }
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = news.createdBy,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = news.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = news.description,
                        maxLines = 3
                    )

                }

            }

        }

        Spacer(modifier = Modifier.height(20.dp))

    } // End of main Column

    if (showBottomSheet && selectedAnnouncement != null) {

        val announcement = selectedAnnouncement!!

        val formattedDate = SimpleDateFormat(
            "dd MMM yyyy • hh:mm a",
            Locale.getDefault()
        ).format(Date(announcement.createdAt))

        ModalBottomSheet(
            onDismissRequest = {
                showBottomSheet = false
            }
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {

                Text(
                    text = announcement.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "👤 ${announcement.createdBy}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "📅 $formattedDate",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = if (announcement.pinned)
                        "📌 Pinned Announcement"
                    else
                        "📢 Announcement",
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(12.dp))

                val annotatedText = buildAnnotatedString {

                    val regex = Regex("""https?://\S+""")
                    var lastIndex = 0

                    regex.findAll(announcement.description).forEach { match ->

                        append(announcement.description.substring(lastIndex, match.range.first))

                        pushStringAnnotation(
                            tag = "URL",
                            annotation = match.value
                        )

                        withStyle(
                            style = SpanStyle(
                                color = MaterialTheme.colorScheme.primary,
                                textDecoration = TextDecoration.Underline
                            )
                        ) {
                            append(match.value)
                        }

                        pop()

                        lastIndex = match.range.last + 1
                    }

                    append(announcement.description.substring(lastIndex))
                }

                ClickableText(
                    text = annotatedText,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.onSurface
                    ),
                    onClick = { offset ->
                        annotatedText.getStringAnnotations(
                            tag = "URL",
                            start = offset,
                            end = offset
                        ).firstOrNull()?.let {

                            context.startActivity(
                                Intent(Intent.ACTION_VIEW, Uri.parse(it.item))
                            )

                        }

                    }
                )

            }

        }

    }


        if (showNewsBottomSheet) {

            val news = selectedNews ?: return

            ModalBottomSheet(
                onDismissRequest = {
                    showNewsBottomSheet = false
                    selectedNews = null
                }
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.8f)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {

                    Text(
                        text = news.title,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "👤 ${news.createdBy}",
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    val annotatedText = buildAnnotatedString {

                        val regex = Regex("""https?://\S+""")
                        var lastIndex = 0

                        regex.findAll(news.description).forEach { match ->

                            withStyle(
                                SpanStyle(
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            ) {
                                append(
                                    news.description.substring(
                                        lastIndex,
                                        match.range.first
                                    )
                                )
                            }

                            pushStringAnnotation(
                                tag = "URL",
                                annotation = match.value
                            )

                            withStyle(
                                SpanStyle(
                                    color = MaterialTheme.colorScheme.primary,
                                    textDecoration = TextDecoration.Underline
                                )
                            ) {
                                append(match.value)
                            }

                            pop()

                            lastIndex = match.range.last + 1
                        }

                        withStyle(
                            SpanStyle(
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        ) {
                            append(news.description.substring(lastIndex))
                        }
                    }

                    ClickableText(
                        text = annotatedText,
                        onClick = { offset ->

                            annotatedText.getStringAnnotations(
                                tag = "URL",
                                start = offset,
                                end = offset
                            ).firstOrNull()?.let {

                                context.startActivity(
                                    Intent(Intent.ACTION_VIEW, Uri.parse(it.item))
                                )

                            }

                        }
                    )

                }

            }

        }

    ComingSoonDialog(

        showDialog = showComingSoon,

        featureName = featureName,

        onDismiss = {

            showComingSoon = false

        }

    )
}