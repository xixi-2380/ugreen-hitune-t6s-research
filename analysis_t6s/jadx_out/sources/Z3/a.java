package Z3;

import C4.G;
import R3.r;
import R3.s;
import R3.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f6500a;

    public a(b bVar) {
        this.f6500a = bVar;
    }

    @Override // R3.s
    public final r c(long j) {
        b bVar = this.f6500a;
        long j2 = (((long) bVar.f6503d.f6536i) * j) / 1000000;
        long j3 = bVar.f6502b;
        long j9 = bVar.c;
        t tVar = new t(j, G.h(((((j9 - j3) * j2) / bVar.f6505f) + j3) - 30000, j3, j9 - 1));
        return new r(tVar, tVar);
    }

    @Override // R3.s
    public final boolean e() {
        return true;
    }

    @Override // R3.s
    public final long i() {
        b bVar = this.f6500a;
        return (bVar.f6505f * 1000000) / ((long) bVar.f6503d.f6536i);
    }
}
