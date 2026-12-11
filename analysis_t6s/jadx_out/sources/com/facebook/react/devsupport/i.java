package com.facebook.react.devsupport;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DevSupportManagerBase f20275b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ i(DevSupportManagerBase devSupportManagerBase, boolean z10, int i3) {
        this.f20274a = i3;
        this.f20275b = devSupportManagerBase;
        this.c = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20274a) {
            case 0:
                DevSupportManagerBase.setFpsDebugEnabled$lambda$31(this.f20275b, this.c);
                break;
            default:
                DevSupportManagerBase.setHotModuleReplacementEnabled$lambda$30(this.f20275b, this.c);
                break;
        }
    }
}
