package com.budakattusante.data.repository

import com.budakattusante.data.local.*
import com.budakattusante.data.local.dao.*
import com.budakattusante.domain.model.*
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton
import com.budakattusante.data.local.toDomain
import com.budakattusante.domain.model.ProductCategory



// ── Product Repository ────────────────────────────────────────────────────
@Singleton
class ProductRepository @Inject constructor(
    private val productDao: ProductDao,
    private val supplyLogDao: SupplyLogDao,
    private val firestore: FirebaseFirestore
){
    fun getAllProducts(): Flow<List<ForestProduct>> =
        productDao.getAllProducts().map { list -> list.map { it.toDomain() } }

    fun getProductsByCategory(category: ProductCategory): Flow<List<ForestProduct>> =
        productDao.getProductsByCategory(category.name).map { list -> list.map { it.toDomain() } }

    fun searchProducts(query: String): Flow<List<ForestProduct>> =
        productDao.searchProducts(query).map { list -> list.map { it.toDomain() } }

    fun getLogsForProduct(productId: String): Flow<List<SupplyLog>> =
        supplyLogDao.getLogsByProduct(productId).map { list -> list.map { it.toDomain() } }

    suspend fun getProductById(id: String): ForestProduct? =
        productDao.getProductById(id)?.toDomain()

    suspend fun saveProduct(product: ForestProduct) {
        productDao.insertProduct(product.copy(isSynced = false).toEntity())
        android.util.Log.d("FIRESTORE", "Writing to collection: forest_products, doc: ${product.id}")
        try {
            val data = hashMapOf(
                "id" to product.id,
                "name" to product.name,
                "nameKannada" to product.nameKannada,
                "description" to product.description,
                "descriptionAudioUrl" to product.descriptionAudioUrl,
                "category" to product.category.name,
                "imageUrls" to product.imageUrls.joinToString(","),
                "pricePerUnit" to product.pricePerUnit,
                "unit" to product.unit,
                "mspPrice" to product.mspPrice,
                "availableStock" to product.availableStock,
                "maxPreOrderStock" to product.maxPreOrderStock,
                "season" to product.season,
                "harvestMonth" to product.harvestMonth,
                "cooperativeId" to product.cooperativeId,
                "isAvailable" to product.isAvailable,
                "isSynced" to true,
                "createdAt" to product.createdAt.time
            )
            firestore.collection("forest_products")
                .document(product.id)
                .set(data)
                .await()
            productDao.markSynced(product.id)
        } catch (e: Exception) {
            // Will retry via SyncWorker
        }
        android.util.Log.d("FIRESTORE", "Write successful!")
    }
    suspend fun syncProducts() {
        try {
            android.util.Log.d("SYNC", "Starting product sync...")
            val snapshot = firestore.collection("forest_products").get().await()
            android.util.Log.d("SYNC", "Got ${snapshot.documents.size} docs from Firestore")

            val products = mutableListOf<ForestProduct>()
            for (doc in snapshot.documents) {
                try {
                    val data = doc.data ?: continue
                    android.util.Log.d("SYNC", "Parsing doc: ${doc.id}, data: $data")
                    val product = ForestProduct(
                        id = doc.id,
                        name = data["name"] as? String ?: "",
                        nameKannada = data["nameKannada"] as? String ?: "",
                        description = data["description"] as? String ?: "",
                        descriptionAudioUrl = data["descriptionAudioUrl"] as? String ?: "",
                        category = try {
                            ProductCategory.valueOf(data["category"] as? String ?: "FOREST_PRODUCE")
                        } catch (e: Exception) { ProductCategory.FOREST_PRODUCE },
                        imageUrls = (data["imageUrls"] as? String ?: "")
                            .split(",").filter { it.isNotBlank() },
                        pricePerUnit = (data["pricePerUnit"] as? Number)?.toDouble() ?: 0.0,
                        unit = data["unit"] as? String ?: "kg",
                        mspPrice = (data["mspPrice"] as? Number)?.toDouble() ?: 0.0,
                        availableStock = (data["availableStock"] as? Number)?.toInt() ?: 0,
                        maxPreOrderStock = (data["maxPreOrderStock"] as? Number)?.toInt() ?: 0,
                        season = data["season"] as? String ?: "",
                        harvestMonth = data["harvestMonth"] as? String ?: "",
                        cooperativeId = data["cooperativeId"] as? String ?: "",
                        isAvailable = data["isAvailable"] as? Boolean ?: true,
                        isSynced = true
                    )
                    products.add(product)
                    android.util.Log.d("SYNC", "Parsed product: ${product.name}")
                } catch (e: Exception) {
                    android.util.Log.e("SYNC", "Failed to parse doc ${doc.id}: ${e.message}")
                }
            }
            android.util.Log.d("SYNC", "Inserting ${products.size} products to Room DB")
            productDao.insertAll(products.map { it.toEntity() })
            android.util.Log.d("SYNC", "Insert complete!")
        } catch (e: Exception) {
            android.util.Log.e("SYNC", "Sync failed: ${e.message}", e)
        }

        // Push unsynced
        val unsynced = productDao.getUnsyncedProducts()
        android.util.Log.d("SYNC", "Unsynced products: ${unsynced.size}")
        unsynced.forEach { entity ->
            try {
                val product = entity.toDomain()
                val data = hashMapOf(
                    "id" to product.id,
                    "name" to product.name,
                    "nameKannada" to product.nameKannada,
                    "description" to product.description,
                    "descriptionAudioUrl" to product.descriptionAudioUrl,
                    "category" to product.category.name,
                    "imageUrls" to product.imageUrls.joinToString(","),
                    "pricePerUnit" to product.pricePerUnit,
                    "unit" to product.unit,
                    "mspPrice" to product.mspPrice,
                    "availableStock" to product.availableStock,
                    "maxPreOrderStock" to product.maxPreOrderStock,
                    "season" to product.season,
                    "harvestMonth" to product.harvestMonth,
                    "cooperativeId" to product.cooperativeId,
                    "isAvailable" to product.isAvailable,
                    "isSynced" to true,
                    "createdAt" to product.createdAt.time
                )
                firestore.collection("forest_products")
                    .document(entity.id)
                    .set(data)
                    .await()
                productDao.markSynced(entity.id)
                android.util.Log.d("SYNC", "Pushed product: ${product.name}")
            } catch (e: Exception) {
                android.util.Log.e("SYNC", "Push failed: ${e.message}")
            }
        }
    }
    fun getProductsFromSupplyLogs(): Flow<List<ForestProduct>> =
        supplyLogDao.getAllLogs().map { logs ->
            logs.groupBy { it.productName }
                .map { (productName, entries) ->
                    val latest = entries.maxByOrNull { it.harvestDate } ?: entries.first()
                    ForestProduct(
                        id = latest.id,
                        name = productName,
                        nameKannada = "",
                        description = "Supplied by ${latest.familyName}, ${latest.familyVillage}",
                        category = ProductCategory.FOREST_PRODUCE,
                        pricePerUnit = latest.pricePerUnit,
                        unit = latest.unit,
                        availableStock = entries.sumOf { it.quantitySupplied }.toInt(),
                        maxPreOrderStock = entries.sumOf { it.quantitySupplied }.toInt(),
                        cooperativeId = latest.cooperativeId,
                        isAvailable = true,
                        isSynced = latest.isSynced
                    )
                }
        }

    suspend fun checkStockAvailability(productId: String, requestedQty: Int): StockCheckResult {
        val available = productDao.getAvailableStock(productId) ?: 0
        return when {
            available <= 0 -> StockCheckResult.OutOfStock
            requestedQty > available -> StockCheckResult.InsufficientStock(available)
            else -> StockCheckResult.Available(available)
        }
    }
}

