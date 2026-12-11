package p146l4;

import C4.G;
import com.google.android.exoplayer2.g0;
import com.google.android.exoplayer2.h0;
import com.google.android.exoplayer2.i0;

/* JADX INFO: renamed from: l4.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2146j extends AbstractC2142f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f35587e = new Object();
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f35588d;

    public C2146j(i0 i0Var, Object obj, Object obj2) {
        super(i0Var);
        this.c = obj;
        this.f35588d = obj2;
    }

    @Override // p146l4.AbstractC2142f, com.google.android.exoplayer2.i0
    public final int b(Object obj) {
        Object obj2;
        if (f35587e.equals(obj) && (obj2 = this.f35588d) != null) {
            obj = obj2;
        }
        return this.f35574b.b(obj);
    }

    @Override // com.google.android.exoplayer2.i0
    public final g0 f(int i3, g0 g0Var, boolean z10) {
        this.f35574b.f(i3, g0Var, z10);
        if (G.a(g0Var.f20797b, this.f35588d) && z10) {
            g0Var.f20797b = f35587e;
        }
        return g0Var;
    }

    @Override // p146l4.AbstractC2142f, com.google.android.exoplayer2.i0
    public final Object l(int i3) {
        Object objL = this.f35574b.l(i3);
        return G.a(objL, this.f35588d) ? f35587e : objL;
    }

    @Override // com.google.android.exoplayer2.i0
    public final h0 m(int i3, h0 h0Var, long j) {
        this.f35574b.m(i3, h0Var, j);
        if (G.a(h0Var.f20812a, this.c)) {
            h0Var.f20812a = h0.f20810p;
        }
        return h0Var;
    }
}
