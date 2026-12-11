package Td;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class K extends Qd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qd.x[] f4944h = {new I(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.o f4945g;

    public K() {
        super(193, 15, 0, 0);
        Qd.x xVar = null;
        this.f4945g = new Qd.o(this, xVar, xVar, 9);
        this.f4339b = new I(new BigInteger(1, se.b.c("0163F35A5137C2CE3EA6ED8667190B0BC43ECD69977702709B")));
        this.c = new I(new BigInteger(1, se.b.c("00C9BB9E8927D4D64C377E2AB2856A5B16E3EFB7F61D4316AE")));
        this.f4340d = new BigInteger(1, se.b.c("010000000000000000000000015AAB561B005413CCD4EE99D5"));
        this.f4341e = BigInteger.valueOf(2L);
        this.f4342f = 6;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new K();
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
        return new Rd.a(this, i3, jArr, 22);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.o(this, xVar, xVar2, 9);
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
        return this.f4945g;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 6;
    }
}
