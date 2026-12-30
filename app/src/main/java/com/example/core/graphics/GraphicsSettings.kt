package com.example.core.graphics

/**
 * Graphics Settings module.
 * Full interactive graphics controls are scheduled for Day 7.
 */
enum class GraphicsPreset(val displayName: String) {
    LOW("LOW"),
    MEDIUM("MEDIUM"),
    HIGH("HIGH"),
    ULTRA("ULTRA")
}

data class GraphicsSettingsState(
    val activePreset: GraphicsPreset = GraphicsPreset.HIGH,
    val targetFps: Int = 60,
    val dynamicShadowsEnabled: Boolean = true,
    val particleQualityLabel: String = "HIGH",
    val bloomLightingEnabled: Boolean = true,
    val antiAliasingLabel: String = "MSAA 2X",
    val controlsReadyMilestoneDay: Int = 7
)

interface GraphicsSettingsController {
    fun getSnapshot(): GraphicsSettingsState
}

class DefaultGraphicsSettingsController : GraphicsSettingsController {
    override fun getSnapshot(): GraphicsSettingsState = GraphicsSettingsState()
}
