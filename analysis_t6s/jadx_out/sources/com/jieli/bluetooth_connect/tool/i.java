package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothGatt;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothGatt f22673b;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f22674d;

    public /* synthetic */ i(BluetoothGatt bluetoothGatt, int i3, int i10, int i11) {
        this.f22672a = i11;
        this.f22673b = bluetoothGatt;
        this.c = i3;
        this.f22674d = i10;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public final void onCallback(Object obj) {
        switch (this.f22672a) {
            case 0:
                ((OnBtBleListener) obj).onConnectionStateChange(this.f22673b, this.c, this.f22674d);
                break;
            case 1:
                ((OnBtBleListener) obj).onReadRemoteRssi(this.f22673b, this.c, this.f22674d);
                break;
            default:
                ((OnBtBleListener) obj).onMtuChanged(this.f22673b, this.c, this.f22674d);
                break;
        }
    }
}
