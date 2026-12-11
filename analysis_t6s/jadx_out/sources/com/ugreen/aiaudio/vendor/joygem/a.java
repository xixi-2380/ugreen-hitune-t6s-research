package com.ugreen.aiaudio.vendor.joygem;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f27284a;

    static {
        int[] iArr = new int[JoyGemRecordingMode.values().length];
        try {
            iArr[JoyGemRecordingMode.PHONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[JoyGemRecordingMode.DEVICE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[JoyGemRecordingMode.DEVICE_TRANSLATION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[JoyGemRecordingMode.CALL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f27284a = iArr;
    }
}
