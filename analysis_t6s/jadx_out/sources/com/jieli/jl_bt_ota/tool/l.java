package com.jieli.jl_bt_ota.tool;

import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22896a;

    @Override // com.jieli.jl_bt_ota.tool.ICallbackHandler
    public final void onHandle(Object obj) {
        IUpgradeCallback iUpgradeCallback = (IUpgradeCallback) obj;
        switch (this.f22896a) {
            case 0:
                iUpgradeCallback.onCancelOTA();
                break;
            case 1:
                iUpgradeCallback.onStartOTA();
                break;
            default:
                iUpgradeCallback.onStopOTA();
                break;
        }
    }
}
