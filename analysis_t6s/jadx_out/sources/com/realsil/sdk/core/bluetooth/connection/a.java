package com.realsil.sdk.core.bluetooth.connection;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends t6.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothClient f25827b;

    public a(BluetoothClient bluetoothClient) {
        this.f25827b = bluetoothClient;
    }

    @Override // t6.a
    public final void onA2dpStateChanged(BluetoothDevice bluetoothDevice, int i3) {
        if (this.f25827b.isDeviceChanged(bluetoothDevice)) {
            return;
        }
        if (i3 == 2) {
            F6.b.j("A2DP connected", this.f25827b.DBG);
            synchronized (this.f25827b.f25819a) {
                this.f25827b.f25819a.notifyAll();
            }
            return;
        }
        if (i3 == 0) {
            F6.b.j("A2DP disconnected", this.f25827b.DBG);
            synchronized (this.f25827b.f25819a) {
                this.f25827b.f25819a.notifyAll();
            }
        }
    }

    @Override // t6.a
    public final void onHfpConnectionStateChanged(BluetoothDevice bluetoothDevice, int i3) {
        if (this.f25827b.isDeviceChanged(bluetoothDevice)) {
            return;
        }
        if (i3 == 2) {
            F6.b.j("HFP connected", this.f25827b.DBG);
            synchronized (this.f25827b.f25820b) {
                this.f25827b.f25820b.notifyAll();
            }
            return;
        }
        if (i3 == 0) {
            F6.b.j("HFP disconnected", this.f25827b.DBG);
            synchronized (this.f25827b.f25820b) {
                this.f25827b.f25820b.notifyAll();
            }
        }
    }
}
