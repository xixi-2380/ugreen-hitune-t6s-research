package Td;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: Td.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0258i extends Qd.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f5019h = C0259j.f5022i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qd.x[] f5020i = {new C0259j(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.p f5021g;

    public C0258i() {
        super(f5019h);
        Qd.x xVar = null;
        this.f5021g = new Qd.p(this, xVar, xVar, 7);
        this.f4339b = new C0259j(Qd.a.f4323a);
        this.c = new C0259j(BigInteger.valueOf(3L));
        this.f4340d = new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFE26F2FC170F69466A74DEFD8D"));
        this.f4341e = BigInteger.valueOf(1L);
        this.f4342f = 2;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new C0258i();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        int[] iArr = new int[i3 * 12];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            Q3.l.m(i10, ((C0259j) qVar.f4354b).f5023h, iArr);
            Q3.l.m(i10 + 6, ((C0259j) qVar.c).f5023h, iArr);
            i10 += 12;
        }
        return new Rd.a(this, i3, iArr, 6);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.p(this, xVar, xVar2, 7);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new C0259j(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return f5019h.bitLength();
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f5021g;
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
            } while (com.facebook.imagepipeline.nativecode.b.P(6, iArr, AbstractC0251b.j) == 0);
            i3 = 0;
            for (int i10 = 0; i10 < 6; i10++) {
                i3 |= iArr[i10];
            }
        } while (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0);
        return new C0259j(iArr);
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 2;
    }
}
