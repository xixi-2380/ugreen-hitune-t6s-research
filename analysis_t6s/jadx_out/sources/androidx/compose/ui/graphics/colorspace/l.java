package androidx.compose.ui.graphics.colorspace;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f11208b;

    public /* synthetic */ l(o oVar, int i3) {
        this.f11207a = i3;
        this.f11208b = oVar;
    }

    @Override // androidx.compose.ui.graphics.colorspace.h
    public final double b(double d10) {
        switch (this.f11207a) {
            case 0:
                o oVar = this.f11208b;
                return p000a.a.n(oVar.k.b(d10), oVar.f11215e, oVar.f11216f);
            default:
                o oVar2 = this.f11208b;
                return oVar2.f11222n.b(p000a.a.n(d10, oVar2.f11215e, oVar2.f11216f));
        }
    }
}
