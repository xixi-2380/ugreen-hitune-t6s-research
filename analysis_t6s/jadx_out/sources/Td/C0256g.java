package Td;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: Td.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0256g extends Qd.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f5014h = C0257h.f5017i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qd.x[] f5015i = {new C0257h(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.p f5016g;

    public C0256g() {
        super(f5014h);
        Qd.x xVar = null;
        this.f5016g = new Qd.p(this, xVar, xVar, 6);
        this.f4339b = new C0257h(new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70")));
        this.c = new C0257h(new BigInteger(1, se.b.c("B4E134D3FB59EB8BAB57274904664D5AF50388BA")));
        this.f4340d = new BigInteger(1, se.b.c("0100000000000000000000351EE786A818F3A1A16B"));
        this.f4341e = BigInteger.valueOf(1L);
        this.f4342f = 2;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new C0256g();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        int[] iArr = new int[i3 * 10];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            J.c.q(i10, ((C0257h) qVar.f4354b).f5018h, iArr);
            J.c.q(i10 + 5, ((C0257h) qVar.c).f5018h, iArr);
            i10 += 10;
        }
        return new Rd.a(this, i3, iArr, 5);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.p(this, xVar, xVar2, 6);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new C0257h(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return f5014h.bitLength();
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f5016g;
    }

    @Override // Qd.d, Qd.h
    public final Qd.x n(SecureRandom secureRandom) {
        int i3;
        int[] iArr = new int[5];
        do {
            byte[] bArr = new byte[20];
            do {
                secureRandom.nextBytes(bArr);
                org.bouncycastle.util.d.q(bArr, iArr, 5);
            } while (com.facebook.imagepipeline.nativecode.b.P(5, iArr, AbstractC0251b.f4988g) == 0);
            i3 = 0;
            for (int i10 = 0; i10 < 5; i10++) {
                i3 |= iArr[i10];
            }
        } while (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0);
        return new C0257h(iArr);
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 2;
    }
}
