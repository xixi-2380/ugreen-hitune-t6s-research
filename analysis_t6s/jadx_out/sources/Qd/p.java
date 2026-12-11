package Qd;

import Td.AbstractC0251b;
import Td.C0252c;
import Td.C0255f;
import Td.C0257h;
import Td.C0259j;
import Td.C0261l;
import Td.C0263n;
import Td.C0265p;
import Td.C0268t;
import Td.C0270v;
import Td.C0272x;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4351h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(h hVar, x xVar, x xVar2, int i3) {
        super(hVar, xVar, xVar2, 1);
        this.f4351h = i3;
    }

    private final q A(q qVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int i3;
        if (l()) {
            return qVar;
        }
        if (qVar.l()) {
            return this;
        }
        if (this == qVar) {
            return u();
        }
        C0270v c0270v = (C0270v) this.f4354b;
        C0270v c0270v2 = (C0270v) this.c;
        C0270v c0270v3 = (C0270v) qVar.f4354b;
        C0270v c0270v4 = (C0270v) qVar.i();
        C0270v c0270v5 = (C0270v) this.f4355d[0];
        C0270v c0270v6 = (C0270v) qVar.j();
        int[] iArr5 = new int[24];
        int[] iArr6 = new int[24];
        int[] iArr7 = new int[12];
        int[] iArr8 = new int[12];
        boolean zJ = c0270v5.j();
        int[] iArr9 = c0270v5.f5053h;
        if (zJ) {
            iArr = c0270v3.f5053h;
            iArr2 = c0270v4.f5053h;
        } else {
            AbstractC0251b.o1(iArr9, iArr7);
            AbstractC0251b.q0(iArr7, c0270v3.f5053h, iArr6);
            AbstractC0251b.q0(iArr7, iArr9, iArr7);
            AbstractC0251b.q0(iArr7, c0270v4.f5053h, iArr7);
            iArr = iArr6;
            iArr2 = iArr7;
        }
        boolean zJ2 = c0270v6.j();
        int[] iArr10 = c0270v6.f5053h;
        if (zJ2) {
            iArr3 = c0270v.f5053h;
            iArr4 = c0270v2.f5053h;
        } else {
            AbstractC0251b.o1(iArr10, iArr8);
            AbstractC0251b.q0(iArr8, c0270v.f5053h, iArr5);
            AbstractC0251b.q0(iArr8, iArr10, iArr8);
            AbstractC0251b.q0(iArr8, c0270v2.f5053h, iArr8);
            iArr3 = iArr5;
            iArr4 = iArr8;
        }
        int[] iArr11 = new int[12];
        AbstractC0251b.R1(iArr3, iArr, iArr11);
        int[] iArr12 = new int[12];
        AbstractC0251b.R1(iArr4, iArr2, iArr12);
        boolean zO = com.facebook.imagepipeline.nativecode.b.O(12, iArr11);
        h hVar = this.f4353a;
        if (zO) {
            return com.facebook.imagepipeline.nativecode.b.O(12, iArr12) ? u() : hVar.j();
        }
        AbstractC0251b.o1(iArr11, iArr7);
        int[] iArr13 = new int[12];
        AbstractC0251b.q0(iArr7, iArr11, iArr13);
        AbstractC0251b.q0(iArr7, iArr3, iArr7);
        int[] iArr14 = AbstractC0251b.f4975A;
        int i10 = 0;
        for (int i11 = 0; i11 < 12; i11++) {
            i10 |= iArr13[i11];
        }
        if (((((i10 >>> 1) | (i10 & 1)) - 1) >> 31) != 0) {
            i3 = 12;
            com.facebook.imagepipeline.nativecode.b.f0(12, iArr14, iArr14, iArr13);
        } else {
            i3 = 12;
            com.facebook.imagepipeline.nativecode.b.f0(12, iArr14, iArr13, iArr13);
        }
        com.bumptech.glide.c.F(iArr4, iArr13, iArr5);
        AbstractC0251b.Z0(com.facebook.imagepipeline.nativecode.b.c(i3, iArr7, iArr7, iArr13), iArr13);
        C0270v c0270v7 = new C0270v(iArr8);
        AbstractC0251b.o1(iArr12, iArr8);
        AbstractC0251b.R1(iArr8, iArr13, iArr8);
        C0270v c0270v8 = new C0270v(iArr13);
        AbstractC0251b.R1(iArr7, iArr8, iArr13);
        com.bumptech.glide.c.F(iArr13, iArr12, iArr6);
        if ((com.facebook.imagepipeline.nativecode.b.a(24, iArr5, iArr6, iArr5) != 0 || (iArr5[23] == -1 && com.facebook.imagepipeline.nativecode.b.F(24, iArr5, AbstractC0251b.f4976B))) && com.facebook.imagepipeline.nativecode.b.e(17, AbstractC0251b.f4977C, iArr5) != 0) {
            com.facebook.imagepipeline.nativecode.b.J(24, 17, iArr5);
        }
        AbstractC0251b.O0(iArr5, iArr13);
        C0270v c0270v9 = new C0270v(iArr11);
        if (!zJ) {
            AbstractC0251b.q0(iArr11, iArr9, iArr11);
        }
        if (!zJ2) {
            AbstractC0251b.q0(iArr11, iArr10, iArr11);
        }
        return new p(hVar, c0270v7, c0270v8, new x[]{c0270v9}, 13);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x011f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0124  */
    private final q w(q qVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int i3;
        if (l()) {
            return qVar;
        }
        if (qVar.l()) {
            return this;
        }
        if (this == qVar) {
            return u();
        }
        C0263n c0263n = (C0263n) this.f4354b;
        C0263n c0263n2 = (C0263n) this.c;
        C0263n c0263n3 = (C0263n) qVar.f4354b;
        C0263n c0263n4 = (C0263n) qVar.i();
        C0263n c0263n5 = (C0263n) this.f4355d[0];
        C0263n c0263n6 = (C0263n) qVar.j();
        int[] iArr5 = new int[14];
        int[] iArr6 = new int[7];
        int[] iArr7 = new int[7];
        int[] iArr8 = new int[7];
        int[] iArr9 = c0263n5.f5033h;
        boolean zD = R5.a.D(iArr9);
        if (zD) {
            iArr = c0263n3.f5033h;
            iArr2 = c0263n4.f5033h;
        } else {
            AbstractC0251b.k1(iArr9, iArr7);
            AbstractC0251b.i0(iArr7, c0263n3.f5033h, iArr6);
            AbstractC0251b.i0(iArr7, iArr9, iArr7);
            AbstractC0251b.i0(iArr7, c0263n4.f5033h, iArr7);
            iArr = iArr6;
            iArr2 = iArr7;
        }
        int[] iArr10 = c0263n6.f5033h;
        boolean zD2 = R5.a.D(iArr10);
        if (zD2) {
            iArr3 = c0263n.f5033h;
            iArr4 = c0263n2.f5033h;
        } else {
            AbstractC0251b.k1(iArr10, iArr8);
            AbstractC0251b.i0(iArr8, c0263n.f5033h, iArr5);
            AbstractC0251b.i0(iArr8, iArr10, iArr8);
            AbstractC0251b.i0(iArr8, c0263n2.f5033h, iArr8);
            iArr3 = iArr5;
            iArr4 = iArr8;
        }
        int[] iArr11 = new int[7];
        AbstractC0251b.N1(iArr3, iArr, iArr11);
        AbstractC0251b.N1(iArr4, iArr2, iArr6);
        boolean zG = R5.a.G(iArr11);
        h hVar = this.f4353a;
        if (zG) {
            return R5.a.G(iArr6) ? u() : hVar.j();
        }
        AbstractC0251b.k1(iArr11, iArr7);
        int[] iArr12 = new int[7];
        AbstractC0251b.i0(iArr7, iArr11, iArr12);
        AbstractC0251b.i0(iArr7, iArr3, iArr7);
        int[] iArr13 = AbstractC0251b.f4995p;
        int i10 = 0;
        for (int i11 = 0; i11 < 7; i11++) {
            i10 |= iArr12[i11];
        }
        if (((((i10 >>> 1) | (i10 & 1)) - 1) >> 31) != 0) {
            R5.a.T(iArr13, iArr13, iArr12);
        } else {
            R5.a.T(iArr13, iArr12, iArr12);
        }
        R5.a.I(iArr4, iArr12, iArr5);
        AbstractC0251b.V0(R5.a.d(iArr7, iArr7, iArr12), iArr12);
        C0263n c0263n7 = new C0263n(iArr8);
        AbstractC0251b.k1(iArr6, iArr8);
        AbstractC0251b.N1(iArr8, iArr12, iArr8);
        C0263n c0263n8 = new C0263n(iArr12);
        AbstractC0251b.N1(iArr7, iArr8, iArr12);
        if (R5.a.J(iArr12, iArr6, iArr5) == 0) {
            if (iArr5[13] == -1) {
                i3 = 14;
                if (com.facebook.imagepipeline.nativecode.b.F(14, iArr5, AbstractC0251b.f4996q)) {
                }
            }
            AbstractC0251b.G0(iArr5, iArr12);
            C0263n c0263n9 = new C0263n(iArr11);
            if (!zD) {
                AbstractC0251b.i0(iArr11, iArr9, iArr11);
            }
            if (!zD2) {
                AbstractC0251b.i0(iArr11, iArr10, iArr11);
            }
            return new p(hVar, c0263n7, c0263n8, new x[]{c0263n9}, 9);
        }
        i3 = 14;
        if (com.facebook.imagepipeline.nativecode.b.e(9, AbstractC0251b.f4997r, iArr5) != 0) {
            com.facebook.imagepipeline.nativecode.b.J(i3, 9, iArr5);
        }
        AbstractC0251b.G0(iArr5, iArr12);
        C0263n c0263n10 = new C0263n(iArr11);
        if (!zD) {
            AbstractC0251b.i0(iArr11, iArr9, iArr11);
        }
        if (!zD2) {
            AbstractC0251b.i0(iArr11, iArr10, iArr11);
        }
        return new p(hVar, c0263n7, c0263n8, new x[]{c0263n10}, 9);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x011f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0124  */
    private final q x(q qVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int i3;
        if (l()) {
            return qVar;
        }
        if (qVar.l()) {
            return this;
        }
        if (this == qVar) {
            return u();
        }
        C0265p c0265p = (C0265p) this.f4354b;
        C0265p c0265p2 = (C0265p) this.c;
        C0265p c0265p3 = (C0265p) qVar.f4354b;
        C0265p c0265p4 = (C0265p) qVar.i();
        C0265p c0265p5 = (C0265p) this.f4355d[0];
        C0265p c0265p6 = (C0265p) qVar.j();
        int[] iArr5 = new int[14];
        int[] iArr6 = new int[7];
        int[] iArr7 = new int[7];
        int[] iArr8 = new int[7];
        int[] iArr9 = c0265p5.f5038h;
        boolean zD = R5.a.D(iArr9);
        if (zD) {
            iArr = c0265p3.f5038h;
            iArr2 = c0265p4.f5038h;
        } else {
            AbstractC0251b.l1(iArr9, iArr7);
            AbstractC0251b.k0(iArr7, c0265p3.f5038h, iArr6);
            AbstractC0251b.k0(iArr7, iArr9, iArr7);
            AbstractC0251b.k0(iArr7, c0265p4.f5038h, iArr7);
            iArr = iArr6;
            iArr2 = iArr7;
        }
        int[] iArr10 = c0265p6.f5038h;
        boolean zD2 = R5.a.D(iArr10);
        if (zD2) {
            iArr3 = c0265p.f5038h;
            iArr4 = c0265p2.f5038h;
        } else {
            AbstractC0251b.l1(iArr10, iArr8);
            AbstractC0251b.k0(iArr8, c0265p.f5038h, iArr5);
            AbstractC0251b.k0(iArr8, iArr10, iArr8);
            AbstractC0251b.k0(iArr8, c0265p2.f5038h, iArr8);
            iArr3 = iArr5;
            iArr4 = iArr8;
        }
        int[] iArr11 = new int[7];
        AbstractC0251b.O1(iArr3, iArr, iArr11);
        AbstractC0251b.O1(iArr4, iArr2, iArr6);
        boolean zG = R5.a.G(iArr11);
        h hVar = this.f4353a;
        if (zG) {
            return R5.a.G(iArr6) ? u() : hVar.j();
        }
        AbstractC0251b.l1(iArr11, iArr7);
        int[] iArr12 = new int[7];
        AbstractC0251b.k0(iArr7, iArr11, iArr12);
        AbstractC0251b.k0(iArr7, iArr3, iArr7);
        int[] iArr13 = AbstractC0251b.f4998s;
        int i10 = 0;
        for (int i11 = 0; i11 < 7; i11++) {
            i10 |= iArr12[i11];
        }
        if (((((i10 >>> 1) | (i10 & 1)) - 1) >> 31) != 0) {
            R5.a.T(iArr13, iArr13, iArr12);
        } else {
            R5.a.T(iArr13, iArr12, iArr12);
        }
        R5.a.I(iArr4, iArr12, iArr5);
        AbstractC0251b.W0(R5.a.d(iArr7, iArr7, iArr12), iArr12);
        C0265p c0265p7 = new C0265p(iArr8);
        AbstractC0251b.l1(iArr6, iArr8);
        AbstractC0251b.O1(iArr8, iArr12, iArr8);
        C0265p c0265p8 = new C0265p(iArr12);
        AbstractC0251b.O1(iArr7, iArr8, iArr12);
        if (R5.a.J(iArr12, iArr6, iArr5) == 0) {
            if (iArr5[13] == -1) {
                i3 = 14;
                if (com.facebook.imagepipeline.nativecode.b.F(14, iArr5, AbstractC0251b.f4999t)) {
                }
            }
            AbstractC0251b.I0(iArr5, iArr12);
            C0265p c0265p9 = new C0265p(iArr11);
            if (!zD) {
                AbstractC0251b.k0(iArr11, iArr9, iArr11);
            }
            if (!zD2) {
                AbstractC0251b.k0(iArr11, iArr10, iArr11);
            }
            return new p(hVar, c0265p7, c0265p8, new x[]{c0265p9}, 10);
        }
        i3 = 14;
        if (com.facebook.imagepipeline.nativecode.b.e(11, AbstractC0251b.f5000u, iArr5) != 0) {
            com.facebook.imagepipeline.nativecode.b.J(i3, 11, iArr5);
        }
        AbstractC0251b.I0(iArr5, iArr12);
        C0265p c0265p10 = new C0265p(iArr11);
        if (!zD) {
            AbstractC0251b.k0(iArr11, iArr9, iArr11);
        }
        if (!zD2) {
            AbstractC0251b.k0(iArr11, iArr10, iArr11);
        }
        return new p(hVar, c0265p7, c0265p8, new x[]{c0265p10}, 10);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    /* JADX WARN: Code duplicated, block: B:50:0x0125  */
    private final q y(q qVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int i3;
        if (l()) {
            return qVar;
        }
        if (qVar.l()) {
            return this;
        }
        if (this == qVar) {
            return u();
        }
        Td.r rVar = (Td.r) this.f4354b;
        Td.r rVar2 = (Td.r) this.c;
        Td.r rVar3 = (Td.r) qVar.f4354b;
        Td.r rVar4 = (Td.r) qVar.i();
        Td.r rVar5 = (Td.r) this.f4355d[0];
        Td.r rVar6 = (Td.r) qVar.j();
        int[] iArr5 = new int[16];
        int[] iArr6 = new int[8];
        int[] iArr7 = new int[8];
        int[] iArr8 = new int[8];
        int[] iArr9 = rVar5.f5043h;
        boolean zU = p000a.a.U(iArr9);
        if (zU) {
            iArr = rVar3.f5043h;
            iArr2 = rVar4.f5043h;
        } else {
            AbstractC0251b.m1(iArr9, iArr7);
            AbstractC0251b.m0(iArr7, rVar3.f5043h, iArr6);
            AbstractC0251b.m0(iArr7, iArr9, iArr7);
            AbstractC0251b.m0(iArr7, rVar4.f5043h, iArr7);
            iArr = iArr6;
            iArr2 = iArr7;
        }
        int[] iArr10 = rVar6.f5043h;
        boolean zU2 = p000a.a.U(iArr10);
        if (zU2) {
            iArr3 = rVar.f5043h;
            iArr4 = rVar2.f5043h;
        } else {
            AbstractC0251b.m1(iArr10, iArr8);
            AbstractC0251b.m0(iArr8, rVar.f5043h, iArr5);
            AbstractC0251b.m0(iArr8, iArr10, iArr8);
            AbstractC0251b.m0(iArr8, rVar2.f5043h, iArr8);
            iArr3 = iArr5;
            iArr4 = iArr8;
        }
        int[] iArr11 = new int[8];
        AbstractC0251b.P1(iArr3, iArr, iArr11);
        AbstractC0251b.P1(iArr4, iArr2, iArr6);
        boolean zA0 = p000a.a.a0(iArr11);
        h hVar = this.f4353a;
        if (zA0) {
            return p000a.a.a0(iArr6) ? u() : hVar.j();
        }
        AbstractC0251b.m1(iArr11, iArr7);
        int[] iArr12 = new int[8];
        AbstractC0251b.m0(iArr7, iArr11, iArr12);
        AbstractC0251b.m0(iArr7, iArr3, iArr7);
        int[] iArr13 = AbstractC0251b.f5001v;
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            i10 |= iArr12[i11];
        }
        if (((((i10 >>> 1) | (i10 & 1)) - 1) >> 31) != 0) {
            p000a.a.x0(iArr13, iArr13, iArr12);
        } else {
            p000a.a.x0(iArr13, iArr12, iArr12);
        }
        p000a.a.c0(iArr4, iArr12, iArr5);
        AbstractC0251b.X0(p000a.a.e(iArr7, iArr7, iArr12), iArr12);
        Td.r rVar7 = new Td.r(iArr8);
        AbstractC0251b.m1(iArr6, iArr8);
        AbstractC0251b.P1(iArr8, iArr12, iArr8);
        Td.r rVar8 = new Td.r(iArr12);
        AbstractC0251b.P1(iArr7, iArr8, iArr12);
        if (p000a.a.d0(iArr12, iArr6, iArr5) == 0) {
            if (iArr5[15] == -1) {
                i3 = 16;
                if (com.facebook.imagepipeline.nativecode.b.F(16, iArr5, AbstractC0251b.w)) {
                }
            }
            AbstractC0251b.K0(iArr5, iArr12);
            Td.r rVar9 = new Td.r(iArr11);
            if (!zU) {
                AbstractC0251b.m0(iArr11, iArr9, iArr11);
            }
            if (!zU2) {
                AbstractC0251b.m0(iArr11, iArr10, iArr11);
            }
            return new p(hVar, rVar7, rVar8, new x[]{rVar9}, 11);
        }
        i3 = 16;
        if (com.facebook.imagepipeline.nativecode.b.e(10, AbstractC0251b.x, iArr5) != 0) {
            com.facebook.imagepipeline.nativecode.b.J(i3, 10, iArr5);
        }
        AbstractC0251b.K0(iArr5, iArr12);
        Td.r rVar10 = new Td.r(iArr11);
        if (!zU) {
            AbstractC0251b.m0(iArr11, iArr9, iArr11);
        }
        if (!zU2) {
            AbstractC0251b.m0(iArr11, iArr10, iArr11);
        }
        return new p(hVar, rVar7, rVar8, new x[]{rVar10}, 11);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0119  */
    /* JADX WARN: Code duplicated, block: B:48:0x011e  */
    private final q z(q qVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int i3;
        if (l()) {
            return qVar;
        }
        if (qVar.l()) {
            return this;
        }
        if (this == qVar) {
            return u();
        }
        C0268t c0268t = (C0268t) this.f4354b;
        C0268t c0268t2 = (C0268t) this.c;
        C0268t c0268t3 = (C0268t) qVar.f4354b;
        C0268t c0268t4 = (C0268t) qVar.i();
        C0268t c0268t5 = (C0268t) this.f4355d[0];
        C0268t c0268t6 = (C0268t) qVar.j();
        int[] iArr5 = new int[16];
        int[] iArr6 = new int[8];
        int[] iArr7 = new int[8];
        int[] iArr8 = new int[8];
        int[] iArr9 = c0268t5.f5048h;
        boolean zU = p000a.a.U(iArr9);
        if (zU) {
            iArr = c0268t3.f5048h;
            iArr2 = c0268t4.f5048h;
        } else {
            AbstractC0251b.n1(iArr9, iArr7);
            AbstractC0251b.o0(iArr7, c0268t3.f5048h, iArr6);
            AbstractC0251b.o0(iArr7, iArr9, iArr7);
            AbstractC0251b.o0(iArr7, c0268t4.f5048h, iArr7);
            iArr = iArr6;
            iArr2 = iArr7;
        }
        int[] iArr10 = c0268t6.f5048h;
        boolean zU2 = p000a.a.U(iArr10);
        if (zU2) {
            iArr3 = c0268t.f5048h;
            iArr4 = c0268t2.f5048h;
        } else {
            AbstractC0251b.n1(iArr10, iArr8);
            AbstractC0251b.o0(iArr8, c0268t.f5048h, iArr5);
            AbstractC0251b.o0(iArr8, iArr10, iArr8);
            AbstractC0251b.o0(iArr8, c0268t2.f5048h, iArr8);
            iArr3 = iArr5;
            iArr4 = iArr8;
        }
        int[] iArr11 = new int[8];
        AbstractC0251b.Q1(iArr3, iArr, iArr11);
        AbstractC0251b.Q1(iArr4, iArr2, iArr6);
        boolean zA0 = p000a.a.a0(iArr11);
        h hVar = this.f4353a;
        if (zA0) {
            return p000a.a.a0(iArr6) ? u() : hVar.j();
        }
        AbstractC0251b.n1(iArr11, iArr7);
        int[] iArr12 = new int[8];
        AbstractC0251b.o0(iArr7, iArr11, iArr12);
        AbstractC0251b.o0(iArr7, iArr3, iArr7);
        int[] iArr13 = AbstractC0251b.f5002y;
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            i10 |= iArr12[i11];
        }
        if (((((i10 >>> 1) | (i10 & 1)) - 1) >> 31) != 0) {
            p000a.a.x0(iArr13, iArr13, iArr12);
        } else {
            p000a.a.x0(iArr13, iArr12, iArr12);
        }
        p000a.a.c0(iArr4, iArr12, iArr5);
        AbstractC0251b.Y0(p000a.a.e(iArr7, iArr7, iArr12), iArr12);
        C0268t c0268t7 = new C0268t(iArr8);
        AbstractC0251b.n1(iArr6, iArr8);
        AbstractC0251b.Q1(iArr8, iArr12, iArr8);
        C0268t c0268t8 = new C0268t(iArr12);
        AbstractC0251b.Q1(iArr7, iArr8, iArr12);
        int[] iArr14 = AbstractC0251b.f5003z;
        if (p000a.a.d0(iArr12, iArr6, iArr5) == 0) {
            if ((iArr5[15] >>> 1) >= Integer.MAX_VALUE) {
                i3 = 16;
                if (com.facebook.imagepipeline.nativecode.b.F(16, iArr5, iArr14)) {
                }
            }
            AbstractC0251b.M0(iArr5, iArr12);
            C0268t c0268t9 = new C0268t(iArr11);
            if (!zU) {
                AbstractC0251b.o0(iArr11, iArr9, iArr11);
            }
            if (!zU2) {
                AbstractC0251b.o0(iArr11, iArr10, iArr11);
            }
            return new p(hVar, c0268t7, c0268t8, new x[]{c0268t9}, 12);
        }
        i3 = 16;
        com.facebook.imagepipeline.nativecode.b.i0(i3, iArr14, iArr5);
        AbstractC0251b.M0(iArr5, iArr12);
        C0268t c0268t10 = new C0268t(iArr11);
        if (!zU) {
            AbstractC0251b.o0(iArr11, iArr9, iArr11);
        }
        if (!zU2) {
            AbstractC0251b.o0(iArr11, iArr10, iArr11);
        }
        return new p(hVar, c0268t7, c0268t8, new x[]{c0268t10}, 12);
    }

    public x B(x xVar, x xVar2) {
        x xVar3 = this.f4353a.f4339b;
        if (xVar3.k() || xVar.j()) {
            return xVar3;
        }
        if (xVar2 == null) {
            xVar2 = xVar.r();
        }
        x xVarR = xVar2.r();
        x xVarP = xVar3.p();
        return xVarP.c() < xVar3.c() ? xVarR.m(xVarP).p() : xVarR.m(xVar3);
    }

    public Rd.d C(Rd.d dVar, int[] iArr) {
        Rd.d dVar2 = (Rd.d) this.f4353a.f4339b;
        if (p000a.a.U(dVar.f4606h)) {
            return dVar2;
        }
        Rd.d dVar3 = new Rd.d(2);
        int[] iArr2 = new int[8];
        dVar3.f4606h = iArr2;
        if (iArr == null) {
            Rd.c.d(dVar.f4606h, iArr2);
            iArr = iArr2;
        }
        Rd.c.d(iArr, iArr2);
        Rd.c.a(iArr2, dVar2.f4606h, iArr2);
        return dVar3;
    }

    public x D() {
        x[] xVarArr = this.f4355d;
        x xVar = xVarArr[1];
        if (xVar != null) {
            return xVar;
        }
        x xVarB = B(xVarArr[0], null);
        xVarArr[1] = xVarB;
        return xVarB;
    }

    public q E() {
        if (!l()) {
            x xVar = this.c;
            if (!xVar.k()) {
                h hVar = this.f4353a;
                int i3 = hVar.f4342f;
                if (i3 != 0) {
                    return i3 != 4 ? u().a(this) : F(false).a(this);
                }
                x xVarA = xVar.a(xVar);
                x xVarR = xVarA.r();
                x xVar2 = this.f4354b;
                x xVarR2 = xVar2.r();
                x xVarA2 = xVarR2.a(xVarR2).a(xVarR2).a(hVar.f4339b);
                x xVarU = xVar2.a(xVar2).a(xVar2).m(xVarR).u(xVarA2.r());
                if (xVarU.k()) {
                    return hVar.j();
                }
                x xVarI = xVarU.m(xVarA).i();
                x xVarM = xVarU.m(xVarI).m(xVarA2);
                x xVarU2 = xVarR.r().m(xVarI).u(xVarM);
                x xVarA3 = xVarU2.u(xVarM).m(xVarM.a(xVarU2)).a(xVar2);
                return new p(hVar, xVarA3, xVar2.u(xVarA3).m(xVarU2).u(xVar), 0);
            }
        }
        return this;
    }

    public p F(boolean z10) {
        x xVarA;
        x xVar = this.f4355d[0];
        x xVarD = D();
        x xVar2 = this.f4354b;
        x xVarR = xVar2.r();
        x xVarA2 = xVarR.a(xVarR).a(xVarR).a(xVarD);
        x xVar3 = this.c;
        x xVarA3 = xVar3.a(xVar3);
        x xVarM = xVarA3.m(xVar3);
        x xVarM2 = xVar2.m(xVarM);
        x xVarA4 = xVarM2.a(xVarM2);
        x xVarU = xVarA2.r().u(xVarA4.a(xVarA4));
        x xVarR2 = xVarM.r();
        x xVarA5 = xVarR2.a(xVarR2);
        x xVarU2 = xVarA2.m(xVarA4.u(xVarU)).u(xVarA5);
        if (z10) {
            x xVarM3 = xVarA5.m(xVarD);
            xVarA = xVarM3.a(xVarM3);
        } else {
            xVarA = null;
        }
        if (!xVar.j()) {
            xVarA3 = xVarA3.m(xVar);
        }
        return new p(this.f4353a, xVarU, xVarU2, new x[]{xVarA3, xVarA}, 0);
    }

    public p G(boolean z10) {
        Rd.d dVar;
        Rd.d dVar2 = (Rd.d) this.f4354b;
        Rd.d dVar3 = (Rd.d) this.c;
        x[] xVarArr = this.f4355d;
        x xVar = xVarArr[0];
        Rd.d dVar4 = (Rd.d) xVar;
        Rd.d dVarC = (Rd.d) xVarArr[1];
        if (dVarC == null) {
            dVarC = C((Rd.d) xVar, null);
            xVarArr[1] = dVarC;
        }
        int[] iArr = {(int) j, (int) j, (int) j, (int) j, (int) j, (int) j, (int) j, (int) j};
        Rd.c.d(dVar2.f4606h, iArr);
        int iE = p000a.a.e(iArr, iArr, iArr);
        int[] iArr2 = dVarC.f4606h;
        long j = (((long) iArr2[0]) & 4294967295L) + (((long) iArr[0]) & 4294967295L);
        long j2 = (((long) iArr2[1]) & 4294967295L) + (((long) iArr[1]) & 4294967295L) + (j >>> 32);
        long j3 = (((long) iArr2[2]) & 4294967295L) + (((long) iArr[2]) & 4294967295L) + (j2 >>> 32);
        long j9 = (((long) iArr2[3]) & 4294967295L) + (((long) iArr[3]) & 4294967295L) + (j3 >>> 32);
        long j10 = (((long) iArr2[4]) & 4294967295L) + (((long) iArr[4]) & 4294967295L) + (j9 >>> 32);
        long j11 = (((long) iArr2[5]) & 4294967295L) + (((long) iArr[5]) & 4294967295L) + (j10 >>> 32);
        long j12 = (((long) iArr2[6]) & 4294967295L) + (((long) iArr[6]) & 4294967295L) + (j11 >>> 32);
        long j13 = (((long) iArr2[7]) & 4294967295L) + (((long) iArr[7]) & 4294967295L) + (j12 >>> 32);
        Rd.c.c(iE + ((int) (j13 >>> 32)), iArr);
        int[] iArr3 = new int[8];
        Rd.c.h(dVar3.f4606h, iArr3);
        int[] iArr4 = new int[8];
        Rd.c.a(iArr3, dVar3.f4606h, iArr4);
        int[] iArr5 = new int[8];
        Rd.c.a(iArr4, dVar2.f4606h, iArr5);
        Rd.c.h(iArr5, iArr5);
        int[] iArr6 = new int[8];
        Rd.c.d(iArr4, iArr6);
        Rd.c.h(iArr6, iArr6);
        Rd.d dVar5 = new Rd.d(iArr4);
        Rd.c.d(iArr, iArr4);
        Rd.c.g(iArr4, iArr5, iArr4);
        Rd.c.g(iArr4, iArr5, iArr4);
        Rd.d dVar6 = new Rd.d(iArr5);
        Rd.c.g(iArr5, iArr4, iArr5);
        Rd.c.a(iArr5, iArr, iArr5);
        Rd.c.g(iArr5, iArr6, iArr5);
        Rd.d dVar7 = new Rd.d(iArr3);
        if (!p000a.a.U(dVar4.f4606h)) {
            Rd.c.a(iArr3, dVar4.f4606h, iArr3);
        }
        if (z10) {
            dVar = new Rd.d(iArr6);
            Rd.c.a(iArr6, dVarC.f4606h, iArr6);
            Rd.c.h(iArr6, iArr6);
        } else {
            dVar = null;
        }
        return new p(this.f4353a, dVar5, dVar6, new x[]{dVar7, dVar}, 1);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 34941. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // Qd.q
    public final Qd.q a(Qd.q r42) {
        /*
            Method dump skipped, instruction units count: 3494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Qd.p.a(Qd.q):Qd.q");
    }

    @Override // Qd.q
    public final q c() {
        switch (this.f4351h) {
            case 0:
                b();
                return new p(null, this.f4354b, e(), 0);
            case 1:
                b();
                return new p(null, this.f4354b, e(), 1);
            case 2:
                b();
                return new p(null, this.f4354b, e(), 2);
            case 3:
                b();
                return new p(null, this.f4354b, e(), 3);
            case 4:
                b();
                return new p(null, this.f4354b, e(), 4);
            case 5:
                b();
                return new p(null, this.f4354b, e(), 5);
            case 6:
                b();
                return new p(null, this.f4354b, e(), 6);
            case 7:
                b();
                return new p(null, this.f4354b, e(), 7);
            case 8:
                b();
                return new p(null, this.f4354b, e(), 8);
            case 9:
                b();
                return new p(null, this.f4354b, e(), 9);
            case 10:
                b();
                return new p(null, this.f4354b, e(), 10);
            case 11:
                b();
                return new p(null, this.f4354b, e(), 11);
            case 12:
                b();
                return new p(null, this.f4354b, e(), 12);
            case 13:
                b();
                return new p(null, this.f4354b, e(), 13);
            default:
                b();
                return new p(null, this.f4354b, e(), 14);
        }
    }

    @Override // Qd.q
    public final q n() {
        switch (this.f4351h) {
            case 0:
                if (l()) {
                    return this;
                }
                h hVar = this.f4353a;
                int i3 = hVar.f4342f;
                x xVar = this.c;
                x xVar2 = this.f4354b;
                return i3 != 0 ? new p(hVar, xVar2, xVar.p(), this.f4355d, 0) : new p(hVar, xVar2, xVar.p(), 0);
            case 1:
                if (l()) {
                    return this;
                }
                return new p(this.f4353a, this.f4354b, this.c.p(), this.f4355d, 1);
            case 2:
                if (l()) {
                    return this;
                }
                return new p(this.f4353a, this.f4354b, this.c.p(), this.f4355d, 2);
            case 3:
                if (l()) {
                    return this;
                }
                return new p(this.f4353a, this.f4354b, this.c.p(), this.f4355d, 3);
            case 4:
                if (l()) {
                    return this;
                }
                return new p(this.f4353a, this.f4354b, this.c.p(), this.f4355d, 4);
            case 5:
                if (l()) {
                    return this;
                }
                return new p(this.f4353a, this.f4354b, this.c.p(), this.f4355d, 5);
            case 6:
                if (l()) {
                    return this;
                }
                return new p(this.f4353a, this.f4354b, this.c.p(), this.f4355d, 6);
            case 7:
                if (l()) {
                    return this;
                }
                return new p(this.f4353a, this.f4354b, this.c.p(), this.f4355d, 7);
            case 8:
                if (l()) {
                    return this;
                }
                return new p(this.f4353a, this.f4354b, this.c.p(), this.f4355d, 8);
            case 9:
                if (l()) {
                    return this;
                }
                return new p(this.f4353a, this.f4354b, this.c.p(), this.f4355d, 9);
            case 10:
                if (l()) {
                    return this;
                }
                return new p(this.f4353a, this.f4354b, this.c.p(), this.f4355d, 10);
            case 11:
                if (l()) {
                    return this;
                }
                return new p(this.f4353a, this.f4354b, this.c.p(), this.f4355d, 11);
            case 12:
                if (l()) {
                    return this;
                }
                return new p(this.f4353a, this.f4354b, this.c.p(), this.f4355d, 12);
            case 13:
                if (l()) {
                    return this;
                }
                return new p(this.f4353a, this.f4354b, this.c.p(), this.f4355d, 13);
            default:
                if (l()) {
                    return this;
                }
                return new p(this.f4353a, this.f4354b, this.c.p(), this.f4355d, 14);
        }
    }

    @Override // Qd.q
    public q t(int i3) {
        p pVar;
        x xVarR;
        switch (this.f4351h) {
            case 0:
                if (i3 < 0) {
                    throw new IllegalArgumentException("'e' cannot be negative");
                }
                if (i3 == 0 || l()) {
                    return this;
                }
                if (i3 == 1) {
                    return u();
                }
                x xVarM = this.c;
                boolean zK = xVarM.k();
                h hVar = this.f4353a;
                if (!zK) {
                    int i10 = hVar.f4342f;
                    x xVarA = hVar.f4339b;
                    x[] xVarArr = this.f4355d;
                    int i11 = 0;
                    x xVarH = xVarArr.length < 1 ? hVar.h(a.f4324b) : xVarArr[0];
                    boolean zJ = xVarH.j();
                    x xVarM2 = this.f4354b;
                    if (!zJ && i10 != 0) {
                        if (i10 == 1) {
                            xVarR = xVarH.r();
                            xVarM2 = xVarM2.m(xVarH);
                            xVarM = xVarM.m(xVarR);
                        } else if (i10 == 2) {
                            xVarR = null;
                        } else {
                            if (i10 != 4) {
                                throw new IllegalStateException("unsupported coordinate system");
                            }
                            xVarA = D();
                        }
                        xVarA = B(xVarH, xVarR);
                    }
                    x xVarU = xVarM;
                    while (i11 < i3) {
                        if (!xVarU.k()) {
                            x xVarR2 = xVarM2.r();
                            x xVarA2 = xVarR2.a(xVarR2).a(xVarR2);
                            x xVarA3 = xVarU.a(xVarU);
                            x xVarM3 = xVarA3.m(xVarU);
                            x xVarM4 = xVarM2.m(xVarM3);
                            x xVarA4 = xVarM4.a(xVarM4);
                            x xVarR3 = xVarM3.r();
                            x xVarA5 = xVarR3.a(xVarR3);
                            if (!xVarA.k()) {
                                xVarA2 = xVarA2.a(xVarA);
                                x xVarM5 = xVarA5.m(xVarA);
                                xVarA = xVarM5.a(xVarM5);
                            }
                            x xVarU2 = xVarA2.r().u(xVarA4.a(xVarA4));
                            xVarU = xVarA2.m(xVarA4.u(xVarU2)).u(xVarA5);
                            xVarH = xVarH.j() ? xVarA3 : xVarA3.m(xVarH);
                            i11++;
                            xVarM2 = xVarU2;
                        }
                    }
                    if (i10 == 0) {
                        x xVarI = xVarH.i();
                        x xVarR4 = xVarI.r();
                        return new p(hVar, xVarM2.m(xVarR4), xVarU.m(xVarR4.m(xVarI)), 0);
                    }
                    if (i10 == 1) {
                        x xVar = xVarH;
                        pVar = new p(hVar, xVarM2.m(xVar), xVarU, new x[]{xVar.m(xVar.r())}, 0);
                    } else {
                        if (i10 != 2) {
                            if (i10 == 4) {
                                return new p(hVar, xVarM2, xVarU, new x[]{xVarH, xVarA}, 0);
                            }
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                        pVar = new p(hVar, xVarM2, xVarU, new x[]{xVarH}, 0);
                    }
                    return pVar;
                }
                return hVar.j();
            default:
                return super.t(i3);
        }
    }

    @Override // Qd.q
    public final q u() {
        p pVar;
        x xVarU;
        x xVarM;
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int i3;
        int[] iArr4;
        int i10;
        int[] iArr5;
        int[] iArr6;
        int[] iArr7;
        int[] iArr8;
        int[] iArr9;
        int i11 = this.f4351h;
        x[] xVarArr = this.f4355d;
        x xVar = this.f4354b;
        x xVar2 = this.c;
        int i12 = 0;
        switch (i11) {
            case 0:
                if (l()) {
                    return this;
                }
                boolean zK = xVar2.k();
                h hVar = this.f4353a;
                if (zK) {
                    return hVar.j();
                }
                int i13 = hVar.f4342f;
                if (i13 == 0) {
                    x xVarR = xVar.r();
                    x xVarE = xVarR.a(xVarR).a(xVarR).a(hVar.f4339b).e(xVar2.a(xVar2));
                    x xVarU2 = xVarE.r().u(xVar.a(xVar));
                    return new p(hVar, xVarU2, xVarE.m(xVar.u(xVarU2)).u(xVar2), i12);
                }
                if (i13 == 1) {
                    x xVar3 = xVarArr[0];
                    boolean zJ = xVar3.j();
                    x xVarM2 = hVar.f4339b;
                    if (!xVarM2.k() && !zJ) {
                        xVarM2 = xVarM2.m(xVar3.r());
                    }
                    x xVarR2 = xVar.r();
                    x xVarA = xVarM2.a(xVarR2.a(xVarR2).a(xVarR2));
                    x xVarM3 = zJ ? xVar2 : xVar2.m(xVar3);
                    x xVarR3 = zJ ? xVar2.r() : xVarM3.m(xVar2);
                    x xVarM4 = xVar.m(xVarR3);
                    x xVarA2 = xVarM4.a(xVarM4);
                    x xVarA3 = xVarA2.a(xVarA2);
                    x xVarU3 = xVarA.r().u(xVarA3.a(xVarA3));
                    x xVarA4 = xVarM3.a(xVarM3);
                    x xVarM5 = xVarU3.m(xVarA4);
                    x xVarA5 = xVarR3.a(xVarR3);
                    x xVarM6 = xVarA3.u(xVarU3).m(xVarA);
                    x xVarR4 = xVarA5.r();
                    x xVarU4 = xVarM6.u(xVarR4.a(xVarR4));
                    x xVarA6 = zJ ? xVarA5.a(xVarA5) : xVarA4.r();
                    pVar = new p(hVar, xVarM5, xVarU4, new x[]{xVarA6.a(xVarA6).m(xVarM3)}, 0);
                } else {
                    if (i13 != 2) {
                        if (i13 == 4) {
                            return F(true);
                        }
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    x xVar4 = xVarArr[0];
                    boolean zJ2 = xVar4.j();
                    x xVarR5 = xVar2.r();
                    x xVarR6 = xVarR5.r();
                    x xVarM7 = hVar.f4339b;
                    x xVarP = xVarM7.p();
                    if (xVarP.w().equals(BigInteger.valueOf(3L))) {
                        x xVarR7 = zJ2 ? xVar4 : xVar4.r();
                        x xVarM8 = xVar.a(xVarR7).m(xVar.u(xVarR7));
                        xVarU = xVarM8.a(xVarM8).a(xVarM8);
                        xVarM = xVarR5.m(xVar);
                    } else {
                        x xVarR8 = xVar.r();
                        x xVarA7 = xVarR8.a(xVarR8).a(xVarR8);
                        if (zJ2) {
                            xVarU = xVarA7.a(xVarM7);
                        } else if (xVarM7.k()) {
                            xVarU = xVarA7;
                        } else {
                            x xVarR9 = xVar4.r().r();
                            if (xVarP.c() < xVarM7.c()) {
                                xVarU = xVarA7.u(xVarR9.m(xVarP));
                            } else {
                                xVarM7 = xVarR9.m(xVarM7);
                                xVarU = xVarA7.a(xVarM7);
                            }
                        }
                        xVarM = xVar.m(xVarR5);
                    }
                    x xVarA8 = xVarM.a(xVarM);
                    x xVarA9 = xVarA8.a(xVarA8);
                    x xVarU5 = xVarU.r().u(xVarA9.a(xVarA9));
                    x xVarM9 = xVarA9.u(xVarU5).m(xVarU);
                    x xVarA10 = xVarR6.a(xVarR6);
                    x xVarA11 = xVarA10.a(xVarA10);
                    x xVarU6 = xVarM9.u(xVarA11.a(xVarA11));
                    x xVarA12 = xVar2.a(xVar2);
                    if (!zJ2) {
                        xVarA12 = xVarA12.m(xVar4);
                    }
                    pVar = new p(hVar, xVarU5, xVarU6, new x[]{xVarA12}, 0);
                }
                return pVar;
            case 1:
                if (l()) {
                    return this;
                }
                return xVar2.k() ? this.f4353a.j() : G(true);
            case 2:
                if (l()) {
                    return this;
                }
                int[] iArr10 = ((Sd.c) xVar2).f4775h;
                boolean zA0 = p000a.a.a0(iArr10);
                h hVar2 = this.f4353a;
                if (zA0) {
                    return hVar2.j();
                }
                Sd.c cVar = (Sd.c) xVar;
                Sd.c cVar2 = (Sd.c) xVarArr[0];
                int[] iArr11 = new int[8];
                int[] iArr12 = new int[8];
                int[] iArr13 = new int[8];
                Sd.b.f(iArr10, iArr13);
                int[] iArr14 = new int[8];
                Sd.b.f(iArr13, iArr14);
                int[] iArr15 = cVar2.f4775h;
                boolean zU = p000a.a.U(iArr15);
                if (zU) {
                    iArr = iArr15;
                } else {
                    Sd.b.f(iArr15, iArr12);
                    iArr = iArr12;
                }
                int[] iArr16 = cVar.f4775h;
                Sd.b.h(iArr16, iArr, iArr11);
                Sd.b.a(iArr16, iArr, iArr12);
                Sd.b.c(iArr12, iArr11, iArr12);
                Sd.b.e(p000a.a.e(iArr12, iArr12, iArr12), iArr12);
                Sd.b.c(iArr13, iArr16, iArr13);
                Sd.b.e(com.facebook.imagepipeline.nativecode.b.c0(8, iArr13), iArr13);
                Sd.b.e(com.facebook.imagepipeline.nativecode.b.d0(8, iArr14, iArr11), iArr11);
                Sd.c cVar3 = new Sd.c(iArr14);
                Sd.b.f(iArr12, iArr14);
                Sd.b.h(iArr14, iArr13, iArr14);
                Sd.b.h(iArr14, iArr13, iArr14);
                Sd.c cVar4 = new Sd.c(iArr13);
                Sd.b.h(iArr13, iArr14, iArr13);
                Sd.b.c(iArr13, iArr12, iArr13);
                Sd.b.h(iArr13, iArr11, iArr13);
                Sd.c cVar5 = new Sd.c(iArr12);
                if (com.facebook.imagepipeline.nativecode.b.b0(8, 0, iArr10, iArr12) != 0 || ((iArr12[7] >>> 1) >= Integer.MAX_VALUE && p000a.a.O(iArr12, Sd.b.f4772a))) {
                    Sd.b.b(iArr12);
                }
                if (!zU) {
                    Sd.b.c(iArr12, iArr15, iArr12);
                }
                return new p(hVar2, cVar3, cVar4, new x[]{cVar5}, 2);
            case 3:
                if (l()) {
                    return this;
                }
                int[] iArr17 = ((C0252c) xVar2).f5005h;
                boolean zC = G2.a.C(iArr17);
                h hVar3 = this.f4353a;
                if (zC) {
                    return hVar3.j();
                }
                C0252c c0252c = (C0252c) xVar;
                C0252c c0252c2 = (C0252c) xVarArr[0];
                int[] iArr18 = new int[4];
                int[] iArr19 = new int[4];
                int[] iArr20 = new int[4];
                AbstractC0251b.a1(iArr17, iArr20);
                int[] iArr21 = new int[4];
                AbstractC0251b.a1(iArr20, iArr21);
                int[] iArr22 = c0252c2.f5005h;
                boolean zA = G2.a.A(iArr22);
                if (zA) {
                    iArr2 = iArr22;
                } else {
                    AbstractC0251b.a1(iArr22, iArr19);
                    iArr2 = iArr19;
                }
                int[] iArr23 = c0252c.f5005h;
                AbstractC0251b.H1(iArr23, iArr2, iArr18);
                AbstractC0251b.a(iArr23, iArr2, iArr19);
                AbstractC0251b.X(iArr19, iArr18, iArr19);
                AbstractC0251b.Q0(G2.a.e(iArr19, iArr19, iArr19), iArr19);
                AbstractC0251b.X(iArr20, iArr23, iArr20);
                AbstractC0251b.Q0(com.facebook.imagepipeline.nativecode.b.c0(4, iArr20), iArr20);
                AbstractC0251b.Q0(com.facebook.imagepipeline.nativecode.b.d0(4, iArr21, iArr18), iArr18);
                C0252c c0252c3 = new C0252c(iArr21);
                AbstractC0251b.a1(iArr19, iArr21);
                AbstractC0251b.H1(iArr21, iArr20, iArr21);
                AbstractC0251b.H1(iArr21, iArr20, iArr21);
                C0252c c0252c4 = new C0252c(iArr20);
                AbstractC0251b.H1(iArr20, iArr21, iArr20);
                AbstractC0251b.X(iArr20, iArr19, iArr20);
                AbstractC0251b.H1(iArr20, iArr18, iArr20);
                C0252c c0252c5 = new C0252c(iArr19);
                if (com.facebook.imagepipeline.nativecode.b.b0(4, 0, iArr17, iArr19) != 0 || ((iArr19[3] >>> 1) >= 2147483646 && G2.a.z(iArr19, AbstractC0251b.f4983a))) {
                    AbstractC0251b.o(iArr19);
                }
                if (!zA) {
                    AbstractC0251b.X(iArr19, iArr22, iArr19);
                }
                return new p(hVar3, c0252c3, c0252c4, new x[]{c0252c5}, 3);
            case 4:
                if (l()) {
                    return this;
                }
                int[] iArr24 = ((C0257h) xVar2).f5018h;
                boolean zM = J.c.M(iArr24);
                h hVar4 = this.f4353a;
                if (zM) {
                    return hVar4.j();
                }
                C0257h c0257h = (C0257h) xVar;
                C0257h c0257h2 = (C0257h) xVarArr[0];
                int[] iArr25 = new int[5];
                AbstractC0251b.f1(iArr24, iArr25);
                int[] iArr26 = new int[5];
                AbstractC0251b.f1(iArr25, iArr26);
                int[] iArr27 = new int[5];
                AbstractC0251b.f1(c0257h.f5018h, iArr27);
                AbstractC0251b.S0(J.c.g(iArr27, iArr27, iArr27), iArr27);
                AbstractC0251b.c0(iArr25, c0257h.f5018h, iArr25);
                AbstractC0251b.S0(com.facebook.imagepipeline.nativecode.b.c0(5, iArr25), iArr25);
                int[] iArr28 = new int[5];
                AbstractC0251b.S0(com.facebook.imagepipeline.nativecode.b.d0(5, iArr26, iArr28), iArr28);
                C0257h c0257h3 = new C0257h(iArr26);
                AbstractC0251b.f1(iArr27, iArr26);
                AbstractC0251b.K1(iArr26, iArr25, iArr26);
                AbstractC0251b.K1(iArr26, iArr25, iArr26);
                C0257h c0257h4 = new C0257h(iArr25);
                AbstractC0251b.K1(iArr25, iArr26, iArr25);
                AbstractC0251b.c0(iArr25, iArr27, iArr25);
                AbstractC0251b.K1(iArr25, iArr28, iArr25);
                C0257h c0257h5 = new C0257h(iArr27);
                AbstractC0251b.S1(iArr24, iArr27);
                if (!J.c.L(c0257h2.f5018h)) {
                    AbstractC0251b.c0(iArr27, c0257h2.f5018h, iArr27);
                }
                return new p(hVar4, c0257h3, c0257h4, new x[]{c0257h5}, 4);
            case 5:
                int[] iArr29 = AbstractC0251b.f4985d;
                if (l()) {
                    return this;
                }
                int[] iArr30 = ((C0255f) xVar2).f5013h;
                boolean zM2 = J.c.M(iArr30);
                h hVar5 = this.f4353a;
                if (zM2) {
                    return hVar5.j();
                }
                C0255f c0255f = (C0255f) xVar;
                C0255f c0255f2 = (C0255f) xVarArr[0];
                int[] iArr31 = new int[5];
                int[] iArr32 = new int[5];
                int[] iArr33 = new int[5];
                AbstractC0251b.c1(iArr30, iArr33);
                int[] iArr34 = new int[5];
                AbstractC0251b.c1(iArr33, iArr34);
                int[] iArr35 = c0255f2.f5013h;
                boolean zL = J.c.L(iArr35);
                if (zL) {
                    iArr3 = iArr35;
                } else {
                    AbstractC0251b.c1(iArr35, iArr32);
                    iArr3 = iArr32;
                }
                int[] iArr36 = c0255f.f5013h;
                AbstractC0251b.I1(iArr36, iArr3, iArr31);
                if (J.c.f(iArr36, iArr3, iArr32) != 0 || (iArr32[4] == -1 && J.c.H(iArr32, iArr29))) {
                    i3 = 5;
                    com.facebook.imagepipeline.nativecode.b.g(5, -2147483647, iArr32);
                } else {
                    i3 = 5;
                }
                AbstractC0251b.Z(iArr32, iArr31, iArr32);
                AbstractC0251b.R0(J.c.g(iArr32, iArr32, iArr32), iArr32);
                AbstractC0251b.Z(iArr33, iArr36, iArr33);
                AbstractC0251b.R0(com.facebook.imagepipeline.nativecode.b.c0(i3, iArr33), iArr33);
                AbstractC0251b.R0(com.facebook.imagepipeline.nativecode.b.d0(i3, iArr34, iArr31), iArr31);
                C0255f c0255f3 = new C0255f(iArr34);
                AbstractC0251b.c1(iArr32, iArr34);
                AbstractC0251b.I1(iArr34, iArr33, iArr34);
                AbstractC0251b.I1(iArr34, iArr33, iArr34);
                C0255f c0255f4 = new C0255f(iArr33);
                AbstractC0251b.I1(iArr33, iArr34, iArr33);
                AbstractC0251b.Z(iArr33, iArr32, iArr33);
                AbstractC0251b.I1(iArr33, iArr31, iArr33);
                C0255f c0255f5 = new C0255f(iArr32);
                if (com.facebook.imagepipeline.nativecode.b.b0(5, 0, iArr30, iArr32) != 0 || (iArr32[4] == -1 && J.c.H(iArr32, iArr29))) {
                    com.facebook.imagepipeline.nativecode.b.g(5, -2147483647, iArr32);
                }
                if (!zL) {
                    AbstractC0251b.Z(iArr32, iArr35, iArr32);
                }
                return new p(hVar5, c0255f3, c0255f4, new x[]{c0255f5}, 5);
            case 6:
                if (l()) {
                    return this;
                }
                int[] iArr37 = ((C0257h) xVar2).f5018h;
                boolean zM3 = J.c.M(iArr37);
                h hVar6 = this.f4353a;
                if (zM3) {
                    return hVar6.j();
                }
                C0257h c0257h6 = (C0257h) xVar;
                C0257h c0257h7 = (C0257h) xVarArr[0];
                int[] iArr38 = new int[5];
                int[] iArr39 = new int[5];
                int[] iArr40 = new int[5];
                AbstractC0251b.f1(iArr37, iArr40);
                int[] iArr41 = new int[5];
                AbstractC0251b.f1(iArr40, iArr41);
                int[] iArr42 = c0257h7.f5018h;
                boolean zL2 = J.c.L(iArr42);
                if (zL2) {
                    iArr4 = iArr42;
                } else {
                    AbstractC0251b.f1(iArr42, iArr39);
                    iArr4 = iArr39;
                }
                int[] iArr43 = c0257h6.f5018h;
                AbstractC0251b.K1(iArr43, iArr4, iArr38);
                if (J.c.f(iArr43, iArr4, iArr39) != 0 || (iArr39[4] == -1 && J.c.H(iArr39, AbstractC0251b.f4988g))) {
                    i10 = 5;
                    com.facebook.imagepipeline.nativecode.b.b(5, 21389, iArr39);
                } else {
                    i10 = 5;
                }
                AbstractC0251b.c0(iArr39, iArr38, iArr39);
                AbstractC0251b.S0(J.c.g(iArr39, iArr39, iArr39), iArr39);
                AbstractC0251b.c0(iArr40, iArr43, iArr40);
                AbstractC0251b.S0(com.facebook.imagepipeline.nativecode.b.c0(i10, iArr40), iArr40);
                AbstractC0251b.S0(com.facebook.imagepipeline.nativecode.b.d0(i10, iArr41, iArr38), iArr38);
                C0257h c0257h8 = new C0257h(iArr41);
                AbstractC0251b.f1(iArr39, iArr41);
                AbstractC0251b.K1(iArr41, iArr40, iArr41);
                AbstractC0251b.K1(iArr41, iArr40, iArr41);
                C0257h c0257h9 = new C0257h(iArr40);
                AbstractC0251b.K1(iArr40, iArr41, iArr40);
                AbstractC0251b.c0(iArr40, iArr39, iArr40);
                AbstractC0251b.K1(iArr40, iArr38, iArr40);
                C0257h c0257h10 = new C0257h(iArr39);
                AbstractC0251b.S1(iArr37, iArr39);
                if (!zL2) {
                    AbstractC0251b.c0(iArr39, iArr42, iArr39);
                }
                return new p(hVar6, c0257h8, c0257h9, new x[]{c0257h10}, 6);
            case 7:
                if (l()) {
                    return this;
                }
                int[] iArr44 = ((C0259j) xVar2).f5023h;
                boolean zJ3 = Q3.l.J(iArr44);
                h hVar7 = this.f4353a;
                if (zJ3) {
                    return hVar7.j();
                }
                C0259j c0259j = (C0259j) xVar;
                C0259j c0259j2 = (C0259j) xVarArr[0];
                int[] iArr45 = new int[6];
                AbstractC0251b.h1(iArr44, iArr45);
                int[] iArr46 = new int[6];
                AbstractC0251b.h1(iArr45, iArr46);
                int[] iArr47 = new int[6];
                AbstractC0251b.h1(c0259j.f5023h, iArr47);
                AbstractC0251b.T0(Q3.l.e(iArr47, iArr47, iArr47), iArr47);
                AbstractC0251b.e0(iArr45, c0259j.f5023h, iArr45);
                AbstractC0251b.T0(com.facebook.imagepipeline.nativecode.b.c0(6, iArr45), iArr45);
                int[] iArr48 = new int[6];
                AbstractC0251b.T0(com.facebook.imagepipeline.nativecode.b.d0(6, iArr46, iArr48), iArr48);
                C0259j c0259j3 = new C0259j(iArr46);
                AbstractC0251b.h1(iArr47, iArr46);
                AbstractC0251b.L1(iArr46, iArr45, iArr46);
                AbstractC0251b.L1(iArr46, iArr45, iArr46);
                C0259j c0259j4 = new C0259j(iArr45);
                AbstractC0251b.L1(iArr45, iArr46, iArr45);
                AbstractC0251b.e0(iArr45, iArr47, iArr45);
                AbstractC0251b.L1(iArr45, iArr48, iArr45);
                C0259j c0259j5 = new C0259j(iArr47);
                if (com.facebook.imagepipeline.nativecode.b.b0(6, 0, iArr44, iArr47) != 0 || (iArr47[5] == -1 && Q3.l.C(iArr47, AbstractC0251b.j))) {
                    com.facebook.imagepipeline.nativecode.b.b(6, 4553, iArr47);
                }
                if (!Q3.l.I(c0259j2.f5023h)) {
                    AbstractC0251b.e0(iArr47, c0259j2.f5023h, iArr47);
                }
                return new p(hVar7, c0259j3, c0259j4, new x[]{c0259j5}, 7);
            case 8:
                int[] iArr49 = AbstractC0251b.f4992m;
                if (l()) {
                    return this;
                }
                int[] iArr50 = ((C0261l) xVar2).f5028h;
                boolean zJ4 = Q3.l.J(iArr50);
                h hVar8 = this.f4353a;
                if (zJ4) {
                    return hVar8.j();
                }
                C0261l c0261l = (C0261l) xVar;
                C0261l c0261l2 = (C0261l) xVarArr[0];
                int[] iArr51 = new int[6];
                int[] iArr52 = new int[6];
                int[] iArr53 = new int[6];
                AbstractC0251b.j1(iArr50, iArr53);
                int[] iArr54 = new int[6];
                AbstractC0251b.j1(iArr53, iArr54);
                int[] iArr55 = c0261l2.f5028h;
                boolean zI = Q3.l.I(iArr55);
                if (zI) {
                    iArr5 = iArr55;
                } else {
                    AbstractC0251b.j1(iArr55, iArr52);
                    iArr5 = iArr52;
                }
                int[] iArr56 = c0261l.f5028h;
                AbstractC0251b.M1(iArr56, iArr5, iArr51);
                if (Q3.l.d(iArr56, iArr5, iArr52) != 0 || (iArr52[5] == -1 && Q3.l.C(iArr52, iArr49))) {
                    AbstractC0251b.p(iArr52);
                }
                AbstractC0251b.g0(iArr52, iArr51, iArr52);
                AbstractC0251b.U0(Q3.l.e(iArr52, iArr52, iArr52), iArr52);
                AbstractC0251b.g0(iArr53, iArr56, iArr53);
                AbstractC0251b.U0(com.facebook.imagepipeline.nativecode.b.c0(6, iArr53), iArr53);
                AbstractC0251b.U0(com.facebook.imagepipeline.nativecode.b.d0(6, iArr54, iArr51), iArr51);
                C0261l c0261l3 = new C0261l(iArr54);
                AbstractC0251b.j1(iArr52, iArr54);
                AbstractC0251b.M1(iArr54, iArr53, iArr54);
                AbstractC0251b.M1(iArr54, iArr53, iArr54);
                C0261l c0261l4 = new C0261l(iArr53);
                AbstractC0251b.M1(iArr53, iArr54, iArr53);
                AbstractC0251b.g0(iArr53, iArr52, iArr53);
                AbstractC0251b.M1(iArr53, iArr51, iArr53);
                C0261l c0261l5 = new C0261l(iArr52);
                if (com.facebook.imagepipeline.nativecode.b.b0(6, 0, iArr50, iArr52) != 0 || (iArr52[5] == -1 && Q3.l.C(iArr52, iArr49))) {
                    AbstractC0251b.p(iArr52);
                }
                if (!zI) {
                    AbstractC0251b.g0(iArr52, iArr55, iArr52);
                }
                return new p(hVar8, c0261l3, c0261l4, new x[]{c0261l5}, 8);
            case 9:
                if (l()) {
                    return this;
                }
                int[] iArr57 = ((C0263n) xVar2).f5033h;
                boolean zG = R5.a.G(iArr57);
                h hVar9 = this.f4353a;
                if (zG) {
                    return hVar9.j();
                }
                C0263n c0263n = (C0263n) xVar;
                C0263n c0263n2 = (C0263n) xVarArr[0];
                int[] iArr58 = new int[7];
                AbstractC0251b.k1(iArr57, iArr58);
                int[] iArr59 = new int[7];
                AbstractC0251b.k1(iArr58, iArr59);
                int[] iArr60 = new int[7];
                AbstractC0251b.k1(c0263n.f5033h, iArr60);
                AbstractC0251b.V0(R5.a.d(iArr60, iArr60, iArr60), iArr60);
                AbstractC0251b.i0(iArr58, c0263n.f5033h, iArr58);
                AbstractC0251b.V0(com.facebook.imagepipeline.nativecode.b.c0(7, iArr58), iArr58);
                int[] iArr61 = new int[7];
                AbstractC0251b.V0(com.facebook.imagepipeline.nativecode.b.d0(7, iArr59, iArr61), iArr61);
                C0263n c0263n3 = new C0263n(iArr59);
                AbstractC0251b.k1(iArr60, iArr59);
                AbstractC0251b.N1(iArr59, iArr58, iArr59);
                AbstractC0251b.N1(iArr59, iArr58, iArr59);
                C0263n c0263n4 = new C0263n(iArr58);
                AbstractC0251b.N1(iArr58, iArr59, iArr58);
                AbstractC0251b.i0(iArr58, iArr60, iArr58);
                AbstractC0251b.N1(iArr58, iArr61, iArr58);
                C0263n c0263n5 = new C0263n(iArr60);
                if (com.facebook.imagepipeline.nativecode.b.b0(7, 0, iArr57, iArr60) != 0 || (iArr60[6] == -1 && R5.a.B(iArr60, AbstractC0251b.f4995p))) {
                    com.facebook.imagepipeline.nativecode.b.b(7, 6803, iArr60);
                }
                if (!R5.a.D(c0263n2.f5033h)) {
                    AbstractC0251b.i0(iArr60, c0263n2.f5033h, iArr60);
                }
                return new p(hVar9, c0263n3, c0263n4, new x[]{c0263n5}, 9);
            case 10:
                if (l()) {
                    return this;
                }
                int[] iArr62 = ((C0265p) xVar2).f5038h;
                boolean zG2 = R5.a.G(iArr62);
                h hVar10 = this.f4353a;
                if (zG2) {
                    return hVar10.j();
                }
                C0265p c0265p = (C0265p) xVar;
                C0265p c0265p2 = (C0265p) xVarArr[0];
                int[] iArr63 = new int[7];
                int[] iArr64 = new int[7];
                int[] iArr65 = new int[7];
                AbstractC0251b.l1(iArr62, iArr65);
                int[] iArr66 = new int[7];
                AbstractC0251b.l1(iArr65, iArr66);
                int[] iArr67 = c0265p2.f5038h;
                boolean zD = R5.a.D(iArr67);
                if (zD) {
                    iArr6 = iArr67;
                } else {
                    AbstractC0251b.l1(iArr67, iArr64);
                    iArr6 = iArr64;
                }
                int[] iArr68 = c0265p.f5038h;
                AbstractC0251b.O1(iArr68, iArr6, iArr63);
                AbstractC0251b.c(iArr68, iArr6, iArr64);
                AbstractC0251b.k0(iArr64, iArr63, iArr64);
                AbstractC0251b.W0(R5.a.d(iArr64, iArr64, iArr64), iArr64);
                AbstractC0251b.k0(iArr65, iArr68, iArr65);
                AbstractC0251b.W0(com.facebook.imagepipeline.nativecode.b.c0(7, iArr65), iArr65);
                AbstractC0251b.W0(com.facebook.imagepipeline.nativecode.b.d0(7, iArr66, iArr63), iArr63);
                C0265p c0265p3 = new C0265p(iArr66);
                AbstractC0251b.l1(iArr64, iArr66);
                AbstractC0251b.O1(iArr66, iArr65, iArr66);
                AbstractC0251b.O1(iArr66, iArr65, iArr66);
                C0265p c0265p4 = new C0265p(iArr65);
                AbstractC0251b.O1(iArr65, iArr66, iArr65);
                AbstractC0251b.k0(iArr65, iArr64, iArr65);
                AbstractC0251b.O1(iArr65, iArr63, iArr65);
                C0265p c0265p5 = new C0265p(iArr64);
                AbstractC0251b.T1(iArr62, iArr64);
                if (!zD) {
                    AbstractC0251b.k0(iArr64, iArr67, iArr64);
                }
                return new p(hVar10, c0265p3, c0265p4, new x[]{c0265p5}, 10);
            case 11:
                if (l()) {
                    return this;
                }
                int[] iArr69 = ((Td.r) xVar2).f5043h;
                boolean zA1 = p000a.a.a0(iArr69);
                h hVar11 = this.f4353a;
                if (zA1) {
                    return hVar11.j();
                }
                Td.r rVar = (Td.r) xVar;
                Td.r rVar2 = (Td.r) xVarArr[0];
                int[] iArr70 = new int[8];
                AbstractC0251b.m1(iArr69, iArr70);
                int[] iArr71 = new int[8];
                AbstractC0251b.m1(iArr70, iArr71);
                int[] iArr72 = new int[8];
                AbstractC0251b.m1(rVar.f5043h, iArr72);
                AbstractC0251b.X0(p000a.a.e(iArr72, iArr72, iArr72), iArr72);
                AbstractC0251b.m0(iArr70, rVar.f5043h, iArr70);
                AbstractC0251b.X0(com.facebook.imagepipeline.nativecode.b.c0(8, iArr70), iArr70);
                int[] iArr73 = new int[8];
                AbstractC0251b.X0(com.facebook.imagepipeline.nativecode.b.d0(8, iArr71, iArr73), iArr73);
                Td.r rVar3 = new Td.r(iArr71);
                AbstractC0251b.m1(iArr72, iArr71);
                AbstractC0251b.P1(iArr71, iArr70, iArr71);
                AbstractC0251b.P1(iArr71, iArr70, iArr71);
                Td.r rVar4 = new Td.r(iArr70);
                AbstractC0251b.P1(iArr70, iArr71, iArr70);
                AbstractC0251b.m0(iArr70, iArr72, iArr70);
                AbstractC0251b.P1(iArr70, iArr73, iArr70);
                Td.r rVar5 = new Td.r(iArr72);
                if (com.facebook.imagepipeline.nativecode.b.b0(8, 0, iArr69, iArr72) != 0 || (iArr72[7] == -1 && p000a.a.O(iArr72, AbstractC0251b.f5001v))) {
                    com.facebook.imagepipeline.nativecode.b.b(8, 977, iArr72);
                }
                if (!p000a.a.U(rVar2.f5043h)) {
                    AbstractC0251b.m0(iArr72, rVar2.f5043h, iArr72);
                }
                return new p(hVar11, rVar3, rVar4, new x[]{rVar5}, 11);
            case 12:
                int[] iArr74 = AbstractC0251b.f5002y;
                if (l()) {
                    return this;
                }
                int[] iArr75 = ((C0268t) xVar2).f5048h;
                boolean zA2 = p000a.a.a0(iArr75);
                h hVar12 = this.f4353a;
                if (zA2) {
                    return hVar12.j();
                }
                C0268t c0268t = (C0268t) xVar;
                C0268t c0268t2 = (C0268t) xVarArr[0];
                int[] iArr76 = new int[8];
                int[] iArr77 = new int[8];
                int[] iArr78 = new int[8];
                AbstractC0251b.n1(iArr75, iArr78);
                int[] iArr79 = new int[8];
                AbstractC0251b.n1(iArr78, iArr79);
                int[] iArr80 = c0268t2.f5048h;
                boolean zU2 = p000a.a.U(iArr80);
                if (zU2) {
                    iArr7 = iArr80;
                } else {
                    AbstractC0251b.n1(iArr80, iArr77);
                    iArr7 = iArr77;
                }
                int[] iArr81 = c0268t.f5048h;
                AbstractC0251b.Q1(iArr81, iArr7, iArr76);
                if (p000a.a.d(iArr81, iArr7, iArr77) != 0 || (iArr77[7] == -1 && p000a.a.O(iArr77, iArr74))) {
                    AbstractC0251b.r(iArr77);
                }
                AbstractC0251b.o0(iArr77, iArr76, iArr77);
                AbstractC0251b.Y0(p000a.a.e(iArr77, iArr77, iArr77), iArr77);
                AbstractC0251b.o0(iArr78, iArr81, iArr78);
                AbstractC0251b.Y0(com.facebook.imagepipeline.nativecode.b.c0(8, iArr78), iArr78);
                AbstractC0251b.Y0(com.facebook.imagepipeline.nativecode.b.d0(8, iArr79, iArr76), iArr76);
                C0268t c0268t3 = new C0268t(iArr79);
                AbstractC0251b.n1(iArr77, iArr79);
                AbstractC0251b.Q1(iArr79, iArr78, iArr79);
                AbstractC0251b.Q1(iArr79, iArr78, iArr79);
                C0268t c0268t4 = new C0268t(iArr78);
                AbstractC0251b.Q1(iArr78, iArr79, iArr78);
                AbstractC0251b.o0(iArr78, iArr77, iArr78);
                AbstractC0251b.Q1(iArr78, iArr76, iArr78);
                C0268t c0268t5 = new C0268t(iArr77);
                if (com.facebook.imagepipeline.nativecode.b.b0(8, 0, iArr75, iArr77) != 0 || (iArr77[7] == -1 && p000a.a.O(iArr77, iArr74))) {
                    AbstractC0251b.r(iArr77);
                }
                if (!zU2) {
                    AbstractC0251b.o0(iArr77, iArr80, iArr77);
                }
                return new p(hVar12, c0268t3, c0268t4, new x[]{c0268t5}, 12);
            case 13:
                int[] iArr82 = AbstractC0251b.f4975A;
                if (l()) {
                    return this;
                }
                C0270v c0270v = (C0270v) xVar2;
                boolean zK2 = c0270v.k();
                int[] iArr83 = c0270v.f5053h;
                h hVar13 = this.f4353a;
                if (zK2) {
                    return hVar13.j();
                }
                C0270v c0270v2 = (C0270v) xVar;
                C0270v c0270v3 = (C0270v) xVarArr[0];
                int[] iArr84 = new int[12];
                int[] iArr85 = new int[12];
                int[] iArr86 = new int[12];
                AbstractC0251b.o1(iArr83, iArr86);
                int[] iArr87 = new int[12];
                AbstractC0251b.o1(iArr86, iArr87);
                boolean zJ5 = c0270v3.j();
                int[] iArr88 = c0270v3.f5053h;
                if (zJ5) {
                    iArr8 = iArr88;
                } else {
                    AbstractC0251b.o1(iArr88, iArr85);
                    iArr8 = iArr85;
                }
                int[] iArr89 = c0270v2.f5053h;
                AbstractC0251b.R1(iArr89, iArr8, iArr84);
                if (com.facebook.imagepipeline.nativecode.b.a(12, iArr89, iArr8, iArr85) != 0 || (iArr85[11] == -1 && com.facebook.imagepipeline.nativecode.b.F(12, iArr85, iArr82))) {
                    AbstractC0251b.s(iArr85);
                }
                AbstractC0251b.q0(iArr85, iArr84, iArr85);
                AbstractC0251b.Z0(com.facebook.imagepipeline.nativecode.b.c(12, iArr85, iArr85, iArr85), iArr85);
                AbstractC0251b.q0(iArr86, iArr89, iArr86);
                AbstractC0251b.Z0(com.facebook.imagepipeline.nativecode.b.c0(12, iArr86), iArr86);
                AbstractC0251b.Z0(com.facebook.imagepipeline.nativecode.b.d0(12, iArr87, iArr84), iArr84);
                C0270v c0270v4 = new C0270v(iArr87);
                AbstractC0251b.o1(iArr85, iArr87);
                AbstractC0251b.R1(iArr87, iArr86, iArr87);
                AbstractC0251b.R1(iArr87, iArr86, iArr87);
                C0270v c0270v5 = new C0270v(iArr86);
                AbstractC0251b.R1(iArr86, iArr87, iArr86);
                AbstractC0251b.q0(iArr86, iArr85, iArr86);
                AbstractC0251b.R1(iArr86, iArr84, iArr86);
                C0270v c0270v6 = new C0270v(iArr85);
                if (com.facebook.imagepipeline.nativecode.b.b0(12, 0, iArr83, iArr85) != 0 || (iArr85[11] == -1 && com.facebook.imagepipeline.nativecode.b.F(12, iArr85, iArr82))) {
                    AbstractC0251b.s(iArr85);
                }
                if (!zJ5) {
                    AbstractC0251b.q0(iArr85, iArr88, iArr85);
                }
                return new p(hVar13, c0270v4, c0270v5, new x[]{c0270v6}, 13);
            default:
                if (l()) {
                    return this;
                }
                C0272x c0272x = (C0272x) xVar2;
                boolean zK3 = c0272x.k();
                int[] iArr90 = c0272x.f5058h;
                h hVar14 = this.f4353a;
                if (zK3) {
                    return hVar14.j();
                }
                C0272x c0272x2 = (C0272x) xVar;
                C0272x c0272x3 = (C0272x) xVarArr[0];
                int[] iArr91 = new int[17];
                int[] iArr92 = new int[17];
                int[] iArr93 = new int[17];
                AbstractC0251b.e1(iArr90, iArr93);
                int[] iArr94 = new int[17];
                AbstractC0251b.e1(iArr93, iArr94);
                boolean zJ6 = c0272x3.j();
                int[] iArr95 = c0272x3.f5058h;
                if (zJ6) {
                    iArr9 = iArr95;
                } else {
                    AbstractC0251b.e1(iArr95, iArr92);
                    iArr9 = iArr92;
                }
                int[] iArr96 = c0272x2.f5058h;
                AbstractC0251b.J1(iArr96, iArr9, iArr91);
                AbstractC0251b.d(iArr96, iArr9, iArr92);
                AbstractC0251b.b0(iArr92, iArr91, iArr92);
                com.facebook.imagepipeline.nativecode.b.c(17, iArr92, iArr92, iArr92);
                AbstractC0251b.P0(iArr92);
                AbstractC0251b.b0(iArr93, iArr96, iArr93);
                com.facebook.imagepipeline.nativecode.b.c0(17, iArr93);
                AbstractC0251b.P0(iArr93);
                com.facebook.imagepipeline.nativecode.b.d0(17, iArr94, iArr91);
                AbstractC0251b.P0(iArr91);
                C0272x c0272x4 = new C0272x(iArr94);
                AbstractC0251b.e1(iArr92, iArr94);
                AbstractC0251b.J1(iArr94, iArr93, iArr94);
                AbstractC0251b.J1(iArr94, iArr93, iArr94);
                C0272x c0272x5 = new C0272x(iArr93);
                AbstractC0251b.J1(iArr93, iArr94, iArr93);
                AbstractC0251b.b0(iArr93, iArr92, iArr93);
                AbstractC0251b.J1(iArr93, iArr91, iArr93);
                C0272x c0272x6 = new C0272x(iArr92);
                int i14 = iArr90[16];
                iArr92[16] = (com.facebook.imagepipeline.nativecode.b.b0(16, i14 << 23, iArr90, iArr92) | (i14 << 1)) & 511;
                if (!zJ6) {
                    AbstractC0251b.b0(iArr92, iArr95, iArr92);
                }
                return new p(hVar14, c0272x4, c0272x5, new x[]{c0272x6}, 14);
        }
    }

    @Override // Qd.q
    public final q v(q qVar) {
        switch (this.f4351h) {
            case 0:
                if (this == qVar) {
                    return E();
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                x xVar = this.c;
                if (xVar.k()) {
                    return qVar;
                }
                h hVar = this.f4353a;
                int i3 = hVar.f4342f;
                if (i3 != 0) {
                    return i3 != 4 ? u().a(qVar) : F(false).a(qVar);
                }
                x xVar2 = qVar.f4354b;
                x xVar3 = qVar.c;
                x xVar4 = this.f4354b;
                x xVarU = xVar2.u(xVar4);
                x xVarU2 = xVar3.u(xVar);
                if (xVarU.k()) {
                    return xVarU2.k() ? E() : this;
                }
                x xVarR = xVarU.r();
                x xVarU3 = xVarR.m(xVar4.a(xVar4).a(xVar2)).u(xVarU2.r());
                if (xVarU3.k()) {
                    return hVar.j();
                }
                x xVarI = xVarU3.m(xVarU).i();
                x xVarM = xVarU3.m(xVarI).m(xVarU2);
                x xVarU4 = xVar.a(xVar).m(xVarR).m(xVarU).m(xVarI).u(xVarM);
                x xVarA = xVarU4.u(xVarM).m(xVarM.a(xVarU4)).a(xVar2);
                return new p(hVar, xVarA, xVar4.u(xVarA).m(xVarU4).u(xVar), 0);
            case 1:
                x xVar5 = this.c;
                if (this == qVar) {
                    return (l() || xVar5.k()) ? this : G(false).a(this);
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                return xVar5.k() ? qVar : G(false).a(qVar);
            case 2:
                x xVar6 = this.c;
                if (this == qVar) {
                    return (l() || xVar6.k()) ? this : u().a(this);
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                return xVar6.k() ? qVar : u().a(qVar);
            case 3:
                x xVar7 = this.c;
                if (this == qVar) {
                    return (l() || xVar7.k()) ? this : u().a(this);
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                return xVar7.k() ? qVar : u().a(qVar);
            case 4:
                x xVar8 = this.c;
                if (this == qVar) {
                    return (l() || xVar8.k()) ? this : u().a(this);
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                return xVar8.k() ? qVar : u().a(qVar);
            case 5:
                x xVar9 = this.c;
                if (this == qVar) {
                    return (l() || xVar9.k()) ? this : u().a(this);
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                return xVar9.k() ? qVar : u().a(qVar);
            case 6:
                x xVar10 = this.c;
                if (this == qVar) {
                    return (l() || xVar10.k()) ? this : u().a(this);
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                return xVar10.k() ? qVar : u().a(qVar);
            case 7:
                x xVar11 = this.c;
                if (this == qVar) {
                    return (l() || xVar11.k()) ? this : u().a(this);
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                return xVar11.k() ? qVar : u().a(qVar);
            case 8:
                x xVar12 = this.c;
                if (this == qVar) {
                    return (l() || xVar12.k()) ? this : u().a(this);
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                return xVar12.k() ? qVar : u().a(qVar);
            case 9:
                x xVar13 = this.c;
                if (this == qVar) {
                    return (l() || xVar13.k()) ? this : u().a(this);
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                return xVar13.k() ? qVar : u().a(qVar);
            case 10:
                x xVar14 = this.c;
                if (this == qVar) {
                    return (l() || xVar14.k()) ? this : u().a(this);
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                return xVar14.k() ? qVar : u().a(qVar);
            case 11:
                x xVar15 = this.c;
                if (this == qVar) {
                    return (l() || xVar15.k()) ? this : u().a(this);
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                return xVar15.k() ? qVar : u().a(qVar);
            case 12:
                x xVar16 = this.c;
                if (this == qVar) {
                    return (l() || xVar16.k()) ? this : u().a(this);
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                return xVar16.k() ? qVar : u().a(qVar);
            case 13:
                x xVar17 = this.c;
                if (this == qVar) {
                    return (l() || xVar17.k()) ? this : u().a(this);
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                return xVar17.k() ? qVar : u().a(qVar);
            default:
                x xVar18 = this.c;
                if (this == qVar) {
                    return (l() || xVar18.k()) ? this : u().a(this);
                }
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                return xVar18.k() ? qVar : u().a(qVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(h hVar, x xVar, x xVar2, x[] xVarArr, int i3) {
        super(hVar, xVar, xVar2, xVarArr, 1);
        this.f4351h = i3;
    }
}
