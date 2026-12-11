package com.facebook.react;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20299b;

    public /* synthetic */ e(Object obj, int i3) {
        this.f20298a = i3;
        this.f20299b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20298a) {
            case 0:
                ((ReactInstanceManager.InspectorTargetDelegateImpl) this.f20299b).lambda$onReload$0();
                break;
            case 1:
                ReactDelegate.reload$lambda$0((ReactDelegate) this.f20299b);
                break;
            default:
                ((ReactInstanceManager) this.f20299b).lambda$runCreateReactContextOnNewThread$0();
                break;
        }
    }
}
