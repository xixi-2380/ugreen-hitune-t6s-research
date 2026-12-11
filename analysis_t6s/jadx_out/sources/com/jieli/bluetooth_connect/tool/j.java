package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothGatt f22676b;
    public final /* synthetic */ BluetoothGattCharacteristic c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f22677d;

    public /* synthetic */ j(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3, int i10) {
        this.f22675a = i10;
        this.f22676b = bluetoothGatt;
        this.c = bluetoothGattCharacteristic;
        this.f22677d = i3;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public final void onCallback(Object obj) {
        switch (this.f22675a) {
            case 0:
                ((OnBtBleListener) obj).onCharacteristicWrite(this.f22676b, this.c, this.f22677d);
                break;
            default:
                ((OnBtBleListener) obj).onCharacteristicRead(this.f22676b, this.c, this.f22677d);
                break;
        }
    }
}
