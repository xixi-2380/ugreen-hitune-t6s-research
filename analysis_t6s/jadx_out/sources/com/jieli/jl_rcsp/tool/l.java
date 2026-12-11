package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements WatchCallbackManager.WatchCallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f23455b;
    public final /* synthetic */ int c;

    public /* synthetic */ l(BluetoothDevice bluetoothDevice, int i3, int i10) {
        this.f23454a = i10;
        this.f23455b = bluetoothDevice;
        this.c = i3;
    }

    @Override // com.jieli.jl_rcsp.tool.WatchCallbackManager.WatchCallbackImpl
    public final void onCallback(OnWatchCallback onWatchCallback) {
        switch (this.f23454a) {
            case 0:
                onWatchCallback.onWatchSystemException(this.f23455b, this.c);
                break;
            default:
                onWatchCallback.onConnectStateChange(this.f23455b, this.c);
                break;
        }
    }
}
