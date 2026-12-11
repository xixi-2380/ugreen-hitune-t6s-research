package com.startburst.sdk.api;

import com.startburst.sdk.core.model.VoiceChatIntent;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface IVoiceChatCallback {
    void OnAsr(int i3, boolean z10, boolean z11, String str);

    void OnRespond(int i3, boolean z10, String str);

    void OnSpeech(int i3, int i10, int i11, byte[] bArr);

    void OnStateChange(String str, int i3);

    void onAudioFileSave(String str);

    void onError(int i3, String str);

    void onIntensityData(int i3, float[][] fArr);

    void onIntent(VoiceChatIntent voiceChatIntent, int i3, String str);

    void onOpen();

    void onTtsSampleRate(int i3, int i10);
}
