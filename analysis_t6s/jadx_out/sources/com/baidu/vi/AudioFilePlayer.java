package com.baidu.vi;

import android.media.MediaPlayer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AudioFilePlayer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaPlayer f19163a = new MediaPlayer();

    private AudioFilePlayer() {
    }

    private native boolean onErrorOccured(long j, int i3);

    private native void onPlayCompleted(long j);
}
