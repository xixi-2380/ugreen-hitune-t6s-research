package com.jieli.jl_rcsp.watch.rcsp;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23583b;

    public /* synthetic */ b(Object obj, int i3) {
        this.f23582a = i3;
        this.f23583b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23582a) {
            case 0:
                ((RcspWatch.AnonymousClass1) this.f23583b).a();
                break;
            default:
                ((RcspWatch) this.f23583b).h();
                break;
        }
    }
}
