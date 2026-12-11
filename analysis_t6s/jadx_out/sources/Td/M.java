package Td;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class M extends Qd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qd.x[] f4947h = {new L(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.o f4948g;

    public M() {
        super(233, 74, 0, 0);
        Qd.x xVar = null;
        this.f4948g = new Qd.o(this, xVar, xVar, 10);
        this.f4339b = new L(BigInteger.valueOf(0L));
        this.c = new L(BigInteger.valueOf(1L));
        this.f4340d = new BigInteger(1, se.b.c("8000000000000000000000000000069D5BB915BCD46EFB1AD5F173ABDF"));
        this.f4341e = BigInteger.valueOf(4L);
        this.f4342f = 6;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new M();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        long[] jArr = new long[i3 * 8];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            p000a.a.v(i10, ((L) qVar.f4354b).f4946h, jArr);
            p000a.a.v(i10 + 4, ((L) qVar.c).f4946h, jArr);
            i10 += 8;
        }
        return new Rd.a(this, i3, jArr, 23);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.o(this, xVar, xVar2, 10);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new L(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return 233;
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f4948g;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 6;
    }
}
