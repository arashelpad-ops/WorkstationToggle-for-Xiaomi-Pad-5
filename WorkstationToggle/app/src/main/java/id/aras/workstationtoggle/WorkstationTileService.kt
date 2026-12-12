package id.aras.workstationtoggle

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

class WorkstationTileService : TileService() {
    override fun onStartListening() {
        super.onStartListening()
        refreshTile()
    }

    override fun onClick() {
        super.onClick()
        val currentlyOn = readMode()
        val target = if (currentlyOn) 0 else 1
        val command = "settings put system miui_dkt_mode $target"
        val success = runAsRoot(command)
        if (success) {
            qsTile?.state = if (target == 1) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
            qsTile?.label = if (target == 1) "Workstation ON" else "Workstation OFF"
            qsTile?.updateTile()
        } else {
            refreshTile()
        }
    }

    private fun readMode(): Boolean {
        return try {
            val process = Runtime.getRuntime().exec(arrayOf("su", "-c", "settings get system miui_dkt_mode"))
            val value = process.inputStream.bufferedReader().use { it.readText().trim() }
            process.waitFor()
            value == "1"
        } catch (_: Exception) { false }
    }

    private fun runAsRoot(command: String): Boolean {
        return try {
            val process = Runtime.getRuntime().exec(arrayOf("su", "-c", command))
            val exitCode = process.waitFor()
            exitCode == 0
        } catch (_: Exception) { false }
    }

    private fun refreshTile() {
        val on = readMode()
        qsTile?.state = if (on) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        qsTile?.label = if (on) "Workstation ON" else "Workstation OFF"
        qsTile?.updateTile()
    }
}
