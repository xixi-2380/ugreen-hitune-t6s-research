package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothGatt;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothGatt f22661b;
    public final /* synthetic */ int c;

    public /* synthetic */ e(BluetoothGatt bluetoothGatt, int i3, int i10) {
        this.f22660a = i10;
        this.f22661b = bluetoothGatt;
        this.c = i3;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public final void onCallback(Object obj) {
        switch (this.f22660a) {
            case 0:
                ((OnBtBleListener) obj).onReliableWriteCompleted(this.f22661b, this.c);
                break;
            default:
                ((OnBtBleListener) obj).onServicesDiscovered(this.f22661b, this.c);
                break;
        }
    }
}
