package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback;
import com.jieli.jl_rcsp.model.base.BaseError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements WatchCallbackManager.WatchCallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f23453b;
    public final /* synthetic */ BaseError c;

    public /* synthetic */ k(BluetoothDevice bluetoothDevice, BaseError baseError, int i3) {
        this.f23452a = i3;
        this.f23453b = bluetoothDevice;
        this.c = baseError;
    }

    @Override // com.jieli.jl_rcsp.tool.WatchCallbackManager.WatchCallbackImpl
    public final void onCallback(OnWatchCallback onWatchCallback) {
        switch (this.f23452a) {
            case 0:
                onWatchCallback.onRcspError(this.f23453b, this.c);
                break;
            default:
                onWatchCallback.onBigDataError(this.f23453b, this.c);
                break;
        }
    }
}
