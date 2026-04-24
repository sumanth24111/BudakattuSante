package com.budakattusante.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.budakattusante.data.local.dao.*
import com.budakattusante.data.local.entities.*

@Database(
    entities = [
        ProductEntity::class,
        PreOrderEntity::class,
        SupplyLogEntity::class,
        TribalFamilyEntity::class,
        MspInfoEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class BudakattuDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun preOrderDao(): PreOrderDao
    abstract fun supplyLogDao(): SupplyLogDao
    abstract fun tribalFamilyDao(): TribalFamilyDao
    abstract fun mspInfoDao(): MspInfoDao

    companion object {
        const val DATABASE_NAME = "budakattusante_db"
    }
}
