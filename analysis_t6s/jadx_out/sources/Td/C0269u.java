package Td;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: Td.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0269u extends Qd.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f5049h = C0270v.f5052i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qd.x[] f5050i = {new C0270v(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.p f5051g;

    public C0269u() {
        super(f5049h);
        Qd.x xVar = null;
        this.f5051g = new Qd.p(this, xVar, xVar, 13);
        this.f4339b = new C0270v(new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFC")));
        this.c = new C0270v(new BigInteger(1, se.b.c("B3312FA7E23EE7E4988E056BE3F82D19181D9C6EFE8141120314088F5013875AC656398D8A2ED19D2A85C8EDD3EC2AEF")));
        this.f4340d = new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC7634D81F4372DDF581A0DB248B0A77AECEC196ACCC52973"));
        this.f4341e = BigInteger.valueOf(1L);
        this.f4342f = 2;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new C0269u();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        int[] iArr = new int[i3 * 24];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            System.arraycopy(((C0270v) qVar.f4354b).f5053h, 0, iArr, i10, 12);
            System.arraycopy(((C0270v) qVar.c).f5053h, 0, iArr, i10 + 12, 12);
            i10 += 24;
        }
        return new Rd.a(this, i3, iArr, 12);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.p(this, xVar, xVar2, 13);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new C0270v(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return f5049h.bitLength();
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f5051g;
    }

    @Override // Qd.d, Qd.h
    public final Qd.x n(SecureRandom secureRandom) {
        int i3;
        int[] iArr = new int[12];
        do {
            byte[] bArr = new byte[48];
            do {
                secureRandom.nextBytes(bArr);
                org.bouncycastle.util.d.q(bArr, iArr, 12);
            } while (com.facebook.imagepipeline.nativecode.b.P(12, iArr, AbstractC0251b.f4975A) == 0);
            i3 = 0;
            for (int i10 = 0; i10 < 12; i10++) {
                i3 |= iArr[i10];
            }
        } while (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0);
        return new C0270v(iArr);
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 2;
    }
}
