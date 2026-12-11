package V3;

import R3.r;
import R3.s;
import R3.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f5297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Gb.a f5298b;

    public c(Gb.a aVar, s sVar) {
        this.f5298b = aVar;
        this.f5297a = sVar;
    }

    @Override // R3.s
    public final r c(long j) {
        r rVarC = this.f5297a.c(j);
        t tVar = rVarC.f4486a;
        long j2 = tVar.f4488a;
        long j3 = tVar.f4489b;
        long j9 = this.f5298b.f2323b;
        t tVar2 = new t(j2, j3 + j9);
        t tVar3 = rVarC.f4487b;
        return new r(tVar2, new t(tVar3.f4488a, tVar3.f4489b + j9));
    }

    @Override // R3.s
    public final boolean e() {
        return this.f5297a.e();
    }

    @Override // R3.s
    public final long i() {
        return this.f5297a.i();
    }
}
