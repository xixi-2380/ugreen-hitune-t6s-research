package Td;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: Td.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0271w extends Qd.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f5054h = C0272x.f5057i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qd.x[] f5055i = {new C0272x(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.p f5056g;

    public C0271w() {
        super(f5054h);
        Qd.x xVar = null;
        this.f5056g = new Qd.p(this, xVar, xVar, 14);
        this.f4339b = new C0272x(new BigInteger(1, se.b.c("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.c = new C0272x(new BigInteger(1, se.b.c("0051953EB9618E1C9A1F929A21A0B68540EEA2DA725B99B315F3B8B489918EF109E156193951EC7E937B1652C0BD3BB1BF073573DF883D2C34F1EF451FD46B503F00")));
        this.f4340d = new BigInteger(1, se.b.c("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFA51868783BF2F966B7FCC0148F709A5D03BB5C9B8899C47AEBB6FB71E91386409"));
        this.f4341e = BigInteger.valueOf(1L);
        this.f4342f = 2;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new C0271w();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        int[] iArr = new int[i3 * 34];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            System.arraycopy(((C0272x) qVar.f4354b).f5058h, 0, iArr, i10, 17);
            System.arraycopy(((C0272x) qVar.c).f5058h, 0, iArr, i10 + 17, 17);
            i10 += 34;
        }
        return new Rd.a(this, i3, iArr, 13);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.p(this, xVar, xVar2, 14);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new C0272x(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return f5054h.bitLength();
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f5056g;
    }

    @Override // Qd.d, Qd.h
    public final Qd.x n(SecureRandom secureRandom) {
        int i3;
        int[] iArr = new int[17];
        do {
            byte[] bArr = new byte[68];
            do {
                secureRandom.nextBytes(bArr);
                org.bouncycastle.util.d.q(bArr, iArr, 17);
                iArr[16] = iArr[16] & 511;
            } while (com.facebook.imagepipeline.nativecode.b.P(17, iArr, AbstractC0251b.f4978D) == 0);
            i3 = 0;
            for (int i10 = 0; i10 < 17; i10++) {
                i3 |= iArr[i10];
            }
        } while (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0);
        return new C0272x(iArr);
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 2;
    }
}
