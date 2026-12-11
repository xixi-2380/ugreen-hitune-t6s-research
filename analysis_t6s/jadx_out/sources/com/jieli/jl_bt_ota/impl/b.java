package com.jieli.jl_bt_ota.impl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothOTAManager f22795b;

    public /* synthetic */ b(BluetoothOTAManager bluetoothOTAManager, int i3) {
        this.f22794a = i3;
        this.f22795b = bluetoothOTAManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22794a) {
            case 0:
                this.f22795b.k();
                break;
            case 1:
                this.f22795b.m();
                break;
            case 2:
                this.f22795b.l();
                break;
            default:
                this.f22795b.n();
                break;
        }
    }
}
