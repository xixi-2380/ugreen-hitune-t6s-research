package Sd;

import Qd.d;
import Qd.h;
import Qd.p;
import Qd.q;
import Qd.x;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f4769h = c.f4774i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x[] f4770i = {new c(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f4771g;

    public a() {
        super(f4769h);
        x xVar = null;
        this.f4771g = new p(this, xVar, xVar, 2);
        this.f4339b = new c(new BigInteger(1, se.b.c("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC")));
        this.c = new c(new BigInteger(1, se.b.c("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93")));
        this.f4340d = new BigInteger(1, se.b.c("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123"));
        this.f4341e = BigInteger.valueOf(1L);
        this.f4342f = 2;
    }

    @Override // Qd.h
    public final h a() {
        return new a();
    }

    @Override // Qd.h
    public final x b(q[] qVarArr, int i3) {
        int[] iArr = new int[i3 * 16];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            q qVar = qVarArr[i11];
            p000a.a.u(i10, ((c) qVar.f4354b).f4775h, iArr);
            p000a.a.u(i10 + 8, ((c) qVar.c).f4775h, iArr);
            i10 += 16;
        }
        return new Rd.a(this, i3, iArr, 1);
    }

    @Override // Qd.h
    public final q d(x xVar, x xVar2) {
        return new p(this, xVar, xVar2, 2);
    }

    @Override // Qd.h
    public final x h(BigInteger bigInteger) {
        return new c(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return f4769h.bitLength();
    }

    @Override // Qd.h
    public final q j() {
        return this.f4771g;
    }

    @Override // Qd.d, Qd.h
    public final x n(SecureRandom secureRandom) {
        int i3;
        int[] iArr = new int[8];
        do {
            byte[] bArr = new byte[32];
            do {
                secureRandom.nextBytes(bArr);
                org.bouncycastle.util.d.q(bArr, iArr, 8);
            } while (com.facebook.imagepipeline.nativecode.b.P(8, iArr, b.f4772a) == 0);
            i3 = 0;
            for (int i10 = 0; i10 < 8; i10++) {
                i3 |= iArr[i10];
            }
        } while (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0);
        return new c(iArr);
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 2;
    }
}
