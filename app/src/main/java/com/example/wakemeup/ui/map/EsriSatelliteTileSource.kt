package com.example.wakemeup.ui.map

import org.osmdroid.tileprovider.tilesource.OnlineTileSourceBase
import org.osmdroid.util.MapTileIndex

/**
 * Satellite imagery from Esri World Imagery (no Google services required).
 * Esri serves tiles as /{z}/{y}/{x}.jpg, so the X and Y are swapped relative
 * to osmdroid's default /{z}/{x}/{y} layout.
 */
class EsriSatelliteTileSource : OnlineTileSourceBase(
    "Esri World Imagery",
    0,
    19,
    256,
    ".jpg",
    arrayOf("https://server.arcgisonline.com/ArcGIS/rest/services/World_Imagery/MapServer/tile/")
) {
    override fun getTileURLString(pTileIndex: Long): String {
        val zoom = MapTileIndex.getZoom(pTileIndex)
        val x = MapTileIndex.getX(pTileIndex)
        val y = MapTileIndex.getY(pTileIndex)
        return baseUrl + "$zoom/$y/$x.jpg"
    }
}
