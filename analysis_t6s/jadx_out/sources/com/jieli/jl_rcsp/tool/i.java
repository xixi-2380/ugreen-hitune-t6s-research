package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback;
import com.jieli.jl_rcsp.model.base.CommandBase;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements WatchCallbackManager.WatchCallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f23449b;
    public final /* synthetic */ CommandBase c;

    public /* synthetic */ i(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3) {
        this.f23448a = i3;
        this.f23449b = bluetoothDevice;
        this.c = commandBase;
    }

    @Override // com.jieli.jl_rcsp.tool.WatchCallbackManager.WatchCallbackImpl
    public final void onCallback(OnWatchCallback onWatchCallback) {
        switch (this.f23448a) {
            case 0:
                onWatchCallback.onRcspDataCmd(this.f23449b, this.c);
                break;
            default:
                onWatchCallback.onRcspCommand(this.f23449b, this.c);
                break;
        }
    }
}
