package com.startburst.sdk.api;

import com.startburst.sdk.resp.DeviceAudioFile;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface IGetFileCallback {
    public static final int TYPE_AUDIO_LEFT = 1;
    public static final int TYPE_AUDIO_RIGHT = 2;

    void onError(int i3);

    void onFileSend(int i3, ArrayList<DeviceAudioFile> arrayList);
}
