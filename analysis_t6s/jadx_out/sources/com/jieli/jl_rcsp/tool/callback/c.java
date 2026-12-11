package com.jieli.jl_rcsp.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener;
import com.jieli.jl_rcsp.model.device.EqInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements BaseCallbackManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f23369b;
    public final /* synthetic */ EqInfo c;

    public /* synthetic */ c(BluetoothDevice bluetoothDevice, EqInfo eqInfo, int i3) {
        this.f23368a = i3;
        this.f23369b = bluetoothDevice;
        this.c = eqInfo;
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public final void onPost(Object obj) {
        switch (this.f23368a) {
            case 0:
                ((OnRcspEventListener) obj).onSoundCardEqChange(this.f23369b, this.c);
                break;
            default:
                ((OnRcspEventListener) obj).onEqChange(this.f23369b, this.c);
                break;
        }
    }
}
