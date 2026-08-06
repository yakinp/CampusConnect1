package com.campusconnect.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.campusconnect.app.model.MarketplaceItem
import com.campusconnect.app.viewmodel.MarketplaceViewModel
import androidx.compose.ui.Alignment
import coil.compose.AsyncImage
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import com.campusconnect.app.ui.chat.ChatListScreen
import androidx.compose.ui.platform.LocalContext
import com.google.firebase.auth.FirebaseAuth
import androidx.navigation.NavController
import com.campusconnect.app.viewmodel.ChatViewModel
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.ExperimentalFoundationApi
import kotlinx.coroutines.launch
import com.campusconnect.app.ui.marketplace.MyListingsScreen
import java.net.URLEncoder


@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalFoundationApi::class
)
@Composable
fun MarketplaceScreen(
    navController: NavController,
    onSellProduct: () -> Unit,
    onProductClick: (MarketplaceItem) -> Unit,
    viewModel: MarketplaceViewModel = viewModel()
) {

    val products by viewModel.products.collectAsState()
    val sellerProducts by viewModel.sellerProducts.collectAsState()

    val loading by viewModel.isLoading.collectAsState()

    var searchQuery by remember {

        mutableStateOf("")

    }
    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { 3 }
    )
    val scope = rememberCoroutineScope()
    val currentUser = FirebaseAuth.getInstance().currentUser

    val chatViewModel: ChatViewModel = viewModel()

    val chats by chatViewModel.chats.collectAsState()

    LaunchedEffect(Unit) {

        viewModel.loadProducts()
        currentUser?.uid?.let {
            viewModel.loadSellerProducts(it)
        }

        currentUser?.uid?.let {
            chatViewModel.loadChats(it)
        }

    }
    Scaffold(

        floatingActionButton = {

            FloatingActionButton(

                onClick = onSellProduct

            ) {

                Icon(

                    imageVector = Icons.Default.Add,

                    contentDescription = "Sell"

                )

            }

        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            TabRow(
                selectedTabIndex = pagerState.currentPage
            ) {

                Tab(
                    selected = pagerState.currentPage == 0,
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(0)
                        }
                    },
                    text = {
                        Text("Products")
                    }
                )

                Tab(
                    selected = pagerState.currentPage == 1,
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(1)
                        }
                    },
                    text = {
                        Text("Chats")
                    }
                )
                Tab(
                    selected = pagerState.currentPage == 2,
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(2)
                        }
                    },
                    text = {
                        Text("My Listings")
                    }
                )

            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { page ->
                Box(
                    modifier = Modifier.fillMaxSize()
                )
                {

                    when (page) {

                        0 -> {

                            Column(

                                modifier = Modifier

                                    .fillMaxSize()

                                    .padding(16.dp)

                            ) {

                                OutlinedTextField(

                                    value = searchQuery,

                                    onValueChange = {

                                        searchQuery = it

                                        viewModel.searchProducts(it)

                                    },

                                    modifier = Modifier.fillMaxWidth(),

                                    leadingIcon = {

                                        Icon(

                                            Icons.Default.Search,

                                            contentDescription = null

                                        )

                                    },

                                    label = {

                                        Text("Search products")

                                    }

                                )

                                Spacer(modifier = Modifier.height(16.dp))
                                if (loading) {

                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = androidx.compose.ui.Alignment.Center
                                    ) {

                                        CircularProgressIndicator()

                                    }

                                } else {

                                    LazyColumn(
                                        verticalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {

                                        items(products) { product ->

                                            Card(
                                                modifier = Modifier.fillMaxWidth(),
                                                onClick = {
                                                    onProductClick(product)
                                                }
                                            ) {

                                                Column(
                                                    modifier = Modifier.padding(16.dp)
                                                ) {

                                                    if (product.imageUrls.isNotEmpty()) {

                                                        AsyncImage(
                                                            model = product.imageUrls.first(),
                                                            contentDescription = product.title,
                                                            modifier = Modifier
                                                                .fillMaxWidth()
                                                                .height(180.dp)
                                                        )

                                                        Spacer(modifier = Modifier.height(12.dp))
                                                    }

                                                    Row(
                                                        modifier = Modifier.fillMaxWidth(),
                                                        horizontalArrangement = Arrangement.SpaceBetween
                                                    ) {

                                                        AssistChip(
                                                            onClick = {},
                                                            label = {
                                                                Text(product.category)
                                                            }
                                                        )

                                                        AssistChip(
                                                            onClick = {},
                                                            label = {
                                                                Text(
                                                                    if (product.sold)
                                                                        "Sold"
                                                                    else
                                                                        "Available"
                                                                )
                                                            }
                                                        )
                                                    }

                                                    Spacer(modifier = Modifier.height(12.dp))

                                                    Text(
                                                        text = product.title,
                                                        style = MaterialTheme.typography.titleLarge
                                                    )

                                                    Spacer(modifier = Modifier.height(6.dp))

                                                    Text(
                                                        text = "₹ ${product.price}",
                                                        style = MaterialTheme.typography.headlineSmall,
                                                        color = MaterialTheme.colorScheme.primary
                                                    )

                                                    Spacer(modifier = Modifier.height(8.dp))

                                                    Text(
                                                        text = product.description,
                                                        maxLines = 2,
                                                        style = MaterialTheme.typography.bodyMedium
                                                    )

                                                    Spacer(modifier = Modifier.height(12.dp))

                                                    HorizontalDivider()

                                                    Spacer(modifier = Modifier.height(12.dp))

                                                    Text(
                                                        text = "Seller: ${product.sellerName}"
                                                    )

                                                    Text(
                                                        text = "${product.department} • Semester ${product.semester}"
                                                    )

                                                }

                                            }

                                        }

                                    }
                                    if (!loading && products.isEmpty()) {

                                        Box(
                                            modifier = Modifier.fillMaxSize(),
                                            contentAlignment = Alignment.Center
                                        ) {

                                            Column(
                                                horizontalAlignment = Alignment.CenterHorizontally
                                            ) {

                                                Text(
                                                    text = "📦",
                                                    style = MaterialTheme.typography.displayMedium
                                                )

                                                Spacer(modifier = Modifier.height(12.dp))

                                                Text(
                                                    text = "No Products Found",
                                                    style = MaterialTheme.typography.titleLarge
                                                )

                                                Text(
                                                    text = "Be the first student to sell something!"
                                                )

                                            }

                                        }

                                    }
                                }
                            }

                        }

                        1 -> {

                            ChatListScreen(
                                chats = chats,
                                onChatClick = { chat ->

                                    navController.navigate(
                                        "chat/" +
                                                chat.buyerUid +
                                                "/" +
                                                chat.sellerUid +
                                                "/" +
                                                chat.productId +
                                                "/" +
                                                URLEncoder.encode(chat.productTitle, "UTF-8") +
                                                "/" +
                                                URLEncoder.encode(chat.productImage, "UTF-8")
                                    )

                                },
                                onDeleteChat = { chatId ->
                                    chatViewModel.deleteChat(chatId)
                                }

                            )

                        }

                        2 -> {

                            MyListingsScreen(

                                products = sellerProducts,

                                onProductClick = { product ->

                                    navController.navigate(
                                        "product_details/${product.id}"
                                    )

                                }

                            )

                        }

                    }

                }

            }
        }
    }
}