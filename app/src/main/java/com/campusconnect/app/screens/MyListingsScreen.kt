package com.campusconnect.app.ui.marketplace


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.campusconnect.app.model.MarketplaceItem

@Composable
fun MyListingsScreen(
    products: List<MarketplaceItem>,
    onProductClick: (MarketplaceItem) -> Unit
) {

    if (products.isEmpty()) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {

            Text("You haven't listed any products yet.")

        }

        return
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(16.dp)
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

                    Text(
                        text = product.title,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "₹${product.price}"
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        if (product.sold)
                            "🔴 Sold"
                        else
                            "🟢 Available"
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("👁 Views : ${product.views}")

                }

            }

        }

    }

}