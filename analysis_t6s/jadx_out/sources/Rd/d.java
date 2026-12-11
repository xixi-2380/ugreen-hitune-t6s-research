package Rd;

import Qd.j;
import Qd.x;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f4605i = p000a.a.A0(c.f4603a);
    public static final int[] j = {1242472624, -991028441, -1389370248, 792926214, 1039914919, 726466713, 1338105611, 730014848};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f4606h;

    public d(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f4605i) >= 0) {
            throw new IllegalArgumentException("x value invalid for Curve25519FieldElement");
        }
        int[] iArrE = p000a.a.E(bigInteger);
        while (true) {
            int[] iArr = c.f4603a;
            if (!p000a.a.O(iArrE, iArr)) {
                this.f4606h = iArrE;
                return;
            }
            p000a.a.z0(iArr, iArrE);
        }
    }

    @Override // Qd.x
    public final x a(x xVar) {
        int[] iArr = new int[8];
        p000a.a.d(this.f4606h, ((d) xVar).f4606h, iArr);
        if (p000a.a.O(iArr, c.f4603a)) {
            c.f(iArr);
        }
        return new d(iArr);
    }

    @Override // Qd.x
    public final x b() {
        int[] iArr = new int[8];
        com.facebook.imagepipeline.nativecode.b.H(8, this.f4606h, iArr);
        if (p000a.a.O(iArr, c.f4603a)) {
            c.f(iArr);
        }
        return new d(iArr);
    }

    @Override // Qd.x
    public final x e(x xVar) {
        int[] iArr = new int[8];
        F0.a.m(c.f4603a, ((d) xVar).f4606h, iArr);
        c.a(iArr, this.f4606h, iArr);
        return new d(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            return p000a.a.B(this.f4606h, ((d) obj).f4606h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return f4605i.bitLength();
    }

    public final int hashCode() {
        return f4605i.hashCode() ^ org.bouncycastle.util.d.j(this.f4606h, 8);
    }

    @Override // Qd.x
    public final x i() {
        int[] iArr = new int[8];
        F0.a.m(c.f4603a, this.f4606h, iArr);
        return new d(iArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return p000a.a.U(this.f4606h);
    }

    @Override // Qd.x
    public final boolean k() {
        return p000a.a.a0(this.f4606h);
    }

    @Override // Qd.x
    public final x m(x xVar) {
        int[] iArr = new int[8];
        c.a(this.f4606h, ((d) xVar).f4606h, iArr);
        return new d(iArr);
    }

    @Override // Qd.x
    public final x p() {
        int[] iArr = new int[8];
        int[] iArr2 = this.f4606h;
        int i3 = 0;
        for (int i10 = 0; i10 < 8; i10++) {
            i3 |= iArr2[i10];
        }
        int i11 = (((i3 >>> 1) | (i3 & 1)) - 1) >> 31;
        int[] iArr3 = c.f4603a;
        if (i11 != 0) {
            p000a.a.x0(iArr3, iArr3, iArr);
        } else {
            p000a.a.x0(iArr3, iArr2, iArr);
        }
        return new d(iArr);
    }

    @Override // Qd.x
    public final x q() {
        int[] iArr = this.f4606h;
        if (p000a.a.a0(iArr) || p000a.a.U(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        c.d(iArr, iArr2);
        c.a(iArr2, iArr, iArr2);
        c.d(iArr2, iArr2);
        c.a(iArr2, iArr, iArr2);
        int[] iArr3 = new int[8];
        c.d(iArr2, iArr3);
        c.a(iArr3, iArr, iArr3);
        int[] iArr4 = new int[8];
        c.e(3, iArr3, iArr4);
        c.a(iArr4, iArr2, iArr4);
        c.e(4, iArr4, iArr2);
        c.a(iArr2, iArr3, iArr2);
        c.e(4, iArr2, iArr4);
        c.a(iArr4, iArr3, iArr4);
        c.e(15, iArr4, iArr3);
        c.a(iArr3, iArr4, iArr3);
        c.e(30, iArr3, iArr4);
        c.a(iArr4, iArr3, iArr4);
        c.e(60, iArr4, iArr3);
        c.a(iArr3, iArr4, iArr3);
        c.e(11, iArr3, iArr4);
        c.a(iArr4, iArr2, iArr4);
        c.e(120, iArr4, iArr2);
        c.a(iArr2, iArr3, iArr2);
        c.d(iArr2, iArr2);
        c.d(iArr2, iArr3);
        if (p000a.a.B(iArr, iArr3)) {
            return new d(iArr2);
        }
        c.a(iArr2, j, iArr2);
        c.d(iArr2, iArr3);
        if (p000a.a.B(iArr, iArr3)) {
            return new d(iArr2);
        }
        return null;
    }

    @Override // Qd.x
    public final x r() {
        int[] iArr = new int[8];
        c.d(this.f4606h, iArr);
        return new d(iArr);
    }

    @Override // Qd.x
    public final x u(x xVar) {
        int[] iArr = new int[8];
        c.g(this.f4606h, ((d) xVar).f4606h, iArr);
        return new d(iArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return p000a.a.J(this.f4606h) == 1;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return p000a.a.A0(this.f4606h);
    }

    public d(int[] iArr) {
        super(2);
        this.f4606h = iArr;
    }
}
