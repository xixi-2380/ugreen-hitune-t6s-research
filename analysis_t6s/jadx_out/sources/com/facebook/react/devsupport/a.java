package com.facebook.react.devsupport;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20259b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f20258a = i3;
        this.f20259b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20258a) {
            case 0:
                BridgeDevSupportManager.handleReloadJS$lambda$1$lambda$0((BridgeDevSupportManager) this.f20259b);
                break;
            case 1:
                ((DefaultDevLoadingViewImplementation) this.f20259b).hideInternal();
                break;
            case 2:
                ((DoubleTapReloadRecognizer) this.f20259b).doRefresh = false;
                break;
            case 3:
                PausedInDebuggerOverlayDialogManager.hidePausedInDebuggerOverlay$lambda$4((PausedInDebuggerOverlayDialogManager) this.f20259b);
                break;
            default:
                ((RedBoxDialogSurfaceDelegate) this.f20259b).show();
                break;
        }
    }
}
