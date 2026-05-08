package com.example.kashtakala.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.kashtakala.data.local.dao.*
import com.example.kashtakala.data.local.entity.*

@Database(
    entities = [DesignItem::class, EstimationEntity::class, QuoteEntity::class, PortfolioItem::class],
    version = 1,
    exportSchema = false
)
abstract class KashtaKalaDatabase : RoomDatabase() {
    abstract fun designDao(): DesignDao
    abstract fun estimationDao(): EstimationDao
    abstract fun quoteDao(): QuoteDao
    abstract fun portfolioDao(): PortfolioDao
}
