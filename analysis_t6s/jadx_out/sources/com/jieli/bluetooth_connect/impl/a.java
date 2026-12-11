package com.jieli.bluetooth_connect.impl;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements BluetoothAdapter.LeScanCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22646b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f22645a = i3;
        this.f22646b = obj;
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public final void onLeScan(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        switch (this.f22645a) {
            case 0:
                ((BluetoothDiscovery) this.f22646b).lambda$new$1(bluetoothDevice, i3, bArr);
                break;
            default:
                ((com.jieli.jl_bt_ota.impl.BluetoothDiscovery) this.f22646b).a(bluetoothDevice, i3, bArr);
                break;
        }
    }
}
