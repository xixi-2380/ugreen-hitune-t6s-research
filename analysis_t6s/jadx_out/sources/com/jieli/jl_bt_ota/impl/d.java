package com.jieli.jl_bt_ota.impl;

import android.bluetooth.BluetoothDevice;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22800a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f22801b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22802d;

    public /* synthetic */ d(BluetoothOTAManager bluetoothOTAManager, File file, BluetoothDevice bluetoothDevice) {
        this.c = bluetoothOTAManager;
        this.f22802d = file;
        this.f22801b = bluetoothDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22800a) {
            case 0:
                ((RcspAuth) this.c).lambda$startAuth$0(this.f22801b, (RcspAuth.AuthTask) this.f22802d);
                break;
            default:
                ((BluetoothOTAManager) this.c).a((File) this.f22802d, this.f22801b);
                break;
        }
    }

    public /* synthetic */ d(RcspAuth rcspAuth, BluetoothDevice bluetoothDevice, RcspAuth.AuthTask authTask) {
        this.c = rcspAuth;
        this.f22801b = bluetoothDevice;
        this.f22802d = authTask;
    }
}
