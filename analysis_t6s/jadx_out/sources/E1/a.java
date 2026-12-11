package E1;

import com.airbnb.lottie.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D1.g f1171b;
    public final D1.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1173e;

    public a(String str, D1.g gVar, D1.a aVar, boolean z10, boolean z11) {
        this.f1170a = str;
        this.f1171b = gVar;
        this.c = aVar;
        this.f1172d = z10;
        this.f1173e = z11;
    }

    @Override // E1.b
    public final p287y1.c a(w wVar, com.airbnb.lottie.j jVar, F1.b bVar) {
        return new p287y1.f(wVar, bVar, this);
    }
}
