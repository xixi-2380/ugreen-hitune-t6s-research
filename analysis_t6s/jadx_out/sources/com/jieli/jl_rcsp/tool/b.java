package com.jieli.jl_rcsp.tool;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23355a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UpdateResourceTask f23356b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f23357d;

    public /* synthetic */ b(UpdateResourceTask updateResourceTask, int i3, String str) {
        this.f23356b = updateResourceTask;
        this.f23357d = i3;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23355a) {
            case 0:
                this.f23356b.a(this.f23357d, this.c);
                break;
            default:
                this.f23356b.a(this.c, this.f23357d);
                break;
        }
    }

    public /* synthetic */ b(UpdateResourceTask updateResourceTask, String str, int i3) {
        this.f23356b = updateResourceTask;
        this.c = str;
        this.f23357d = i3;
    }
}
