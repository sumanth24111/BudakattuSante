package com.budakattusante.di

import android.content.Context
import androidx.room.Room
import com.budakattusante.data.local.BudakattuDatabase
import com.budakattusante.data.local.dao.*
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): BudakattuDatabase =
        Room.databaseBuilder(
            context,
            BudakattuDatabase::class.java,
            BudakattuDatabase.DATABASE_NAME
        )
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideProductDao(db: BudakattuDatabase): ProductDao = db.productDao()
    @Provides fun providePreOrderDao(db: BudakattuDatabase): PreOrderDao = db.preOrderDao()
    @Provides fun provideSupplyLogDao(db: BudakattuDatabase): SupplyLogDao = db.supplyLogDao()
    @Provides fun provideTribalFamilyDao(db: BudakattuDatabase): TribalFamilyDao = db.tribalFamilyDao()
    @Provides fun provideMspInfoDao(db: BudakattuDatabase): MspInfoDao = db.mspInfoDao()

    @Provides
    @Singleton
    fun provideFirestore(): FirebaseFirestore = Firebase.firestore

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = Firebase.auth
}
