package com.google.android.exoplayer2.audio;

import androidx.appcompat.widget.d1;
import com.google.android.exoplayer2.C1155y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class AudioSink$InitializationException extends Exception {
    public final int audioTrackState;
    public final C1155y format;
    public final boolean isRecoverable;

    public AudioSink$InitializationException(int i3, int i10, int i11, int i12, C1155y c1155y, boolean z10, Exception exc) {
        String str = z10 ? " (recoverable)" : "";
        StringBuilder sb2 = new StringBuilder(str.length() + 80);
        sb2.append("AudioTrack init failed ");
        sb2.append(i3);
        sb2.append(" Config(");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(i11);
        sb2.append(", ");
        sb2.append(i12);
        super(d1.p(")", str, sb2), exc);
        this.audioTrackState = i3;
        this.isRecoverable = z10;
        this.format = c1155y;
    }
}
