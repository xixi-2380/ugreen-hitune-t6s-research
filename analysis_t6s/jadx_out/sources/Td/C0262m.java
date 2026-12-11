package Td;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: Td.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0262m extends Qd.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f5029h = C0263n.f5032i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qd.x[] f5030i = {new C0263n(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.p f5031g;

    public C0262m() {
        super(f5029h);
        Qd.x xVar = null;
        this.f5031g = new Qd.p(this, xVar, xVar, 9);
        this.f4339b = new C0263n(Qd.a.f4323a);
        this.c = new C0263n(BigInteger.valueOf(5L));
        this.f4340d = new BigInteger(1, se.b.c("010000000000000000000000000001DCE8D2EC6184CAF0A971769FB1F7"));
        this.f4341e = BigInteger.valueOf(1L);
        this.f4342f = 2;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new C0262m();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        int[] iArr = new int[i3 * 14];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            R5.a.m(i10, ((C0263n) qVar.f4354b).f5033h, iArr);
            R5.a.m(i10 + 7, ((C0263n) qVar.c).f5033h, iArr);
            i10 += 14;
        }
        return new Rd.a(this, i3, iArr, 8);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.p(this, xVar, xVar2, 9);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new C0263n(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return f5029h.bitLength();
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f5031g;
    }

    @Override // Qd.d, Qd.h
    public final Qd.x n(SecureRandom secureRandom) {
        int i3;
        int[] iArr = new int[7];
        do {
            byte[] bArr = new byte[28];
            do {
                secureRandom.nextBytes(bArr);
                org.bouncycastle.util.d.q(bArr, iArr, 7);
            } while (com.facebook.imagepipeline.nativecode.b.P(7, iArr, AbstractC0251b.f4995p) == 0);
            i3 = 0;
            for (int i10 = 0; i10 < 7; i10++) {
                i3 |= iArr[i10];
            }
        } while (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0);
        return new C0263n(iArr);
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 2;
    }
}
