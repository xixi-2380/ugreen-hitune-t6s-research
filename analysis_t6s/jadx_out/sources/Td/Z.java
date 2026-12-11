package Td;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class Z extends Qd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qd.x[] f4967h = {new X(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.o f4968g;

    public Z() {
        super(571, 2, 5, 10);
        Qd.x xVar = null;
        this.f4968g = new Qd.o(this, xVar, xVar, 17);
        this.f4339b = new X(BigInteger.valueOf(0L));
        this.c = new X(BigInteger.valueOf(1L));
        this.f4340d = new BigInteger(1, se.b.c("020000000000000000000000000000000000000000000000000000000000000000000000131850E1F19A63E4B391A8DB917F4138B630D84BE5D639381E91DEB45CFE778F637C1001"));
        this.f4341e = BigInteger.valueOf(4L);
        this.f4342f = 6;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new Z();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        long[] jArr = new long[i3 * 18];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            com.bumptech.glide.e.j(i10, ((X) qVar.f4354b).f4964h, jArr);
            com.bumptech.glide.e.j(i10 + 9, ((X) qVar.c).f4964h, jArr);
            i10 += 18;
        }
        return new Y(this, i3, jArr, 0);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.o(this, xVar, xVar2, 17);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new X(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return 571;
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f4968g;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 6;
    }
}
