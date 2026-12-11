package com.ugreen.aiaudio.platform.android;

import com.ugreen.aiaudio.contract.AiAudioRoute;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f27259a;

    static {
        int[] iArr = new int[AiAudioRoute.values().length];
        try {
            iArr[AiAudioRoute.BLUETOOTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AiAudioRoute.DEFAULT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AiAudioRoute.PHONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AiAudioRoute.BLUETOOTH_OUTPUT_ONLY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f27259a = iArr;
    }
}
