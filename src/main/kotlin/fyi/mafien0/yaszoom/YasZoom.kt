package fyi.mafien0.yaszoom

import com.mojang.blaze3d.platform.InputConstants
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper
import net.minecraft.client.KeyMapping
import net.minecraft.client.Minecraft
import net.minecraft.resources.Identifier

object YasZoom : ClientModInitializer {
    val mc: Minecraft get() = Minecraft.getInstance()

    const val ZOOM_LEVEL = 0.3f
    const val SENSITIVITY_MODIFIER = 0.3f
    var currentlyZooming = false
    var originalSensitivity: Double = 0.0

    // Keybind
    val category: KeyMapping.Category = KeyMapping.Category.register(
        Identifier.fromNamespaceAndPath("yaszoom", "category")
    )
    val zoomKey = KeyMapping(
        "yaszoom.key.zoom", InputConstants.Type.KEYBOARD, InputConstants.KEY_C, category
    )

    override fun onInitializeClient() {
        KeyMappingHelper.registerKeyMapping(zoomKey)
    }

    fun isKeyPressed(): Boolean = zoomKey.isDown

    fun zoomStarting(): Boolean = isKeyPressed() && !currentlyZooming
    fun zoomStopping(): Boolean = !isKeyPressed() && currentlyZooming
    fun zoomStarted() { currentlyZooming = true }
    fun zoomStopped() { currentlyZooming = false }

    fun lowerSensitivity() {
        originalSensitivity = mc.options.sensitivity().get()
        mc.options.sensitivity().set(originalSensitivity * SENSITIVITY_MODIFIER)
    }

    fun restoreSensitivity() {
        mc.options.sensitivity().set(originalSensitivity)
    }

    fun manageSensitivity() {
        if (zoomStarting()) {
            zoomStarted()
            lowerSensitivity()
        }
        if (zoomStopping()) {
            zoomStopped()
            restoreSensitivity()
        }
    }
}
