package com.ugreen.aiaudio.platform.android;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f27234b;
    public final /* synthetic */ long c;

    public /* synthetic */ g(h hVar, long j, int i3) {
        this.f27233a = i3;
        this.f27234b = hVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27233a) {
            case 0:
                this.f27234b.d(this.c);
                break;
            default:
                this.f27234b.d(this.c);
                break;
        }
    }
}
