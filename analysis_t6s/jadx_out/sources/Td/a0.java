package Td;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends Qd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qd.x[] f4972h = {new X(Qd.a.f4324b)};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final X f4973i;
    public static final X j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.o f4974g;

    static {
        X x = new X(new BigInteger(1, se.b.c("02F40E7E2221F295DE297117B7F3D62F5C6A97FFCB8CEFF1CD6BA8CE4A9A18AD84FFABBD8EFA59332BE7AD6756A66E294AFD185A78FF12AA520E4DE739BACA0C7FFEFF7F2955727A")));
        f4973i = x;
        j = (X) x.q();
    }

    public a0() {
        super(571, 2, 5, 10);
        Qd.x xVar = null;
        this.f4974g = new Qd.o(this, xVar, xVar, 18);
        this.f4339b = new X(BigInteger.valueOf(1L));
        this.c = f4973i;
        this.f4340d = new BigInteger(1, se.b.c("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE661CE18FF55987308059B186823851EC7DD9CA1161DE93D5174D66E8382E9BB2FE84E47"));
        this.f4341e = BigInteger.valueOf(2L);
        this.f4342f = 6;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new a0();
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
        return new Y(this, i3, jArr, 1);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.o(this, xVar, xVar2, 18);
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
        return this.f4974g;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 6;
    }
}
