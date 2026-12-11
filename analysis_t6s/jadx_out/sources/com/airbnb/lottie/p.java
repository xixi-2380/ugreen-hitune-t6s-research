package com.airbnb.lottie;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f14631b;
    public final /* synthetic */ int c;

    public /* synthetic */ p(w wVar, int i3, int i10) {
        this.f14630a = i10;
        this.f14631b = wVar;
        this.c = i3;
    }

    @Override // com.airbnb.lottie.v
    public final void run() {
        switch (this.f14630a) {
            case 0:
                this.f14631b.q(this.c);
                break;
            case 1:
                this.f14631b.u(this.c);
                break;
            default:
                this.f14631b.p(this.c);
                break;
        }
    }
}
