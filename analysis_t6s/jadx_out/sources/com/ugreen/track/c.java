package com.ugreen.track;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29646a;

    static {
        int[] iArr = new int[BluetoothConnectTrackReporter$ConnectionChannel.values().length];
        try {
            iArr[BluetoothConnectTrackReporter$ConnectionChannel.CLASSIC_BT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BluetoothConnectTrackReporter$ConnectionChannel.BLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BluetoothConnectTrackReporter$ConnectionChannel.SPP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f29646a = iArr;
    }
}
