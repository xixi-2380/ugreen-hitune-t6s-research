package com.startburst.sdk.api;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface ITextToImageCallback {
    void onCanceled(String str, boolean z10);

    void onCreated(String str);

    void onError(String str, int i3, String str2);

    void onProcessing(String str, int i3);

    void onSuccess(String str, List<String> list);
}
