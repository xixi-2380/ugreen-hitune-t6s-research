package E1;

import com.airbnb.lottie.w;
import p287y1.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1223b;
    public final D1.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1224d;

    public o(String str, int i3, D1.a aVar, boolean z10) {
        this.f1222a = str;
        this.f1223b = i3;
        this.c = aVar;
        this.f1224d = z10;
    }

    @Override // E1.b
    public final p287y1.c a(w wVar, com.airbnb.lottie.j jVar, F1.b bVar) {
        return new t(wVar, bVar, this);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShapePath{name=");
        sb2.append(this.f1222a);
        sb2.append(", index=");
        return D0.c.m(sb2, this.f1223b, '}');
    }
}
