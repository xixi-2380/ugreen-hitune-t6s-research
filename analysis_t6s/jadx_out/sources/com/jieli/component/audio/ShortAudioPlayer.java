package com.jieli.component.audio;

import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import com.jieli.component.Logcat;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ShortAudioPlayer {
    private static volatile ShortAudioPlayer mInstance;
    private final String TAG = "ShortAudioPlayer";
    private final MediaPlayer mediaPlayer;

    private ShortAudioPlayer() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.mediaPlayer = mediaPlayer;
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.jieli.component.audio.ShortAudioPlayer.1
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer2) {
                Logcat.e("ShortAudioPlayer", "---------------------mOnPreparedListener------------------");
                mediaPlayer2.start();
            }
        });
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.jieli.component.audio.ShortAudioPlayer.2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer2) {
            }
        });
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.jieli.component.audio.ShortAudioPlayer.3
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer2, int i3, int i10) {
                Logcat.e("ShortAudioPlayer", "---------------------mOnErrorListener------------------");
                return false;
            }
        });
    }

    public static ShortAudioPlayer getInstance() {
        if (mInstance == null) {
            synchronized (ShortAudioPlayer.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new ShortAudioPlayer();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    public void pause() {
        this.mediaPlayer.pause();
    }

    public void play(String str) {
        try {
            this.mediaPlayer.reset();
            this.mediaPlayer.setDataSource(str);
            this.mediaPlayer.prepareAsync();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public void stop() {
        this.mediaPlayer.stop();
    }

    public void play(AssetFileDescriptor assetFileDescriptor) {
        try {
            this.mediaPlayer.reset();
            this.mediaPlayer.setDataSource(assetFileDescriptor);
            this.mediaPlayer.prepareAsync();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public void play() {
        this.mediaPlayer.start();
    }
}
