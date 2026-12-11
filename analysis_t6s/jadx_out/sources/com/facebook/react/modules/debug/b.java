package com.facebook.react.modules.debug;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FpsDebugFrameCallback f20310b;

    public /* synthetic */ b(FpsDebugFrameCallback fpsDebugFrameCallback, int i3) {
        this.f20309a = i3;
        this.f20310b = fpsDebugFrameCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20309a) {
            case 0:
                FpsDebugFrameCallback.start$lambda$0(this.f20310b);
                break;
            default:
                FpsDebugFrameCallback.stop$lambda$1(this.f20310b);
                break;
        }
    }
}
