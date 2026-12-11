package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.interfaces.IBluetoothCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f22877b;
    public final /* synthetic */ int c;

    public /* synthetic */ b(BluetoothDevice bluetoothDevice, int i3, int i10) {
        this.f22876a = i10;
        this.f22877b = bluetoothDevice;
        this.c = i3;
    }

    @Override // com.jieli.jl_bt_ota.tool.ICallbackHandler
    public final void onHandle(Object obj) {
        switch (this.f22876a) {
            case 0:
                ((IBluetoothCallback) obj).onA2dpStatus(this.f22877b, this.c);
                break;
            case 1:
                ((IBluetoothCallback) obj).onConnection(this.f22877b, this.c);
                break;
            case 2:
                ((IBluetoothCallback) obj).onBtDeviceConnection(this.f22877b, this.c);
                break;
            default:
                ((IBluetoothCallback) obj).onHfpStatus(this.f22877b, this.c);
                break;
        }
    }
}
