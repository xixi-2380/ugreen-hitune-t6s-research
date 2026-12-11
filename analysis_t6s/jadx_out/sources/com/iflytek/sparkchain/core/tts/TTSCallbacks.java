package com.iflytek.sparkchain.core.tts;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface TTSCallbacks {
    void onError(TTS.TTSError tTSError, Object obj);

    default void onEvent(TTS.TTSEvent tTSEvent, Object obj) {
        Log.v("TTSCallbacks", "default   onEvent:" + tTSEvent.getPhoneme() + "," + tTSEvent.getType());
    }

    void onResult(TTS.TTSResult tTSResult, Object obj);
}
