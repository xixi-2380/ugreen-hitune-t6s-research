package com.ugreen.aiaudio.vendor.sparkchain;

import com.ugreen.aiaudio.contract.AiAudioSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f27425a;

    static {
        int[] iArr = new int[AiAudioSource.values().length];
        try {
            iArr[AiAudioSource.PHONE_MIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AiAudioSource.SYSTEM_AUDIO_ROUTE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AiAudioSource.EXTERNAL_PCM.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AiAudioSource.DEVICE_TRANSPORT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f27425a = iArr;
    }
}
