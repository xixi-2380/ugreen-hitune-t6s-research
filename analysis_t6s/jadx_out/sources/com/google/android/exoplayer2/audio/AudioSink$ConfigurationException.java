package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.C1155y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class AudioSink$ConfigurationException extends Exception {
    public final C1155y format;

    public AudioSink$ConfigurationException(Throwable th, C1155y c1155y) {
        super(th);
        this.format = c1155y;
    }

    public AudioSink$ConfigurationException(String str, C1155y c1155y) {
        super(str);
        this.format = c1155y;
    }
}
