package Td;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class C extends Qd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qd.x[] f4930h = {new B(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.o f4931g;

    public C() {
        super(131, 2, 3, 8);
        this.f4931g = new Qd.o(this, null, null, 3);
        this.f4339b = new B(new BigInteger(1, se.b.c("07A11B09A76B562144418FF3FF8C2570B8")));
        this.c = new B(new BigInteger(1, se.b.c("0217C05610884B63B9C6C7291678F9D341")));
        this.f4340d = new BigInteger(1, se.b.c("0400000000000000023123953A9464B54D"));
        this.f4341e = BigInteger.valueOf(2L);
        this.f4342f = 6;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new C();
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
        return new Rd.a(this, i3, jArr, 16);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.o(this, xVar, xVar2, 3);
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
        return this.f4931g;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 6;
    }
}
