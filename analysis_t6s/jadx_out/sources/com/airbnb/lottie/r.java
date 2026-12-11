package com.airbnb.lottie;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f14663b;
    public final /* synthetic */ float c;

    public /* synthetic */ r(w wVar, float f10, int i3) {
        this.f14662a = i3;
        this.f14663b = wVar;
        this.c = f10;
    }

    @Override // com.airbnb.lottie.v
    public final void run() {
        switch (this.f14662a) {
            case 0:
                w wVar = this.f14663b;
                j jVar = wVar.f14692a;
                float f10 = this.c;
                if (jVar != null) {
                    I1.f fVar = wVar.f14693b;
                    fVar.k(fVar.j, I1.h.f(jVar.f14612l, jVar.f14613m, f10));
                } else {
                    wVar.f14697g.add(new r(wVar, f10, 0));
                }
                break;
            case 1:
                w wVar2 = this.f14663b;
                j jVar2 = wVar2.f14692a;
                float f11 = this.c;
                if (jVar2 != null) {
                    wVar2.u((int) I1.h.f(jVar2.f14612l, jVar2.f14613m, f11));
                } else {
                    wVar2.f14697g.add(new r(wVar2, f11, 1));
                }
                break;
            default:
                this.f14663b.w(this.c);
                break;
        }
    }
}
