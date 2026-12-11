package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.interfaces.IBluetoothCallback;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import com.jieli.jl_bt_ota.model.base.CommandBase;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f22875b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(BluetoothDevice bluetoothDevice, Object obj, int i3) {
        this.f22874a = i3;
        this.f22875b = bluetoothDevice;
        this.c = obj;
    }

    @Override // com.jieli.jl_bt_ota.tool.ICallbackHandler
    public final void onHandle(Object obj) {
        switch (this.f22874a) {
            case 0:
                ((IBluetoothCallback) obj).onDiscovery(this.f22875b, (BleScanMessage) this.c);
                break;
            default:
                ((IBluetoothCallback) obj).onReceiveCommand(this.f22875b, (CommandBase) this.c);
                break;
        }
    }
}
