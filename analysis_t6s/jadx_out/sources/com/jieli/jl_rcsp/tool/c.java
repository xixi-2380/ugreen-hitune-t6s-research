package com.jieli.jl_rcsp.tool;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f23359b;
    public final /* synthetic */ Thread c;

    public /* synthetic */ c(Thread thread, String str, int i3) {
        this.f23358a = i3;
        this.c = thread;
        this.f23359b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23358a) {
            case 0:
                ((UpdateResourceTask) this.c).a(this.f23359b);
                break;
            default:
                ((UpdateResourceThread) this.c).a(this.f23359b);
                break;
        }
    }
}
