package Td;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class J extends Qd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qd.x[] f4942h = {new I(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.o f4943g;

    public J() {
        super(193, 15, 0, 0);
        Qd.x xVar = null;
        this.f4943g = new Qd.o(this, xVar, xVar, 8);
        this.f4339b = new I(new BigInteger(1, se.b.c("0017858FEB7A98975169E171F77B4087DE098AC8A911DF7B01")));
        this.c = new I(new BigInteger(1, se.b.c("00FDFB49BFE6C3A89FACADAA7A1E5BBC7CC1C2E5D831478814")));
        this.f4340d = new BigInteger(1, se.b.c("01000000000000000000000000C7F34A778F443ACC920EBA49"));
        this.f4341e = BigInteger.valueOf(2L);
        this.f4342f = 6;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new J();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        long[] jArr = new long[i3 * 8];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            p000a.a.v(i10, ((I) qVar.f4354b).f4941h, jArr);
            p000a.a.v(i10 + 4, ((I) qVar.c).f4941h, jArr);
            i10 += 8;
        }
        return new Rd.a(this, i3, jArr, 21);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.o(this, xVar, xVar2, 8);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new I(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return 193;
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f4943g;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 6;
    }
}
