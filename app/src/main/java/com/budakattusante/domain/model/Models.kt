package com.budakattusante.domain.model

import java.util.Date

// ── Core domain models (UI / business layer) ─────────────────────────────

data class ForestProduct(
    val id: String = "",
    val name: String = "",
    val nameKannada: String = "",       // Localisation
    val description: String = "",
    val descriptionAudioUrl: String = "", // Audio for semi-literate users
    val category: ProductCategory = ProductCategory.FOREST_PRODUCE,
    val imageUrls: List<String> = emptyList(),
    val pricePerUnit: Double = 0.0,
    val unit: String = "kg",            // kg, litre, piece, bundle
    val mspPrice: Double = 0.0,         // Govt Minimum Support Price
    val availableStock: Int = 0,
    val maxPreOrderStock: Int = 0,
    val season: String = "",
    val harvestMonth: String = "",
    val cooperativeId: String = "",
    val isAvailable: Boolean = true,
    val isSynced: Boolean = true,
    val createdAt: Date = Date()
)

enum class ProductCategory(val displayName: String, val emoji: String) {
    WILD_HONEY("Wild Honey", "🍯"),
    BAMBOO_CRAFTS("Bamboo Crafts", "🎋"),
    HERBAL_OILS("Herbal Oils", "🌿"),
    FOREST_FRUITS("Forest Fruits", "🍈"),
    MEDICINAL_HERBS("Medicinal Herbs", "🌱"),
    FOREST_PRODUCE("Forest Produce", "🌾"),
    TRIBAL_CRAFTS("Tribal Crafts", "🏺"),
    SPICES("Forest Spices", "🌶️")
}

data class PreOrder(
    val id: String = "",
    val productId: String = "",
    val productName: String = "",
    val buyerId: String = "",
    val buyerName: String = "",
    val buyerPhone: String = "",
    val buyerAddress: String = "",
    val quantityOrdered: Int = 0,
    val pricePerUnit: Double = 0.0,
    val totalAmount: Double = 0.0,
    val status: OrderStatus = OrderStatus.PENDING,
    val isSynced: Boolean = true,
    val createdAt: Date = Date(),
    val expectedDelivery: Date? = null,
    val cooperativeId: String = "",
    val maxStock: Int = 999,
    val unit: String = "kg",
    val rejectionReason: String = ""
)

enum class OrderStatus(val displayName: String, val color: Long) {
    PENDING("Pending", 0xFFE07B39),
    CONFIRMED("Confirmed", 0xFF2D6A4F),
    HARVESTING("Harvesting", 0xFF74C69D),
    DISPATCHED("Dispatched", 0xFFD4A017),
    DELIVERED("Delivered", 0xFF40916C),
    CANCELLED("Cancelled", 0xFFC1440E),
    REJECTED("Rejected", 0xFFC1440E)
}

data class SupplyLog(
    val id: String = "",
    val productId: String = "",
    val productName: String = "",
    val familyId: String = "",
    val familyName: String = "",
    val familyVillage: String = "",
    val quantitySupplied: Double = 0.0,
    val unit: String = "kg",
    val pricePerUnit: Double = 0.0,
    val totalPaid: Double = 0.0,
    val paymentStatus: PaymentStatus = PaymentStatus.PENDING,
    val batchNumber: String = "",
    val harvestDate: Date = Date(),
    val cooperativeId: String = "",
    val isSynced: Boolean = true,
    val notes: String = ""
)

enum class PaymentStatus(val displayName: String) {
    PENDING("Payment Pending"),
    PAID("Paid"),
    PARTIAL("Partially Paid")
}

data class TribalFamily(
    val id: String = "",
    val name: String = "",
    val headName: String = "",
    val village: String = "",
    val phone: String = "",
    val cooperativeId: String = "",
    val totalEarnings: Double = 0.0,
    val supplyCount: Int = 0
)

data class Cooperative(
    val id: String = "",
    val name: String = "",
    val district: String = "",
    val state: String = "",
    val leaderId: String = "",
    val leaderName: String = "",
    val memberCount: Int = 0,
    val isVerified: Boolean = false
)

data class MspInfo(
    val id: String = "",
    val productName: String = "",
    val category: String = "",
    val mspPrice: Double = 0.0,
    val unit: String = "",
    val effectiveYear: String = "",
    val state: String = "Karnataka",
    val issuedBy: String = "TRIFED"
)
