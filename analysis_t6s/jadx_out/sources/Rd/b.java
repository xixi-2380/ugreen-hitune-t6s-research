package Rd;

import Qd.h;
import Qd.p;
import Qd.q;
import Qd.x;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends Qd.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f4600h = d.f4605i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f4601i;
    public static final BigInteger j;
    public static final x[] k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f4602g;

    static {
        BigInteger bigInteger = new BigInteger(1, se.b.c("2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA984914A144"));
        f4601i = bigInteger;
        j = new BigInteger(1, se.b.c("7B425ED097B425ED097B425ED097B425ED097B425ED097B4260B5E9C7710C864"));
        k = new x[]{new d(Qd.a.f4324b), new d(bigInteger)};
    }

    public b() {
        super(f4600h);
        x xVar = null;
        this.f4602g = new p(this, xVar, xVar, 1);
        this.f4339b = new d(f4601i);
        this.c = new d(j);
        this.f4340d = new BigInteger(1, se.b.c("1000000000000000000000000000000014DEF9DEA2F79CD65812631A5CF5D3ED"));
        this.f4341e = BigInteger.valueOf(8L);
        this.f4342f = 4;
    }

    @Override // Qd.h
    public final h a() {
        return new b();
    }

    @Override // Qd.h
    public final x b(q[] qVarArr, int i3) {
        int[] iArr = new int[i3 * 16];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            q qVar = qVarArr[i11];
            p000a.a.u(i10, ((d) qVar.f4354b).f4606h, iArr);
            p000a.a.u(i10 + 8, ((d) qVar.c).f4606h, iArr);
            i10 += 16;
        }
        return new a(this, i3, iArr, 0);
    }

    @Override // Qd.h
    public final q d(x xVar, x xVar2) {
        return new p(this, xVar, xVar2, 1);
    }

    @Override // Qd.h
    public final x h(BigInteger bigInteger) {
        return new d(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return f4600h.bitLength();
    }

    @Override // Qd.h
    public final q j() {
        return this.f4602g;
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
                iArr[7] = iArr[7] & Integer.MAX_VALUE;
            } while (com.facebook.imagepipeline.nativecode.b.P(8, iArr, c.f4603a) == 0);
            i3 = 0;
            for (int i10 = 0; i10 < 8; i10++) {
                i3 |= iArr[i10];
            }
        } while (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0);
        return new d(iArr);
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 4;
    }
}
