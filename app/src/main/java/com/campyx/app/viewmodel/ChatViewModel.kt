package com.campyx.app.viewmodel

import androidx.lifecycle.ViewModel
import com.campyx.app.model.Chat
import com.campyx.app.model.Message
import com.campyx.app.repository.ChatRepository
import com.campyx.app.repository.MessageRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ChatViewModel : ViewModel() {

    private val chatRepository = ChatRepository()
    private val messageRepository = MessageRepository()

    private val _chatId = MutableStateFlow("")
    val chatId: StateFlow<String> = _chatId.asStateFlow()

    private val _messages =
        MutableStateFlow<List<Message>>(emptyList())
    val messages: StateFlow<List<Message>> =
        _messages.asStateFlow()

    private val _chats =
        MutableStateFlow<List<Chat>>(emptyList())

    val chats: StateFlow<List<Chat>> =
        _chats.asStateFlow()

    private val _error = MutableStateFlow("")
    val error: StateFlow<String> =
        _error.asStateFlow()

    private val _interestedBuyersCount =
        MutableStateFlow(0)

    val interestedBuyersCount: StateFlow<Int> =
        _interestedBuyersCount.asStateFlow()

    fun createOrOpenChat(
        buyerUid: String,
        sellerUid: String,
        productId: String,
        productTitle: String,
        productImage: String
    ) {

        chatRepository.createOrOpenChat(

            buyerUid,
            sellerUid,
            productId,
            productTitle,
            productImage,

            onSuccess = {

                _chatId.value = it

                listenMessages(it)

            },

            onFailure = {

                _error.value = it

            }

        )

    }

    private fun listenMessages(chatId: String) {

        messageRepository.listenMessages(

            chatId,

            onSuccess = {

                _messages.value = it

            },

            onFailure = {

                _error.value = it

            }

        )

    }

    fun sendMessage(message: Message) {

        if (_chatId.value.isBlank()) return

        messageRepository.sendMessage(

            _chatId.value,

            message,

            onSuccess = {},

            onFailure = {

                _error.value = it

            }

        )

    }
    fun loadChats(userUid: String) {
        android.util.Log.d("CHAT_DEBUG", "Loading chats for UID: $userUid")

        chatRepository.getChats(

            userUid,

            onSuccess = {

                _chats.value = it

            },

            onFailure = {

                _error.value = it

            }

        )

    }
    fun loadInterestedBuyersCount(productId: String) {

        chatRepository.getInterestedBuyersCount(

            productId,

            onSuccess = {

                _interestedBuyersCount.value = it

            },

            onFailure = {

                _error.value = it

            }

        )

    }
    fun deleteChat(chatId: String) {

        chatRepository.deleteChat(

            chatId,

            onSuccess = {

                _chats.value =
                    _chats.value.filter { it.chatId != chatId }

            },

            onFailure = {

                _error.value = it

            }

        )

    }
    fun deleteMessage(messageId: String) {

        if (_chatId.value.isBlank()) return

        messageRepository.deleteMessage(

            _chatId.value,

            messageId,

            onSuccess = {},

            onFailure = {

                _error.value = it

            }

        )

    }

}