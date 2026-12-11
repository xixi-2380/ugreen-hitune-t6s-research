package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements WatchCallbackManager.WatchCallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f23457b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ m(BluetoothDevice bluetoothDevice, boolean z10, int i3) {
        this.f23456a = i3;
        this.f23457b = bluetoothDevice;
        this.c = z10;
    }

    @Override // com.jieli.jl_rcsp.tool.WatchCallbackManager.WatchCallbackImpl
    public final void onCallback(OnWatchCallback onWatchCallback) {
        switch (this.f23456a) {
            case 0:
                onWatchCallback.onExternalFlashWriteFlag(this.f23457b, this.c);
                break;
            default:
                onWatchCallback.onRcspInit(this.f23457b, this.c);
                break;
        }
    }
}
