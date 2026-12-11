package com.ugreen.iot.ui.permission;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28825a;

    static {
        int[] iArr = new int[BleBlockReason.values().length];
        try {
            iArr[BleBlockReason.PERMISSION_DENIED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BleBlockReason.BLUETOOTH_DISABLED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BleBlockReason.LOCATION_DISABLED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f28825a = iArr;
    }
}
