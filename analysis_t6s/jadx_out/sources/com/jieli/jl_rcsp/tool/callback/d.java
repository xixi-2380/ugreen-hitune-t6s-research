package com.jieli.jl_rcsp.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements BaseCallbackManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f23371b;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f23372d;

    public /* synthetic */ d(BluetoothDevice bluetoothDevice, int i3, int i10, byte[] bArr) {
        this.f23370a = i10;
        this.f23371b = bluetoothDevice;
        this.c = i3;
        this.f23372d = bArr;
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public final void onPost(Object obj) {
        switch (this.f23370a) {
            case 0:
                ((OnRcspEventListener) obj).onExpandFunction(this.f23371b, this.c, this.f23372d);
                break;
            default:
                ((OnRcspEventListener) obj).onSensorLogDataChange(this.f23371b, this.c, this.f23372d);
                break;
        }
    }
}
