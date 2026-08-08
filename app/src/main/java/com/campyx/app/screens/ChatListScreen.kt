package com.campusconnect.app.ui.chat

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.campusconnect.app.model.Chat
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.AssistChip
import androidx.compose.ui.Alignment
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.material3.Card
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.material.icons.filled.Image


@Composable
fun ChatListScreen(
    chats: List<Chat>,
    onChatClick: (Chat) -> Unit,
    onDeleteChat: (String) -> Unit
) {

    if (chats.isEmpty()) {

        Box(
            modifier = Modifier.fillMaxSize()
        ) {

            Text(
                text = "No Chats Yet",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(24.dp)
            )

        }

        return

    }

    LazyColumn {

        items(chats) { chat ->
            val currentUid = FirebaseAuth.getInstance().currentUser?.uid
            val isSeller = chat.sellerUid == currentUid
            var showMenu by remember { mutableStateOf(false) }
            var showDeleteDialog by remember { mutableStateOf(false) }

            android.util.Log.d("CHAT_IMAGE", "<${chat.productImage}>")

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                onClick = {
                    onChatClick(chat)
                }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.Image,
                        contentDescription = null,
                        modifier = Modifier.size(60.dp)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        AssistChip(
                            onClick = { },
                            label = {
                                Text(
                                    if (isSeller) "SELLING"
                                    else "BUYING"
                                )
                            },
                            colors = AssistChipDefaults.assistChipColors(
                                containerColor =
                                    if (isSeller)
                                        MaterialTheme.colorScheme.errorContainer
                                    else
                                        MaterialTheme.colorScheme.primaryContainer
                            )
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = chat.productTitle,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = chat.lastMessage,
                            maxLines = 1,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    Column(
                        horizontalAlignment = Alignment.End
                    ) {

                        Text(
                            text = SimpleDateFormat(
                                "hh:mm a",
                                Locale.getDefault()
                            ).format(Date(chat.lastMessageTime)),
                            style = MaterialTheme.typography.labelSmall
                        )

                        IconButton(
                            onClick = {
                                showMenu = true
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "More"
                            )
                        }

                        DropdownMenu(
                            expanded = showMenu,
                            onDismissRequest = {
                                showMenu = false
                            }
                        ) {

                            DropdownMenuItem(
                                text = {
                                    Text("Delete Chat")
                                },
                                onClick = {
                                    showMenu = false
                                    showDeleteDialog = true
                                }
                            )

                        }

                    }
                }

            }
            if (showDeleteDialog) {

                AlertDialog(
                    onDismissRequest = {
                        showDeleteDialog = false
                    },
                    title = {
                        Text("Delete Chat")
                    },
                    text = {
                        Text("Are you sure you want to delete this chat?")
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                showDeleteDialog = false
                                onDeleteChat(chat.chatId)
                            }
                        ) {
                            Text("Delete")
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = {
                                showDeleteDialog = false
                            }
                        ) {
                            Text("Cancel")
                        }
                    }
                )

            }

        }

    }

}