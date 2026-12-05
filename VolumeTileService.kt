package com.example.volumetile

import android.media.AudioManager
import android.service.quicksettings.TileService

class VolumeTileService : TileService() {

    override fun onClick() {
        super.onClick()

        val audioManager =
            getSystemService(AUDIO_SERVICE) as AudioManager

        audioManager.adjustVolume(
            AudioManager.ADJUST_SAME,
            AudioManager.FLAG_SHOW_UI
        )
    }
}