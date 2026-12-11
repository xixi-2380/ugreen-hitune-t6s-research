package com.jieli.jl_bt_ota.tool;

import com.jieli.jl_bt_ota.interfaces.IBluetoothCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f22881b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ d(boolean z10, boolean z11, int i3) {
        this.f22880a = i3;
        this.f22881b = z10;
        this.c = z11;
    }

    @Override // com.jieli.jl_bt_ota.tool.ICallbackHandler
    public final void onHandle(Object obj) {
        switch (this.f22880a) {
            case 0:
                ((IBluetoothCallback) obj).onAdapterStatus(this.f22881b, this.c);
                break;
            default:
                ((IBluetoothCallback) obj).onDiscoveryStatus(this.f22881b, this.c);
                break;
        }
    }
}
