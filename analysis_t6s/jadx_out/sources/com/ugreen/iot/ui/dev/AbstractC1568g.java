package com.ugreen.iot.ui.dev;

import com.ugreen.iot.data.ManualScanStatus;

/* JADX INFO: renamed from: com.ugreen.iot.ui.dev.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC1568g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28542a;

    static {
        int[] iArr = new int[ManualScanStatus.values().length];
        try {
            iArr[ManualScanStatus.SCANNING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ManualScanStatus.SCAN_FOUND_DEVICE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ManualScanStatus.SCAN_FINISHED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f28542a = iArr;
    }
}
