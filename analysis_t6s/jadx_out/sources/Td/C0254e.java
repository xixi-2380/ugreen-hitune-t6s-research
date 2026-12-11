package Td;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: Td.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0254e extends Qd.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f5009h = C0255f.f5012i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qd.x[] f5010i = {new C0255f(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.p f5011g;

    public C0254e() {
        super(f5009h);
        Qd.x xVar = null;
        this.f5011g = new Qd.p(this, xVar, xVar, 5);
        this.f4339b = new C0255f(new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFC")));
        this.c = new C0255f(new BigInteger(1, se.b.c("1C97BEFC54BD7A8B65ACF89F81D4D4ADC565FA45")));
        this.f4340d = new BigInteger(1, se.b.c("0100000000000000000001F4C8F927AED3CA752257"));
        this.f4341e = BigInteger.valueOf(1L);
        this.f4342f = 2;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new C0254e();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        int[] iArr = new int[i3 * 10];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            J.c.q(i10, ((C0255f) qVar.f4354b).f5013h, iArr);
            J.c.q(i10 + 5, ((C0255f) qVar.c).f5013h, iArr);
            i10 += 10;
        }
        return new Rd.a(this, i3, iArr, 4);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.p(this, xVar, xVar2, 5);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new C0255f(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return f5009h.bitLength();
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f5011g;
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
            } while (com.facebook.imagepipeline.nativecode.b.P(5, iArr, AbstractC0251b.f4985d) == 0);
            i3 = 0;
            for (int i10 = 0; i10 < 5; i10++) {
                i3 |= iArr[i10];
            }
        } while (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0);
        return new C0255f(iArr);
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 2;
    }
}
