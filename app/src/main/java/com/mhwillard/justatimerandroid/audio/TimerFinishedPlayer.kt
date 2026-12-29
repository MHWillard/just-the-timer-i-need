package com.mhwillard.justatimerandroid.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import com.mhwillard.justatimerandroid.R

class TimerFinishedPlayer(
    private val context: Context,
) {
    fun play() {
        val player = MediaPlayer.create(context, R.raw.timer_finished) ?: return
        player.setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_NOTIFICATION_EVENT)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build(),
        )
        player.setVolume(GENTLE_VOLUME, GENTLE_VOLUME)
        player.setOnCompletionListener(MediaPlayer::release)
        player.setOnErrorListener { failedPlayer, _, _ ->
            failedPlayer.release()
            true
        }

        runCatching(player::start)
            .onFailure { player.release() }
    }

    private companion object {
        const val GENTLE_VOLUME = 0.60f
    }
}
