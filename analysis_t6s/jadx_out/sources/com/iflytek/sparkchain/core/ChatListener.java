package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface ChatListener {
    void onChatError(AIChatHandle aIChatHandle, int i3, String str);

    void onChatOutput(AIChatHandle aIChatHandle, String str, String str2, String str3, int i3);

    void onChatToken(AIChatHandle aIChatHandle, int i3, int i10, int i11);
}
