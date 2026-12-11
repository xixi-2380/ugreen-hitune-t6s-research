package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtSppListener;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements BaseCbManager.CallbackImpl, BaseCallbackManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f22648b;

    public /* synthetic */ a(int i3, BluetoothDevice bluetoothDevice) {
        this.f22647a = i3;
        this.f22648b = bluetoothDevice;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public void onCallback(Object obj) {
        switch (this.f22647a) {
            case 0:
                ((OnBtBleListener) obj).onSwitchBleDevice(this.f22648b);
                break;
            case 1:
                ((IBluetoothEventCallback) obj).onSwitchConnectedDevice(this.f22648b);
                break;
            default:
                ((OnBtSppListener) obj).onSwitchSppDevice(this.f22648b);
                break;
        }
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public void onPost(Object obj) {
        switch (this.f22647a) {
            case 3:
                ((OnRcspCallback) obj).onMandatoryUpgrade(this.f22648b);
                break;
            default:
                ((OnRcspCallback) obj).onSwitchConnectedDevice(this.f22648b);
                break;
        }
    }
}
