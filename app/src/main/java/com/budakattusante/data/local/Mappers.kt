package com.budakattusante.data.local

import com.budakattusante.data.local.entities.*
import com.budakattusante.domain.model.*
import java.util.Date

fun ProductEntity.toDomain(): ForestProduct = ForestProduct(
    id = id,
    name = name,
    nameKannada = nameKannada,
    description = description,
    descriptionAudioUrl = descriptionAudioUrl,
    category = try { ProductCategory.valueOf(category) } catch (e: Exception) { ProductCategory.FOREST_PRODUCE },
    imageUrls = imageUrls.split(",").filter { it.isNotBlank() },
    pricePerUnit = pricePerUnit,
    unit = unit,
    mspPrice = mspPrice,
    availableStock = availableStock,
    maxPreOrderStock = maxPreOrderStock,
    season = season,
    harvestMonth = harvestMonth,
    cooperativeId = cooperativeId,
    isAvailable = isAvailable,
    isSynced = isSynced,
    createdAt = Date(createdAt)
)

fun ForestProduct.toEntity(): ProductEntity = ProductEntity(
    id = id,
    name = name,
    nameKannada = nameKannada,
    description = description,
    descriptionAudioUrl = descriptionAudioUrl,
    category = category.name,
    imageUrls = imageUrls.joinToString(","),
    pricePerUnit = pricePerUnit,
    unit = unit,
    mspPrice = mspPrice,
    availableStock = availableStock,
    maxPreOrderStock = maxPreOrderStock,
    season = season,
    harvestMonth = harvestMonth,
    cooperativeId = cooperativeId,
    isAvailable = isAvailable,
    isSynced = isSynced,
    createdAt = createdAt.time
)

fun PreOrderEntity.toDomain(): PreOrder = PreOrder(
    id = id,
    productId = productId,
    productName = productName,
    buyerId = buyerId,
    buyerName = buyerName,
    buyerPhone = buyerPhone,
    buyerAddress = buyerAddress,
    quantityOrdered = quantityOrdered,
    pricePerUnit = pricePerUnit,
    totalAmount = totalAmount,
    status = try { OrderStatus.valueOf(status) } catch (e: Exception) { OrderStatus.PENDING },
    isSynced = isSynced,
    createdAt = Date(createdAt),
    expectedDelivery = expectedDelivery?.let { Date(it) },
    cooperativeId = cooperativeId,
    rejectionReason = rejectionReason,
)

fun PreOrder.toEntity(): PreOrderEntity = PreOrderEntity(
    id = id,
    productId = productId,
    productName = productName,
    buyerId = buyerId,
    buyerName = buyerName,
    buyerPhone = buyerPhone,
    buyerAddress = buyerAddress,
    quantityOrdered = quantityOrdered,
    pricePerUnit = pricePerUnit,
    totalAmount = totalAmount,
    status = status.name,
    isSynced = isSynced,
    createdAt = createdAt.time,
    expectedDelivery = expectedDelivery?.time,
    cooperativeId = cooperativeId,
    rejectionReason = rejectionReason,
)

fun SupplyLogEntity.toDomain(): SupplyLog = SupplyLog(
    id = id,
    productId = productId,
    productName = productName,
    familyId = familyId,
    familyName = familyName,
    familyVillage = familyVillage,
    quantitySupplied = quantitySupplied,
    unit = unit,
    pricePerUnit = pricePerUnit,
    totalPaid = totalPaid,
    paymentStatus = try { PaymentStatus.valueOf(paymentStatus) } catch (e: Exception) { PaymentStatus.PENDING },
    batchNumber = batchNumber,
    harvestDate = Date(harvestDate),
    cooperativeId = cooperativeId,
    isSynced = isSynced,
    notes = notes
)

fun SupplyLog.toEntity(): SupplyLogEntity = SupplyLogEntity(
    id = id,
    productId = productId,
    productName = productName,
    familyId = familyId,
    familyName = familyName,
    familyVillage = familyVillage,
    quantitySupplied = quantitySupplied,
    unit = unit,
    pricePerUnit = pricePerUnit,
    totalPaid = totalPaid,
    paymentStatus = paymentStatus.name,
    batchNumber = batchNumber,
    harvestDate = harvestDate.time,
    cooperativeId = cooperativeId,
    isSynced = isSynced,
    notes = notes
)

fun TribalFamilyEntity.toDomain(): TribalFamily = TribalFamily(
    id = id, name = name, headName = headName,
    village = village, phone = phone,
    cooperativeId = cooperativeId,
    totalEarnings = totalEarnings, supplyCount = supplyCount
)

fun MspInfoEntity.toDomain(): MspInfo = MspInfo(
    id = id, productName = productName, category = category,
    mspPrice = mspPrice, unit = unit, effectiveYear = effectiveYear,
    state = state, issuedBy = issuedBy
)
