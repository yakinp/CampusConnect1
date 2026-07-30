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
import kotlinx.coroutines.launch
import coil.compose.AsyncImage
import androidx.compose.foundation.combinedClickable
import androidx.compose.ui.input.pointer.pointerInput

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
            .padding(16.dp)
    ) {

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {

                AsyncImage(
                    model = productImage,
                    contentDescription = productTitle,
                    modifier = Modifier.size(70.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {

                    Text(
                        text = "Regarding",
                        style = MaterialTheme.typography.labelSmall
                    )

                    Text(
                        text = productTitle,
                        style = MaterialTheme.typography.titleMedium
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
                                    MaterialTheme.colorScheme.primaryContainer
                                else
                                    MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Text(text = message.message)

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = SimpleDateFormat(
                                    "hh:mm a",
                                    Locale.getDefault()
                                ).format(Date(message.timestamp)),
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier.weight(1f),
                placeholder = {
                    Text("Type a message...")
                },
                singleLine = true,
                shape = MaterialTheme.shapes.extraLarge
            )

            Spacer(modifier = Modifier.width(8.dp))

            FloatingActionButton(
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
