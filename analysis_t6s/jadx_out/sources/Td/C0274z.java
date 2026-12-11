package Td;

import java.math.BigInteger;

/* JADX INFO: renamed from: Td.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0274z extends Qd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qd.x[] f5060h = {new C0273y(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.o f5061g;

    public C0274z() {
        super(113, 9, 0, 0);
        this.f5061g = new Qd.o(this, null, null, 1);
        this.f4339b = new C0273y(new BigInteger(1, se.b.c("003088250CA6E7C7FE649CE85820F7")));
        this.c = new C0273y(new BigInteger(1, se.b.c("00E8BEE4D3E2260744188BE0E9C723")));
        this.f4340d = new BigInteger(1, se.b.c("0100000000000000D9CCEC8A39E56F"));
        this.f4341e = BigInteger.valueOf(2L);
        this.f4342f = 6;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new C0274z();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        long[] jArr = new long[i3 * 4];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            G2.a.i(i10, ((C0273y) qVar.f4354b).f5059h, jArr);
            G2.a.i(i10 + 2, ((C0273y) qVar.c).f5059h, jArr);
            i10 += 4;
        }
        return new Rd.a(this, i3, jArr, 14);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.o(this, xVar, xVar2, 1);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new C0273y(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return 113;
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f5061g;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 6;
    }
}
