package com.iflytek.sparkchain.core.rtasr;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RTASRCallbacks {
    default void onBeginOfSpeech() {
        System.out.println("检测到说话开始");
    }

    default void onEndOfSpeech() {
        System.out.println("检测到说话结束");
    }

    void onError(RTASR.RtAsrError rtAsrError, Object obj);

    void onResult(RTASR.RtAsrResult rtAsrResult, Object obj);
}
