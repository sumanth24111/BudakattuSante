package com.budakattusante.presentation.viewmodel

    import androidx.lifecycle.ViewModel
    import androidx.lifecycle.viewModelScope
    import com.budakattusante.data.repository.*
    import com.budakattusante.domain.model.*
    import dagger.hilt.android.lifecycle.HiltViewModel
    import kotlinx.coroutines.flow.*
    import kotlinx.coroutines.launch
    import java.util.UUID
    import javax.inject.Inject
    import com.budakattusante.domain.model.ForestProduct

    // ── Catalog ViewModel ─────────────────────────────────────────────────────
    @HiltViewModel
    class CatalogViewModel @Inject constructor(
        private val productRepository: ProductRepository
    ) : ViewModel() {

        init {
            syncProducts()
        }

        private val _searchQuery = MutableStateFlow("")
        val searchQuery = _searchQuery.asStateFlow()

        private val _selectedCategory = MutableStateFlow<ProductCategory?>(null)
        val selectedCategory = _selectedCategory.asStateFlow()

        fun setSearchQuery(q: String) { _searchQuery.value = q }

        val products: StateFlow<List<ForestProduct>> = combine(
            _searchQuery, _selectedCategory
        ) { query, category ->
            Pair(query, category)
        }.flatMapLatest { (query, category) ->
            productRepository.getProductsFromSupplyLogs().map { supplyProducts ->
                when {
                    query.isNotBlank() -> supplyProducts.filter {
                        it.name.contains(query, ignoreCase = true)
                    }
                    category != null -> supplyProducts.filter { it.category == category }
                    else -> supplyProducts
                }
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        fun setCategory(c: ProductCategory?) { _selectedCategory.value = c }

        fun syncProducts() = viewModelScope.launch { productRepository.syncProducts() }
        fun saveProduct(product: ForestProduct) = viewModelScope.launch {
            productRepository.saveProduct(product)
            syncProducts()
        }
        fun getLogsForProduct(productId: String) = productRepository.getLogsForProduct(productId)

    }

    // ── Pre-Order ViewModel ───────────────────────────────────────────────────
    data class PreOrderUiState(
        val isLoading: Boolean = false,
        val orders: List<PreOrder> = emptyList(),
        val error: String? = null,
        val successMessage: String? = null
    )

    @HiltViewModel
    class PreOrderViewModel @Inject constructor(
        private val preOrderRepository: PreOrderRepository,
        private val productRepository: ProductRepository
    ) : ViewModel() {

        private val _uiState = MutableStateFlow(PreOrderUiState())
        val uiState = _uiState.asStateFlow()

        private val _selectedProduct = MutableStateFlow<ForestProduct?>(null)
        val selectedProduct = _selectedProduct.asStateFlow()

        val allOrders: StateFlow<List<PreOrder>> = preOrderRepository.getAllOrders()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

        fun loadProduct(productId: String) = viewModelScope.launch {
            // First try Room DB, then try supply logs
            val fromDb = productRepository.getProductById(productId)
            if (fromDb != null) {
                _selectedProduct.value = fromDb
            } else {
                // Product comes from supply logs
                productRepository.getProductsFromSupplyLogs()
                    .collect { products ->
                        _selectedProduct.value = products.find { it.id == productId }
                    }
            }
        }

        fun placeOrder(
            product: ForestProduct,
            quantity: Int,
            buyerName: String,
            buyerPhone: String,
            buyerAddress: String,
            buyerId: String = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.uid ?: UUID.randomUUID().toString()
        ) = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val order = PreOrder(
                id = UUID.randomUUID().toString(),
                productId = product.id,
                productName = product.name,
                buyerId = buyerId,
                buyerName = buyerName,
                buyerPhone = buyerPhone,
                buyerAddress = buyerAddress,
                quantityOrdered = quantity,
                pricePerUnit = product.pricePerUnit,
                totalAmount = product.pricePerUnit * quantity,
                cooperativeId = product.cooperativeId,
                maxStock = product.maxPreOrderStock,
                unit = product.unit
            )

            preOrderRepository.placeOrder(order)
                .onSuccess { placed ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = "Order placed! ₹${placed.totalAmount.toInt()} total"
                        )
                    }
                }
                .onFailure { err ->
                    _uiState.update {
                        it.copy(isLoading = false, error = err.message ?: "Failed to place order")
                    }
                }
        }

        fun clearMessages() {
            _uiState.update { it.copy(error = null, successMessage = null) }
        }

        fun syncOrders() = viewModelScope.launch { preOrderRepository.syncOrders() }

        fun cancelOrder(orderId: String) = viewModelScope.launch {
            preOrderRepository.cancelOrder(orderId)
        }

        fun acceptOrder(orderId: String) = viewModelScope.launch {
            preOrderRepository.acceptOrder(orderId)
        }

        fun rejectOrder(orderId: String, reason: String) = viewModelScope.launch {
            preOrderRepository.rejectOrder(orderId, reason)
        }
    }

    // ── Supply Log ViewModel ──────────────────────────────────────────────────
    data class SupplyLogUiState(
        val isLoading: Boolean = false,
        val logs: List<SupplyLog> = emptyList(),
        val error: String? = null,
        val successMessage: String? = null
    )

    @HiltViewModel
    class SupplyLogViewModel @Inject constructor(
        private val supplyLogRepository: SupplyLogRepository
    ) : ViewModel() {

        private val _uiState = MutableStateFlow(SupplyLogUiState())
        val uiState = _uiState.asStateFlow()

        val allLogs: StateFlow<List<SupplyLog>> = supplyLogRepository.getAllLogs()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

        fun addLog(
            productId: String,
            productName: String,
            familyId: String,
            familyName: String,
            familyVillage: String,
            quantity: Double,
            unit: String,
            pricePerUnit: Double,
            cooperativeId: String,
            notes: String = ""
        ) = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val log = SupplyLog(
                productId = productId,
                productName = productName,
                familyId = familyId,
                familyName = familyName,
                familyVillage = familyVillage,
                quantitySupplied = quantity,
                unit = unit,
                pricePerUnit = pricePerUnit,
                totalPaid = quantity * pricePerUnit,
                batchNumber = "BATCH-${System.currentTimeMillis()}",
                cooperativeId = cooperativeId,
                notes = notes
            )

            supplyLogRepository.addSupplyLog(log)
                .onSuccess {
                    _uiState.update {
                        it.copy(isLoading = false, successMessage = "Supply logged successfully!")
                    }
                }
                .onFailure { err ->
                    _uiState.update {
                        it.copy(isLoading = false, error = err.message ?: "Failed to log supply")
                    }
                }
        }

        fun markPaymentPaid(logId: String) = viewModelScope.launch {
            supplyLogRepository.markPaymentPaid(logId)
        }

        fun syncLogs() = viewModelScope.launch { supplyLogRepository.syncLogs() }

        fun deleteLog(logId: String) = viewModelScope.launch {
            supplyLogRepository.deleteLog(logId)
        }

        fun clearMessages() { _uiState.update { it.copy(error = null, successMessage = null) } }
    }
