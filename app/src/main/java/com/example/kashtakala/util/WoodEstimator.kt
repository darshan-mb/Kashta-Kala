package com.example.kashtakala.util

import kotlin.math.PI

enum class UnitType { FEET, INCHES, CM }
enum class WoodType(val pricePerSqFt: Double, val wastage: Double) {
    TEAK(85.0, 0.10),
    PLYWOOD(35.0, 0.12),
    MDF(28.0, 0.08),
    ROSEWOOD(110.0, 0.10),
    SHEESHAM(75.0, 0.12)
}

enum class FurnitureType {
    WARDROBE, BED, DINING_TABLE, SOFA_FRAME, CABINET, BOOKSHELF, TV_UNIT, STUDY_TABLE, CIRCULAR_TABLE, L_SHAPED_CABINET
}

data class Dimensions(val length: Double, val width: Double, val height: Double, val unit: UnitType)
data class EstimationResult(
    val surfaceArea: Double,
    val volume: Double,
    val wastageBuffer: Double,
    val totalWoodNeeded: Double,
    val estimatedCost: Double
)

object WoodEstimator {

    fun calculate(
        type: FurnitureType,
        dims: Dimensions,
        wood: WoodType,
        numShelves: Int = 0
    ): EstimationResult {
        // Convert all to feet
        val l = toFeet(dims.length, dims.unit)
        val w = toFeet(dims.width, dims.unit)
        val h = toFeet(dims.height, dims.unit)

        val baseArea = when (type) {
            FurnitureType.WARDROBE -> 2 * (l * h + w * h) + (l * w)
            FurnitureType.BED -> (l * h) + 2 * (l * w + w * h) + (0.6 * l * w)
            FurnitureType.DINING_TABLE -> (l * w) + 4 * (0.25 * 0.25 * h * 4)
            FurnitureType.CABINET, FurnitureType.BOOKSHELF -> 2 * (l * h + w * h) + (l * w) + (numShelves * l * w)
            FurnitureType.CIRCULAR_TABLE -> (PI * (l / 2) * (l / 2)) + (4 * 0.25 * h)
            FurnitureType.L_SHAPED_CABINET -> {
                val box1 = 2 * (l * h + w * h) + (l * w)
                val box2 = 2 * (w * h + w * h) + (w * w) // Simplified
                box1 + box2 - (w * h) // Shared wall
            }
            else -> 2 * (l * h + w * h) + (l * w)
        }

        val volume = l * w * h
        val complexShapeBuffer = if (type == FurnitureType.CIRCULAR_TABLE || type == FurnitureType.L_SHAPED_CABINET) 0.03 else 0.0
        val totalWastage = wood.wastage + complexShapeBuffer
        val wastageBuffer = baseArea * totalWastage
        val totalWoodNeeded = baseArea + wastageBuffer
        val estimatedCost = totalWoodNeeded * wood.pricePerSqFt

        return EstimationResult(baseArea, volume, wastageBuffer, totalWoodNeeded, estimatedCost)
    }

    private fun toFeet(value: Double, unit: UnitType): Double {
        return when (unit) {
            UnitType.FEET -> value
            UnitType.INCHES -> value / 12.0
            UnitType.CM -> value / 30.48
        }
    }
}
