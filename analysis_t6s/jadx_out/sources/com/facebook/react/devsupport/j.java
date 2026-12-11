package com.facebook.react.devsupport;

import com.facebook.react.common.ShakeDetector;
import com.facebook.react.devsupport.interfaces.BundleLoadCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements ChangeBundleLocationDialog.ChangeBundleLocationDialogListener, ShakeDetector.ShakeListener, androidx.core.util.g, BundleLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DevSupportManagerBase f20277b;

    public /* synthetic */ j(DevSupportManagerBase devSupportManagerBase, int i3) {
        this.f20276a = i3;
        this.f20277b = devSupportManagerBase;
    }

    @Override // androidx.core.util.g
    public Object get() {
        switch (this.f20276a) {
            case 2:
                return DevSupportManagerBase._init_$lambda$3(this.f20277b);
            default:
                return DevSupportManagerBase._init_$lambda$4(this.f20277b);
        }
    }

    @Override // com.facebook.react.devsupport.ChangeBundleLocationDialog.ChangeBundleLocationDialogListener
    public void onClick(String str) {
        DevSupportManagerBase.showDevOptionsDialog$lambda$15$lambda$14(this.f20277b, str);
    }

    @Override // com.facebook.react.common.ShakeDetector.ShakeListener
    public void onShake() {
        this.f20277b.showDevOptionsDialog();
    }

    @Override // com.facebook.react.devsupport.interfaces.BundleLoadCallback
    public void onSuccess() {
        BridgeDevSupportManager.handleReloadJS$lambda$1((BridgeDevSupportManager) this.f20277b);
    }
}
