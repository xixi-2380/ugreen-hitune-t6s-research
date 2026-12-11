package com.jieli.bluetooth_connect.data;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.impl.RcspAuth;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f22637b;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f22638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f22639e;

    public /* synthetic */ b(Object obj, BluetoothDevice bluetoothDevice, int i3, String str, int i10) {
        this.f22636a = i10;
        this.f22639e = obj;
        this.f22637b = bluetoothDevice;
        this.c = i3;
        this.f22638d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22636a) {
            case 0:
                ((HistoryRecordDbHelper) this.f22639e).lambda$updateDeviceInfo$2(this.f22637b, this.c, this.f22638d);
                break;
            default:
                ((RcspAuth) this.f22639e).lambda$onAuthFailed$3(this.f22637b, this.c, this.f22638d);
                break;
        }
    }
}
