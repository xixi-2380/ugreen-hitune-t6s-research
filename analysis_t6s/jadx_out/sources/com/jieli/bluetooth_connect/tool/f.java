package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattDescriptor;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothGatt f22663b;
    public final /* synthetic */ BluetoothGattDescriptor c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f22664d;

    public /* synthetic */ f(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3, int i10) {
        this.f22662a = i10;
        this.f22663b = bluetoothGatt;
        this.c = bluetoothGattDescriptor;
        this.f22664d = i3;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public final void onCallback(Object obj) {
        switch (this.f22662a) {
            case 0:
                ((OnBtBleListener) obj).onDescriptorRead(this.f22663b, this.c, this.f22664d);
                break;
            default:
                ((OnBtBleListener) obj).onDescriptorWrite(this.f22663b, this.c, this.f22664d);
                break;
        }
    }
}
