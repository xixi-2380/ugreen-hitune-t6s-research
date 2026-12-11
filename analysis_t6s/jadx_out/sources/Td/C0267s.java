package Td;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: Td.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0267s extends Qd.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f5044h = C0268t.f5047i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qd.x[] f5045i = {new C0268t(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.p f5046g;

    public C0267s() {
        super(f5044h);
        Qd.x xVar = null;
        this.f5046g = new Qd.p(this, xVar, xVar, 12);
        this.f4339b = new C0268t(new BigInteger(1, se.b.c("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFC")));
        this.c = new C0268t(new BigInteger(1, se.b.c("5AC635D8AA3A93E7B3EBBD55769886BC651D06B0CC53B0F63BCE3C3E27D2604B")));
        this.f4340d = new BigInteger(1, se.b.c("FFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC632551"));
        this.f4341e = BigInteger.valueOf(1L);
        this.f4342f = 2;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new C0267s();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        int[] iArr = new int[i3 * 16];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            p000a.a.u(i10, ((C0268t) qVar.f4354b).f5048h, iArr);
            p000a.a.u(i10 + 8, ((C0268t) qVar.c).f5048h, iArr);
            i10 += 16;
        }
        return new Rd.a(this, i3, iArr, 11);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.p(this, xVar, xVar2, 12);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new C0268t(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return f5044h.bitLength();
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f5046g;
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
            } while (com.facebook.imagepipeline.nativecode.b.P(8, iArr, AbstractC0251b.f5002y) == 0);
            i3 = 0;
            for (int i10 = 0; i10 < 8; i10++) {
                i3 |= iArr[i10];
            }
        } while (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0);
        return new C0268t(iArr);
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 2;
    }
}
