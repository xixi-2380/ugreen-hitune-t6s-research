package com.jieli.jl_rcsp.tool;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23425a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UpdateResourceThread f23426b;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f23427d;

    public /* synthetic */ e(UpdateResourceThread updateResourceThread, int i3, String str) {
        this.f23426b = updateResourceThread;
        this.c = i3;
        this.f23427d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23425a) {
            case 0:
                this.f23426b.a(this.f23427d, this.c);
                break;
            default:
                this.f23426b.a(this.c, this.f23427d);
                break;
        }
    }

    public /* synthetic */ e(UpdateResourceThread updateResourceThread, String str, int i3) {
        this.f23426b = updateResourceThread;
        this.f23427d = str;
        this.c = i3;
    }
}
