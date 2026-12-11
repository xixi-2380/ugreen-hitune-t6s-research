package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ay f26568b;

    public /* synthetic */ b0(ay ayVar, int i3) {
        this.f26567a = i3;
        this.f26568b = ayVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f26567a) {
            case 0:
                ay.a(this.f26568b);
                break;
            default:
                ay.a(this.f26568b);
                break;
        }
    }
}
