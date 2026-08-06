package com.campusconnect.app.screens
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.campusconnect.app.viewmodel.MarketplaceViewModel
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.Icon
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.IconButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.AlertDialog
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import com.campusconnect.app.viewmodel.ChatViewModel
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.ExperimentalFoundationApi
import java.net.URLEncoder

@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalFoundationApi::class
)
@Composable
fun ProductDetailsScreen(
    productId: String,
    navController: NavController,
    viewModel: MarketplaceViewModel = viewModel()

) {

    LaunchedEffect(productId) {
        viewModel.loadProduct(productId)
    }
    val chatViewModel: ChatViewModel = viewModel()

    val product by viewModel.selectedProduct.collectAsState()
    val interestedBuyersCount by
    chatViewModel.interestedBuyersCount.collectAsState()

    val context = LocalContext.current
    val currentUid = com.google.firebase.auth.FirebaseAuth
        .getInstance()
        .currentUser
        ?.uid


    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(product) {

        if (
            product != null &&
            currentUid != null &&
            product!!.sellerUid != currentUid
        ) {

            viewModel.addProductView(
                productId = product!!.id,
                userUid = currentUid
            )

        }

    }
    LaunchedEffect(product) {

        if (product != null) {

            chatViewModel.loadInterestedBuyersCount(
                product!!.id
            )

        }

    }

    if (product == null) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }

        return
    }

    Scaffold(

        topBar = {

            CenterAlignedTopAppBar(

                title = {
                    Text("Product Details")
                },

                navigationIcon = {

                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }

                }

            )

        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            Text(
                text = product!!.title,
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "₹${product!!.price}",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text("Category: ${product!!.category}")

            Spacer(modifier = Modifier.height(12.dp))

            Text(product!!.description)

            Spacer(modifier = Modifier.height(20.dp))

            Text("Seller: ${product!!.sellerName}")
            Text("Department: ${product!!.department}")
            Text("Semester: ${product!!.semester}")

            Spacer(modifier = Modifier.height(16.dp))

            val imagePagerState = rememberPagerState(
                pageCount = { product!!.imageUrls.size }
            )

            if (product!!.imageUrls.isNotEmpty()) {

                HorizontalPager(
                    state = imagePagerState,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                ) { page ->

                    AsyncImage(
                        model = product!!.imageUrls[page],
                        contentDescription = product!!.title,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {

                    repeat(product!!.imageUrls.size) { index ->

                        Text(
                            text = if (index == imagePagerState.currentPage) "●" else "○",
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                    }

                }

                Spacer(modifier = Modifier.height(16.dp))

            }

            Card(
                colors = CardDefaults.cardColors(
                    containerColor =
                        if (product!!.sold)
                            MaterialTheme.colorScheme.errorContainer
                        else
                            MaterialTheme.colorScheme.primaryContainer
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text =
                            if (product!!.sold)
                                "🔴 Status : Sold"
                            else
                                "🟢 Status : Available",
                        style = MaterialTheme.typography.titleMedium
                    )

                }

            }

            Spacer(modifier = Modifier.height(16.dp))

            if (product!!.sellerUid != currentUid) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    OutlinedButton(
                        onClick = {

                            val buyerUid = com.google.firebase.auth.FirebaseAuth
                                .getInstance()
                                .currentUser
                                ?.uid ?: return@OutlinedButton

                            val encodedTitle =
                                URLEncoder.encode(product!!.title, "UTF-8")

                            val encodedImage =
                                URLEncoder.encode(
                                    product!!.imageUrls.firstOrNull() ?: "",
                                    "UTF-8"
                                )
                            android.util.Log.d(
                                "PRODUCT_IMAGE",
                                product!!.imageUrls.firstOrNull() ?: ""
                            )

                            android.util.Log.d(
                                "ENCODED_IMAGE",
                                encodedImage
                            )
                            android.util.Log.d(
                                "CHAT_DEBUG",
                                "Image before navigate = ${product!!.imageUrls.firstOrNull()}"
                            )

                            android.util.Log.d(
                                "CHAT_DEBUG",
                                "Original = ${product!!.imageUrls.firstOrNull()}"
                            )


                            android.util.Log.d(
                                "CHAT_DEBUG",
                                "Encoded = $encodedImage"
                            )

                            val image = product!!.imageUrls.firstOrNull() ?: ""

                            android.util.Log.d("FINAL_IMAGE", image)

                            navController.navigate(
                                "chat/" +
                                        buyerUid +
                                        "/" +
                                        product!!.sellerUid +
                                        "/" +
                                        product!!.id +
                                        "/" +
                                        encodedTitle +
                                        "/" +
                                        encodedImage
                            )

                        },
                        modifier = Modifier.weight(1f)
                    ) {

                        Icon(
                            imageVector = Icons.Default.Chat,
                            contentDescription = null
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text("Chat")

                    }

                    if (product!!.showPhone) {

                        Button(
                            onClick = {

                                if (product!!.phone.isNotBlank()) {

                                    val intent = Intent(
                                        Intent.ACTION_DIAL,
                                        Uri.parse("tel:${product!!.phone}")
                                    )

                                    context.startActivity(intent)

                                }

                            },
                            modifier = Modifier.weight(1f)
                        ) {

                            Icon(
                                imageVector = Icons.Default.Call,
                                contentDescription = null
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Text("Call")

                        }

                    }

                }

                Spacer(modifier = Modifier.height(20.dp))

            }

            Spacer(modifier = Modifier.height(20.dp))



            if (product!!.sellerUid == currentUid) {

                Button(
                    onClick = {
                        viewModel.markAsSold(
                            productId = product!!.id,
                            sold = !product!!.sold
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                )


                {
                    Text(
                        if (product!!.sold)
                            "Mark as Available"
                        else
                            "Mark as Sold"
                    )
                }
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = "👁 Views : ${product!!.views}",
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "💬 Interested Buyers : $interestedBuyersCount",
                            style = MaterialTheme.typography.bodyLarge
                        )

                    }

                }

                Spacer(modifier = Modifier.height(16.dp))
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = {
                        showDeleteDialog = true
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Delete Product")
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        navController.navigate("edit_product/${product!!.id}")
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Edit Product")
                }

            }
            if (showDeleteDialog) {

                AlertDialog(

                    onDismissRequest = {
                        showDeleteDialog = false
                    },

                    title = {
                        Text("Delete Product")
                    },

                    text = {
                        Text("Are you sure you want to delete this product?")
                    },

                    confirmButton = {

                        Button(
                            onClick = {

                                viewModel.deleteProduct(product!!.id)

                                showDeleteDialog = false

                                navController.popBackStack()

                            }
                        ) {
                            Text("Delete")
                        }

                    },

                    dismissButton = {

                        OutlinedButton(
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