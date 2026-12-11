package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements BaseCbManager.CallbackImpl, BaseCallbackManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f22670b;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f22671d;

    public /* synthetic */ h(BluetoothDevice bluetoothDevice, int i3, int i10, int i11) {
        this.f22669a = i11;
        this.f22670b = bluetoothDevice;
        this.c = i3;
        this.f22671d = i10;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public void onCallback(Object obj) {
        switch (this.f22669a) {
            case 0:
                ((OnBtBleListener) obj).onBleMtuChanged(this.f22670b, this.c, this.f22671d);
                break;
            default:
                ((IBluetoothEventCallback) obj).onBleDataBlockChanged(this.f22670b, this.c, this.f22671d);
                break;
        }
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public void onPost(Object obj) {
        ((OnRcspEventListener) obj).onHighAndBassChange(this.f22670b, this.c, this.f22671d);
    }
}
