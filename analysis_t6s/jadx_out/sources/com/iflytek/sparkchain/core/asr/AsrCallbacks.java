package com.iflytek.sparkchain.core.asr;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface AsrCallbacks {
    default void onBeginOfSpeech() {
        System.out.println("检测到说话开始");
    }

    default void onEndOfSpeech() {
        System.out.println("检测到说话结束");
    }

    void onError(ASR.ASRError aSRError, Object obj);

    default void onRecordVolume(double d10, int i3) {
        System.out.println("检测到说话分贝");
    }

    void onResult(ASR.ASRResult aSRResult, Object obj);
}
