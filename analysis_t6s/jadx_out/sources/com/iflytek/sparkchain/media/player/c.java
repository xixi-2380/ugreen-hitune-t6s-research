package com.iflytek.sparkchain.media.player;

import com.iflytek.sparkchain.media.speech.SpeechError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface c {
    void onError(SpeechError speechError);

    void onPause();

    void onPercent(int i3, int i10, int i11);

    void onResume();

    void onStop();
}
