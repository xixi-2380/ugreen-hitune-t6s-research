package Td;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: Td.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0264o extends Qd.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f5034h = C0265p.f5037i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qd.x[] f5035i = {new C0265p(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.p f5036g;

    public C0264o() {
        super(f5034h);
        Qd.x xVar = null;
        this.f5036g = new Qd.p(this, xVar, xVar, 10);
        this.f4339b = new C0265p(new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFE")));
        this.c = new C0265p(new BigInteger(1, se.b.c("B4050A850C04B3ABF54132565044B0B7D7BFD8BA270B39432355FFB4")));
        this.f4340d = new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFF16A2E0B8F03E13DD29455C5C2A3D"));
        this.f4341e = BigInteger.valueOf(1L);
        this.f4342f = 2;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new C0264o();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        int[] iArr = new int[i3 * 14];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            R5.a.m(i10, ((C0265p) qVar.f4354b).f5038h, iArr);
            R5.a.m(i10 + 7, ((C0265p) qVar.c).f5038h, iArr);
            i10 += 14;
        }
        return new Rd.a(this, i3, iArr, 9);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.p(this, xVar, xVar2, 10);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new C0265p(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return f5034h.bitLength();
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f5036g;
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
            } while (com.facebook.imagepipeline.nativecode.b.P(7, iArr, AbstractC0251b.f4998s) == 0);
            i3 = 0;
            for (int i10 = 0; i10 < 7; i10++) {
                i3 |= iArr[i10];
            }
        } while (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0);
        return new C0265p(iArr);
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 2;
    }
}
