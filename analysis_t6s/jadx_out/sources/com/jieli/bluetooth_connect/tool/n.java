package com.jieli.bluetooth_connect.tool;

import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDiscoveryListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f22691b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ n(boolean z10, boolean z11, int i3) {
        this.f22690a = i3;
        this.f22691b = z10;
        this.c = z11;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public final void onCallback(Object obj) {
        switch (this.f22690a) {
            case 0:
                ((IBluetoothEventCallback) obj).onDiscoveryStatus(this.f22691b, this.c);
                break;
            case 1:
                ((IBluetoothEventCallback) obj).onAdapterStatus(this.f22691b, this.c);
                break;
            case 2:
                ((OnBtDiscoveryListener) obj).onDiscoveryStatusChange(this.f22691b, this.c);
                break;
            default:
                ((OnBtDevicePairListener) obj).onAdapterStatus(this.f22691b, this.c);
                break;
        }
    }
}
