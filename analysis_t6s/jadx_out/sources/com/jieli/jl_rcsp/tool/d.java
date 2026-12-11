package com.jieli.jl_rcsp.tool;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f23384b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f23385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Thread f23386e;

    public /* synthetic */ d(Thread thread, int i3, String str, float f10, int i10) {
        this.f23383a = i10;
        this.f23386e = thread;
        this.f23384b = i3;
        this.c = str;
        this.f23385d = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23383a) {
            case 0:
                ((UpdateResourceTask) this.f23386e).a(this.f23384b, this.c, this.f23385d);
                break;
            default:
                ((UpdateResourceThread) this.f23386e).a(this.f23384b, this.c, this.f23385d);
                break;
        }
    }
}
