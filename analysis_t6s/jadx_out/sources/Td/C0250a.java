package Td;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: Td.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0250a extends Qd.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f4969h = C0252c.f5004i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qd.x[] f4970i = {new C0252c(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.p f4971g;

    public C0250a() {
        super(f4969h);
        Qd.x xVar = null;
        this.f4971g = new Qd.p(this, xVar, xVar, 3);
        this.f4339b = new C0252c(new BigInteger(1, se.b.c("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.c = new C0252c(new BigInteger(1, se.b.c("E87579C11079F43DD824993C2CEE5ED3")));
        this.f4340d = new BigInteger(1, se.b.c("FFFFFFFE0000000075A30D1B9038A115"));
        this.f4341e = BigInteger.valueOf(1L);
        this.f4342f = 2;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new C0250a();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        int[] iArr = new int[i3 * 8];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            G2.a.h(i10, ((C0252c) qVar.f4354b).f5005h, iArr);
            G2.a.h(i10 + 4, ((C0252c) qVar.c).f5005h, iArr);
            i10 += 8;
        }
        return new Rd.a(this, i3, iArr, 2);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.p(this, xVar, xVar2, 3);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new C0252c(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return f4969h.bitLength();
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f4971g;
    }

    @Override // Qd.d, Qd.h
    public final Qd.x n(SecureRandom secureRandom) {
        int i3;
        int[] iArr = new int[4];
        do {
            byte[] bArr = new byte[16];
            do {
                secureRandom.nextBytes(bArr);
                org.bouncycastle.util.d.q(bArr, iArr, 4);
            } while (com.facebook.imagepipeline.nativecode.b.P(4, iArr, AbstractC0251b.f4983a) == 0);
            i3 = 0;
            for (int i10 = 0; i10 < 4; i10++) {
                i3 |= iArr[i10];
            }
        } while (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0);
        return new C0252c(iArr);
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 2;
    }
}
