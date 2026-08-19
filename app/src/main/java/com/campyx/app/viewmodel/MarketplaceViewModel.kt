package com.campyx.app.viewmodel

import android.net.Uri
import com.campyx.app.model.MarketplaceItem
import com.campyx.app.repository.MarketplaceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import android.app.Application
import androidx.lifecycle.AndroidViewModel

class MarketplaceViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = MarketplaceRepository(
        application
    )

    // Products
    private val _products = MutableStateFlow<List<MarketplaceItem>>(emptyList())
    val products: StateFlow<List<MarketplaceItem>> = _products.asStateFlow()

    // Seller Products
    private val _sellerProducts = MutableStateFlow<List<MarketplaceItem>>(emptyList())
    val sellerProducts: StateFlow<List<MarketplaceItem>> = _sellerProducts.asStateFlow()

    // Loading
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    // Success
    private val _uploadSuccess = MutableStateFlow(false)
    val uploadSuccess: StateFlow<Boolean> = _uploadSuccess.asStateFlow()

    // Error
    private val _error = MutableStateFlow("")
    val error: StateFlow<String> = _error.asStateFlow()

    private val _selectedProduct = MutableStateFlow<MarketplaceItem?>(null)
    val selectedProduct: StateFlow<MarketplaceItem?> =
        _selectedProduct.asStateFlow()

    fun loadProduct(productId: String) {

        repository.getProductById(

            productId,

            onSuccess = {

                _selectedProduct.value = it

            },

            onFailure = {

                _error.value = it

            }

        )

    }

    /**
     * Upload Product
     */
    fun uploadProduct(
        product: MarketplaceItem,
        imageUris: List<Uri>
    ) {

        _isLoading.value = true

        repository.uploadImages(

            imageUris,

            onSuccess = { imageUrls ->

                repository.uploadProduct(

                    product,

                    imageUrls,

                    onSuccess = {

                        _isLoading.value = false
                        _uploadSuccess.value = true

                    },

                    onFailure = {

                        _isLoading.value = false
                        _error.value = it

                    }

                )

            },

            onFailure = {

                _isLoading.value = false
                _error.value = it

            }

        )

    }

    /**
     * Load all marketplace products
     */
    fun loadProducts() {

        _isLoading.value = true

        repository.getProducts(

            onSuccess = {

                _products.value = it
                _isLoading.value = false

            },

            onFailure = {

                _error.value = it
                _isLoading.value = false

            }

        )

    }

    /**
     * Load current seller products
     */
    fun loadSellerProducts(
        sellerUid: String
    ) {

        _isLoading.value = true

        repository.getSellerProducts(

            sellerUid,

            onSuccess = {

                _sellerProducts.value = it
                _isLoading.value = false

            },

            onFailure = {

                _error.value = it
                _isLoading.value = false

            }

        )

    }

    /**
     * Delete product
     */
    fun deleteProduct(
        productId: String
    ) {

        repository.deleteProduct(

            productId,

            onSuccess = {

                loadProducts()

            },

            onFailure = {

                _error.value = it

            }

        )

    }

    /**
     * Mark product sold / available
     */
    fun markAsSold(
        productId: String,
        sold: Boolean
    ) {

        repository.markAsSold(

            productId,

            sold,

            onSuccess = {

                loadProducts()

            },

            onFailure = {

                _error.value = it

            }

        )

    }

    /**
     * Search products
     */
    fun searchProducts(
        query: String
    ) {

        repository.searchProducts(

            query,

            onSuccess = {

                _products.value = it

            },

            onFailure = {

                _error.value = it

            }

        )

    }

    /**
     * Reset upload success
     */
    fun clearUploadState() {

        _uploadSuccess.value = false

    }

    /**
     * Clear error
     */
    fun clearError() {

        _error.value = ""

    }
    fun updateProduct(product: MarketplaceItem) {

        _isLoading.value = true

        repository.updateProduct(

            product,

            onSuccess = {

                _isLoading.value = false
                _uploadSuccess.value = true

                loadProducts()

            },

            onFailure = {

                _isLoading.value = false
                _error.value = it

            }

        )

    }

    fun addProductView(productId: String, userUid: String) {
        repository.addProductView(productId, userUid)
    }

}