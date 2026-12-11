package com.google.android.exoplayer2.audio;

import N3.C0240e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class AudioProcessor$UnhandledAudioFormatException extends Exception {
    public AudioProcessor$UnhandledAudioFormatException(C0240e c0240e) {
        String strValueOf = String.valueOf(c0240e);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 18);
        sb2.append("Unhandled format: ");
        sb2.append(strValueOf);
        super(sb2.toString());
    }
}
