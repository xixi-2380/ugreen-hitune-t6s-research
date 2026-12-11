package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDiscoveryListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f22693b;
    public final /* synthetic */ BleScanMessage c;

    public /* synthetic */ o(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage, int i3) {
        this.f22692a = i3;
        this.f22693b = bluetoothDevice;
        this.c = bleScanMessage;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public final void onCallback(Object obj) {
        switch (this.f22692a) {
            case 0:
                ((IBluetoothEventCallback) obj).onDiscovery(this.f22693b, this.c);
                break;
            case 1:
                ((IBluetoothEventCallback) obj).onShowDialog(this.f22693b, this.c);
                break;
            case 2:
                ((OnBtDiscoveryListener) obj).onDiscoveryDevice(this.f22693b, this.c);
                break;
            default:
                ((OnBtDiscoveryListener) obj).onShowProductDialog(this.f22693b, this.c);
                break;
        }
    }
}
