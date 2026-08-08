package com.campusconnect.app.ui.marketplace

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.campusconnect.app.viewmodel.MarketplaceViewModel
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProductScreen(

    productId: String,

    viewModel: MarketplaceViewModel = viewModel(),

    onUpdateSuccess: () -> Unit

) {

    val product by viewModel.selectedProduct.collectAsState()
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var showPhone by remember { mutableStateOf(false) }
    val uploadSuccess by viewModel.uploadSuccess.collectAsState()
    LaunchedEffect(uploadSuccess) {

        if (uploadSuccess) {

            viewModel.clearUploadState()

            onUpdateSuccess()

        }

    }

    LaunchedEffect(Unit) {

        viewModel.loadProduct(productId)

    }
    LaunchedEffect(product) {

        product?.let {

            title = it.title
            description = it.description
            price = it.price.toString()
            category = it.category
            phone = it.phone
            showPhone = it.showPhone

        }

    }

    if (product == null) {

        CircularProgressIndicator()

        return

    }

    Column {

        Text(
            text = "Edit Product",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") }
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") }
        )

        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Price") }
        )

        OutlinedTextField(
            value = category,
            onValueChange = { category = it },
            label = { Text("Category") }
        )

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone") }
        )

        Row {

            Text("Show Phone")

            Switch(
                checked = showPhone,
                onCheckedChange = {
                    showPhone = it
                }
            )

        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                product?.let {

                    viewModel.updateProduct(

                        it.copy(

                            title = title,

                            description = description,

                            price = price.toDoubleOrNull() ?: 0.0,

                            category = category,

                            phone = phone,

                            showPhone = showPhone

                        )

                    )

                }

            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Save Changes")

        }

    }



}