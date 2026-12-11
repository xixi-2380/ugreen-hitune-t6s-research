package com.google.android.exoplayer2.audio;

import D0.c;
import com.google.android.exoplayer2.C1155y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class AudioSink$WriteException extends Exception {
    public final int errorCode;
    public final C1155y format;
    public final boolean isRecoverable;

    public AudioSink$WriteException(int i3, C1155y c1155y, boolean z10) {
        super(c.i(36, i3, "AudioTrack write failed: "));
        this.isRecoverable = z10;
        this.errorCode = i3;
        this.format = c1155y;
    }
}
