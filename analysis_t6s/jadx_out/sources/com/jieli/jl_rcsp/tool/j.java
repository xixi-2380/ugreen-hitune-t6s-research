package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.nfc.OnNfcEventCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements WatchCallbackManager.WatchCallbackImpl, BaseCallbackManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f23451b;

    public /* synthetic */ j(int i3, BluetoothDevice bluetoothDevice) {
        this.f23450a = i3;
        this.f23451b = bluetoothDevice;
    }

    @Override // com.jieli.jl_rcsp.tool.WatchCallbackManager.WatchCallbackImpl
    public void onCallback(OnWatchCallback onWatchCallback) {
        switch (this.f23450a) {
            case 0:
                onWatchCallback.onResourceUpdateUnfinished(this.f23451b);
                break;
            default:
                onWatchCallback.onMandatoryUpgrade(this.f23451b);
                break;
        }
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public void onPost(Object obj) {
        ((OnNfcEventCallback) obj).onRequestSynNfcMsg(this.f23451b);
    }
}
