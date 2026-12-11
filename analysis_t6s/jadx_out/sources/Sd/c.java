package Sd;

import Qd.j;
import Qd.x;
import java.math.BigInteger;
import org.bouncycastle.util.d;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f4774i = new BigInteger(1, se.b.c("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f4775h;

    public c(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f4774i) >= 0) {
            throw new IllegalArgumentException("x value invalid for SM2P256V1FieldElement");
        }
        int[] iArrE = p000a.a.E(bigInteger);
        if ((iArrE[7] >>> 1) >= Integer.MAX_VALUE) {
            int[] iArr = b.f4772a;
            if (p000a.a.O(iArrE, iArr)) {
                p000a.a.z0(iArr, iArrE);
            }
        }
        this.f4775h = iArrE;
    }

    @Override // Qd.x
    public final x a(x xVar) {
        int[] iArr = new int[8];
        b.a(this.f4775h, ((c) xVar).f4775h, iArr);
        return new c(iArr);
    }

    @Override // Qd.x
    public final x b() {
        int[] iArr = new int[8];
        if (com.facebook.imagepipeline.nativecode.b.H(8, this.f4775h, iArr) != 0 || ((iArr[7] >>> 1) >= Integer.MAX_VALUE && p000a.a.O(iArr, b.f4772a))) {
            b.b(iArr);
        }
        return new c(iArr);
    }

    @Override // Qd.x
    public final x e(x xVar) {
        int[] iArr = new int[8];
        F0.a.m(b.f4772a, ((c) xVar).f4775h, iArr);
        b.c(iArr, this.f4775h, iArr);
        return new c(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return p000a.a.B(this.f4775h, ((c) obj).f4775h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return f4774i.bitLength();
    }

    public final int hashCode() {
        return f4774i.hashCode() ^ d.j(this.f4775h, 8);
    }

    @Override // Qd.x
    public final x i() {
        int[] iArr = new int[8];
        F0.a.m(b.f4772a, this.f4775h, iArr);
        return new c(iArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return p000a.a.U(this.f4775h);
    }

    @Override // Qd.x
    public final boolean k() {
        return p000a.a.a0(this.f4775h);
    }

    @Override // Qd.x
    public final x m(x xVar) {
        int[] iArr = new int[8];
        b.c(this.f4775h, ((c) xVar).f4775h, iArr);
        return new c(iArr);
    }

    @Override // Qd.x
    public final x p() {
        int[] iArr;
        int[] iArr2 = new int[8];
        int i3 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f4775h;
            if (i3 >= 8) {
                break;
            }
            i10 |= iArr[i3];
            i3++;
        }
        int i11 = (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
        int[] iArr3 = b.f4772a;
        if (i11 != 0) {
            p000a.a.x0(iArr3, iArr3, iArr2);
        } else {
            p000a.a.x0(iArr3, iArr, iArr2);
        }
        return new c(iArr2);
    }

    @Override // Qd.x
    public final x q() {
        int[] iArr = this.f4775h;
        if (p000a.a.a0(iArr) || p000a.a.U(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        b.f(iArr, iArr2);
        b.c(iArr2, iArr, iArr2);
        int[] iArr3 = new int[8];
        b.g(2, iArr2, iArr3);
        b.c(iArr3, iArr2, iArr3);
        int[] iArr4 = new int[8];
        b.g(2, iArr3, iArr4);
        b.c(iArr4, iArr2, iArr4);
        b.g(6, iArr4, iArr2);
        b.c(iArr2, iArr4, iArr2);
        int[] iArr5 = new int[8];
        b.g(12, iArr2, iArr5);
        b.c(iArr5, iArr2, iArr5);
        b.g(6, iArr5, iArr2);
        b.c(iArr2, iArr4, iArr2);
        b.f(iArr2, iArr4);
        b.c(iArr4, iArr, iArr4);
        b.g(31, iArr4, iArr5);
        b.c(iArr5, iArr4, iArr2);
        b.g(32, iArr5, iArr5);
        b.c(iArr5, iArr2, iArr5);
        b.g(62, iArr5, iArr5);
        b.c(iArr5, iArr2, iArr5);
        b.g(4, iArr5, iArr5);
        b.c(iArr5, iArr3, iArr5);
        b.g(32, iArr5, iArr5);
        b.c(iArr5, iArr, iArr5);
        b.g(62, iArr5, iArr5);
        b.f(iArr5, iArr3);
        if (p000a.a.B(iArr, iArr3)) {
            return new c(iArr5);
        }
        return null;
    }

    @Override // Qd.x
    public final x r() {
        int[] iArr = new int[8];
        b.f(this.f4775h, iArr);
        return new c(iArr);
    }

    @Override // Qd.x
    public final x u(x xVar) {
        int[] iArr = new int[8];
        b.h(this.f4775h, ((c) xVar).f4775h, iArr);
        return new c(iArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return p000a.a.J(this.f4775h) == 1;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return p000a.a.A0(this.f4775h);
    }

    public c(int[] iArr) {
        super(2);
        this.f4775h = iArr;
    }
}
