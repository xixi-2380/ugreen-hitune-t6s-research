package Td;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class D extends Qd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qd.x[] f4932h = {new B(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.o f4933g;

    public D() {
        super(131, 2, 3, 8);
        Qd.x xVar = null;
        this.f4933g = new Qd.o(this, xVar, xVar, 4);
        this.f4339b = new B(new BigInteger(1, se.b.c("03E5A88919D7CAFCBF415F07C2176573B2")));
        this.c = new B(new BigInteger(1, se.b.c("04B8266A46C55657AC734CE38F018F2192")));
        this.f4340d = new BigInteger(1, se.b.c("0400000000000000016954A233049BA98F"));
        this.f4341e = BigInteger.valueOf(2L);
        this.f4342f = 6;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new D();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        long[] jArr = new long[i3 * 6];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            Q3.l.n(i10, ((B) qVar.f4354b).f4929h, jArr);
            Q3.l.n(i10 + 3, ((B) qVar.c).f4929h, jArr);
            i10 += 6;
        }
        return new Rd.a(this, i3, jArr, 17);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.o(this, xVar, xVar2, 4);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new B(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return 131;
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f4933g;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 6;
    }
}
