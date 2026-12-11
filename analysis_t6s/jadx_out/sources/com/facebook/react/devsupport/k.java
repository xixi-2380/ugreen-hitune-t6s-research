package com.facebook.react.devsupport;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DevSupportManagerBase f20279b;

    public /* synthetic */ k(DevSupportManagerBase devSupportManagerBase, int i3) {
        this.f20278a = i3;
        this.f20279b = devSupportManagerBase;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20278a) {
            case 0:
                DevSupportManagerBase.toggleElementInspector$lambda$32(this.f20279b);
                break;
            case 1:
                DevSupportManagerBase.reloadSettings$lambda$26(this.f20279b);
                break;
            case 2:
                DevSupportManagerBase.showDevOptionsDialog$lambda$11$lambda$10(this.f20279b);
                break;
            case 3:
                DevSupportManagerBase.access$hideSplitBundleDevLoadingView(this.f20279b);
                break;
            case 4:
                DevSupportManagerBase.access$hideSplitBundleDevLoadingView(this.f20279b);
                break;
            case 5:
                DevSupportManagerBase.AnonymousClass1.onPackagerReloadCommand$lambda$0(this.f20279b);
                break;
            default:
                DevSupportManagerBase.AnonymousClass1.onPackagerDevMenuCommand$lambda$1(this.f20279b);
                break;
        }
    }
}
