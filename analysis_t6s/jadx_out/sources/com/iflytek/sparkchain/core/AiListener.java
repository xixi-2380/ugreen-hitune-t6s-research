package com.iflytek.sparkchain.core;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface AiListener {
    void onError(int i3, int i10, String str, Object obj);

    void onEvent(int i3, int i10, List<AiResponse> list, Object obj);

    void onResult(int i3, List<AiResponse> list, Object obj);
}
