package com.facebook.react.devsupport;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PerfMonitorOverlayViewManager f20292b;

    public /* synthetic */ q(PerfMonitorOverlayViewManager perfMonitorOverlayViewManager, int i3) {
        this.f20291a = i3;
        this.f20292b = perfMonitorOverlayViewManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20291a) {
            case 0:
                PerfMonitorOverlayViewManager.enable$lambda$0(this.f20292b);
                break;
            case 1:
                PerfMonitorOverlayViewManager.disable$lambda$1(this.f20292b);
                break;
            case 2:
                this.f20292b.hideOverlay();
                break;
            default:
                PerfMonitorOverlayViewManager.reset$lambda$2(this.f20292b);
                break;
        }
    }
}
