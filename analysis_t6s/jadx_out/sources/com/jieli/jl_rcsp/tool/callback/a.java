package com.jieli.jl_rcsp.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.model.base.CommandBase;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements BaseCallbackManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f23365b;
    public final /* synthetic */ CommandBase c;

    public /* synthetic */ a(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3) {
        this.f23364a = i3;
        this.f23365b = bluetoothDevice;
        this.c = commandBase;
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public final void onPost(Object obj) {
        switch (this.f23364a) {
            case 0:
                ((OnRcspCallback) obj).onRcspCommand(this.f23365b, this.c);
                break;
            default:
                ((OnRcspCallback) obj).onRcspDataCmd(this.f23365b, this.c);
                break;
        }
    }
}
