package com.iflytek.sparkchain.core.ist;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface ISTCallbacks {
    void onError(IST.ISTError iSTError, Object obj);

    void onProcess(String str, Object obj);

    void onResult(IST.ISTResult iSTResult, Object obj);
}
