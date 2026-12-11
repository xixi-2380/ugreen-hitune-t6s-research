package Td;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: Td.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0260k extends Qd.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f5024h = C0261l.f5027i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qd.x[] f5025i = {new C0261l(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.p f5026g;

    public C0260k() {
        super(f5024h);
        Qd.x xVar = null;
        this.f5026g = new Qd.p(this, xVar, xVar, 8);
        this.f4339b = new C0261l(new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFC")));
        this.c = new C0261l(new BigInteger(1, se.b.c("64210519E59C80E70FA7E9AB72243049FEB8DEECC146B9B1")));
        this.f4340d = new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFF99DEF836146BC9B1B4D22831"));
        this.f4341e = BigInteger.valueOf(1L);
        this.f4342f = 2;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new C0260k();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        int[] iArr = new int[i3 * 12];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            Q3.l.m(i10, ((C0261l) qVar.f4354b).f5028h, iArr);
            Q3.l.m(i10 + 6, ((C0261l) qVar.c).f5028h, iArr);
            i10 += 12;
        }
        return new Rd.a(this, i3, iArr, 7);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.p(this, xVar, xVar2, 8);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new C0261l(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return f5024h.bitLength();
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f5026g;
    }

    @Override // Qd.d, Qd.h
    public final Qd.x n(SecureRandom secureRandom) {
        int i3;
        int[] iArr = new int[6];
        do {
            byte[] bArr = new byte[24];
            do {
                secureRandom.nextBytes(bArr);
                org.bouncycastle.util.d.q(bArr, iArr, 6);
            } while (com.facebook.imagepipeline.nativecode.b.P(6, iArr, AbstractC0251b.f4992m) == 0);
            i3 = 0;
            for (int i10 = 0; i10 < 6; i10++) {
                i3 |= iArr[i10];
            }
        } while (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0);
        return new C0261l(iArr);
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 2;
    }
}
