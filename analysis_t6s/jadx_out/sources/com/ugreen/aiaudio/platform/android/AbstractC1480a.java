package com.ugreen.aiaudio.platform.android;

import com.ugreen.aiaudio.contract.AiRecordingKeepAliveType;

/* JADX INFO: renamed from: com.ugreen.aiaudio.platform.android.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC1480a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f27210a;

    static {
        int[] iArr = new int[AiRecordingKeepAliveType.values().length];
        try {
            iArr[AiRecordingKeepAliveType.MICROPHONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AiRecordingKeepAliveType.CONNECTED_DEVICE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AiRecordingKeepAliveType.MICROPHONE_AND_CONNECTED_DEVICE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f27210a = iArr;
    }
}
