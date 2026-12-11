package com.iflytek.sparkchain.media.record;

import com.iflytek.sparkchain.media.speech.SpeechError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface b {
    void onBuffer(byte[] bArr, int i3, int i10);

    void onDecibel(int i3);

    void onError(SpeechError speechError);

    void onRelease();

    void onStart(boolean z10);
}
