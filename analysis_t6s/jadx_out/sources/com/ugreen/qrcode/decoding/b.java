package com.ugreen.qrcode.decoding;

import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.preference.PreferenceManager;
import android.util.Log;
import com.ugreen.iot.R;
import com.ugreen.qrcode.CaptureActivity;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements MediaPlayer.OnErrorListener, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CaptureActivity f29401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaPlayer f29402b = null;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29403d;

    public b(CaptureActivity captureActivity) {
        this.f29401a = captureActivity;
        c();
    }

    public final MediaPlayer a(CaptureActivity captureActivity) {
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = captureActivity.getResources().openRawResourceFd(R.raw.beep);
            try {
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                mediaPlayer.setOnErrorListener(this);
                mediaPlayer.setAudioStreamType(3);
                mediaPlayer.setLooping(false);
                mediaPlayer.setVolume(0.1f, 0.1f);
                mediaPlayer.prepare();
                assetFileDescriptorOpenRawResourceFd.close();
                return mediaPlayer;
            } catch (Throwable th) {
                if (assetFileDescriptorOpenRawResourceFd == null) {
                    throw th;
                }
                try {
                    assetFileDescriptorOpenRawResourceFd.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (IOException e10) {
            Log.w("b", e10);
            mediaPlayer.release();
            return null;
        }
    }

    public final synchronized void c() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f29401a);
        CaptureActivity captureActivity = this.f29401a;
        boolean z10 = defaultSharedPreferences.getBoolean("preferences_play_beep", true);
        if (z10 && ((AudioManager) captureActivity.getSystemService("audio")).getRingerMode() != 2) {
            z10 = false;
        }
        this.c = z10;
        this.f29403d = defaultSharedPreferences.getBoolean("preferences_vibrate", false);
        if (this.c && this.f29402b == null) {
            this.f29401a.setVolumeControlStream(3);
            this.f29402b = a(this.f29401a);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        MediaPlayer mediaPlayer = this.f29402b;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.f29402b = null;
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final synchronized boolean onError(MediaPlayer mediaPlayer, int i3, int i10) {
        try {
            if (i3 == 100) {
                this.f29401a.finish();
            } else {
                close();
                c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }
}
