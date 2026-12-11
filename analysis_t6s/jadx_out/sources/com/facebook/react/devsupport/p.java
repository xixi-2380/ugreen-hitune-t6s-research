package com.facebook.react.devsupport;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LogBoxModule f20290b;

    public /* synthetic */ p(LogBoxModule logBoxModule, int i3) {
        this.f20289a = i3;
        this.f20290b = logBoxModule;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20289a) {
            case 0:
                LogBoxModule.hide$lambda$1(this.f20290b);
                break;
            case 1:
                LogBoxModule.invalidate$lambda$2(this.f20290b);
                break;
            default:
                LogBoxModule.show$lambda$0(this.f20290b);
                break;
        }
    }
}
