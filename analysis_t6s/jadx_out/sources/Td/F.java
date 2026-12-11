package Td;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class F extends Qd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qd.x[] f4935h = {new E(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.o f4936g;

    public F() {
        super(163, 3, 6, 7);
        Qd.x xVar = null;
        this.f4936g = new Qd.o(this, xVar, xVar, 5);
        E e10 = new E(BigInteger.valueOf(1L));
        this.f4339b = e10;
        this.c = e10;
        this.f4340d = new BigInteger(1, se.b.c("04000000000000000000020108A2E0CC0D99F8A5EF"));
        this.f4341e = BigInteger.valueOf(2L);
        this.f4342f = 6;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new F();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        long[] jArr = new long[i3 * 6];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            Q3.l.n(i10, ((E) qVar.f4354b).f4934h, jArr);
            Q3.l.n(i10 + 3, ((E) qVar.c).f4934h, jArr);
            i10 += 6;
        }
        return new Rd.a(this, i3, jArr, 18);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.o(this, xVar, xVar2, 5);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new E(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return 163;
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f4936g;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 6;
    }
}
