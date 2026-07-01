package com.lolaspeak.lolaspeak.modules.practice.services

import android.animation.Animator
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import com.airbnb.lottie.LottieAnimationView
import com.lolaspeak.lolaspeak.networking.SimpleFileDownloader
import java.io.File
import java.io.FileOutputStream
import rm.com.audiowave.AudioWaveView

class AudioService(
    tracksByIndex: Map<Int, String>,
    private val playInTitle: LottieAnimationView,
    private val callback: AudioServiceInput.Callback,
) : AudioServiceInput {

    private val tracks = mutableMapOf<Int, ByteArray>()
    private var mediaPlayer: MediaPlayer? = null
    private val audioProgressUpdateHandler = Handler(Looper.getMainLooper())
    private lateinit var audioProgressUpdateRunnable: Runnable

    init {
        audioProgressUpdateRunnable = Runnable {
            mediaPlayer?.let { player ->
                callback.onProgress(player.currentPosition, player.duration)
            }
            audioProgressUpdateHandler.postDelayed(audioProgressUpdateRunnable, PROGRESS_UPDATE_INTERVAL_MS)
        }
        playInTitle.setAnimation("playback_static.json")
        playInTitle.repeatMode = 1
        playInTitle.repeatCount = -1
        playInTitle.playAnimation()
        playInTitle.addAnimatorListener(object : Animator.AnimatorListener {
            override fun onAnimationStart(animation: Animator) = Unit

            override fun onAnimationEnd(animation: Animator) = Unit

            override fun onAnimationCancel(animation: Animator) = Unit

            override fun onAnimationRepeat(animation: Animator) {
                if (mediaPlayer?.isPlaying != true) {
                    playInTitle.setAnimation("playback_static.json")
                    playInTitle.playAnimation()
                }
            }
        })
        tracksByIndex.forEach { (index, url) ->
            Thread {
                try {
                    tracks[index] = SimpleFileDownloader.getBytesFromUrl(url)
                } catch (_: Exception) {
                }
            }.start()
        }
    }

    override fun play(trackIndex: Int) {
        val trackData = tracks[trackIndex] ?: return
        if (mediaPlayer == null) {
            prepareAudio(trackData)
        }
        mediaPlayer?.start()
        playInTitle.setAnimation("playback_dynamic.json")
        playInTitle.playAnimation()
        audioProgressUpdateHandler.post(audioProgressUpdateRunnable)
    }

    override fun pause() {
        audioProgressUpdateHandler.removeCallbacks(audioProgressUpdateRunnable)
        playInTitle.pauseAnimation()
        mediaPlayer?.pause()
    }

    override fun stop() {
        audioProgressUpdateHandler.removeCallbacks(audioProgressUpdateRunnable)
        mediaPlayer?.let { player ->
            player.stop()
            player.reset()
            player.release()
        }
        mediaPlayer = null
        playInTitle.pauseAnimation()
        playInTitle.setAnimation("playback_static.json")
    }

    override fun isPlaying(): Boolean = mediaPlayer?.isPlaying == true

    override fun drawWave(audioWaveView: AudioWaveView, trackIndex: Int) {
        tracks[trackIndex]?.let { audioWaveView.setRawData(it) }
    }

    override fun seekToPercent(percent: Float) {
        mediaPlayer?.seekTo((mediaPlayer!!.duration * percent).toInt() / 100)
    }

    private fun prepareAudio(trackData: ByteArray) {
        try {
            val tempFile = File.createTempFile("segment", "mp3")
            tempFile.deleteOnExit()
            FileOutputStream(tempFile).use { it.write(trackData) }
            mediaPlayer = MediaPlayer().apply {
                setOnCompletionListener { player ->
                    player.seekTo(0)
                    callback.onCompleted()
                }
                setDataSource(tempFile.absolutePath)
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build(),
                )
                prepare()
            }
        } catch (_: Exception) {
        }
    }

    private companion object {
        private const val PROGRESS_UPDATE_INTERVAL_MS = 40L
    }
}
