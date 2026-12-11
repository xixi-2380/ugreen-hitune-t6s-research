package com.ugreen.iot.ui.dev;

import com.ugreen.iot.data.ManualScanStatus;
import com.ugreen.iot.ui.permission.BleBlockReason;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f28556b;

    static {
        int[] iArr = new int[ManualScanStatus.values().length];
        try {
            iArr[ManualScanStatus.SCANNING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ManualScanStatus.SCAN_FINISHED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ManualScanStatus.NO_BT_PERMISSION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ManualScanStatus.BT_DISABLED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ManualScanStatus.SCAN_FOUND_DEVICE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f28555a = iArr;
        int[] iArr2 = new int[BleBlockReason.values().length];
        try {
            iArr2[BleBlockReason.BLUETOOTH_DISABLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[BleBlockReason.LOCATION_DISABLED.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        f28556b = iArr2;
    }
}
