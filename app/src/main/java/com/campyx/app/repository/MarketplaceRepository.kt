package com.campyx.app.repository

import android.net.Uri
import com.campyx.app.model.MarketplaceItem
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import java.util.UUID
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import java.io.ByteArrayOutputStream
import android.content.Context


class MarketplaceRepository(
    private val context: Context
) {

    private val firestore = FirebaseFirestore.getInstance()
    private val storage = FirebaseStorage.getInstance()


    fun getProductById(
        productId: String,
        onSuccess: (MarketplaceItem?) -> Unit,
        onFailure: (String) -> Unit
    ) {

        firestore.collection("marketplace")
            .document(productId)
            .get()
            .addOnSuccessListener { document ->

                if (document.exists()) {

                    onSuccess(
                        document.toObject(MarketplaceItem::class.java)
                    )

                } else {

                    onSuccess(null)

                }

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Failed to load product")

            }

    }

    /**
     * Upload multiple product images to Firebase Storage
     */
    fun uploadImages(
        imageUris: List<Uri>,
        onSuccess: (List<String>) -> Unit,
        onFailure: (String) -> Unit
    ) {

        if (imageUris.isEmpty()) {
            onFailure("Please select at least one image")
            return
        }

        val imageUrls = mutableListOf<String>()
        var uploadedCount = 0

        imageUris.forEach { uri ->

            try {

                val inputStream =
                    context.contentResolver.openInputStream(uri)
                        ?: throw Exception("Unable to read image")

                val originalBitmap =
                    BitmapFactory.decodeStream(inputStream)

                inputStream.close()

                if (originalBitmap == null) {
                    throw Exception("Invalid image")
                }

                // Maximum image dimension
                val maxSize = 1280

                val scale = minOf(
                    maxSize.toFloat() / originalBitmap.width,
                    maxSize.toFloat() / originalBitmap.height,
                    1f
                )

                val width =
                    (originalBitmap.width * scale).toInt()

                val height =
                    (originalBitmap.height * scale).toInt()

                val resizedBitmap =
                    Bitmap.createScaledBitmap(
                        originalBitmap,
                        width,
                        height,
                        true
                    )

                // Compress to JPEG
                val outputStream =
                    ByteArrayOutputStream()

                resizedBitmap.compress(
                    Bitmap.CompressFormat.JPEG,
                    80,
                    outputStream
                )

                val imageBytes =
                    outputStream.toByteArray()

                originalBitmap.recycle()
                resizedBitmap.recycle()
                outputStream.close()

                // Firebase Storage
                val imageRef = storage.reference
                    .child(
                        "marketplace/${UUID.randomUUID()}.jpg"
                    )

                imageRef
                    .putBytes(imageBytes)
                    .continueWithTask { task ->

                        if (!task.isSuccessful) {

                            throw task.exception
                                ?: Exception("Image upload failed")

                        }

                        imageRef.downloadUrl

                    }
                    .addOnSuccessListener { downloadUri ->

                        imageUrls.add(
                            downloadUri.toString()
                        )

                        uploadedCount++

                        if (
                            uploadedCount ==
                            imageUris.size
                        ) {

                            onSuccess(imageUrls)

                        }

                    }
                    .addOnFailureListener {

                        onFailure(
                            it.message
                                ?: "Image upload failed"
                        )

                    }

            } catch (e: Exception) {

                onFailure(
                    e.message
                        ?: "Image processing failed"
                )

            }

        }
    }

    /**
     * Upload product details to Firestore
     */
    fun uploadProduct(
        product: MarketplaceItem,
        imageUrls: List<String>,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        val productId = firestore
            .collection("marketplace")
            .document()
            .id

        val productData = hashMapOf(

            "id" to productId,

            "title" to product.title,

            "description" to product.description,

            "price" to product.price,

            "category" to product.category,

            "imageUrls" to imageUrls,

            "sellerUid" to product.sellerUid,

            "sellerName" to product.sellerName,

            "department" to product.department,

            "semester" to product.semester,

            "phone" to product.phone,

            "showPhone" to product.showPhone,

            "sold" to false,

            "createdAt" to System.currentTimeMillis()

        )

        firestore.collection("marketplace")

            .document(productId)

            .set(productData)

            .addOnSuccessListener {

                onSuccess()

            }

            .addOnFailureListener {

                onFailure(it.message ?: "Failed to upload product")

            }

    }
    /**
     * Get all marketplace products
     */
    fun getProducts(
        onSuccess: (List<MarketplaceItem>) -> Unit,
        onFailure: (String) -> Unit
    ) {

        firestore.collection("marketplace")
            .orderBy("createdAt")
            .get()
            .addOnSuccessListener { documents ->

                val products = documents.toObjects(MarketplaceItem::class.java)

                onSuccess(products.reversed())

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Failed to fetch products")

            }

    }

    /**
     * Get products uploaded by a specific seller
     */
    fun getSellerProducts(
        sellerUid: String,
        onSuccess: (List<MarketplaceItem>) -> Unit,
        onFailure: (String) -> Unit
    ) {

        firestore.collection("marketplace")
            .whereEqualTo("sellerUid", sellerUid)
            .get()
            .addOnSuccessListener { documents ->

                val products = documents.toObjects(MarketplaceItem::class.java)

                onSuccess(products)

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Failed to fetch seller products")

            }

    }

    /**
     * Update product
     */
    fun updateProduct(
        product: MarketplaceItem,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        firestore.collection("marketplace")
            .document(product.id)
            .set(product)
            .addOnSuccessListener {

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Failed to update product")

            }

    }

    /**
     * Delete product
     */
    fun deleteProduct(
        productId: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        firestore.collection("marketplace")
            .document(productId)
            .delete()
            .addOnSuccessListener {

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Failed to delete product")

            }

    }

    /**
     * Mark product as sold
     */
    fun markAsSold(
        productId: String,
        sold: Boolean,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        firestore.collection("marketplace")
            .document(productId)
            .update("sold", sold)
            .addOnSuccessListener {

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Failed to update status")

            }

    }

    /**
     * Search products by title
     */
    fun searchProducts(
        query: String,
        onSuccess: (List<MarketplaceItem>) -> Unit,
        onFailure: (String) -> Unit
    ) {

        getProducts(

            onSuccess = { products ->

                val filtered = products.filter {

                    it.title.contains(query, ignoreCase = true)

                }
                onSuccess(filtered)

            },

            onFailure = onFailure

        )

    }

    fun addProductView(
        productId: String,
        userUid: String
    ) {

        val productData = hashMapOf(
            "views" to 0,
        )

        val viewRef = firestore
            .collection("marketplace")
            .document(productId)
            .collection("viewers")
            .document(userUid)

        viewRef.get()
            .addOnSuccessListener { document ->

                if (!document.exists()) {

                    firestore.runBatch { batch ->

                        batch.set(
                            viewRef,
                            hashMapOf(
                                "viewedAt" to FieldValue.serverTimestamp()
                            )
                        )

                        batch.update(
                            firestore.collection("marketplace")
                                .document(productId),
                            "views",
                            FieldValue.increment(1)
                        )

                    }

                }

            }

    }

}