sealed class StockCheckResult {
    object OutOfStock : StockCheckResult()
    data class InsufficientStock(val availableQty: Int) : StockCheckResult()
    data class Available(val availableQty: Int) : StockCheckResult()
}

// ── Pre-Order Repository ──────────────────────────────────────────────────
@Singleton
class PreOrderRepository @Inject constructor(
    private val preOrderDao: PreOrderDao,
    private val productDao: ProductDao,
    private val supplyLogDao: SupplyLogDao,
    private val firestore: FirebaseFirestore
) {
    fun getAllOrders(): Flow<List<PreOrder>> =
        preOrderDao.getAllOrders().map { list -> list.map { it.toDomain() } }

    fun getOrdersByBuyer(buyerId: String): Flow<List<PreOrder>> =
        preOrderDao.getOrdersByBuyer(buyerId).map { list -> list.map { it.toDomain() } }

    fun getOrdersByCooperative(coopId: String): Flow<List<PreOrder>> =
        preOrderDao.getOrdersByCooperative(coopId).map { list -> list.map { it.toDomain() } }

    suspend fun cancelOrder(orderId: String) {
        preOrderDao.updateOrderStatus(orderId, OrderStatus.CANCELLED.name)
    }
    /** Places an order with stock-limit enforcement */
    suspend fun placeOrder(order: PreOrder): Result<PreOrder> {
        return try {
            val alreadyOrdered = preOrderDao.getTotalOrderedQuantity(order.productId)
            val remainingStock = order.maxStock - alreadyOrdered
            if (order.quantityOrdered > remainingStock && remainingStock > 0) {
                return Result.failure(
                    StockLimitException(
                        "Only $remainingStock ${order.unit}(s) available for pre-order"
                    )
                )
            }

            val newOrder = order.copy(
                id = order.id.ifBlank { UUID.randomUUID().toString() },
                isSynced = false
            )
            preOrderDao.insertOrder(newOrder.toEntity())

// Immediately push to Firestore
            try {
                val data = hashMapOf(
                    "id"              to newOrder.id,
                    "productId"       to newOrder.productId,
                    "productName"     to newOrder.productName,
                    "buyerId"         to newOrder.buyerId,
                    "buyerName"       to newOrder.buyerName,
                    "buyerPhone"      to newOrder.buyerPhone,
                    "buyerAddress"    to newOrder.buyerAddress,
                    "quantityOrdered" to newOrder.quantityOrdered,
                    "pricePerUnit"    to newOrder.pricePerUnit,
                    "totalAmount"     to newOrder.totalAmount,
                    "status"          to newOrder.status.name,
                    "isSynced"        to true,
                    "createdAt"       to newOrder.createdAt.time,
                    "cooperativeId"   to newOrder.cooperativeId,
                    "rejectionReason" to newOrder.rejectionReason,
                    "maxStock"        to newOrder.maxStock,
                    "unit"            to newOrder.unit
                )
                firestore.collection("pre_orders")
                    .document(newOrder.id)
                    .set(data)
                    .await()
                preOrderDao.markSynced(newOrder.id)
            } catch (e: Exception) {
                android.util.Log.e("SYNC", "Order push failed: ${e.message}")
            }

            Result.success(newOrder)
        } catch (e: StockLimitException) {
            Result.failure(e)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateOrderStatus(orderId: String, status: OrderStatus) {
        preOrderDao.updateOrderStatus(orderId, status.name)
    }

    suspend fun syncOrders() {
        try {
            val snapshot = firestore.collection("pre_orders").get().await()
            val orders = snapshot.documents.mapNotNull { doc ->
                try {
                    val data = doc.data ?: return@mapNotNull null
                    PreOrder(
                        id = doc.id,
                        productId = data["productId"] as? String ?: "",
                        productName = data["productName"] as? String ?: "",
                        buyerId = data["buyerId"] as? String ?: "",
                        buyerName = data["buyerName"] as? String ?: "",
                        buyerPhone = data["buyerPhone"] as? String ?: "",
                        buyerAddress = data["buyerAddress"] as? String ?: "",
                        quantityOrdered = (data["quantityOrdered"] as? Number)?.toInt() ?: 0,
                        pricePerUnit = (data["pricePerUnit"] as? Number)?.toDouble() ?: 0.0,
                        totalAmount = (data["totalAmount"] as? Number)?.toDouble() ?: 0.0,
                        status = try {
                            OrderStatus.valueOf(data["status"] as? String ?: "")
                        } catch (e: Exception) { OrderStatus.PENDING },
                        isSynced = true,
                        createdAt = java.util.Date((data["createdAt"] as? Number)?.toLong() ?: 0),
                        cooperativeId = data["cooperativeId"] as? String ?: ""
                    )
                } catch (e: Exception) { null }
            }
            preOrderDao.insertAll(orders.map { it.toEntity() })
        } catch (e: Exception) { }

        // Push unsynced
        val unsynced = preOrderDao.getUnsyncedOrders()
        unsynced.forEach { entity ->
            try {
                val order = entity.toDomain()
                val data = hashMapOf(
                    "id" to order.id,
                    "productId" to order.productId,
                    "productName" to order.productName,
                    "buyerId" to order.buyerId,
                    "buyerName" to order.buyerName,
                    "buyerPhone" to order.buyerPhone,
                    "buyerAddress" to order.buyerAddress,
                    "quantityOrdered" to order.quantityOrdered,
                    "pricePerUnit" to order.pricePerUnit,
                    "totalAmount" to order.totalAmount,
                    "status" to order.status.name,
                    "isSynced" to true,
                    "createdAt" to order.createdAt.time,
                    "cooperativeId" to order.cooperativeId
                )
                firestore.collection("pre_orders")
                    .document(entity.id)
                    .set(data)
                    .await()
                preOrderDao.markSynced(entity.id)
            } catch (e: Exception) {
                android.util.Log.e("SYNC", "Order sync failed: ${e.message}")
            }
        }
    }
    suspend fun acceptOrder(orderId: String) {
        try {
            val orderEntity = preOrderDao.getOrderById(orderId) ?: return
            val quantityToDeduct = orderEntity.quantityOrdered.toDouble()
            val productName = orderEntity.productName

            // Update local status
            preOrderDao.updateOrderStatus(orderId, OrderStatus.CONFIRMED.name)

            // Update Firestore status
            try {
                firestore.collection("pre_orders")
                    .document(orderId)
                    .update("status", OrderStatus.CONFIRMED.name)
                    .await()
            } catch (e: Exception) {
                android.util.Log.e("SYNC", "Firestore accept update failed: ${e.message}")
            }

            // Reduce stock in supply logs
            val logs = supplyLogDao.getLogsByProductNameOnce(productName)
            var remaining = quantityToDeduct
            for (log in logs) {
                if (remaining <= 0.0) break
                val deduct = minOf(log.quantitySupplied, remaining)
                val newQty = log.quantitySupplied - deduct
                supplyLogDao.updateQuantity(log.id, newQty)
                remaining -= deduct

                // Update Firestore quantity
                try {
                    firestore.collection("supply_logs")
                        .document(log.id)
                        .update("quantitySupplied", newQty)
                        .await()
                    android.util.Log.d("STOCK", "Firestore qty updated: ${log.id} -> $newQty")
                } catch (e: Exception) {
                    android.util.Log.e("STOCK", "Firestore qty update failed: ${e.message}")
                }
            }
        } catch (e: Exception) {
            android.util.Log.e("STOCK", "acceptOrder failed: ${e.message}", e)
        }
    }

    suspend fun rejectOrder(orderId: String, reason: String) {
        preOrderDao.rejectOrder(orderId, OrderStatus.REJECTED.name, reason)
        try {
            firestore.collection("pre_orders")
                .document(orderId)
                .update(
                    mapOf(
                        "status" to OrderStatus.REJECTED.name,
                        "rejectionReason" to reason
                    )
                )
                .await()
        } catch (e: Exception) {
            android.util.Log.e("SYNC", "Firestore reject update failed: ${e.message}")
        }
    }
}

class StockLimitException(message: String) : Exception(message)

// ── Supply Log Repository ─────────────────────────────────────────────────
@Singleton
class SupplyLogRepository @Inject constructor(
    private val supplyLogDao: SupplyLogDao,
    private val firestore: FirebaseFirestore
) {
    fun getAllLogs(): Flow<List<SupplyLog>> =
        supplyLogDao.getAllLogs().map { list -> list.map { it.toDomain() } }

    fun getLogsByProduct(productId: String): Flow<List<SupplyLog>> =
        supplyLogDao.getLogsByProduct(productId).map { list -> list.map { it.toDomain() } }

    fun getLogsByFamily(familyId: String): Flow<List<SupplyLog>> =
        supplyLogDao.getLogsByFamily(familyId).map { list -> list.map { it.toDomain() } }

    suspend fun addSupplyLog(log: SupplyLog): Result<SupplyLog> {
        return try {
            val newLog = log.copy(
                id = log.id.ifBlank { UUID.randomUUID().toString() },
                isSynced = false
            )
            supplyLogDao.insertLog(newLog.toEntity())

            // Immediately push to Firestore
            try {
                val data = hashMapOf(
                    "id" to newLog.id,
                    "productId" to newLog.productId,
                    "productName" to newLog.productName,
                    "familyId" to newLog.familyId,
                    "familyName" to newLog.familyName,
                    "familyVillage" to newLog.familyVillage,
                    "quantitySupplied" to newLog.quantitySupplied,
                    "unit" to newLog.unit,
                    "pricePerUnit" to newLog.pricePerUnit,
                    "totalPaid" to newLog.totalPaid,
                    "paymentStatus" to newLog.paymentStatus.name,
                    "batchNumber" to newLog.batchNumber,
                    "harvestDate" to newLog.harvestDate.time,
                    "cooperativeId" to newLog.cooperativeId,
                    "isSynced" to true,
                    "notes" to newLog.notes
                )
                firestore.collection("supply_logs")
                    .document(newLog.id)
                    .set(data)
                    .await()
                supplyLogDao.markSynced(newLog.id)
            } catch (e: Exception) {
                android.util.Log.e("SYNC", "Firestore push failed: ${e.message}")
            }

            Result.success(newLog)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun markPaymentPaid(logId: String) {
        supplyLogDao.updatePaymentStatus(logId, PaymentStatus.PAID.name)
    }

    suspend fun syncLogs() {
        try {
            val snapshot = firestore.collection("supply_logs").get().await()

            // Delete local logs that no longer exist in Firestore
            val firestoreIds = snapshot.documents.map { it.id }.toSet()
            val localLogs = supplyLogDao.getAllLogsOnce()
            localLogs.forEach { local ->
                if (local.id !in firestoreIds) {
                    supplyLogDao.deleteLogById(local.id)
                }
            }

            val logs = snapshot.documents.mapNotNull { doc ->
                try {
                    val data = doc.data ?: return@mapNotNull null
                    SupplyLog(
                        id = doc.id,
                        productId = data["productId"] as? String ?: "",
                        productName = data["productName"] as? String ?: "",
                        familyId = data["familyId"] as? String ?: "",
                        familyName = data["familyName"] as? String ?: "",
                        familyVillage = data["familyVillage"] as? String ?: "",
                        quantitySupplied = (data["quantitySupplied"] as? Number)?.toDouble() ?: 0.0,
                        unit = data["unit"] as? String ?: "kg",
                        pricePerUnit = (data["pricePerUnit"] as? Number)?.toDouble() ?: 0.0,
                        totalPaid = (data["totalPaid"] as? Number)?.toDouble() ?: 0.0,
                        paymentStatus = try {
                            PaymentStatus.valueOf(data["paymentStatus"] as? String ?: "")
                        } catch (e: Exception) { PaymentStatus.PENDING },
                        batchNumber = data["batchNumber"] as? String ?: "",
                        harvestDate = java.util.Date((data["harvestDate"] as? Number)?.toLong() ?: 0),
                        cooperativeId = data["cooperativeId"] as? String ?: "",
                        isSynced = true,
                        notes = data["notes"] as? String ?: ""
                    )
                } catch (e: Exception) { null }
            }
            supplyLogDao.insertAll(logs.map { it.toEntity() })
        } catch (e: Exception) { }

        val unsynced = supplyLogDao.getUnsyncedLogs()
        unsynced.forEach { entity ->
            try {
                val log = entity.toDomain()
                val data = hashMapOf(
                    "id" to log.id,
                    "productId" to log.productId,
                    "productName" to log.productName,
                    "familyId" to log.familyId,
                    "familyName" to log.familyName,
                    "familyVillage" to log.familyVillage,
                    "quantitySupplied" to log.quantitySupplied,
                    "unit" to log.unit,
                    "pricePerUnit" to log.pricePerUnit,
                    "totalPaid" to log.totalPaid,
                    "paymentStatus" to log.paymentStatus.name,
                    "batchNumber" to log.batchNumber,
                    "harvestDate" to log.harvestDate.time,
                    "cooperativeId" to log.cooperativeId,
                    "isSynced" to true,
                    "notes" to log.notes
                )
                firestore.collection("supply_logs")
                    .document(entity.id)
                    .set(data)
                    .await()
                supplyLogDao.markSynced(entity.id)
            } catch (e: Exception) {
                android.util.Log.e("SYNC", "Log sync failed: ${e.message}")
            }
        }
    }
    suspend fun deleteLog(logId: String) {
        supplyLogDao.deleteLogById(logId)
    }
}
