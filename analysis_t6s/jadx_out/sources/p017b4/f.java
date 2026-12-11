package p017b4;

import C4.G;
import R3.r;
import R3.s;
import R3.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f13869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13870b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f13871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f13872e;

    public f(e eVar, int i3, long j, long j2) {
        this.f13869a = eVar;
        this.f13870b = i3;
        this.c = j;
        long j3 = (j2 - j) / ((long) eVar.f13866e);
        this.f13871d = j3;
        this.f13872e = G.u(j3 * ((long) i3), 1000000L, eVar.f13865d);
    }

    @Override // R3.s
    public final r c(long j) {
        e eVar = this.f13869a;
        long j2 = ((long) eVar.f13865d) * j;
        int i3 = this.f13870b;
        long j3 = this.f13871d - 1;
        long jH = G.h(j2 / (((long) i3) * 1000000), 0L, j3);
        int i10 = eVar.f13866e;
        long j9 = this.c;
        long jU = G.u(jH * ((long) i3), 1000000L, eVar.f13865d);
        t tVar = new t(jU, (((long) i10) * jH) + j9);
        if (jU >= j || jH == j3) {
            return new r(tVar, tVar);
        }
        long j10 = jH + 1;
        return new r(tVar, new t(G.u(j10 * ((long) i3), 1000000L, eVar.f13865d), (((long) i10) * j10) + j9));
    }

    @Override // R3.s
    public final boolean e() {
        return true;
    }

    @Override // R3.s
    public final long i() {
        return this.f13872e;
    }
}
