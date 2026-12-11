package com.startburst.sdk.api;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface OnDeviceRecordStateListener {
    public static final int STATE_END = 2;
    public static final int STATE_START = 1;
    public static final int TYPE_A2DP_TRANSLATE = 3;
    public static final int TYPE_CALL_RECORD = 2;
    public static final int TYPE_RECORD = 1;

    void onError(int i3, int i10);

    void onStateChange(int i3, int i10);
}
