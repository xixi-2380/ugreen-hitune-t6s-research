package com.startburst.sdk.api;

import com.startburst.sdk.resp.AsrRes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface IAsrCallback {
    void onClose();

    void onFileSaved(String str);

    void onIntensityData(int i3, float[][] fArr);

    void onLastPackage();

    void onRecognizeText(AsrRes asrRes);

    void onRecordError(int i3, String str);

    void onSpeakerResult(AsrRes asrRes);

    void onStereoRecognizeText(int i3, AsrRes asrRes);

    void onStereoSpeakerResult(int i3, AsrRes asrRes);

    void onStereoTranslateText(int i3, AsrRes asrRes);

    void onStereoTtsResult(int i3, int i10, byte[] bArr);

    void onStop(String str);

    void onTranslateText(AsrRes asrRes);

    void onTtsResult(int i3, byte[] bArr);

    void onVoiceRecord(byte[] bArr);
}
