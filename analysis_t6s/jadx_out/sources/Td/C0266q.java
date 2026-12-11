package Td;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: Td.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0266q extends Qd.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f5039h = r.f5042i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qd.x[] f5040i = {new r(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.p f5041g;

    public C0266q() {
        super(f5039h);
        Qd.x xVar = null;
        this.f5041g = new Qd.p(this, xVar, xVar, 11);
        this.f4339b = new r(Qd.a.f4323a);
        this.c = new r(BigInteger.valueOf(7L));
        this.f4340d = new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEBAAEDCE6AF48A03BBFD25E8CD0364141"));
        this.f4341e = BigInteger.valueOf(1L);
        this.f4342f = 2;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new C0266q();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        int[] iArr = new int[i3 * 16];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            p000a.a.u(i10, ((r) qVar.f4354b).f5043h, iArr);
            p000a.a.u(i10 + 8, ((r) qVar.c).f5043h, iArr);
            i10 += 16;
        }
        return new Rd.a(this, i3, iArr, 10);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.p(this, xVar, xVar2, 11);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new r(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return f5039h.bitLength();
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f5041g;
    }

    @Override // Qd.d, Qd.h
    public final Qd.x n(SecureRandom secureRandom) {
        int i3;
        int[] iArr = new int[8];
        do {
            byte[] bArr = new byte[32];
            do {
                secureRandom.nextBytes(bArr);
                org.bouncycastle.util.d.q(bArr, iArr, 8);
            } while (com.facebook.imagepipeline.nativecode.b.P(8, iArr, AbstractC0251b.f5001v) == 0);
            i3 = 0;
            for (int i10 = 0; i10 < 8; i10++) {
                i3 |= iArr[i10];
            }
        } while (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0);
        return new r(iArr);
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 2;
    }
}
