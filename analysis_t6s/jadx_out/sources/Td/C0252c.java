package Td;

import java.math.BigInteger;

/* JADX INFO: renamed from: Td.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0252c extends Qd.j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f5004i = new BigInteger(1, se.b.c("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f5005h;

    public C0252c(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f5004i) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP128R1FieldElement");
        }
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 128) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[4];
        for (int i3 = 0; i3 < 4; i3++) {
            iArr[i3] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        if ((iArr[3] >>> 1) >= 2147483646) {
            int[] iArr2 = AbstractC0251b.f4983a;
            if (G2.a.z(iArr, iArr2)) {
                long j = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
                iArr[0] = (int) j;
                long j2 = ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L)) + (j >> 32);
                iArr[1] = (int) j2;
                long j3 = ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L)) + (j2 >> 32);
                iArr[2] = (int) j3;
                iArr[3] = (int) (((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L)) + (j3 >> 32));
            }
        }
        this.f5005h = iArr;
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        int[] iArr = new int[4];
        AbstractC0251b.a(this.f5005h, ((C0252c) xVar).f5005h, iArr);
        return new C0252c(iArr);
    }

    @Override // Qd.x
    public final Qd.x b() {
        int[] iArr = new int[4];
        if (com.facebook.imagepipeline.nativecode.b.H(4, this.f5005h, iArr) != 0 || ((iArr[3] >>> 1) >= 2147483646 && G2.a.z(iArr, AbstractC0251b.f4983a))) {
            AbstractC0251b.o(iArr);
        }
        return new C0252c(iArr);
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        int[] iArr = new int[4];
        F0.a.m(AbstractC0251b.f4983a, ((C0252c) xVar).f5005h, iArr);
        AbstractC0251b.X(iArr, this.f5005h, iArr);
        return new C0252c(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0252c)) {
            return false;
        }
        int[] iArr = ((C0252c) obj).f5005h;
        for (int i3 = 3; i3 >= 0; i3--) {
            if (this.f5005h[i3] != iArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // Qd.x
    public final int g() {
        return f5004i.bitLength();
    }

    public final int hashCode() {
        return f5004i.hashCode() ^ org.bouncycastle.util.d.j(this.f5005h, 4);
    }

    @Override // Qd.x
    public final Qd.x i() {
        int[] iArr = new int[4];
        F0.a.m(AbstractC0251b.f4983a, this.f5005h, iArr);
        return new C0252c(iArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return G2.a.A(this.f5005h);
    }

    @Override // Qd.x
    public final boolean k() {
        return G2.a.C(this.f5005h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        int[] iArr = new int[4];
        AbstractC0251b.X(this.f5005h, ((C0252c) xVar).f5005h, iArr);
        return new C0252c(iArr);
    }

    @Override // Qd.x
    public final Qd.x p() {
        int[] iArr;
        int[] iArr2 = new int[4];
        int[] iArr3 = AbstractC0251b.f4983a;
        int i3 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f5005h;
            if (i3 >= 4) {
                break;
            }
            i10 |= iArr[i3];
            i3++;
        }
        if (((((i10 >>> 1) | (i10 & 1)) - 1) >> 31) != 0) {
            G2.a.Q(iArr3, iArr3, iArr2);
        } else {
            G2.a.Q(iArr3, iArr, iArr2);
        }
        return new C0252c(iArr2);
    }

    @Override // Qd.x
    public final Qd.x q() {
        int[] iArr = this.f5005h;
        if (G2.a.C(iArr) || G2.a.A(iArr)) {
            return this;
        }
        int[] iArr2 = new int[4];
        AbstractC0251b.a1(iArr, iArr2);
        AbstractC0251b.X(iArr2, iArr, iArr2);
        int[] iArr3 = new int[4];
        AbstractC0251b.p1(2, iArr2, iArr3);
        AbstractC0251b.X(iArr3, iArr2, iArr3);
        int[] iArr4 = new int[4];
        AbstractC0251b.p1(4, iArr3, iArr4);
        AbstractC0251b.X(iArr4, iArr3, iArr4);
        AbstractC0251b.p1(2, iArr4, iArr3);
        AbstractC0251b.X(iArr3, iArr2, iArr3);
        AbstractC0251b.p1(10, iArr3, iArr2);
        AbstractC0251b.X(iArr2, iArr3, iArr2);
        AbstractC0251b.p1(10, iArr2, iArr4);
        AbstractC0251b.X(iArr4, iArr3, iArr4);
        AbstractC0251b.a1(iArr4, iArr3);
        AbstractC0251b.X(iArr3, iArr, iArr3);
        AbstractC0251b.p1(95, iArr3, iArr3);
        AbstractC0251b.a1(iArr3, iArr4);
        for (int i3 = 3; i3 >= 0; i3--) {
            if (iArr[i3] != iArr4[i3]) {
                return null;
            }
        }
        return new C0252c(iArr3);
    }

    @Override // Qd.x
    public final Qd.x r() {
        int[] iArr = new int[4];
        AbstractC0251b.a1(this.f5005h, iArr);
        return new C0252c(iArr);
    }

    @Override // Qd.x
    public final Qd.x u(Qd.x xVar) {
        int[] iArr = new int[4];
        AbstractC0251b.H1(this.f5005h, ((C0252c) xVar).f5005h, iArr);
        return new C0252c(iArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return (this.f5005h[0] & 1) == 1;
    }

    @Override // Qd.x
    public final BigInteger w() {
        byte[] bArr = new byte[16];
        for (int i3 = 0; i3 < 4; i3++) {
            int i10 = this.f5005h[i3];
            if (i10 != 0) {
                org.bouncycastle.util.d.n(i10, (3 - i3) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    public C0252c(int[] iArr) {
        super(2);
        this.f5005h = iArr;
    }
}
