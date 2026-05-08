package com.example.kashtakala.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class Category { BEDROOM, LIVING_ROOM, KITCHEN, OFFICE, DINING }

@Entity(tableName = "designs")
data class DesignItem(
    @PrimaryKey val id: String,
    val title: String,
    val category: Category,
    val imageUrl: String,
    val styleTag: String? = null,
    val isFavorite: Boolean = false,
    val viewCount: Int = 0
)

@Entity(tableName = "estimations")
data class EstimationEntity(
    @PrimaryKey val id: String,
    val furnitureType: String,
    val length: Double,
    val width: Double,
    val height: Double,
    val unit: String,
    val woodType: String,
    val surfaceArea: Double,
    val volume: Double,
    val wastageBuffer: Double,
    val totalWood: Double,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quotes")
data class QuoteEntity(
    @PrimaryKey val id: String,
    val estimationId: String?,
    val furnitureType: String,
    val materialCost: Double,
    val laborRate: Double,
    val laborDays: Int,
    val profitMargin: Double,
    val totalCost: Double,
    val status: String, // DRAFT, SENT, ACCEPTED, REVISED
    val carpenterName: String,
    val shopName: String,
    val phoneNumber: String,
    val narrative: String,
    val createdAt: Long = System.currentTimeMillis(),
    val version: Int = 1
)

@Entity(tableName = "portfolio")
data class PortfolioItem(
    @PrimaryKey val id: String,
    val title: String,
    val beforePhotoPath: String?,
    val afterPhotoPath: String,
    val materialUsed: String,
    val completionDays: Int,
    val costRange: String,
    val caption: String,
    val testimonial: String? = null,
    val viewCount: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)
