package com.realsil.sdk.core.bluetooth.connection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static final int ABORTED = 1;
    public static final int FAILURE = 2;
    public static final int SUCCESS = 0;

    public abstract void onConnectionStateChanged(BluetoothClient bluetoothClient, int i3, int i10);

    @Deprecated
    public void onConnectionStateChanged(BluetoothClient bluetoothClient, boolean z10, int i3) {
    }

    public abstract void onDataReceive(BluetoothClient bluetoothClient, byte[] bArr);

    @Deprecated
    public void onError(int i3) {
    }
}
