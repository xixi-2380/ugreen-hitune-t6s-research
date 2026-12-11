package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface LLMCallbacks {
    void onLLMError(LLMError lLMError, Object obj);

    void onLLMEvent(LLMEvent lLMEvent, Object obj);

    void onLLMResult(LLMResult lLMResult, Object obj);
}
