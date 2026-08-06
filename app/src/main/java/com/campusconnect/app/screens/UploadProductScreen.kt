package com.campusconnect.app.ui.marketplace

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.campusconnect.app.model.MarketplaceItem
import com.campusconnect.app.viewmodel.MarketplaceViewModel
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.background

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UploadProductScreen(

    sellerName: String,

    department: String,

    semester: String,

    viewModel: MarketplaceViewModel = viewModel(),

    onUploadSuccess: () -> Unit

) {

    val currentUser = FirebaseAuth.getInstance().currentUser

    var title by remember { mutableStateOf("") }

    var description by remember { mutableStateOf("") }

    var price by remember { mutableStateOf("") }

    var category by remember { mutableStateOf("Books") }

    var phone by remember { mutableStateOf("") }

    var showPhone by remember { mutableStateOf(false) }

    val selectedImages = remember {

        mutableStateListOf<Uri>()

    }

    val uploadSuccess by viewModel.uploadSuccess.collectAsState()

    val loading by viewModel.isLoading.collectAsState()

    val imagePicker = rememberLauncherForActivityResult(

        contract = ActivityResultContracts.GetMultipleContents()

    ) { uris ->

        selectedImages.clear()

        selectedImages.addAll(

            uris.take(5)

        )

    }

    LaunchedEffect(uploadSuccess) {

        if (uploadSuccess) {

            viewModel.clearUploadState()

            onUploadSuccess()

        }

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = "Sell Product",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                imagePicker.launch("image/*")

            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {

            Icon(
                imageVector = Icons.Default.Image,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text("Select Images (Max 5)")
        }

        Spacer(modifier = Modifier.height(12.dp))
        if (selectedImages.isNotEmpty()) {

            LazyRow {

                items(selectedImages) { image ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        border = BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                        ),
                        elevation = CardDefaults.cardElevation(3.dp)
                    ) {

                        Column {

                            AsyncImage(
                                model = image,
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(90.dp)
                                    .clip(RoundedCornerShape(8.dp))
                            )

                            IconButton(
                                onClick = {

                                    selectedImages.remove(image)

                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Remove Image"
                                )

                            }

                        }

                    }

                }

            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = title,
            onValueChange = {

                title = it

            },
            label = {

                Text("Product Title")

            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = description,
            onValueChange = {

                description = it

            },
            label = {

                Text("Description")

            },
            modifier = Modifier.fillMaxWidth(),
            minLines = 4
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = price,
            onValueChange = {

                price = it

            },
            label = {

                Text("Price")

            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        var expanded by remember { mutableStateOf(false) }

        val categories = listOf(
            "Books",
            "Electronics",
            "Furniture",
            "Clothing",
            "Vehicle",
            "Accessories",
            "Sports",
            "Others"
        )

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = {
                expanded = !expanded
            }
        ) {

            OutlinedTextField(
                value = category,
                onValueChange = {},
                readOnly = true,
                label = {
                    Text("Category")
                },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = {
                    expanded = false
                }
            ) {

                categories.forEach {

                    DropdownMenuItem(
                        text = {
                            Text(it)
                        },
                        onClick = {

                            category = it
                            expanded = false

                        }
                    )

                }

            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = {

                phone = it

            },
            label = {

                Text("Phone Number (Optional)")

            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = "Show phone publicly",
                style = MaterialTheme.typography.bodyLarge
            )

            Switch(
                checked = showPhone,
                onCheckedChange = { showPhone = it },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = MaterialTheme.colorScheme.primary,
                    checkedTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
                )


            )

        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Seller Information",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Name : $sellerName")

                Text("Department : $department")

                Text("Semester : $semester")

            }

        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                if (title.isBlank() ||
                    description.isBlank() ||
                    price.isBlank() ||
                    selectedImages.isEmpty()
                ) {
                    return@Button
                }

                val product = MarketplaceItem(

                    title = title,

                    description = description,

                    price = price.toDoubleOrNull() ?: 0.0,

                    category = category,

                    sellerUid = currentUser?.uid ?: "",

                    sellerName = sellerName,

                    department = department,

                    semester = semester,

                    phone = phone,

                    showPhone = showPhone

                )

                viewModel.uploadProduct(

                    product = product,

                    imageUris = selectedImages

                )

            },
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            ),
            enabled = !loading
        ) {

            if (loading) {

                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    strokeWidth = 2.dp
                )

            } else {

                Text("Upload Product")

            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Products are visible to all verified students across every department in the college.",
            style = MaterialTheme.typography.bodySmall
        )

    }
}