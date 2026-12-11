package Qd;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BigInteger f4335g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BigInteger f4336h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p f4337i;

    public g(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
        super(bigInteger);
        this.f4335g = bigInteger;
        int iBitLength = bigInteger.bitLength();
        x xVar = null;
        this.f4336h = (iBitLength < 96 || bigInteger.shiftRight(iBitLength + (-64)).longValue() != -1) ? null : a.f4324b.shiftLeft(iBitLength).subtract(bigInteger);
        this.f4337i = new p(this, xVar, xVar, 0);
        this.f4339b = h(bigInteger2);
        this.c = h(bigInteger3);
        this.f4340d = bigInteger4;
        this.f4341e = bigInteger5;
        this.f4342f = 4;
    }

    @Override // Qd.h
    public final h a() {
        BigInteger bigInteger = this.f4335g;
        BigInteger bigInteger2 = this.f4336h;
        x xVar = this.f4339b;
        x xVar2 = this.c;
        BigInteger bigInteger3 = this.f4340d;
        BigInteger bigInteger4 = this.f4341e;
        g gVar = new g(bigInteger);
        gVar.f4335g = bigInteger;
        gVar.f4336h = bigInteger2;
        x xVar3 = null;
        gVar.f4337i = new p(gVar, xVar3, xVar3, 0);
        gVar.f4339b = xVar;
        gVar.c = xVar2;
        gVar.f4340d = bigInteger3;
        gVar.f4341e = bigInteger4;
        gVar.f4342f = 4;
        return gVar;
    }

    @Override // Qd.h
    public final q d(x xVar, x xVar2) {
        return new p(this, xVar, xVar2, 0);
    }

    @Override // Qd.h
    public final x h(BigInteger bigInteger) {
        return new l(this.f4335g, this.f4336h, bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return this.f4335g.bitLength();
    }

    @Override // Qd.h
    public final q j() {
        return this.f4337i;
    }

    @Override // Qd.h
    public final q k(q qVar) {
        int i3;
        return (this == qVar.f4353a || this.f4342f != 2 || qVar.l() || !((i3 = qVar.f4353a.f4342f) == 2 || i3 == 3 || i3 == 4)) ? super.k(qVar) : new p(this, h(qVar.f4354b.w()), h(qVar.c.w()), new x[]{h(qVar.f4355d[0].w())}, 0);
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 0 || i3 == 1 || i3 == 2 || i3 == 4;
    }
}
