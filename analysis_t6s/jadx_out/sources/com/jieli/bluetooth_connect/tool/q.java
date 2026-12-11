package com.jieli.bluetooth_connect.tool;

import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDiscoveryListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ErrorInfo f22697b;

    public /* synthetic */ q(ErrorInfo errorInfo, int i3) {
        this.f22696a = i3;
        this.f22697b = errorInfo;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public final void onCallback(Object obj) {
        switch (this.f22696a) {
            case 0:
                ((IBluetoothEventCallback) obj).onError(this.f22697b);
                break;
            default:
                ((OnBtDiscoveryListener) obj).onDiscoveryError(this.f22697b);
                break;
        }
    }
}
