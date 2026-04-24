package com.budakattusante.data.local.dao

import androidx.room.*
import com.budakattusante.data.local.entities.*
import kotlinx.coroutines.flow.Flow

// ── Products DAO ─────────────────────────────────────────────────────────
@Dao
interface ProductDao {

    @Query("SELECT * FROM forest_products WHERE isAvailable = 1 ORDER BY createdAt DESC")
    fun getAllProducts(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM forest_products WHERE category = :category AND isAvailable = 1")
    fun getProductsByCategory(category: String): Flow<List<ProductEntity>>

    @Query("SELECT * FROM forest_products WHERE id = :id")
    suspend fun getProductById(id: String): ProductEntity?

    @Query("SELECT * FROM forest_products WHERE isSynced = 0")
    suspend fun getUnsyncedProducts(): List<ProductEntity>

    @Query("SELECT * FROM forest_products WHERE cooperativeId = :coopId")
    fun getProductsByCooperative(coopId: String): Flow<List<ProductEntity>>

    @Query("UPDATE forest_products SET availableStock = availableStock - :qty WHERE id = :productId AND availableStock >= :qty")
    suspend fun decrementStock(productId: String, qty: Int): Int

    @Query("SELECT availableStock FROM forest_products WHERE id = :productId")
    suspend fun getAvailableStock(productId: String): Int?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: ProductEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(products: List<ProductEntity>)

    @Update
    suspend fun updateProduct(product: ProductEntity)

    @Query("UPDATE forest_products SET isSynced = 1 WHERE id = :id")
    suspend fun markSynced(id: String)

    @Delete
    suspend fun deleteProduct(product: ProductEntity)

    @Query("SELECT * FROM forest_products WHERE name LIKE '%' || :query || '%' OR nameKannada LIKE '%' || :query || '%'")
    fun searchProducts(query: String): Flow<List<ProductEntity>>
}

// ── Pre-Orders DAO ────────────────────────────────────────────────────────
@Dao
interface PreOrderDao {

    @Query("SELECT * FROM pre_orders ORDER BY createdAt DESC")
    fun getAllOrders(): Flow<List<PreOrderEntity>>

    @Query("SELECT * FROM pre_orders WHERE id = :orderId LIMIT 1")
    suspend fun getOrderById(orderId: String): PreOrderEntity?

    @Query("UPDATE pre_orders SET status = :status, rejectionReason = :reason WHERE id = :orderId")
    suspend fun rejectOrder(orderId: String, status: String, reason: String)

    @Query("SELECT * FROM pre_orders WHERE buyerId = :buyerId ORDER BY createdAt DESC")
    fun getOrdersByBuyer(buyerId: String): Flow<List<PreOrderEntity>>

    @Query("SELECT * FROM pre_orders WHERE productId = :productId")
    fun getOrdersByProduct(productId: String): Flow<List<PreOrderEntity>>

    @Query("SELECT * FROM pre_orders WHERE isSynced = 0")
    suspend fun getUnsyncedOrders(): List<PreOrderEntity>

    @Query("SELECT COALESCE(SUM(quantityOrdered), 0) FROM pre_orders WHERE productId = :productId AND status != 'CANCELLED'")
    suspend fun getTotalOrderedQuantity(productId: String): Int

    @Query("SELECT * FROM pre_orders WHERE cooperativeId = :coopId ORDER BY createdAt DESC")
    fun getOrdersByCooperative(coopId: String): Flow<List<PreOrderEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: PreOrderEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(orders: List<PreOrderEntity>)

    @Update
    suspend fun updateOrder(order: PreOrderEntity)

    @Query("UPDATE pre_orders SET status = :status WHERE id = :orderId")
    suspend fun updateOrderStatus(orderId: String, status: String)

    @Query("UPDATE pre_orders SET isSynced = 1 WHERE id = :id")
    suspend fun markSynced(id: String)
}

// ── Supply Log DAO ────────────────────────────────────────────────────────
@Dao
interface SupplyLogDao {

    @Query("SELECT * FROM supply_logs ORDER BY harvestDate DESC")
    fun getAllLogs(): Flow<List<SupplyLogEntity>>

    @Query("SELECT * FROM supply_logs WHERE productName = :productName AND quantitySupplied > 0 ORDER BY harvestDate ASC")
    suspend fun getLogsByProductNameOnce(productName: String): List<SupplyLogEntity>

    @Query("UPDATE supply_logs SET quantitySupplied = :newQty WHERE id = :logId")
    suspend fun updateQuantity(logId: String, newQty: Double)

    @Query("SELECT * FROM supply_logs")
    suspend fun getAllLogsOnce(): List<SupplyLogEntity>

    @Query("SELECT * FROM supply_logs WHERE productId = :productId ORDER BY harvestDate DESC")
    fun getLogsByProduct(productId: String): Flow<List<SupplyLogEntity>>

    @Query("SELECT * FROM supply_logs WHERE familyId = :familyId ORDER BY harvestDate DESC")
    fun getLogsByFamily(familyId: String): Flow<List<SupplyLogEntity>>

    @Query("SELECT * FROM supply_logs WHERE cooperativeId = :coopId ORDER BY harvestDate DESC")
    fun getLogsByCooperative(coopId: String): Flow<List<SupplyLogEntity>>

    @Query("SELECT * FROM supply_logs WHERE isSynced = 0")
    suspend fun getUnsyncedLogs(): List<SupplyLogEntity>

    @Query("SELECT COALESCE(SUM(totalPaid), 0.0) FROM supply_logs WHERE familyId = :familyId")
    suspend fun getTotalEarningsByFamily(familyId: String): Double

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: SupplyLogEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(logs: List<SupplyLogEntity>)

    @Update
    suspend fun updateLog(log: SupplyLogEntity)

    @Query("UPDATE supply_logs SET isSynced = 1 WHERE id = :id")
    suspend fun markSynced(id: String)

    @Query("UPDATE supply_logs SET paymentStatus = :status WHERE id = :logId")
    suspend fun updatePaymentStatus(logId: String, status: String)

    @Query("DELETE FROM supply_logs WHERE id = :logId")
    suspend fun deleteLogById(logId: String)
}

// ── Tribal Family DAO ─────────────────────────────────────────────────────
@Dao
interface TribalFamilyDao {

    @Query("SELECT * FROM tribal_families WHERE cooperativeId = :coopId")
    fun getFamiliesByCooperative(coopId: String): Flow<List<TribalFamilyEntity>>

    @Query("SELECT * FROM tribal_families WHERE id = :id")
    suspend fun getFamilyById(id: String): TribalFamilyEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFamily(family: TribalFamilyEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(families: List<TribalFamilyEntity>)

    @Update
    suspend fun updateFamily(family: TribalFamilyEntity)
}

// ── MSP DAO ───────────────────────────────────────────────────────────────
@Dao
interface MspInfoDao {

    @Query("SELECT * FROM msp_info ORDER BY productName ASC")
    fun getAllMspInfo(): Flow<List<MspInfoEntity>>

    @Query("SELECT * FROM msp_info WHERE category = :category")
    fun getMspByCategory(category: String): Flow<List<MspInfoEntity>>

    @Query("SELECT * FROM msp_info WHERE productName LIKE '%' || :query || '%'")
    fun searchMsp(query: String): Flow<List<MspInfoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(mspList: List<MspInfoEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(msp: MspInfoEntity)
}
