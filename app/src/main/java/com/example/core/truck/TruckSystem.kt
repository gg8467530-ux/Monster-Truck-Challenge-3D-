package com.example.core.truck

import androidx.annotation.DrawableRes
import com.example.R

/**
 * Scalable Truck System module.
 * Day 1 provides metadata and showcase entries; full 3D mesh/physics rigs attach in future milestones.
 */
data class TruckSpec(
    val id: String,
    val name: String,
    val classLabel: String,
    val horsepower: Int,
    val powerRating: Float,
    val suspensionRating: Float,
    val gripRating: Float,
    val nitroRating: Float,
    val unlocked: Boolean,
    val accentHexLabel: String,
    @param:DrawableRes val previewRes: Int,
    val description: String
)

interface TruckRepository {
    fun getCatalog(): List<TruckSpec>
    fun getTruckById(id: String): TruckSpec
}

class DefaultTruckRepository : TruckRepository {
    private val catalog = listOf(
        TruckSpec(
            id = "terminus",
            name = "TERMINUS",
            classLabel = "PRO STADIUM",
            horsepower = 1850,
            powerRating = 0.88f,
            suspensionRating = 0.84f,
            gripRating = 0.82f,
            nitroRating = 0.79f,
            unlocked = true,
            accentHexLabel = "IGNITION ORANGE",
            previewRes = R.drawable.img_monster_truck_hero_1798620608459,
            description = "Signature twin-turbo stadium beast built for high-angle dirt jumps and heavy landings."
        ),
        TruckSpec(
            id = "volt_crusher",
            name = "VOLT CRUSHER",
            classLabel = "ELECTRIC HYBRID",
            horsepower = 2050,
            powerRating = 0.94f,
            suspensionRating = 0.78f,
            gripRating = 0.90f,
            nitroRating = 0.92f,
            unlocked = false,
            accentHexLabel = "ELECTRIC BLUE",
            previewRes = R.drawable.img_loading_banner_1798620609869,
            description = "Instant-torque chassis concept scheduled for unlock in Career Series."
        ),
        TruckSpec(
            id = "apex_titan",
            name = "APEX TITAN",
            classLabel = "HEAVY FREESTYLE",
            horsepower = 1920,
            powerRating = 0.85f,
            suspensionRating = 0.95f,
            gripRating = 0.80f,
            nitroRating = 0.83f,
            unlocked = false,
            accentHexLabel = "CHAMPIONSHIP YELLOW",
            previewRes = R.drawable.img_monster_truck_hero_1798620608459,
            description = "Reinforced roll-cage chassis engineered for massive freestyle rotations."
        )
    )

    override fun getCatalog(): List<TruckSpec> = catalog

    override fun getTruckById(id: String): TruckSpec =
        catalog.firstOrNull { it.id == id } ?: catalog.first()
}
