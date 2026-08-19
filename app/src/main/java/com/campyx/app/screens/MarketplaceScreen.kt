package com.campyx.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.campyx.app.model.MarketplaceItem
import com.campyx.app.ui.chat.ChatListScreen
import com.campyx.app.ui.marketplace.MyListingsScreen
import com.campyx.app.viewmodel.ChatViewModel
import com.campyx.app.viewmodel.MarketplaceViewModel
import com.google.firebase.auth.FirebaseAuth
import java.net.URLEncoder
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MarketplaceScreen(
    navController: NavController,
    onSellProduct: () -> Unit,
    onProductClick: (MarketplaceItem) -> Unit,
    viewModel: MarketplaceViewModel = viewModel()
) {

    // ============================================================
    // COLORS
    // ============================================================

    val green = Color(0xFF00C98B)

    val backgroundColor =
        MaterialTheme.colorScheme.background

    val surfaceColor =
        MaterialTheme.colorScheme.surface

    val primaryText =
        MaterialTheme.colorScheme.onSurface

    val secondaryText =
        MaterialTheme.colorScheme.onSurfaceVariant


    // ============================================================
    // DATA
    // ============================================================

    val products by viewModel.products.collectAsState()

    val sellerProducts by
    viewModel.sellerProducts.collectAsState()

    val loading by
    viewModel.isLoading.collectAsState()


    // ============================================================
    // STATES
    // ============================================================

    var searchQuery by remember {
        mutableStateOf("")
    }

    var selectedTab by remember {
        mutableStateOf(0)
    }


    // ============================================================
    // FIREBASE USER
    // ============================================================

    val currentUser =
        FirebaseAuth.getInstance().currentUser

    val chatViewModel: ChatViewModel =
        viewModel()

    val chats by
    chatViewModel.chats.collectAsState()


    // ============================================================
    // LOAD DATA
    // ============================================================

    LaunchedEffect(Unit) {

        viewModel.loadProducts()

        currentUser?.uid?.let { uid ->

            viewModel.loadSellerProducts(uid)

            chatViewModel.loadChats(uid)

        }
    }

    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner) {

        val observer = LifecycleEventObserver { _, event ->

            if (event == Lifecycle.Event.ON_RESUME) {

                currentUser?.uid?.let { uid ->

                    chatViewModel.loadChats(uid)

                }

            }

        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {

            lifecycleOwner.lifecycle.removeObserver(observer)

        }

    }


    // ============================================================
    // MAIN
    // ============================================================

    Scaffold(

        containerColor = backgroundColor,

        floatingActionButton = {

            FloatingActionButton(

                onClick = onSellProduct,

                containerColor = green,

                contentColor = Color.White,

                shape = RoundedCornerShape(20.dp)

            ) {

                Icon(

                    imageVector =
                        Icons.Default.Add,

                    contentDescription =
                        "Sell Product",

                    modifier =
                        Modifier.size(30.dp)
                )
            }
        }

    ) { paddingValues ->


        // ========================================================
        // PRODUCTS TAB
        // ========================================================

        if (selectedTab == 0) {

            LazyColumn(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),

                verticalArrangement =
                    Arrangement.spacedBy(16.dp),

                contentPadding =
                    PaddingValues(
                        start = 20.dp,
                        end = 20.dp,
                        top = 28.dp,
                        bottom = 100.dp
                    )

            ) {


                // =================================================
                // HEADER
                // =================================================

                item {

                    MarketplaceHeader(

                        green = green,

                        primaryText =
                            primaryText,

                        secondaryText =
                            secondaryText
                    )
                }


                // =================================================
                // SUMMARY CARD
                // =================================================

                item {

                    MarketplaceSummaryCard(

                        productCount =
                            products.size,

                        listingCount =
                            sellerProducts.size,

                        green = green,

                        surfaceColor =
                            surfaceColor,

                        primaryText =
                            primaryText,

                        secondaryText =
                            secondaryText
                    )
                }


                // =================================================
                // TABS
                // =================================================

                item {

                    MarketplaceTabs(

                        selectedTab =
                            selectedTab,

                        onTabSelected = {
                            selectedTab = it
                        },

                        green = green,

                        surfaceColor =
                            surfaceColor,

                        primaryText =
                            primaryText,

                        secondaryText =
                            secondaryText
                    )
                }


                // =================================================
                // SEARCH
                // =================================================

                item {

                    OutlinedTextField(

                        value =
                            searchQuery,

                        onValueChange = {

                            searchQuery = it

                            viewModel.searchProducts(it)

                        },

                        modifier =
                            Modifier.fillMaxWidth(),

                        singleLine = true,

                        leadingIcon = {

                            Icon(

                                imageVector =
                                    Icons.Default.Search,

                                contentDescription =
                                    "Search",

                                tint =
                                    secondaryText
                            )
                        },

                        placeholder = {

                            Text(
                                text =
                                    "Search products...",
                                color =
                                    secondaryText
                            )
                        },

                        shape =
                            RoundedCornerShape(20.dp),

                        colors =
                            OutlinedTextFieldDefaults.colors(

                                focusedTextColor =
                                    primaryText,

                                unfocusedTextColor =
                                    primaryText,

                                focusedBorderColor =
                                    green,

                                unfocusedBorderColor =
                                    MaterialTheme
                                        .colorScheme
                                        .outline,

                                focusedContainerColor =
                                    surfaceColor,

                                unfocusedContainerColor =
                                    surfaceColor
                            )
                    )
                }


                // =================================================
                // SECTION TITLE
                // =================================================

                item {

                    Row(

                        modifier =
                            Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween,

                        verticalAlignment =
                            Alignment.CenterVertically

                    ) {

                        Text(

                            text =
                                "Discover Products",

                            color =
                                primaryText,

                            fontSize = 25.sp,

                            fontWeight =
                                FontWeight.ExtraBold
                        )

                        Text(

                            text =
                                "${products.size} items",

                            color =
                                green,

                            fontSize = 14.sp,

                            fontWeight =
                                FontWeight.Bold
                        )
                    }
                }


                // =================================================
                // LOADING
                // =================================================

                if (loading) {

                    item {

                        Box(

                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .height(300.dp),

                            contentAlignment =
                                Alignment.Center

                        ) {

                            CircularProgressIndicator(
                                color = green
                            )
                        }
                    }

                } else if (products.isEmpty()) {

                    // =============================================
                    // EMPTY STATE
                    // =============================================

                    item {

                        EmptyMarketplace(

                            primaryText =
                                primaryText,

                            secondaryText =
                                secondaryText,

                            green = green
                        )
                    }

                } else {

                    // =============================================
                    // PRODUCT LIST
                    // =============================================

                    items(

                        items = products,

                        key = {
                            it.id
                        }

                    ) { product ->

                        MarketplaceProductCard(

                            product =
                                product,

                            green =
                                green,

                            surfaceColor =
                                surfaceColor,

                            primaryText =
                                primaryText,

                            secondaryText =
                                secondaryText,

                            onClick = {

                                onProductClick(
                                    product
                                )
                            }
                        )
                    }
                }
            }

        } else {

            // ====================================================
            // OTHER TABS
            // ====================================================

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)

            ) {

                // ------------------------------------------------
                // Small top header
                // ------------------------------------------------

                Column(

                    modifier =
                        Modifier.padding(
                            horizontal = 20.dp,
                            vertical = 24.dp
                        )

                ) {

                    Text(

                        text =
                            "Marketplace",

                        color =
                            primaryText,

                        fontSize = 32.sp,

                        fontWeight =
                            FontWeight.ExtraBold
                    )

                    Spacer(
                        modifier =
                            Modifier.height(4.dp)
                    )

                    Text(

                        text =
                            when (selectedTab) {

                                1 ->
                                    "Chat with campus sellers."

                                else ->
                                    "Manage your products."

                            },

                        color =
                            secondaryText,

                        fontSize = 16.sp,

                        fontWeight =
                            FontWeight.Medium
                    )
                }


                // ------------------------------------------------
                // Tabs
                // ------------------------------------------------

                MarketplaceTabs(

                    selectedTab =
                        selectedTab,

                    onTabSelected = {
                        selectedTab = it
                    },

                    green =
                        green,

                    surfaceColor =
                        surfaceColor,

                    primaryText =
                        primaryText,

                    secondaryText =
                        secondaryText,

                    modifier =
                        Modifier.padding(
                            horizontal = 20.dp
                        )
                )


                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )


                // ------------------------------------------------
                // TAB CONTENT
                // ------------------------------------------------

                Box(

                    modifier =
                        Modifier
                            .fillMaxSize()
                            .weight(1f)

                ) {

                    when (selectedTab) {

                        // =========================================
                        // CHATS
                        // =========================================

                        1 -> {

                            ChatListScreen(

                                chats =
                                    chats,

                                onChatClick = { chat ->

                                    navController.navigate(

                                        "chat/" +
                                                chat.buyerUid +
                                                "/" +
                                                chat.sellerUid +
                                                "/" +
                                                chat.productId +
                                                "/" +
                                                URLEncoder.encode(
                                                    chat.productTitle,
                                                    "UTF-8"
                                                ) +
                                                "/" +
                                                URLEncoder.encode(
                                                    chat.productImage,
                                                    "UTF-8"
                                                )
                                    )
                                },

                                onDeleteChat = { chatId ->

                                    chatViewModel.deleteChat(
                                        chatId
                                    )
                                }
                            )
                        }


                        // =========================================
                        // MY LISTINGS
                        // =========================================

                        2 -> {

                            MyListingsScreen(

                                products =
                                    sellerProducts,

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


// =================================================================
// MARKETPLACE HEADER
// =================================================================

@Composable
private fun MarketplaceHeader(

    green: Color,

    primaryText: Color,

    secondaryText: Color

) {

    Row(

        modifier =
            Modifier.fillMaxWidth(),

        verticalAlignment =
            Alignment.CenterVertically

    ) {

        Column(
            modifier =
                Modifier.weight(1f)
        ) {

            Text(

                text =
                    "Marketplace",

                color =
                    primaryText,

                fontSize = 38.sp,

                fontWeight =
                    FontWeight.ExtraBold
            )

            Spacer(
                modifier =
                    Modifier.height(4.dp)
            )

            Text(

                text =
                    "Buy, sell and discover on campus.",

                color =
                    secondaryText,

                fontSize = 17.sp,

                fontWeight =
                    FontWeight.SemiBold
            )
        }


        Box(

            modifier =
                Modifier
                    .size(70.dp)
                    .clip(
                        RoundedCornerShape(24.dp)
                    )
                    .background(
                        green.copy(alpha = 0.14f)
                    ),

            contentAlignment =
                Alignment.Center

        ) {

            Icon(

                imageVector =
                    Icons.Default.Storefront,

                contentDescription =
                    "Marketplace",

                tint =
                    green,

                modifier =
                    Modifier.size(38.dp)
            )
        }
    }
}


// =================================================================
// SUMMARY CARD
// =================================================================

@Composable
private fun MarketplaceSummaryCard(

    productCount: Int,

    listingCount: Int,

    green: Color,

    surfaceColor: Color,

    primaryText: Color,

    secondaryText: Color

) {

    Card(

        modifier =
            Modifier.fillMaxWidth(),

        shape =
            RoundedCornerShape(28.dp),

        colors =
            CardDefaults.cardColors(
                containerColor =
                    surfaceColor
            )

    ) {

        Row(

            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(22.dp),

            verticalAlignment =
                Alignment.CenterVertically

        ) {

            Box(

                modifier =
                    Modifier
                        .size(70.dp)
                        .clip(
                            RoundedCornerShape(22.dp)
                        )
                        .background(
                            green.copy(alpha = 0.13f)
                        ),

                contentAlignment =
                    Alignment.Center

            ) {

                Icon(

                    imageVector =
                        Icons.Default.ShoppingBag,

                    contentDescription =
                        "Products",

                    tint =
                        green,

                    modifier =
                        Modifier.size(36.dp)
                )
            }


            Spacer(
                modifier =
                    Modifier.width(18.dp)
            )


            Column(
                modifier =
                    Modifier.weight(1f)
            ) {

                Text(

                    text =
                        "$productCount Products",

                    color =
                        primaryText,

                    fontSize = 22.sp,

                    fontWeight =
                        FontWeight.ExtraBold
                )

                Spacer(
                    modifier =
                        Modifier.height(3.dp)
                )

                Text(

                    text =
                        "Find something useful around campus.",

                    color =
                        secondaryText,

                    fontSize = 14.sp,

                    fontWeight =
                        FontWeight.Medium
                )
            }


            Column(

                horizontalAlignment =
                    Alignment.CenterHorizontally

            ) {

                Text(

                    text =
                        listingCount.toString(),

                    color =
                        green,

                    fontSize = 30.sp,

                    fontWeight =
                        FontWeight.ExtraBold
                )

                Text(

                    text =
                        "My Listings",

                    color =
                        secondaryText,

                    fontSize = 12.sp,

                    fontWeight =
                        FontWeight.Bold
                )
            }
        }
    }
}


// =================================================================
// TABS
// =================================================================

@Composable
private fun MarketplaceTabs(

    selectedTab: Int,

    onTabSelected: (Int) -> Unit,

    green: Color,

    surfaceColor: Color,

    primaryText: Color,

    secondaryText: Color,

    modifier: Modifier = Modifier

) {

    Card(

        modifier =
            modifier.fillMaxWidth(),

        shape =
            RoundedCornerShape(22.dp),

        colors =
            CardDefaults.cardColors(
                containerColor =
                    surfaceColor
            )

    ) {

        Row(

            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(6.dp)

        ) {

            MarketplaceTab(

                modifier =
                    Modifier.weight(1f),

                selected =
                    selectedTab == 0,

                icon =
                    Icons.Default.ShoppingBag,

                text =
                    "Products",

                green =
                    green,

                primaryText =
                    primaryText,

                secondaryText =
                    secondaryText,

                onClick = {
                    onTabSelected(0)
                }
            )


            MarketplaceTab(

                modifier =
                    Modifier.weight(1f),

                selected =
                    selectedTab == 1,

                icon =
                    Icons.Default.ChatBubbleOutline,

                text =
                    "Chats",

                green =
                    green,

                primaryText =
                    primaryText,

                secondaryText =
                    secondaryText,

                onClick = {
                    onTabSelected(1)
                }
            )


            MarketplaceTab(

                modifier =
                    Modifier.weight(1f),

                selected =
                    selectedTab == 2,

                icon =
                    Icons.Default.Description,

                text =
                    "My Listings",

                green =
                    green,

                primaryText =
                    primaryText,

                secondaryText =
                    secondaryText,

                onClick = {
                    onTabSelected(2)
                }
            )
        }
    }
}


// =================================================================
// SINGLE TAB
// =================================================================

@Composable
private fun MarketplaceTab(

    modifier: Modifier,

    selected: Boolean,

    icon: androidx.compose.ui.graphics.vector.ImageVector,

    text: String,

    green: Color,

    primaryText: Color,

    secondaryText: Color,

    onClick: () -> Unit

) {

    Surface(

        modifier =
            modifier.height(60.dp),

        shape =
            RoundedCornerShape(18.dp),

        color =
            if (selected)
                green.copy(alpha = 0.14f)
            else
                Color.Transparent,

        onClick =
            onClick

    ) {

        Row(

            modifier =
                Modifier.fillMaxSize(),

            horizontalArrangement =
                Arrangement.Center,

            verticalAlignment =
                Alignment.CenterVertically

        ) {

            Icon(

                imageVector =
                    icon,

                contentDescription =
                    text,

                tint =
                    if (selected)
                        green
                    else
                        secondaryText,

                modifier =
                    Modifier.size(21.dp)
            )

            Spacer(
                modifier =
                    Modifier.width(7.dp)
            )

            Text(

                text =
                    text,

                color =
                    if (selected)
                        green
                    else
                        secondaryText,

                fontSize = 13.sp,

                fontWeight =
                    FontWeight.Bold
            )
        }
    }
}


// =================================================================
// PRODUCT CARD
// =================================================================

@Composable
private fun MarketplaceProductCard(

    product: MarketplaceItem,

    green: Color,

    surfaceColor: Color,

    primaryText: Color,

    secondaryText: Color,

    onClick: () -> Unit

) {

    Card(

        modifier =
            Modifier.fillMaxWidth(),

        shape =
            RoundedCornerShape(22.dp),

        colors =
            CardDefaults.cardColors(
                containerColor = surfaceColor
            ),

        onClick = onClick

    ) {

        Column {

            // =====================================================
            // PRODUCT IMAGE
            // =====================================================

            if (product.imageUrls.isNotEmpty()) {

                AsyncImage(
                    model = product.imageUrls.first(),
                    contentDescription = product.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(
                            RoundedCornerShape(
                                topStart = 22.dp,
                                topEnd = 22.dp
                            )
                        )
                        .background(Color.White),
                    contentScale = ContentScale.Fit
                )
            }


            // =====================================================
            // PRODUCT INFORMATION
            // =====================================================

            Column(

                modifier =
                    Modifier.padding(16.dp)

            ) {

                // =================================================
                // CATEGORY + STATUS
                // =================================================

                Row(

                    modifier =
                        Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.SpaceBetween,

                    verticalAlignment =
                        Alignment.CenterVertically

                ) {

                    ProductBadge(

                        text =
                            product.category,

                        green =
                            green
                    )


                    ProductBadge(

                        text =
                            if (product.sold)
                                "SOLD"
                            else
                                "AVAILABLE",

                        green =
                            if (product.sold)
                                Color(0xFFFF6464)
                            else
                                green
                    )
                }


                Spacer(
                    modifier =
                        Modifier.height(10.dp)
                )


                // =================================================
                // TITLE
                // =================================================

                Text(

                    text =
                        product.title,

                    color =
                        primaryText,

                    fontSize = 21.sp,

                    fontWeight =
                        FontWeight.ExtraBold,

                    maxLines = 2
                )


                Spacer(
                    modifier =
                        Modifier.height(3.dp)
                )


                // =================================================
                // PRICE
                // =================================================

                Text(

                    text =
                        "₹ ${product.price}",

                    color =
                        green,

                    fontSize = 23.sp,

                    fontWeight =
                        FontWeight.ExtraBold
                )


                // =================================================
                // DESCRIPTION
                // =================================================

                if (
                    product.description.isNotBlank()
                ) {

                    Spacer(
                        modifier =
                            Modifier.height(3.dp)
                    )

                    Text(

                        text =
                            product.description,

                        color =
                            secondaryText,

                        fontSize = 14.sp,

                        lineHeight =
                            19.sp,

                        maxLines = 2
                    )
                }


                Spacer(
                    modifier =
                        Modifier.height(11.dp)
                )


                HorizontalDivider(

                    color =
                        MaterialTheme
                            .colorScheme
                            .outline
                            .copy(alpha = 0.25f)
                )


                Spacer(
                    modifier =
                        Modifier.height(10.dp)
                )


                // =================================================
                // SELLER
                // =================================================

                Text(

                    text =
                        "Seller: ${product.sellerName}",

                    color =
                        primaryText,

                    fontSize = 13.sp,

                    fontWeight =
                        FontWeight.Bold,

                    maxLines = 1
                )


                Spacer(
                    modifier =
                        Modifier.height(2.dp)
                )


                Text(

                    text =
                        "${product.department} • Semester ${product.semester}",

                    color =
                        secondaryText,

                    fontSize = 12.sp,

                    maxLines = 1
                )
            }
        }
    }
}
// =================================================================
// PRODUCT BADGE
// =================================================================

@Composable
private fun ProductBadge(

    text: String,

    green: Color

) {

    Surface(

        shape =
            RoundedCornerShape(12.dp),

        color =
            green.copy(alpha = 0.13f)

    ) {

        Text(

            text =
                text,

            color =
                green,

            fontSize = 12.sp,

            fontWeight =
                FontWeight.ExtraBold,

            modifier =
                Modifier.padding(
                    horizontal = 13.dp,
                    vertical = 8.dp
                )
        )
    }
}


// =================================================================
// EMPTY STATE
// =================================================================

@Composable
private fun EmptyMarketplace(

    primaryText: Color,

    secondaryText: Color,

    green: Color

) {

    Card(

        modifier =
            Modifier
                .fillMaxWidth()
                .height(260.dp),

        shape =
            RoundedCornerShape(26.dp)

    ) {

        Column(

            modifier =
                Modifier.fillMaxSize(),

            horizontalAlignment =
                Alignment.CenterHorizontally,

            verticalArrangement =
                Arrangement.Center

        ) {

            Icon(

                imageVector =
                    Icons.Default.ShoppingBag,

                contentDescription =
                    "No products",

                tint =
                    green,

                modifier =
                    Modifier.size(52.dp)
            )


            Spacer(
                modifier =
                    Modifier.height(14.dp)
            )


            Text(

                text =
                    "No Products Found",

                color =
                    primaryText,

                fontSize = 21.sp,

                fontWeight =
                    FontWeight.ExtraBold
            )


            Spacer(
                modifier =
                    Modifier.height(5.dp)
            )


            Text(

                text =
                    "Be the first student to sell something!",

                color =
                    secondaryText,

                fontSize = 14.sp
            )
        }
    }
}