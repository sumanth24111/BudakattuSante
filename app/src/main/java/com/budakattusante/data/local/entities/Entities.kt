package com.budakattusante.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "forest_products")
data class ProductEntity(
    @PrimaryKey val id: String,
    val name: String,
    val nameKannada: String,
    val description: String,
    val descriptionAudioUrl: String,
    val category: String,
    val imageUrls: String,              // JSON array stored as string
    val pricePerUnit: Double,
    val unit: String,
    val mspPrice: Double,
    val availableStock: Int,
    val maxPreOrderStock: Int,
    val season: String,
    val harvestMonth: String,
    val cooperativeId: String,
    val isAvailable: Boolean,
    val isSynced: Boolean,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "pre_orders")
data class PreOrderEntity(
    @PrimaryKey val id: String,
    val productId: String,
    val productName: String,
    val buyerId: String,
    val buyerName: String,
    val buyerPhone: String,
    val buyerAddress: String,
    val quantityOrdered: Int,
    val pricePerUnit: Double,
    val totalAmount: Double,
    val status: String,
    val isSynced: Boolean,
    val createdAt: Long = System.currentTimeMillis(),
    val expectedDelivery: Long? = null,
    val cooperativeId: String,
    val rejectionReason: String = ""
)

@Entity(tableName = "supply_logs")
data class SupplyLogEntity(
    @PrimaryKey val id: String,
    val productId: String,
    val productName: String,
    val familyId: String,
    val familyName: String,
    val familyVillage: String,
    val quantitySupplied: Double,
    val unit: String,
    val pricePerUnit: Double,
    val totalPaid: Double,
    val paymentStatus: String,
    val batchNumber: String,
    val harvestDate: Long,
    val cooperativeId: String,
    val isSynced: Boolean,
    val notes: String
)

@Entity(tableName = "tribal_families")
data class TribalFamilyEntity(
    @PrimaryKey val id: String,
    val name: String,
    val headName: String,
    val village: String,
    val phone: String,
    val cooperativeId: String,
    val totalEarnings: Double,
    val supplyCount: Int
)

@Entity(tableName = "msp_info")
data class MspInfoEntity(
    @PrimaryKey val id: String,
    val productName: String,
    val category: String,
    val mspPrice: Double,
    val unit: String,
    val effectiveYear: String,
    val state: String,
    val issuedBy: String
)
