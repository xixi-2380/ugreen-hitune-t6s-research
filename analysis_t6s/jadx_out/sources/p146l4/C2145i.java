package p146l4;

import B4.n;
import C4.G;
import com.google.android.exoplayer2.Z;
import p301z4.b;

/* JADX INFO: renamed from: l4.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2145i implements o, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f35581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35582b;
    public final n c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC2137a f35583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o f35584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f35585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f35586g = -9223372036854775807L;

    public C2145i(q qVar, n nVar, long j) {
        this.f35581a = qVar;
        this.c = nVar;
        this.f35582b = j;
    }

    @Override // p146l4.o
    public final boolean a() {
        o oVar = this.f35584e;
        return oVar != null && oVar.a();
    }

    @Override // p146l4.o
    public final long b() {
        o oVar = this.f35584e;
        int i3 = G.f575a;
        return oVar.b();
    }

    @Override // p146l4.o
    public final void c(n nVar, long j) {
        this.f35585f = nVar;
        o oVar = this.f35584e;
        if (oVar != null) {
            long j2 = this.f35586g;
            if (j2 == -9223372036854775807L) {
                j2 = this.f35582b;
            }
            oVar.c(this, j2);
        }
    }

    @Override // p146l4.o
    public final long d(long j) {
        o oVar = this.f35584e;
        int i3 = G.f575a;
        return oVar.d(j);
    }

    @Override // p146l4.o
    public final long e(long j, Z z10) {
        o oVar = this.f35584e;
        int i3 = G.f575a;
        return oVar.e(j, z10);
    }

    @Override // p146l4.o
    public final long f() {
        o oVar = this.f35584e;
        int i3 = G.f575a;
        return oVar.f();
    }

    @Override // p146l4.o
    public final void g() {
        o oVar = this.f35584e;
        if (oVar != null) {
            oVar.g();
        }
    }

    @Override // p146l4.o
    public final void h(long j) {
        o oVar = this.f35584e;
        int i3 = G.f575a;
        oVar.h(j);
    }

    @Override // p146l4.o
    public final boolean i(long j) {
        o oVar = this.f35584e;
        return oVar != null && oVar.i(j);
    }

    @Override // p146l4.o
    public final long j(b[] bVarArr, boolean[] zArr, H[] hArr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.f35586g;
        if (j3 == -9223372036854775807L || j != this.f35582b) {
            j2 = j;
        } else {
            this.f35586g = -9223372036854775807L;
            j2 = j3;
        }
        o oVar = this.f35584e;
        int i3 = G.f575a;
        return oVar.j(bVarArr, zArr, hArr, zArr2, j2);
    }

    @Override // p146l4.n
    public final void k(o oVar) {
        n nVar = this.f35585f;
        int i3 = G.f575a;
        nVar.k(this);
    }

    @Override // p146l4.n
    public final void l(o oVar) {
        n nVar = this.f35585f;
        int i3 = G.f575a;
        nVar.l(this);
    }

    @Override // p146l4.o
    public final L m() {
        o oVar = this.f35584e;
        int i3 = G.f575a;
        return oVar.m();
    }

    @Override // p146l4.o
    public final long o() {
        o oVar = this.f35584e;
        int i3 = G.f575a;
        return oVar.o();
    }

    @Override // p146l4.o
    public final void p(long j) {
        o oVar = this.f35584e;
        int i3 = G.f575a;
        oVar.p(j);
    }
}
