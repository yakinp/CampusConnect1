package com.campusconnect.app.ui.chat

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.campusconnect.app.model.Message
import com.campusconnect.app.viewmodel.ChatViewModel
import com.google.firebase.auth.FirebaseAuth
import java.util.UUID
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.filled.Image
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.LocalTextStyle
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.material.icons.Icons


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(

    buyerUid: String,

    sellerUid: String,

    productId: String,

    productTitle: String,

    productImage: String,

    viewModel: ChatViewModel = viewModel()

) {

    var text by remember { mutableStateOf("") }
    android.util.Log.d("CHAT_RECEIVED_IMAGE", productImage)
    var selectedMessage by remember { mutableStateOf<Message?>(null) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    val messages by viewModel.messages.collectAsState()
    val listState = rememberLazyListState()


    LaunchedEffect(messages.size) {

        if (messages.isNotEmpty()) {

            listState.animateScrollToItem(
                messages.lastIndex
            )

        }

    }

    LaunchedEffect(Unit) {

        android.util.Log.d("CHAT_DEBUG", "Image = $productImage")
        viewModel.createOrOpenChat(

            buyerUid,

            sellerUid,

            productId,

            productTitle,

            productImage

        )

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .imePadding()
            .padding(16.dp)
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            border = BorderStroke(
                1.dp,
                MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                android.util.Log.d(
                    "CHAT_DEBUG",
                    "Received = $productImage"
                )

                Icon(
                    imageVector = Icons.Default.Image,
                    contentDescription = null,
                    modifier = Modifier.size(52.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {

                    Text(
                        text = "Regarding",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Text(
                        text = productTitle,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1
                    )


                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f)
        ) {
            items(messages) { message ->

                val currentUid = FirebaseAuth.getInstance().currentUser?.uid

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement =
                        if (message.senderUid == currentUid)
                            Arrangement.End
                        else
                            Arrangement.Start
                ) {
                    Card(
                        modifier = Modifier
                            .widthIn(max = 300.dp)
                            .padding(vertical = 6.dp)
                            .combinedClickable(
                                onClick = { },
                                onLongClick = {
                                    if (message.senderUid == currentUid) {
                                        selectedMessage = message
                                        showDeleteDialog = true
                                    }
                                }
                            ),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(

                            containerColor =
                                if (message.senderUid == currentUid)
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
                                else
                                    MaterialTheme.colorScheme.surface

                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp)
                        ) {
                            Text(
                                text = message.message,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = SimpleDateFormat(
                                    "hh:mm a",
                                    Locale.getDefault()
                                ).format(Date(message.timestamp)),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .padding(top = 8.dp),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier.weight(1f),

                placeholder = {
                    Text(
                        "Type a message...",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },

                textStyle = LocalTextStyle.current.copy(
                    color = MaterialTheme.colorScheme.onSurface
                ),

                singleLine = true,

                shape = RoundedCornerShape(24.dp),

                colors = OutlinedTextFieldDefaults.colors(

                    focusedContainerColor = MaterialTheme.colorScheme.surface,

                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,

                    focusedBorderColor = MaterialTheme.colorScheme.primary,

                    unfocusedBorderColor = MaterialTheme.colorScheme.outline,

                    cursorColor = MaterialTheme.colorScheme.primary,

                    focusedTextColor = MaterialTheme.colorScheme.onSurface,

                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface,

                    focusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,

                    unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )

            Spacer(modifier = Modifier.width(8.dp))

            FloatingActionButton(

                containerColor = MaterialTheme.colorScheme.primary,

                contentColor = MaterialTheme.colorScheme.onPrimary,

                onClick = {

                    if (text.isBlank()) return@FloatingActionButton

                    viewModel.sendMessage(

                        Message(

                            messageId = UUID.randomUUID().toString(),

                            senderUid = FirebaseAuth.getInstance().currentUser?.uid ?: "",

                            message = text,

                            timestamp = System.currentTimeMillis()

                        )

                    )

                    text = ""

                }

            ) {

                Text("➤")

            }
        }

    }

    if (showDeleteDialog && selectedMessage != null) {

        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
                selectedMessage = null
            },
            title = {
                Text("Delete Message")
            },
            text = {
                Text("Do you want to delete this message?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteMessage(selectedMessage!!.messageId)
                        showDeleteDialog = false
                        selectedMessage = null
                    }
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        selectedMessage = null
                    }
                ) {
                    Text("Cancel")
                }
            }
        )

    }

}
