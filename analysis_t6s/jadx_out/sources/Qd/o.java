package Qd;

import Td.AbstractC0251b;
import Td.X;
import Td.a0;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4350h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(h hVar, x xVar, x xVar2, int i3) {
        super(hVar, xVar, xVar2, 0);
        this.f4350h = i3;
    }

    private final q A(q qVar) {
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        X x;
        X x8;
        X x10;
        if (l()) {
            return qVar;
        }
        if (qVar.l()) {
            return this;
        }
        X x11 = (X) this.f4354b;
        X x12 = (X) qVar.f4354b;
        long[] jArr4 = x11.f4964h;
        boolean zA = com.bumptech.glide.e.A(jArr4);
        h hVar = this.f4353a;
        if (zA) {
            return com.bumptech.glide.e.A(x12.f4964h) ? hVar.j() : qVar.a(this);
        }
        X x13 = (X) this.c;
        X x14 = (X) this.f4355d[0];
        X x15 = (X) qVar.c;
        X x16 = (X) qVar.j();
        long[] jArr5 = new long[9];
        long[] jArr6 = new long[9];
        long[] jArr7 = new long[9];
        long[] jArr8 = new long[9];
        boolean zJ = x14.j();
        long[] jArr9 = x14.f4964h;
        long[] jArrU0 = zJ ? null : AbstractC0251b.u0(jArr9);
        if (jArrU0 == null) {
            jArr2 = x12.f4964h;
            jArr = x15.f4964h;
        } else {
            AbstractC0251b.t0(x12.f4964h, jArrU0, jArr6);
            AbstractC0251b.t0(x15.f4964h, jArrU0, jArr8);
            jArr = jArr8;
            jArr2 = jArr6;
        }
        long[] jArrU1 = x16.j() ? null : AbstractC0251b.u0(x16.f4964h);
        if (jArrU1 == null) {
            jArr3 = x13.f4964h;
        } else {
            AbstractC0251b.t0(jArr4, jArrU1, jArr5);
            AbstractC0251b.t0(x13.f4964h, jArrU1, jArr7);
            jArr4 = jArr5;
            jArr3 = jArr7;
        }
        AbstractC0251b.b(jArr3, jArr, jArr7);
        AbstractC0251b.b(jArr4, jArr2, jArr8);
        if (com.bumptech.glide.e.A(jArr8)) {
            return com.bumptech.glide.e.A(jArr7) ? u() : hVar.j();
        }
        boolean zA2 = com.bumptech.glide.e.A(x12.f4964h);
        int i3 = 17;
        if (zA2) {
            q qVarO = o();
            X x17 = (X) qVarO.f4354b;
            x xVarI = qVarO.i();
            x xVarE = xVarI.a(x15).e(x17);
            X x18 = (X) xVarE.r().a(xVarE).a(x17);
            if (com.bumptech.glide.e.A(x18.f4964h)) {
                return new o(hVar, x18, hVar.c, i3);
            }
            x = (X) xVarE.m(x17.a(x18)).a(x18).a(xVarI).e(x18).a(x18);
            x10 = (X) hVar.h(a.f4324b);
            x8 = x18;
        } else {
            AbstractC0251b.d1(jArr8, jArr8);
            long[] jArrU2 = AbstractC0251b.u0(jArr7);
            AbstractC0251b.t0(jArr4, jArrU2, jArr5);
            AbstractC0251b.t0(jArr2, jArrU2, jArr6);
            X x19 = new X(jArr5);
            AbstractC0251b.f0(jArr5, jArr6, jArr5);
            if (com.bumptech.glide.e.A(jArr5)) {
                return new o(hVar, x19, hVar.c, i3);
            }
            X x20 = new X(jArr7);
            AbstractC0251b.t0(jArr8, jArrU2, jArr7);
            if (jArrU1 != null) {
                AbstractC0251b.t0(jArr7, jArrU1, jArr7);
            }
            long[] jArr10 = new long[18];
            AbstractC0251b.b(jArr6, jArr8, jArr8);
            long[] jArr11 = new long[18];
            AbstractC0251b.U(jArr8, jArr11);
            AbstractC0251b.j(jArr10, jArr11, jArr10);
            AbstractC0251b.b(x13.f4964h, jArr9, jArr8);
            AbstractC0251b.s0(jArr8, jArr7, jArr10);
            x = new X(jArr8);
            AbstractC0251b.D0(jArr10, jArr8);
            if (jArrU0 != null) {
                AbstractC0251b.t0(jArr7, jArrU0, jArr7);
            }
            x8 = x19;
            x10 = x20;
        }
        return new o(hVar, x8, x, new x[]{x10}, 17);
    }

    private final q w(q qVar) {
        x xVarM;
        x xVarM2;
        x xVarM3;
        x xVar;
        x xVar2;
        x xVarH;
        if (l()) {
            return qVar;
        }
        if (qVar.l()) {
            return this;
        }
        x xVar3 = qVar.f4354b;
        x xVarM4 = this.f4354b;
        boolean zK = xVarM4.k();
        h hVar = this.f4353a;
        if (zK) {
            return xVar3.k() ? hVar.j() : qVar.a(this);
        }
        x xVar4 = this.f4355d[0];
        x xVar5 = qVar.c;
        x xVarJ = qVar.j();
        boolean zJ = xVar4.j();
        if (zJ) {
            xVarM = xVar3;
            xVarM2 = xVar5;
        } else {
            xVarM = xVar3.m(xVar4);
            xVarM2 = xVar5.m(xVar4);
        }
        boolean zJ2 = xVarJ.j();
        x xVar6 = this.c;
        if (zJ2) {
            xVarM3 = xVar6;
        } else {
            xVarM4 = xVarM4.m(xVarJ);
            xVarM3 = xVar6.m(xVarJ);
        }
        x xVarA = xVarM3.a(xVarM2);
        x xVarA2 = xVarM4.a(xVarM);
        if (xVarA2.k()) {
            return xVarA.k() ? u() : hVar.j();
        }
        if (xVar3.k()) {
            q qVarO = o();
            x xVar7 = qVarO.f4354b;
            x xVarI = qVarO.i();
            x xVarE = xVarI.a(xVar5).e(xVar7);
            x xVarD = D0.c.d(xVarE, xVarE, xVar7);
            if (xVarD.k()) {
                return new o(hVar, xVarD, hVar.c, 13);
            }
            x xVarA3 = xVarE.m(xVar7.a(xVarD)).a(xVarD).a(xVarI).e(xVarD).a(xVarD);
            xVarH = hVar.h(a.f4324b);
            xVar = xVarA3;
            xVar2 = xVarD;
        } else {
            x xVarR = xVarA2.r();
            x xVarM5 = xVarA.m(xVarM4);
            x xVarM6 = xVarA.m(xVarM);
            x xVarM7 = xVarM5.m(xVarM6);
            if (xVarM7.k()) {
                return new o(hVar, xVarM7, hVar.c, 13);
            }
            x xVarM8 = xVarA.m(xVarR);
            x xVarM9 = !zJ2 ? xVarM8.m(xVarJ) : xVarM8;
            x xVarS = xVarM6.a(xVarR).s(xVarM9, xVar6.a(xVar4));
            if (!zJ) {
                xVarM9 = xVarM9.m(xVar4);
            }
            xVar = xVarS;
            xVar2 = xVarM7;
            xVarH = xVarM9;
        }
        return new o(hVar, xVar2, xVar, new x[]{xVarH}, 13);
    }

    private final q x(q qVar) {
        x xVarM;
        x xVarM2;
        x xVarM3;
        x xVar;
        x xVar2;
        x xVarH;
        if (l()) {
            return qVar;
        }
        if (qVar.l()) {
            return this;
        }
        x xVar3 = qVar.f4354b;
        x xVarM4 = this.f4354b;
        boolean zK = xVarM4.k();
        h hVar = this.f4353a;
        if (zK) {
            return xVar3.k() ? hVar.j() : qVar.a(this);
        }
        x xVar4 = this.f4355d[0];
        x xVar5 = qVar.c;
        x xVarJ = qVar.j();
        boolean zJ = xVar4.j();
        if (zJ) {
            xVarM = xVar3;
            xVarM2 = xVar5;
        } else {
            xVarM = xVar3.m(xVar4);
            xVarM2 = xVar5.m(xVar4);
        }
        boolean zJ2 = xVarJ.j();
        x xVar6 = this.c;
        if (zJ2) {
            xVarM3 = xVar6;
        } else {
            xVarM4 = xVarM4.m(xVarJ);
            xVarM3 = xVar6.m(xVarJ);
        }
        x xVarA = xVarM3.a(xVarM2);
        x xVarA2 = xVarM4.a(xVarM);
        if (xVarA2.k()) {
            return xVarA.k() ? u() : hVar.j();
        }
        if (xVar3.k()) {
            q qVarO = o();
            x xVar7 = qVarO.f4354b;
            x xVarI = qVarO.i();
            x xVarE = xVarI.a(xVar5).e(xVar7);
            x xVarB = xVarE.r().a(xVarE).a(xVar7).b();
            if (xVarB.k()) {
                return new o(hVar, xVarB, hVar.c.q(), 14);
            }
            x xVarA3 = xVarE.m(xVar7.a(xVarB)).a(xVarB).a(xVarI).e(xVarB).a(xVarB);
            xVarH = hVar.h(a.f4324b);
            xVar = xVarA3;
            xVar2 = xVarB;
        } else {
            x xVarR = xVarA2.r();
            x xVarM5 = xVarA.m(xVarM4);
            x xVarM6 = xVarA.m(xVarM);
            x xVarM7 = xVarM5.m(xVarM6);
            if (xVarM7.k()) {
                return new o(hVar, xVarM7, hVar.c.q(), 14);
            }
            x xVarM8 = xVarA.m(xVarR);
            x xVarM9 = !zJ2 ? xVarM8.m(xVarJ) : xVarM8;
            x xVarS = xVarM6.a(xVarR).s(xVarM9, xVar6.a(xVar4));
            if (!zJ) {
                xVarM9 = xVarM9.m(xVar4);
            }
            xVar = xVarS;
            xVar2 = xVarM7;
            xVarH = xVarM9;
        }
        return new o(hVar, xVar2, xVar, new x[]{xVarH}, 14);
    }

    private final q y(q qVar) {
        x xVarM;
        x xVarM2;
        x xVarM3;
        x xVar;
        x xVar2;
        x xVarH;
        if (l()) {
            return qVar;
        }
        if (qVar.l()) {
            return this;
        }
        x xVar3 = qVar.f4354b;
        x xVarM4 = this.f4354b;
        boolean zK = xVarM4.k();
        h hVar = this.f4353a;
        if (zK) {
            return xVar3.k() ? hVar.j() : qVar.a(this);
        }
        x xVar4 = this.f4355d[0];
        x xVar5 = qVar.c;
        x xVarJ = qVar.j();
        boolean zJ = xVar4.j();
        if (zJ) {
            xVarM = xVar3;
            xVarM2 = xVar5;
        } else {
            xVarM = xVar3.m(xVar4);
            xVarM2 = xVar5.m(xVar4);
        }
        boolean zJ2 = xVarJ.j();
        x xVar6 = this.c;
        if (zJ2) {
            xVarM3 = xVar6;
        } else {
            xVarM4 = xVarM4.m(xVarJ);
            xVarM3 = xVar6.m(xVarJ);
        }
        x xVarA = xVarM3.a(xVarM2);
        x xVarA2 = xVarM4.a(xVarM);
        if (xVarA2.k()) {
            return xVarA.k() ? u() : hVar.j();
        }
        if (xVar3.k()) {
            q qVarO = o();
            x xVar7 = qVarO.f4354b;
            x xVarI = qVarO.i();
            x xVarE = xVarI.a(xVar5).e(xVar7);
            x xVarD = D0.c.d(xVarE, xVarE, xVar7);
            if (xVarD.k()) {
                return new o(hVar, xVarD, hVar.c, 15);
            }
            x xVarA3 = xVarE.m(xVar7.a(xVarD)).a(xVarD).a(xVarI).e(xVarD).a(xVarD);
            xVarH = hVar.h(a.f4324b);
            xVar = xVarA3;
            xVar2 = xVarD;
        } else {
            x xVarR = xVarA2.r();
            x xVarM5 = xVarA.m(xVarM4);
            x xVarM6 = xVarA.m(xVarM);
            x xVarM7 = xVarM5.m(xVarM6);
            if (xVarM7.k()) {
                return new o(hVar, xVarM7, hVar.c, 15);
            }
            x xVarM8 = xVarA.m(xVarR);
            x xVarM9 = !zJ2 ? xVarM8.m(xVarJ) : xVarM8;
            x xVarS = xVarM6.a(xVarR).s(xVarM9, xVar6.a(xVar4));
            if (!zJ) {
                xVarM9 = xVarM9.m(xVar4);
            }
            xVar = xVarS;
            xVar2 = xVarM7;
            xVarH = xVarM9;
        }
        return new o(hVar, xVar2, xVar, new x[]{xVarH}, 15);
    }

    private final q z(q qVar) {
        x xVarM;
        x xVarM2;
        x xVarM3;
        x xVar;
        x xVar2;
        x xVarH;
        if (l()) {
            return qVar;
        }
        if (qVar.l()) {
            return this;
        }
        x xVar3 = qVar.f4354b;
        x xVarM4 = this.f4354b;
        boolean zK = xVarM4.k();
        h hVar = this.f4353a;
        if (zK) {
            return xVar3.k() ? hVar.j() : qVar.a(this);
        }
        x xVar4 = this.f4355d[0];
        x xVar5 = qVar.c;
        x xVarJ = qVar.j();
        boolean zJ = xVar4.j();
        if (zJ) {
            xVarM = xVar3;
            xVarM2 = xVar5;
        } else {
            xVarM = xVar3.m(xVar4);
            xVarM2 = xVar5.m(xVar4);
        }
        boolean zJ2 = xVarJ.j();
        x xVar6 = this.c;
        if (zJ2) {
            xVarM3 = xVar6;
        } else {
            xVarM4 = xVarM4.m(xVarJ);
            xVarM3 = xVar6.m(xVarJ);
        }
        x xVarA = xVarM3.a(xVarM2);
        x xVarA2 = xVarM4.a(xVarM);
        if (xVarA2.k()) {
            return xVarA.k() ? u() : hVar.j();
        }
        if (xVar3.k()) {
            q qVarO = o();
            x xVar7 = qVarO.f4354b;
            x xVarI = qVarO.i();
            x xVarE = xVarI.a(xVar5).e(xVar7);
            x xVarB = xVarE.r().a(xVarE).a(xVar7).b();
            if (xVarB.k()) {
                return new o(hVar, xVarB, hVar.c.q(), 16);
            }
            x xVarA3 = xVarE.m(xVar7.a(xVarB)).a(xVarB).a(xVarI).e(xVarB).a(xVarB);
            xVarH = hVar.h(a.f4324b);
            xVar = xVarA3;
            xVar2 = xVarB;
        } else {
            x xVarR = xVarA2.r();
            x xVarM5 = xVarA.m(xVarM4);
            x xVarM6 = xVarA.m(xVarM);
            x xVarM7 = xVarM5.m(xVarM6);
            if (xVarM7.k()) {
                return new o(hVar, xVarM7, hVar.c.q(), 16);
            }
            x xVarM8 = xVarA.m(xVarR);
            x xVarM9 = !zJ2 ? xVarM8.m(xVarJ) : xVarM8;
            x xVarS = xVarM6.a(xVarR).s(xVarM9, xVar6.a(xVar4));
            if (!zJ) {
                xVarM9 = xVarM9.m(xVar4);
            }
            xVar = xVarS;
            xVar2 = xVarM7;
            xVarH = xVarM9;
        }
        return new o(hVar, xVar2, xVar, new x[]{xVarH}, 16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:619:0x0f25, code lost:
    
        if (r6.k() != false) goto L620;
     */
    /* JADX WARN: Code restructure failed: missing block: B:653:0x1010, code lost:
    
        if (r4.k() != false) goto L620;
     */
    /* JADX WARN: Code restructure failed: missing block: B:667:0x106c, code lost:
    
        if (r2.k() != false) goto L620;
     */
    /* JADX WARN: Code restructure failed: missing block: B:765:?, code lost:
    
        return u();
     */
    @Override // Qd.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Qd.q a(Qd.q r19) {
        /*
            Method dump skipped, instruction units count: 4286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Qd.o.a(Qd.q):Qd.q");
    }

    @Override // Qd.q
    public final q c() {
        switch (this.f4350h) {
            case 0:
                b();
                return new o(null, this.f4354b, e(), 0);
            case 1:
                b();
                return new o(null, this.f4354b, e(), 1);
            case 2:
                b();
                return new o(null, this.f4354b, e(), 2);
            case 3:
                b();
                return new o(null, this.f4354b, e(), 3);
            case 4:
                b();
                return new o(null, this.f4354b, e(), 4);
            case 5:
                b();
                return new o(null, this.f4354b, e(), 5);
            case 6:
                b();
                return new o(null, this.f4354b, e(), 6);
            case 7:
                b();
                return new o(null, this.f4354b, e(), 7);
            case 8:
                b();
                return new o(null, this.f4354b, e(), 8);
            case 9:
                b();
                return new o(null, this.f4354b, e(), 9);
            case 10:
                b();
                return new o(null, this.f4354b, e(), 10);
            case 11:
                b();
                return new o(null, this.f4354b, e(), 11);
            case 12:
                b();
                return new o(null, this.f4354b, e(), 12);
            case 13:
                b();
                return new o(null, this.f4354b, e(), 13);
            case 14:
                b();
                return new o(null, this.f4354b, e(), 14);
            case 15:
                b();
                return new o(null, this.f4354b, e(), 15);
            case 16:
                b();
                return new o(null, this.f4354b, e(), 16);
            case 17:
                b();
                return new o(null, this.f4354b, e(), 17);
            default:
                b();
                return new o(null, this.f4354b, e(), 18);
        }
    }

    @Override // Qd.n, Qd.q
    public final boolean f() {
        switch (this.f4350h) {
            case 0:
                x xVar = this.f4354b;
                if (!xVar.k()) {
                    int iG = g();
                    x xVar2 = this.c;
                    if (iG != 5 && iG != 6) {
                        return xVar2.e(xVar).v();
                    }
                    if (xVar2.v() != xVar.v()) {
                        return true;
                    }
                }
                return false;
            case 1:
                x xVar3 = this.f4354b;
                return (xVar3.k() || this.c.v() == xVar3.v()) ? false : true;
            case 2:
                x xVar4 = this.f4354b;
                return (xVar4.k() || this.c.v() == xVar4.v()) ? false : true;
            case 3:
                x xVar5 = this.f4354b;
                return (xVar5.k() || this.c.v() == xVar5.v()) ? false : true;
            case 4:
                x xVar6 = this.f4354b;
                return (xVar6.k() || this.c.v() == xVar6.v()) ? false : true;
            case 5:
                x xVar7 = this.f4354b;
                return (xVar7.k() || this.c.v() == xVar7.v()) ? false : true;
            case 6:
                x xVar8 = this.f4354b;
                return (xVar8.k() || this.c.v() == xVar8.v()) ? false : true;
            case 7:
                x xVar9 = this.f4354b;
                return (xVar9.k() || this.c.v() == xVar9.v()) ? false : true;
            case 8:
                x xVar10 = this.f4354b;
                return (xVar10.k() || this.c.v() == xVar10.v()) ? false : true;
            case 9:
                x xVar11 = this.f4354b;
                return (xVar11.k() || this.c.v() == xVar11.v()) ? false : true;
            case 10:
                x xVar12 = this.f4354b;
                return (xVar12.k() || this.c.v() == xVar12.v()) ? false : true;
            case 11:
                x xVar13 = this.f4354b;
                return (xVar13.k() || this.c.v() == xVar13.v()) ? false : true;
            case 12:
                x xVar14 = this.f4354b;
                return (xVar14.k() || this.c.v() == xVar14.v()) ? false : true;
            case 13:
                x xVar15 = this.f4354b;
                return (xVar15.k() || this.c.v() == xVar15.v()) ? false : true;
            case 14:
                x xVar16 = this.f4354b;
                return (xVar16.k() || this.c.v() == xVar16.v()) ? false : true;
            case 15:
                x xVar17 = this.f4354b;
                return (xVar17.k() || this.c.v() == xVar17.v()) ? false : true;
            case 16:
                x xVar18 = this.f4354b;
                return (xVar18.k() || this.c.v() == xVar18.v()) ? false : true;
            case 17:
                x xVar19 = this.f4354b;
                return (xVar19.k() || this.c.v() == xVar19.v()) ? false : true;
            default:
                x xVar20 = this.f4354b;
                return (xVar20.k() || this.c.v() == xVar20.v()) ? false : true;
        }
    }

    @Override // Qd.q
    public final x i() {
        switch (this.f4350h) {
            case 0:
                int iG = g();
                x xVar = this.c;
                if ((iG != 5 && iG != 6) || l()) {
                    return xVar;
                }
                x xVar2 = this.f4354b;
                if (xVar2.k()) {
                    return xVar;
                }
                x xVarM = xVar.a(xVar2).m(xVar2);
                if (6 != iG) {
                    return xVarM;
                }
                x xVar3 = this.f4355d[0];
                return !xVar3.j() ? xVarM.e(xVar3) : xVarM;
            case 1:
                boolean zL = l();
                x xVar4 = this.c;
                if (zL) {
                    return xVar4;
                }
                x xVar5 = this.f4354b;
                if (xVar5.k()) {
                    return xVar4;
                }
                x xVarM2 = xVar4.a(xVar5).m(xVar5);
                x xVar6 = this.f4355d[0];
                return !xVar6.j() ? xVarM2.e(xVar6) : xVarM2;
            case 2:
                boolean zL2 = l();
                x xVar7 = this.c;
                if (zL2) {
                    return xVar7;
                }
                x xVar8 = this.f4354b;
                if (xVar8.k()) {
                    return xVar7;
                }
                x xVarM3 = xVar7.a(xVar8).m(xVar8);
                x xVar9 = this.f4355d[0];
                return !xVar9.j() ? xVarM3.e(xVar9) : xVarM3;
            case 3:
                boolean zL3 = l();
                x xVar10 = this.c;
                if (zL3) {
                    return xVar10;
                }
                x xVar11 = this.f4354b;
                if (xVar11.k()) {
                    return xVar10;
                }
                x xVarM4 = xVar10.a(xVar11).m(xVar11);
                x xVar12 = this.f4355d[0];
                return !xVar12.j() ? xVarM4.e(xVar12) : xVarM4;
            case 4:
                boolean zL4 = l();
                x xVar13 = this.c;
                if (zL4) {
                    return xVar13;
                }
                x xVar14 = this.f4354b;
                if (xVar14.k()) {
                    return xVar13;
                }
                x xVarM5 = xVar13.a(xVar14).m(xVar14);
                x xVar15 = this.f4355d[0];
                return !xVar15.j() ? xVarM5.e(xVar15) : xVarM5;
            case 5:
                boolean zL5 = l();
                x xVar16 = this.c;
                if (zL5) {
                    return xVar16;
                }
                x xVar17 = this.f4354b;
                if (xVar17.k()) {
                    return xVar16;
                }
                x xVarM6 = xVar16.a(xVar17).m(xVar17);
                x xVar18 = this.f4355d[0];
                return !xVar18.j() ? xVarM6.e(xVar18) : xVarM6;
            case 6:
                boolean zL6 = l();
                x xVar19 = this.c;
                if (zL6) {
                    return xVar19;
                }
                x xVar20 = this.f4354b;
                if (xVar20.k()) {
                    return xVar19;
                }
                x xVarM7 = xVar19.a(xVar20).m(xVar20);
                x xVar21 = this.f4355d[0];
                return !xVar21.j() ? xVarM7.e(xVar21) : xVarM7;
            case 7:
                boolean zL7 = l();
                x xVar22 = this.c;
                if (zL7) {
                    return xVar22;
                }
                x xVar23 = this.f4354b;
                if (xVar23.k()) {
                    return xVar22;
                }
                x xVarM8 = xVar22.a(xVar23).m(xVar23);
                x xVar24 = this.f4355d[0];
                return !xVar24.j() ? xVarM8.e(xVar24) : xVarM8;
            case 8:
                boolean zL8 = l();
                x xVar25 = this.c;
                if (zL8) {
                    return xVar25;
                }
                x xVar26 = this.f4354b;
                if (xVar26.k()) {
                    return xVar25;
                }
                x xVarM9 = xVar25.a(xVar26).m(xVar26);
                x xVar27 = this.f4355d[0];
                return !xVar27.j() ? xVarM9.e(xVar27) : xVarM9;
            case 9:
                boolean zL9 = l();
                x xVar28 = this.c;
                if (zL9) {
                    return xVar28;
                }
                x xVar29 = this.f4354b;
                if (xVar29.k()) {
                    return xVar28;
                }
                x xVarM10 = xVar28.a(xVar29).m(xVar29);
                x xVar30 = this.f4355d[0];
                return !xVar30.j() ? xVarM10.e(xVar30) : xVarM10;
            case 10:
                boolean zL10 = l();
                x xVar31 = this.c;
                if (zL10) {
                    return xVar31;
                }
                x xVar32 = this.f4354b;
                if (xVar32.k()) {
                    return xVar31;
                }
                x xVarM11 = xVar31.a(xVar32).m(xVar32);
                x xVar33 = this.f4355d[0];
                return !xVar33.j() ? xVarM11.e(xVar33) : xVarM11;
            case 11:
                boolean zL11 = l();
                x xVar34 = this.c;
                if (zL11) {
                    return xVar34;
                }
                x xVar35 = this.f4354b;
                if (xVar35.k()) {
                    return xVar34;
                }
                x xVarM12 = xVar34.a(xVar35).m(xVar35);
                x xVar36 = this.f4355d[0];
                return !xVar36.j() ? xVarM12.e(xVar36) : xVarM12;
            case 12:
                boolean zL12 = l();
                x xVar37 = this.c;
                if (zL12) {
                    return xVar37;
                }
                x xVar38 = this.f4354b;
                if (xVar38.k()) {
                    return xVar37;
                }
                x xVarM13 = xVar37.a(xVar38).m(xVar38);
                x xVar39 = this.f4355d[0];
                return !xVar39.j() ? xVarM13.e(xVar39) : xVarM13;
            case 13:
                boolean zL13 = l();
                x xVar40 = this.c;
                if (zL13) {
                    return xVar40;
                }
                x xVar41 = this.f4354b;
                if (xVar41.k()) {
                    return xVar40;
                }
                x xVarM14 = xVar40.a(xVar41).m(xVar41);
                x xVar42 = this.f4355d[0];
                return !xVar42.j() ? xVarM14.e(xVar42) : xVarM14;
            case 14:
                boolean zL14 = l();
                x xVar43 = this.c;
                if (zL14) {
                    return xVar43;
                }
                x xVar44 = this.f4354b;
                if (xVar44.k()) {
                    return xVar43;
                }
                x xVarM15 = xVar43.a(xVar44).m(xVar44);
                x xVar45 = this.f4355d[0];
                return !xVar45.j() ? xVarM15.e(xVar45) : xVarM15;
            case 15:
                boolean zL15 = l();
                x xVar46 = this.c;
                if (zL15) {
                    return xVar46;
                }
                x xVar47 = this.f4354b;
                if (xVar47.k()) {
                    return xVar46;
                }
                x xVarM16 = xVar46.a(xVar47).m(xVar47);
                x xVar48 = this.f4355d[0];
                return !xVar48.j() ? xVarM16.e(xVar48) : xVarM16;
            case 16:
                boolean zL16 = l();
                x xVar49 = this.c;
                if (zL16) {
                    return xVar49;
                }
                x xVar50 = this.f4354b;
                if (xVar50.k()) {
                    return xVar49;
                }
                x xVarM17 = xVar49.a(xVar50).m(xVar50);
                x xVar51 = this.f4355d[0];
                return !xVar51.j() ? xVarM17.e(xVar51) : xVarM17;
            case 17:
                boolean zL17 = l();
                x xVar52 = this.c;
                if (zL17) {
                    return xVar52;
                }
                x xVar53 = this.f4354b;
                if (xVar53.k()) {
                    return xVar52;
                }
                x xVarM18 = xVar52.a(xVar53).m(xVar53);
                x xVar54 = this.f4355d[0];
                return !xVar54.j() ? xVarM18.e(xVar54) : xVarM18;
            default:
                boolean zL18 = l();
                x xVar55 = this.c;
                if (zL18) {
                    return xVar55;
                }
                x xVar56 = this.f4354b;
                if (xVar56.k()) {
                    return xVar55;
                }
                x xVarM19 = xVar55.a(xVar56).m(xVar56);
                x xVar57 = this.f4355d[0];
                return !xVar57.j() ? xVarM19.e(xVar57) : xVarM19;
        }
    }

    @Override // Qd.q
    public final q n() {
        switch (this.f4350h) {
            case 0:
                if (!l()) {
                    x xVar = this.f4354b;
                    if (!xVar.k()) {
                        int iG = g();
                        h hVar = this.f4353a;
                        x xVar2 = this.c;
                        if (iG == 0) {
                            return new o(hVar, xVar, xVar2.a(xVar), 0);
                        }
                        x[] xVarArr = this.f4355d;
                        if (iG == 1) {
                            return new o(hVar, xVar, xVar2.a(xVar), new x[]{xVarArr[0]}, 0);
                        }
                        if (iG == 5) {
                            return new o(hVar, xVar, xVar2.b(), 0);
                        }
                        if (iG != 6) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                        x xVar3 = xVarArr[0];
                        return new o(hVar, xVar, xVar2.a(xVar3), new x[]{xVar3}, 0);
                    }
                }
                return this;
            case 1:
                if (!l()) {
                    x xVar4 = this.f4354b;
                    if (!xVar4.k()) {
                        x xVar5 = this.f4355d[0];
                        return new o(this.f4353a, xVar4, this.c.a(xVar5), new x[]{xVar5}, 1);
                    }
                }
                return this;
            case 2:
                if (!l()) {
                    x xVar6 = this.f4354b;
                    if (!xVar6.k()) {
                        x xVar7 = this.f4355d[0];
                        return new o(this.f4353a, xVar6, this.c.a(xVar7), new x[]{xVar7}, 2);
                    }
                }
                return this;
            case 3:
                if (!l()) {
                    x xVar8 = this.f4354b;
                    if (!xVar8.k()) {
                        x xVar9 = this.f4355d[0];
                        return new o(this.f4353a, xVar8, this.c.a(xVar9), new x[]{xVar9}, 3);
                    }
                }
                return this;
            case 4:
                if (!l()) {
                    x xVar10 = this.f4354b;
                    if (!xVar10.k()) {
                        x xVar11 = this.f4355d[0];
                        return new o(this.f4353a, xVar10, this.c.a(xVar11), new x[]{xVar11}, 4);
                    }
                }
                return this;
            case 5:
                if (!l()) {
                    x xVar12 = this.f4354b;
                    if (!xVar12.k()) {
                        x xVar13 = this.f4355d[0];
                        return new o(this.f4353a, xVar12, this.c.a(xVar13), new x[]{xVar13}, 5);
                    }
                }
                return this;
            case 6:
                if (!l()) {
                    x xVar14 = this.f4354b;
                    if (!xVar14.k()) {
                        x xVar15 = this.f4355d[0];
                        return new o(this.f4353a, xVar14, this.c.a(xVar15), new x[]{xVar15}, 6);
                    }
                }
                return this;
            case 7:
                if (!l()) {
                    x xVar16 = this.f4354b;
                    if (!xVar16.k()) {
                        x xVar17 = this.f4355d[0];
                        return new o(this.f4353a, xVar16, this.c.a(xVar17), new x[]{xVar17}, 7);
                    }
                }
                return this;
            case 8:
                if (!l()) {
                    x xVar18 = this.f4354b;
                    if (!xVar18.k()) {
                        x xVar19 = this.f4355d[0];
                        return new o(this.f4353a, xVar18, this.c.a(xVar19), new x[]{xVar19}, 8);
                    }
                }
                return this;
            case 9:
                if (!l()) {
                    x xVar20 = this.f4354b;
                    if (!xVar20.k()) {
                        x xVar21 = this.f4355d[0];
                        return new o(this.f4353a, xVar20, this.c.a(xVar21), new x[]{xVar21}, 9);
                    }
                }
                return this;
            case 10:
                if (!l()) {
                    x xVar22 = this.f4354b;
                    if (!xVar22.k()) {
                        x xVar23 = this.f4355d[0];
                        return new o(this.f4353a, xVar22, this.c.a(xVar23), new x[]{xVar23}, 10);
                    }
                }
                return this;
            case 11:
                if (!l()) {
                    x xVar24 = this.f4354b;
                    if (!xVar24.k()) {
                        x xVar25 = this.f4355d[0];
                        return new o(this.f4353a, xVar24, this.c.a(xVar25), new x[]{xVar25}, 11);
                    }
                }
                return this;
            case 12:
                if (!l()) {
                    x xVar26 = this.f4354b;
                    if (!xVar26.k()) {
                        x xVar27 = this.f4355d[0];
                        return new o(this.f4353a, xVar26, this.c.a(xVar27), new x[]{xVar27}, 12);
                    }
                }
                return this;
            case 13:
                if (!l()) {
                    x xVar28 = this.f4354b;
                    if (!xVar28.k()) {
                        x xVar29 = this.f4355d[0];
                        return new o(this.f4353a, xVar28, this.c.a(xVar29), new x[]{xVar29}, 13);
                    }
                }
                return this;
            case 14:
                if (!l()) {
                    x xVar30 = this.f4354b;
                    if (!xVar30.k()) {
                        x xVar31 = this.f4355d[0];
                        return new o(this.f4353a, xVar30, this.c.a(xVar31), new x[]{xVar31}, 14);
                    }
                }
                return this;
            case 15:
                if (!l()) {
                    x xVar32 = this.f4354b;
                    if (!xVar32.k()) {
                        x xVar33 = this.f4355d[0];
                        return new o(this.f4353a, xVar32, this.c.a(xVar33), new x[]{xVar33}, 15);
                    }
                }
                return this;
            case 16:
                if (!l()) {
                    x xVar34 = this.f4354b;
                    if (!xVar34.k()) {
                        x xVar35 = this.f4355d[0];
                        return new o(this.f4353a, xVar34, this.c.a(xVar35), new x[]{xVar35}, 16);
                    }
                }
                return this;
            case 17:
                if (!l()) {
                    x xVar36 = this.f4354b;
                    if (!xVar36.k()) {
                        x xVar37 = this.f4355d[0];
                        return new o(this.f4353a, xVar36, this.c.a(xVar37), new x[]{xVar37}, 17);
                    }
                }
                return this;
            default:
                if (!l()) {
                    x xVar38 = this.f4354b;
                    if (!xVar38.k()) {
                        x xVar39 = this.f4355d[0];
                        return new o(this.f4353a, xVar38, this.c.a(xVar39), new x[]{xVar39}, 18);
                    }
                }
                return this;
        }
    }

    @Override // Qd.q
    public final q u() {
        o oVar;
        x xVarA;
        int i3 = this.f4350h;
        int i10 = 6;
        int i11 = 9;
        int i12 = 1;
        x[] xVarArr = this.f4355d;
        x xVarM = this.c;
        x xVarM2 = this.f4354b;
        int i13 = 0;
        switch (i3) {
            case 0:
                if (l()) {
                    return this;
                }
                boolean zK = xVarM2.k();
                h hVar = this.f4353a;
                if (zK) {
                    return hVar.j();
                }
                int i14 = hVar.f4342f;
                if (i14 == 0) {
                    x xVarA2 = xVarM.e(xVarM2).a(xVarM2);
                    x xVarA3 = xVarA2.r().a(xVarA2).a(hVar.f4339b);
                    return new o(hVar, xVarA3, xVarM2.s(xVarA3, xVarA2.b()), i13);
                }
                if (i14 == 1) {
                    x xVar = xVarArr[0];
                    boolean zJ = xVar.j();
                    x xVarM3 = zJ ? xVarM2 : xVarM2.m(xVar);
                    if (!zJ) {
                        xVarM = xVarM.m(xVar);
                    }
                    x xVarR = xVarM2.r();
                    x xVarA4 = xVarR.a(xVarM);
                    x xVarR2 = xVarM3.r();
                    x xVarA5 = xVarA4.a(xVarM3);
                    x xVarO = xVarA5.o(xVarA4, xVarR2, hVar.f4339b);
                    oVar = new o(hVar, xVarM3.m(xVarO), xVarR.r().o(xVarM3, xVarO, xVarA5), new x[]{xVarM3.m(xVarR2)}, 0);
                } else {
                    if (i14 != 6) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    x xVar2 = xVarArr[0];
                    boolean zJ2 = xVar2.j();
                    x xVarM4 = zJ2 ? xVarM : xVarM.m(xVar2);
                    x xVarR3 = zJ2 ? xVar2 : xVar2.r();
                    x xVar3 = hVar.f4339b;
                    x xVarM5 = zJ2 ? xVar3 : xVar3.m(xVarR3);
                    x xVarD = D0.c.d(xVarM, xVarM4, xVarM5);
                    if (xVarD.k()) {
                        return new o(hVar, xVarD, hVar.c.q(), i13);
                    }
                    x xVarR4 = xVarD.r();
                    x xVarM6 = zJ2 ? xVarD : xVarD.m(xVarR3);
                    x xVar4 = hVar.c;
                    if (xVar4.c() < (hVar.i() >> 1)) {
                        x xVarR5 = xVarM.a(xVarM2).r();
                        xVarA = xVarR5.a(xVarD).a(xVarR3).m(xVarR5).a(xVar4.j() ? xVarM5.a(xVarR3).r() : xVarM5.s(xVar4, xVarR3.r())).a(xVarR4);
                        if (!xVar3.k()) {
                            if (!xVar3.j()) {
                                xVarA = xVarA.a(xVar3.b().m(xVarM6));
                            }
                        }
                        oVar = new o(hVar, xVarR4, xVarA, new x[]{xVarM6}, 0);
                    } else {
                        if (!zJ2) {
                            xVarM2 = xVarM2.m(xVar2);
                        }
                        xVarA = xVarM2.s(xVarD, xVarM4).a(xVarR4);
                    }
                    xVarA = xVarA.a(xVarM6);
                    oVar = new o(hVar, xVarR4, xVarA, new x[]{xVarM6}, 0);
                }
                return oVar;
            case 1:
                if (l()) {
                    return this;
                }
                boolean zK2 = xVarM2.k();
                h hVar2 = this.f4353a;
                if (zK2) {
                    return hVar2.j();
                }
                x xVar5 = xVarArr[0];
                boolean zJ3 = xVar5.j();
                x xVarM7 = zJ3 ? xVarM : xVarM.m(xVar5);
                x xVarR6 = zJ3 ? xVar5 : xVar5.r();
                x xVarM8 = hVar2.f4339b;
                if (!zJ3) {
                    xVarM8 = xVarM8.m(xVarR6);
                }
                x xVarD2 = D0.c.d(xVarM, xVarM7, xVarM8);
                if (xVarD2.k()) {
                    return new o(hVar2, xVarD2, hVar2.c.q(), i12);
                }
                x xVarR7 = xVarD2.r();
                x xVarM9 = zJ3 ? xVarD2 : xVarD2.m(xVarR6);
                if (!zJ3) {
                    xVarM2 = xVarM2.m(xVar5);
                }
                return new o(hVar2, xVarR7, xVarM2.s(xVarD2, xVarM7).a(xVarR7).a(xVarM9), new x[]{xVarM9}, 1);
            case 2:
                if (l()) {
                    return this;
                }
                boolean zK3 = xVarM2.k();
                h hVar3 = this.f4353a;
                if (zK3) {
                    return hVar3.j();
                }
                x xVar6 = xVarArr[0];
                boolean zJ4 = xVar6.j();
                x xVarM10 = zJ4 ? xVarM : xVarM.m(xVar6);
                x xVarR8 = zJ4 ? xVar6 : xVar6.r();
                x xVarM11 = hVar3.f4339b;
                if (!zJ4) {
                    xVarM11 = xVarM11.m(xVarR8);
                }
                x xVarD3 = D0.c.d(xVarM, xVarM10, xVarM11);
                if (xVarD3.k()) {
                    return new o(hVar3, xVarD3, hVar3.c.q(), 2);
                }
                x xVarR9 = xVarD3.r();
                x xVarM12 = zJ4 ? xVarD3 : xVarD3.m(xVarR8);
                if (!zJ4) {
                    xVarM2 = xVarM2.m(xVar6);
                }
                return new o(hVar3, xVarR9, xVarM2.s(xVarD3, xVarM10).a(xVarR9).a(xVarM12), new x[]{xVarM12}, 2);
            case 3:
                if (l()) {
                    return this;
                }
                boolean zK4 = xVarM2.k();
                h hVar4 = this.f4353a;
                if (zK4) {
                    return hVar4.j();
                }
                x xVar7 = xVarArr[0];
                boolean zJ5 = xVar7.j();
                x xVarM13 = zJ5 ? xVarM : xVarM.m(xVar7);
                x xVarR10 = zJ5 ? xVar7 : xVar7.r();
                x xVarM14 = hVar4.f4339b;
                if (!zJ5) {
                    xVarM14 = xVarM14.m(xVarR10);
                }
                x xVarD4 = D0.c.d(xVarM, xVarM13, xVarM14);
                if (xVarD4.k()) {
                    return new o(hVar4, xVarD4, hVar4.c.q(), 3);
                }
                x xVarR11 = xVarD4.r();
                x xVarM15 = zJ5 ? xVarD4 : xVarD4.m(xVarR10);
                if (!zJ5) {
                    xVarM2 = xVarM2.m(xVar7);
                }
                return new o(hVar4, xVarR11, xVarM2.s(xVarD4, xVarM13).a(xVarR11).a(xVarM15), new x[]{xVarM15}, 3);
            case 4:
                if (l()) {
                    return this;
                }
                boolean zK5 = xVarM2.k();
                h hVar5 = this.f4353a;
                if (zK5) {
                    return hVar5.j();
                }
                x xVar8 = xVarArr[0];
                boolean zJ6 = xVar8.j();
                x xVarM16 = zJ6 ? xVarM : xVarM.m(xVar8);
                x xVarR12 = zJ6 ? xVar8 : xVar8.r();
                x xVarM17 = hVar5.f4339b;
                if (!zJ6) {
                    xVarM17 = xVarM17.m(xVarR12);
                }
                x xVarD5 = D0.c.d(xVarM, xVarM16, xVarM17);
                if (xVarD5.k()) {
                    return new o(hVar5, xVarD5, hVar5.c.q(), 4);
                }
                x xVarR13 = xVarD5.r();
                x xVarM18 = zJ6 ? xVarD5 : xVarD5.m(xVarR12);
                if (!zJ6) {
                    xVarM2 = xVarM2.m(xVar8);
                }
                return new o(hVar5, xVarR13, xVarM2.s(xVarD5, xVarM16).a(xVarR13).a(xVarM18), new x[]{xVarM18}, 4);
            case 5:
                if (l()) {
                    return this;
                }
                boolean zK6 = xVarM2.k();
                h hVar6 = this.f4353a;
                if (zK6) {
                    return hVar6.j();
                }
                x xVarR14 = xVarArr[0];
                boolean zJ7 = xVarR14.j();
                x xVarM19 = zJ7 ? xVarM : xVarM.m(xVarR14);
                if (!zJ7) {
                    xVarR14 = xVarR14.r();
                }
                x xVarD6 = D0.c.d(xVarM, xVarM19, xVarR14);
                if (xVarD6.k()) {
                    return new o(hVar6, xVarD6, hVar6.c, 5);
                }
                x xVarR15 = xVarD6.r();
                x xVarM20 = zJ7 ? xVarD6 : xVarD6.m(xVarR14);
                x xVarR16 = xVarM.a(xVarM2).r();
                return new o(hVar6, xVarR15, xVarR16.a(xVarD6).a(xVarR14).m(xVarR16).a(xVarR15), new x[]{xVarM20}, 5);
            case 6:
                if (l()) {
                    return this;
                }
                boolean zK7 = xVarM2.k();
                h hVar7 = this.f4353a;
                if (zK7) {
                    return hVar7.j();
                }
                x xVar9 = xVarArr[0];
                boolean zJ8 = xVar9.j();
                x xVarM21 = zJ8 ? xVarM : xVarM.m(xVar9);
                x xVarR17 = zJ8 ? xVar9 : xVar9.r();
                x xVarM22 = hVar7.f4339b;
                if (!zJ8) {
                    xVarM22 = xVarM22.m(xVarR17);
                }
                x xVarD7 = D0.c.d(xVarM, xVarM21, xVarM22);
                if (xVarD7.k()) {
                    return new o(hVar7, xVarD7, hVar7.c.q(), i10);
                }
                x xVarR18 = xVarD7.r();
                x xVarM23 = zJ8 ? xVarD7 : xVarD7.m(xVarR17);
                if (!zJ8) {
                    xVarM2 = xVarM2.m(xVar9);
                }
                return new o(hVar7, xVarR18, xVarM2.s(xVarD7, xVarM21).a(xVarR18).a(xVarM23), new x[]{xVarM23}, 6);
            case 7:
                if (l()) {
                    return this;
                }
                boolean zK8 = xVarM2.k();
                h hVar8 = this.f4353a;
                if (zK8) {
                    return hVar8.j();
                }
                x xVar10 = xVarArr[0];
                boolean zJ9 = xVar10.j();
                x xVarM24 = zJ9 ? xVarM : xVarM.m(xVar10);
                x xVarR19 = zJ9 ? xVar10 : xVar10.r();
                x xVarD8 = D0.c.d(xVarM, xVarM24, xVarR19);
                if (xVarD8.k()) {
                    return new o(hVar8, xVarD8, hVar8.c.q(), 7);
                }
                x xVarR20 = xVarD8.r();
                x xVarM25 = zJ9 ? xVarD8 : xVarD8.m(xVarR19);
                if (!zJ9) {
                    xVarM2 = xVarM2.m(xVar10);
                }
                return new o(hVar8, xVarR20, xVarM2.s(xVarD8, xVarM24).a(xVarR20).a(xVarM25), new x[]{xVarM25}, 7);
            case 8:
                if (l()) {
                    return this;
                }
                boolean zK9 = xVarM2.k();
                h hVar9 = this.f4353a;
                if (zK9) {
                    return hVar9.j();
                }
                x xVar11 = xVarArr[0];
                boolean zJ10 = xVar11.j();
                x xVarM26 = zJ10 ? xVarM : xVarM.m(xVar11);
                x xVarR21 = zJ10 ? xVar11 : xVar11.r();
                x xVarM27 = hVar9.f4339b;
                if (!zJ10) {
                    xVarM27 = xVarM27.m(xVarR21);
                }
                x xVarD9 = D0.c.d(xVarM, xVarM26, xVarM27);
                if (xVarD9.k()) {
                    return new o(hVar9, xVarD9, hVar9.c.q(), 8);
                }
                x xVarR22 = xVarD9.r();
                x xVarM28 = zJ10 ? xVarD9 : xVarD9.m(xVarR21);
                if (!zJ10) {
                    xVarM2 = xVarM2.m(xVar11);
                }
                return new o(hVar9, xVarR22, xVarM2.s(xVarD9, xVarM26).a(xVarR22).a(xVarM28), new x[]{xVarM28}, 8);
            case 9:
                if (l()) {
                    return this;
                }
                boolean zK10 = xVarM2.k();
                h hVar10 = this.f4353a;
                if (zK10) {
                    return hVar10.j();
                }
                x xVar12 = xVarArr[0];
                boolean zJ11 = xVar12.j();
                x xVarM29 = zJ11 ? xVarM : xVarM.m(xVar12);
                x xVarR23 = zJ11 ? xVar12 : xVar12.r();
                x xVarM30 = hVar10.f4339b;
                if (!zJ11) {
                    xVarM30 = xVarM30.m(xVarR23);
                }
                x xVarD10 = D0.c.d(xVarM, xVarM29, xVarM30);
                if (xVarD10.k()) {
                    return new o(hVar10, xVarD10, hVar10.c.q(), i11);
                }
                x xVarR24 = xVarD10.r();
                x xVarM31 = zJ11 ? xVarD10 : xVarD10.m(xVarR23);
                if (!zJ11) {
                    xVarM2 = xVarM2.m(xVar12);
                }
                return new o(hVar10, xVarR24, xVarM2.s(xVarD10, xVarM29).a(xVarR24).a(xVarM31), new x[]{xVarM31}, 9);
            case 10:
                if (l()) {
                    return this;
                }
                boolean zK11 = xVarM2.k();
                h hVar11 = this.f4353a;
                if (zK11) {
                    return hVar11.j();
                }
                x xVarR25 = xVarArr[0];
                boolean zJ12 = xVarR25.j();
                x xVarR26 = zJ12 ? xVarR25 : xVarR25.r();
                x xVarA6 = zJ12 ? xVarM.r().a(xVarM) : xVarM.a(xVarR25).m(xVarM);
                if (xVarA6.k()) {
                    return new o(hVar11, xVarA6, hVar11.c, 10);
                }
                x xVarR27 = xVarA6.r();
                x xVarM32 = zJ12 ? xVarA6 : xVarA6.m(xVarR26);
                x xVarR28 = xVarM.a(xVarM2).r();
                if (!zJ12) {
                    xVarR25 = xVarR26.r();
                }
                return new o(hVar11, xVarR27, xVarR28.a(xVarA6).a(xVarR26).m(xVarR28).a(xVarR25).a(xVarR27).a(xVarM32), new x[]{xVarM32}, 10);
            case 11:
                if (l()) {
                    return this;
                }
                boolean zK12 = xVarM2.k();
                h hVar12 = this.f4353a;
                if (zK12) {
                    return hVar12.j();
                }
                x xVar13 = xVarArr[0];
                boolean zJ13 = xVar13.j();
                x xVarM33 = zJ13 ? xVarM : xVarM.m(xVar13);
                x xVarR29 = zJ13 ? xVar13 : xVar13.r();
                x xVarD11 = D0.c.d(xVarM, xVarM33, xVarR29);
                if (xVarD11.k()) {
                    return new o(hVar12, xVarD11, hVar12.c.q(), 11);
                }
                x xVarR30 = xVarD11.r();
                x xVarM34 = zJ13 ? xVarD11 : xVarD11.m(xVarR29);
                if (!zJ13) {
                    xVarM2 = xVarM2.m(xVar13);
                }
                return new o(hVar12, xVarR30, xVarM2.s(xVarD11, xVarM33).a(xVarR30).a(xVarM34), new x[]{xVarM34}, 11);
            case 12:
                if (l()) {
                    return this;
                }
                boolean zK13 = xVarM2.k();
                h hVar13 = this.f4353a;
                if (zK13) {
                    return hVar13.j();
                }
                x xVarR31 = xVarArr[0];
                boolean zJ14 = xVarR31.j();
                x xVarR32 = zJ14 ? xVarR31 : xVarR31.r();
                x xVarA7 = zJ14 ? xVarM.r().a(xVarM) : xVarM.a(xVarR31).m(xVarM);
                if (xVarA7.k()) {
                    return new o(hVar13, xVarA7, hVar13.c, 12);
                }
                x xVarR33 = xVarA7.r();
                x xVarM35 = zJ14 ? xVarA7 : xVarA7.m(xVarR32);
                x xVarR34 = xVarM.a(xVarM2).r();
                if (!zJ14) {
                    xVarR31 = xVarR32.r();
                }
                return new o(hVar13, xVarR33, xVarR34.a(xVarA7).a(xVarR32).m(xVarR34).a(xVarR31).a(xVarR33).a(xVarM35), new x[]{xVarM35}, 12);
            case 13:
                if (l()) {
                    return this;
                }
                boolean zK14 = xVarM2.k();
                h hVar14 = this.f4353a;
                if (zK14) {
                    return hVar14.j();
                }
                x xVarR35 = xVarArr[0];
                boolean zJ15 = xVarR35.j();
                x xVarR36 = zJ15 ? xVarR35 : xVarR35.r();
                x xVarA8 = zJ15 ? xVarM.r().a(xVarM) : xVarM.a(xVarR35).m(xVarM);
                if (xVarA8.k()) {
                    return new o(hVar14, xVarA8, hVar14.c, 13);
                }
                x xVarR37 = xVarA8.r();
                x xVarM36 = zJ15 ? xVarA8 : xVarA8.m(xVarR36);
                x xVarR38 = xVarM.a(xVarM2).r();
                if (!zJ15) {
                    xVarR35 = xVarR36.r();
                }
                return new o(hVar14, xVarR37, xVarR38.a(xVarA8).a(xVarR36).m(xVarR38).a(xVarR35).a(xVarR37).a(xVarM36), new x[]{xVarM36}, 13);
            case 14:
                if (l()) {
                    return this;
                }
                boolean zK15 = xVarM2.k();
                h hVar15 = this.f4353a;
                if (zK15) {
                    return hVar15.j();
                }
                x xVar14 = xVarArr[0];
                boolean zJ16 = xVar14.j();
                x xVarM37 = zJ16 ? xVarM : xVarM.m(xVar14);
                x xVarR39 = zJ16 ? xVar14 : xVar14.r();
                x xVarD12 = D0.c.d(xVarM, xVarM37, xVarR39);
                if (xVarD12.k()) {
                    return new o(hVar15, xVarD12, hVar15.c.q(), 14);
                }
                x xVarR40 = xVarD12.r();
                x xVarM38 = zJ16 ? xVarD12 : xVarD12.m(xVarR39);
                if (!zJ16) {
                    xVarM2 = xVarM2.m(xVar14);
                }
                return new o(hVar15, xVarR40, xVarM2.s(xVarD12, xVarM37).a(xVarR40).a(xVarM38), new x[]{xVarM38}, 14);
            case 15:
                if (l()) {
                    return this;
                }
                boolean zK16 = xVarM2.k();
                h hVar16 = this.f4353a;
                if (zK16) {
                    return hVar16.j();
                }
                x xVarR41 = xVarArr[0];
                boolean zJ17 = xVarR41.j();
                x xVarR42 = zJ17 ? xVarR41 : xVarR41.r();
                x xVarA9 = zJ17 ? xVarM.r().a(xVarM) : xVarM.a(xVarR41).m(xVarM);
                if (xVarA9.k()) {
                    return new o(hVar16, xVarA9, hVar16.c, 15);
                }
                x xVarR43 = xVarA9.r();
                x xVarM39 = zJ17 ? xVarA9 : xVarA9.m(xVarR42);
                x xVarR44 = xVarM.a(xVarM2).r();
                if (!zJ17) {
                    xVarR41 = xVarR42.r();
                }
                return new o(hVar16, xVarR43, xVarR44.a(xVarA9).a(xVarR42).m(xVarR44).a(xVarR41).a(xVarR43).a(xVarM39), new x[]{xVarM39}, 15);
            case 16:
                if (l()) {
                    return this;
                }
                boolean zK17 = xVarM2.k();
                h hVar17 = this.f4353a;
                if (zK17) {
                    return hVar17.j();
                }
                x xVar15 = xVarArr[0];
                boolean zJ18 = xVar15.j();
                x xVarM40 = zJ18 ? xVarM : xVarM.m(xVar15);
                x xVarR45 = zJ18 ? xVar15 : xVar15.r();
                x xVarD13 = D0.c.d(xVarM, xVarM40, xVarR45);
                if (xVarD13.k()) {
                    return new o(hVar17, xVarD13, hVar17.c.q(), 16);
                }
                x xVarR46 = xVarD13.r();
                x xVarM41 = zJ18 ? xVarD13 : xVarD13.m(xVarR45);
                if (!zJ18) {
                    xVarM2 = xVarM2.m(xVar15);
                }
                return new o(hVar17, xVarR46, xVarM2.s(xVarD13, xVarM40).a(xVarR46).a(xVarM41), new x[]{xVarM41}, 16);
            case 17:
                if (l()) {
                    return this;
                }
                boolean zK18 = xVarM2.k();
                h hVar18 = this.f4353a;
                if (zK18) {
                    return hVar18.j();
                }
                x xVarR47 = xVarArr[0];
                boolean zJ19 = xVarR47.j();
                x xVarR48 = zJ19 ? xVarR47 : xVarR47.r();
                x xVarA10 = zJ19 ? xVarM.r().a(xVarM) : xVarM.a(xVarR47).m(xVarM);
                if (xVarA10.k()) {
                    return new o(hVar18, xVarA10, hVar18.c, 17);
                }
                x xVarR49 = xVarA10.r();
                x xVarM42 = zJ19 ? xVarA10 : xVarA10.m(xVarR48);
                x xVarR50 = xVarM.a(xVarM2).r();
                if (!zJ19) {
                    xVarR47 = xVarR48.r();
                }
                return new o(hVar18, xVarR49, xVarR50.a(xVarA10).a(xVarR48).m(xVarR50).a(xVarR47).a(xVarR49).a(xVarM42), new x[]{xVarM42}, 17);
            default:
                if (l()) {
                    return this;
                }
                long[] jArr = ((X) xVarM2).f4964h;
                boolean zA = com.bumptech.glide.e.A(jArr);
                h hVar19 = this.f4353a;
                if (zA) {
                    return hVar19.j();
                }
                X x = (X) xVarM;
                X x8 = (X) xVarArr[0];
                long[] jArr2 = new long[9];
                long[] jArr3 = new long[9];
                boolean zJ20 = x8.j();
                long[] jArr4 = x8.f4964h;
                long[] jArrU0 = zJ20 ? null : AbstractC0251b.u0(jArr4);
                long[] jArr5 = x.f4964h;
                if (jArrU0 != null) {
                    AbstractC0251b.t0(jArr5, jArrU0, jArr2);
                    AbstractC0251b.d1(jArr4, jArr3);
                    jArr5 = jArr2;
                    jArr4 = jArr3;
                }
                long[] jArr6 = new long[9];
                AbstractC0251b.d1(x.f4964h, jArr6);
                AbstractC0251b.f(jArr5, jArr4, jArr6);
                int i15 = 18;
                if (com.bumptech.glide.e.A(jArr6)) {
                    return new o(hVar19, new X(jArr6), a0.j, i15);
                }
                long[] jArr7 = new long[18];
                AbstractC0251b.s0(jArr6, jArr5, jArr7);
                X x10 = new X(jArr2);
                AbstractC0251b.d1(jArr6, jArr2);
                X x11 = new X(jArr6);
                if (jArrU0 != null) {
                    AbstractC0251b.f0(jArr6, jArr4, jArr6);
                }
                if (jArrU0 != null) {
                    AbstractC0251b.t0(jArr, jArrU0, jArr3);
                    jArr = jArr3;
                }
                long[] jArr8 = new long[18];
                AbstractC0251b.U(jArr, jArr8);
                AbstractC0251b.j(jArr7, jArr8, jArr7);
                AbstractC0251b.D0(jArr7, jArr3);
                AbstractC0251b.f(jArr2, jArr6, jArr3);
                return new o(hVar19, x10, new X(jArr3), new x[]{x11}, 18);
        }
    }

    @Override // Qd.q
    public final q v(q qVar) {
        int i3 = this.f4350h;
        int i10 = 6;
        int i11 = 2;
        int i12 = 9;
        int i13 = 1;
        x[] xVarArr = this.f4355d;
        x xVar = this.c;
        x xVar2 = this.f4354b;
        int i14 = 0;
        switch (i3) {
            case 0:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                h hVar = this.f4353a;
                if (hVar.f4342f == 6) {
                    x xVar3 = qVar.f4354b;
                    x xVar4 = qVar.f4355d[0];
                    if (!xVar3.k() && xVar4.j()) {
                        x xVar5 = xVarArr[0];
                        x xVar6 = qVar.c;
                        x xVarR = xVar2.r();
                        x xVarR2 = xVar.r();
                        x xVarR3 = xVar5.r();
                        x xVarA = hVar.f4339b.m(xVarR3).a(xVarR2).a(xVar.m(xVar5));
                        x xVarB = xVar6.b();
                        x xVarO = hVar.f4339b.a(xVarB).m(xVarR3).a(xVarR2).o(xVarA, xVarR, xVarR3);
                        x xVarM = xVar3.m(xVarR3);
                        x xVarR4 = xVarM.a(xVarA).r();
                        if (xVarR4.k()) {
                            return xVarO.k() ? qVar.u() : hVar.j();
                        }
                        if (xVarO.k()) {
                            return new o(hVar, xVarO, hVar.c.q(), i14);
                        }
                        x xVarM2 = xVarO.r().m(xVarM);
                        x xVarM3 = xVarO.m(xVarR4).m(xVarR3);
                        return new o(hVar, xVarM2, xVarO.a(xVarR4).r().o(xVarA, xVarB, xVarM3), new x[]{xVarM3}, 0);
                    }
                }
                return u().a(qVar);
            case 1:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar7 = qVar.f4354b;
                x xVarJ = qVar.j();
                if (xVar7.k() || !xVarJ.j()) {
                    return u().a(qVar);
                }
                x xVar8 = xVarArr[0];
                x xVar9 = qVar.c;
                x xVarR5 = xVar2.r();
                x xVarR6 = xVar.r();
                x xVarR7 = xVar8.r();
                x xVarM4 = xVar.m(xVar8);
                h hVar2 = this.f4353a;
                x xVarA2 = hVar2.f4339b.m(xVarR7).a(xVarR6).a(xVarM4);
                x xVarB2 = xVar9.b();
                x xVarO2 = hVar2.f4339b.a(xVarB2).m(xVarR7).a(xVarR6).o(xVarA2, xVarR5, xVarR7);
                x xVarM5 = xVar7.m(xVarR7);
                x xVarR8 = xVarM5.a(xVarA2).r();
                if (xVarR8.k()) {
                    return xVarO2.k() ? qVar.u() : hVar2.j();
                }
                if (xVarO2.k()) {
                    return new o(hVar2, xVarO2, hVar2.c.q(), i13);
                }
                x xVarM6 = xVarO2.r().m(xVarM5);
                x xVarM7 = xVarO2.m(xVarR8).m(xVarR7);
                return new o(hVar2, xVarM6, xVarO2.a(xVarR8).r().o(xVarA2, xVarB2, xVarM7), new x[]{xVarM7}, 1);
            case 2:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar10 = qVar.f4354b;
                x xVarJ2 = qVar.j();
                if (xVar10.k() || !xVarJ2.j()) {
                    return u().a(qVar);
                }
                x xVar11 = xVarArr[0];
                x xVar12 = qVar.c;
                x xVarR9 = xVar2.r();
                x xVarR10 = xVar.r();
                x xVarR11 = xVar11.r();
                x xVarM8 = xVar.m(xVar11);
                h hVar3 = this.f4353a;
                x xVarA3 = hVar3.f4339b.m(xVarR11).a(xVarR10).a(xVarM8);
                x xVarB3 = xVar12.b();
                x xVarO3 = hVar3.f4339b.a(xVarB3).m(xVarR11).a(xVarR10).o(xVarA3, xVarR9, xVarR11);
                x xVarM9 = xVar10.m(xVarR11);
                x xVarR12 = xVarM9.a(xVarA3).r();
                if (xVarR12.k()) {
                    return xVarO3.k() ? qVar.u() : hVar3.j();
                }
                if (xVarO3.k()) {
                    return new o(hVar3, xVarO3, hVar3.c.q(), i11);
                }
                x xVarM10 = xVarO3.r().m(xVarM9);
                x xVarM11 = xVarO3.m(xVarR12).m(xVarR11);
                return new o(hVar3, xVarM10, xVarO3.a(xVarR12).r().o(xVarA3, xVarB3, xVarM11), new x[]{xVarM11}, 2);
            case 3:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar13 = qVar.f4354b;
                x xVarJ3 = qVar.j();
                if (xVar13.k() || !xVarJ3.j()) {
                    return u().a(qVar);
                }
                x xVar14 = xVarArr[0];
                x xVar15 = qVar.c;
                x xVarR13 = xVar2.r();
                x xVarR14 = xVar.r();
                x xVarR15 = xVar14.r();
                x xVarM12 = xVar.m(xVar14);
                h hVar4 = this.f4353a;
                x xVarA4 = hVar4.f4339b.m(xVarR15).a(xVarR14).a(xVarM12);
                x xVarB4 = xVar15.b();
                x xVarO4 = hVar4.f4339b.a(xVarB4).m(xVarR15).a(xVarR14).o(xVarA4, xVarR13, xVarR15);
                x xVarM13 = xVar13.m(xVarR15);
                x xVarR16 = xVarM13.a(xVarA4).r();
                if (xVarR16.k()) {
                    return xVarO4.k() ? qVar.u() : hVar4.j();
                }
                if (xVarO4.k()) {
                    return new o(hVar4, xVarO4, hVar4.c.q(), 3);
                }
                x xVarM14 = xVarO4.r().m(xVarM13);
                x xVarM15 = xVarO4.m(xVarR16).m(xVarR15);
                return new o(hVar4, xVarM14, xVarO4.a(xVarR16).r().o(xVarA4, xVarB4, xVarM15), new x[]{xVarM15}, 3);
            case 4:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar16 = qVar.f4354b;
                x xVarJ4 = qVar.j();
                if (xVar16.k() || !xVarJ4.j()) {
                    return u().a(qVar);
                }
                x xVar17 = xVarArr[0];
                x xVar18 = qVar.c;
                x xVarR17 = xVar2.r();
                x xVarR18 = xVar.r();
                x xVarR19 = xVar17.r();
                x xVarM16 = xVar.m(xVar17);
                h hVar5 = this.f4353a;
                x xVarA5 = hVar5.f4339b.m(xVarR19).a(xVarR18).a(xVarM16);
                x xVarB5 = xVar18.b();
                x xVarO5 = hVar5.f4339b.a(xVarB5).m(xVarR19).a(xVarR18).o(xVarA5, xVarR17, xVarR19);
                x xVarM17 = xVar16.m(xVarR19);
                x xVarR20 = xVarM17.a(xVarA5).r();
                if (xVarR20.k()) {
                    return xVarO5.k() ? qVar.u() : hVar5.j();
                }
                if (xVarO5.k()) {
                    return new o(hVar5, xVarO5, hVar5.c.q(), 4);
                }
                x xVarM18 = xVarO5.r().m(xVarM17);
                x xVarM19 = xVarO5.m(xVarR20).m(xVarR19);
                return new o(hVar5, xVarM18, xVarO5.a(xVarR20).r().o(xVarA5, xVarB5, xVarM19), new x[]{xVarM19}, 4);
            case 5:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar19 = qVar.f4354b;
                x xVarJ5 = qVar.j();
                if (xVar19.k() || !xVarJ5.j()) {
                    return u().a(qVar);
                }
                x xVar20 = xVarArr[0];
                x xVar21 = qVar.c;
                x xVarR21 = xVar2.r();
                x xVarR22 = xVar.r();
                x xVarR23 = xVar20.r();
                x xVarA6 = xVarR23.a(xVarR22).a(xVar.m(xVar20));
                x xVarO6 = xVar21.m(xVarR23).a(xVarR22).o(xVarA6, xVarR21, xVarR23);
                x xVarM20 = xVar19.m(xVarR23);
                x xVarR24 = xVarM20.a(xVarA6).r();
                boolean zK = xVarR24.k();
                h hVar6 = this.f4353a;
                if (zK) {
                    return xVarO6.k() ? qVar.u() : hVar6.j();
                }
                if (xVarO6.k()) {
                    return new o(hVar6, xVarO6, hVar6.c, 5);
                }
                x xVarM21 = xVarO6.r().m(xVarM20);
                x xVarM22 = xVarO6.m(xVarR24).m(xVarR23);
                return new o(hVar6, xVarM21, xVarO6.a(xVarR24).r().o(xVarA6, xVar21.b(), xVarM22), new x[]{xVarM22}, 5);
            case 6:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar22 = qVar.f4354b;
                x xVarJ6 = qVar.j();
                if (xVar22.k() || !xVarJ6.j()) {
                    return u().a(qVar);
                }
                x xVar23 = xVarArr[0];
                x xVar24 = qVar.c;
                x xVarR25 = xVar2.r();
                x xVarR26 = xVar.r();
                x xVarR27 = xVar23.r();
                x xVarM23 = xVar.m(xVar23);
                h hVar7 = this.f4353a;
                x xVarA7 = hVar7.f4339b.m(xVarR27).a(xVarR26).a(xVarM23);
                x xVarB6 = xVar24.b();
                x xVarO7 = hVar7.f4339b.a(xVarB6).m(xVarR27).a(xVarR26).o(xVarA7, xVarR25, xVarR27);
                x xVarM24 = xVar22.m(xVarR27);
                x xVarR28 = xVarM24.a(xVarA7).r();
                if (xVarR28.k()) {
                    return xVarO7.k() ? qVar.u() : hVar7.j();
                }
                if (xVarO7.k()) {
                    return new o(hVar7, xVarO7, hVar7.c.q(), i10);
                }
                x xVarM25 = xVarO7.r().m(xVarM24);
                x xVarM26 = xVarO7.m(xVarR28).m(xVarR27);
                return new o(hVar7, xVarM25, xVarO7.a(xVarR28).r().o(xVarA7, xVarB6, xVarM26), new x[]{xVarM26}, 6);
            case 7:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar25 = qVar.f4354b;
                x xVarJ7 = qVar.j();
                if (xVar25.k() || !xVarJ7.j()) {
                    return u().a(qVar);
                }
                x xVar26 = xVarArr[0];
                x xVar27 = qVar.c;
                x xVarR29 = xVar2.r();
                x xVarR30 = xVar.r();
                x xVarR31 = xVar26.r();
                x xVarA8 = xVarR31.a(xVarR30).a(xVar.m(xVar26));
                x xVarO8 = xVar27.m(xVarR31).a(xVarR30).o(xVarA8, xVarR29, xVarR31);
                x xVarM27 = xVar25.m(xVarR31);
                x xVarR32 = xVarM27.a(xVarA8).r();
                boolean zK2 = xVarR32.k();
                h hVar8 = this.f4353a;
                if (zK2) {
                    return xVarO8.k() ? qVar.u() : hVar8.j();
                }
                if (xVarO8.k()) {
                    return new o(hVar8, xVarO8, hVar8.c.q(), 7);
                }
                x xVarM28 = xVarO8.r().m(xVarM27);
                x xVarM29 = xVarO8.m(xVarR32).m(xVarR31);
                return new o(hVar8, xVarM28, xVarO8.a(xVarR32).r().o(xVarA8, xVar27.b(), xVarM29), new x[]{xVarM29}, 7);
            case 8:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar28 = qVar.f4354b;
                x xVarJ8 = qVar.j();
                if (xVar28.k() || !xVarJ8.j()) {
                    return u().a(qVar);
                }
                x xVar29 = xVarArr[0];
                x xVar30 = qVar.c;
                x xVarR33 = xVar2.r();
                x xVarR34 = xVar.r();
                x xVarR35 = xVar29.r();
                x xVarM30 = xVar.m(xVar29);
                h hVar9 = this.f4353a;
                x xVarA9 = hVar9.f4339b.m(xVarR35).a(xVarR34).a(xVarM30);
                x xVarB7 = xVar30.b();
                x xVarO9 = hVar9.f4339b.a(xVarB7).m(xVarR35).a(xVarR34).o(xVarA9, xVarR33, xVarR35);
                x xVarM31 = xVar28.m(xVarR35);
                x xVarR36 = xVarM31.a(xVarA9).r();
                if (xVarR36.k()) {
                    return xVarO9.k() ? qVar.u() : hVar9.j();
                }
                if (xVarO9.k()) {
                    return new o(hVar9, xVarO9, hVar9.c.q(), 8);
                }
                x xVarM32 = xVarO9.r().m(xVarM31);
                x xVarM33 = xVarO9.m(xVarR36).m(xVarR35);
                return new o(hVar9, xVarM32, xVarO9.a(xVarR36).r().o(xVarA9, xVarB7, xVarM33), new x[]{xVarM33}, 8);
            case 9:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar31 = qVar.f4354b;
                x xVarJ9 = qVar.j();
                if (xVar31.k() || !xVarJ9.j()) {
                    return u().a(qVar);
                }
                x xVar32 = xVarArr[0];
                x xVar33 = qVar.c;
                x xVarR37 = xVar2.r();
                x xVarR38 = xVar.r();
                x xVarR39 = xVar32.r();
                x xVarM34 = xVar.m(xVar32);
                h hVar10 = this.f4353a;
                x xVarA10 = hVar10.f4339b.m(xVarR39).a(xVarR38).a(xVarM34);
                x xVarB8 = xVar33.b();
                x xVarO10 = hVar10.f4339b.a(xVarB8).m(xVarR39).a(xVarR38).o(xVarA10, xVarR37, xVarR39);
                x xVarM35 = xVar31.m(xVarR39);
                x xVarR40 = xVarM35.a(xVarA10).r();
                if (xVarR40.k()) {
                    return xVarO10.k() ? qVar.u() : hVar10.j();
                }
                if (xVarO10.k()) {
                    return new o(hVar10, xVarO10, hVar10.c.q(), i12);
                }
                x xVarM36 = xVarO10.r().m(xVarM35);
                x xVarM37 = xVarO10.m(xVarR40).m(xVarR39);
                return new o(hVar10, xVarM36, xVarO10.a(xVarR40).r().o(xVarA10, xVarB8, xVarM37), new x[]{xVarM37}, 9);
            case 10:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar34 = qVar.f4354b;
                x xVarJ10 = qVar.j();
                if (xVar34.k() || !xVarJ10.j()) {
                    return u().a(qVar);
                }
                x xVar35 = xVarArr[0];
                x xVar36 = qVar.c;
                x xVarR41 = xVar2.r();
                x xVarR42 = xVar.r();
                x xVarR43 = xVar35.r();
                x xVarA11 = xVarR42.a(xVar.m(xVar35));
                x xVarB9 = xVar36.b();
                x xVarO11 = xVarB9.m(xVarR43).a(xVarR42).o(xVarA11, xVarR41, xVarR43);
                x xVarM38 = xVar34.m(xVarR43);
                x xVarR44 = xVarM38.a(xVarA11).r();
                boolean zK3 = xVarR44.k();
                h hVar11 = this.f4353a;
                if (zK3) {
                    return xVarO11.k() ? qVar.u() : hVar11.j();
                }
                if (xVarO11.k()) {
                    return new o(hVar11, xVarO11, hVar11.c, 10);
                }
                x xVarM39 = xVarO11.r().m(xVarM38);
                x xVarM40 = xVarO11.m(xVarR44).m(xVarR43);
                return new o(hVar11, xVarM39, xVarO11.a(xVarR44).r().o(xVarA11, xVarB9, xVarM40), new x[]{xVarM40}, 10);
            case 11:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar37 = qVar.f4354b;
                x xVarJ11 = qVar.j();
                if (xVar37.k() || !xVarJ11.j()) {
                    return u().a(qVar);
                }
                x xVar38 = xVarArr[0];
                x xVar39 = qVar.c;
                x xVarR45 = xVar2.r();
                x xVarR46 = xVar.r();
                x xVarR47 = xVar38.r();
                x xVarA12 = xVarR47.a(xVarR46).a(xVar.m(xVar38));
                x xVarO12 = xVar39.m(xVarR47).a(xVarR46).o(xVarA12, xVarR45, xVarR47);
                x xVarM41 = xVar37.m(xVarR47);
                x xVarR48 = xVarM41.a(xVarA12).r();
                boolean zK4 = xVarR48.k();
                h hVar12 = this.f4353a;
                if (zK4) {
                    return xVarO12.k() ? qVar.u() : hVar12.j();
                }
                if (xVarO12.k()) {
                    return new o(hVar12, xVarO12, hVar12.c.q(), 11);
                }
                x xVarM42 = xVarO12.r().m(xVarM41);
                x xVarM43 = xVarO12.m(xVarR48).m(xVarR47);
                return new o(hVar12, xVarM42, xVarO12.a(xVarR48).r().o(xVarA12, xVar39.b(), xVarM43), new x[]{xVarM43}, 11);
            case 12:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar40 = qVar.f4354b;
                x xVarJ12 = qVar.j();
                if (xVar40.k() || !xVarJ12.j()) {
                    return u().a(qVar);
                }
                x xVar41 = xVarArr[0];
                x xVar42 = qVar.c;
                x xVarR49 = xVar2.r();
                x xVarR50 = xVar.r();
                x xVarR51 = xVar41.r();
                x xVarA13 = xVarR50.a(xVar.m(xVar41));
                x xVarB10 = xVar42.b();
                x xVarO13 = xVarB10.m(xVarR51).a(xVarR50).o(xVarA13, xVarR49, xVarR51);
                x xVarM44 = xVar40.m(xVarR51);
                x xVarR52 = xVarM44.a(xVarA13).r();
                boolean zK5 = xVarR52.k();
                h hVar13 = this.f4353a;
                if (zK5) {
                    return xVarO13.k() ? qVar.u() : hVar13.j();
                }
                if (xVarO13.k()) {
                    return new o(hVar13, xVarO13, hVar13.c, 12);
                }
                x xVarM45 = xVarO13.r().m(xVarM44);
                x xVarM46 = xVarO13.m(xVarR52).m(xVarR51);
                return new o(hVar13, xVarM45, xVarO13.a(xVarR52).r().o(xVarA13, xVarB10, xVarM46), new x[]{xVarM46}, 12);
            case 13:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar43 = qVar.f4354b;
                x xVarJ13 = qVar.j();
                if (xVar43.k() || !xVarJ13.j()) {
                    return u().a(qVar);
                }
                x xVar44 = xVarArr[0];
                x xVar45 = qVar.c;
                x xVarR53 = xVar2.r();
                x xVarR54 = xVar.r();
                x xVarR55 = xVar44.r();
                x xVarA14 = xVarR54.a(xVar.m(xVar44));
                x xVarB11 = xVar45.b();
                x xVarO14 = xVarB11.m(xVarR55).a(xVarR54).o(xVarA14, xVarR53, xVarR55);
                x xVarM47 = xVar43.m(xVarR55);
                x xVarR56 = xVarM47.a(xVarA14).r();
                boolean zK6 = xVarR56.k();
                h hVar14 = this.f4353a;
                if (zK6) {
                    return xVarO14.k() ? qVar.u() : hVar14.j();
                }
                if (xVarO14.k()) {
                    return new o(hVar14, xVarO14, hVar14.c, 13);
                }
                x xVarM48 = xVarO14.r().m(xVarM47);
                x xVarM49 = xVarO14.m(xVarR56).m(xVarR55);
                return new o(hVar14, xVarM48, xVarO14.a(xVarR56).r().o(xVarA14, xVarB11, xVarM49), new x[]{xVarM49}, 13);
            case 14:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar46 = qVar.f4354b;
                x xVarJ14 = qVar.j();
                if (xVar46.k() || !xVarJ14.j()) {
                    return u().a(qVar);
                }
                x xVar47 = xVarArr[0];
                x xVar48 = qVar.c;
                x xVarR57 = xVar2.r();
                x xVarR58 = xVar.r();
                x xVarR59 = xVar47.r();
                x xVarA15 = xVarR59.a(xVarR58).a(xVar.m(xVar47));
                x xVarO15 = xVar48.m(xVarR59).a(xVarR58).o(xVarA15, xVarR57, xVarR59);
                x xVarM50 = xVar46.m(xVarR59);
                x xVarR60 = xVarM50.a(xVarA15).r();
                boolean zK7 = xVarR60.k();
                h hVar15 = this.f4353a;
                if (zK7) {
                    return xVarO15.k() ? qVar.u() : hVar15.j();
                }
                if (xVarO15.k()) {
                    return new o(hVar15, xVarO15, hVar15.c.q(), 14);
                }
                x xVarM51 = xVarO15.r().m(xVarM50);
                x xVarM52 = xVarO15.m(xVarR60).m(xVarR59);
                return new o(hVar15, xVarM51, xVarO15.a(xVarR60).r().o(xVarA15, xVar48.b(), xVarM52), new x[]{xVarM52}, 14);
            case 15:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar49 = qVar.f4354b;
                x xVarJ15 = qVar.j();
                if (xVar49.k() || !xVarJ15.j()) {
                    return u().a(qVar);
                }
                x xVar50 = xVarArr[0];
                x xVar51 = qVar.c;
                x xVarR61 = xVar2.r();
                x xVarR62 = xVar.r();
                x xVarR63 = xVar50.r();
                x xVarA16 = xVarR62.a(xVar.m(xVar50));
                x xVarB12 = xVar51.b();
                x xVarO16 = xVarB12.m(xVarR63).a(xVarR62).o(xVarA16, xVarR61, xVarR63);
                x xVarM53 = xVar49.m(xVarR63);
                x xVarR64 = xVarM53.a(xVarA16).r();
                boolean zK8 = xVarR64.k();
                h hVar16 = this.f4353a;
                if (zK8) {
                    return xVarO16.k() ? qVar.u() : hVar16.j();
                }
                if (xVarO16.k()) {
                    return new o(hVar16, xVarO16, hVar16.c, 15);
                }
                x xVarM54 = xVarO16.r().m(xVarM53);
                x xVarM55 = xVarO16.m(xVarR64).m(xVarR63);
                return new o(hVar16, xVarM54, xVarO16.a(xVarR64).r().o(xVarA16, xVarB12, xVarM55), new x[]{xVarM55}, 15);
            case 16:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar52 = qVar.f4354b;
                x xVarJ16 = qVar.j();
                if (xVar52.k() || !xVarJ16.j()) {
                    return u().a(qVar);
                }
                x xVar53 = xVarArr[0];
                x xVar54 = qVar.c;
                x xVarR65 = xVar2.r();
                x xVarR66 = xVar.r();
                x xVarR67 = xVar53.r();
                x xVarA17 = xVarR67.a(xVarR66).a(xVar.m(xVar53));
                x xVarO17 = xVar54.m(xVarR67).a(xVarR66).o(xVarA17, xVarR65, xVarR67);
                x xVarM56 = xVar52.m(xVarR67);
                x xVarR68 = xVarM56.a(xVarA17).r();
                boolean zK9 = xVarR68.k();
                h hVar17 = this.f4353a;
                if (zK9) {
                    return xVarO17.k() ? qVar.u() : hVar17.j();
                }
                if (xVarO17.k()) {
                    return new o(hVar17, xVarO17, hVar17.c.q(), 16);
                }
                x xVarM57 = xVarO17.r().m(xVarM56);
                x xVarM58 = xVarO17.m(xVarR68).m(xVarR67);
                return new o(hVar17, xVarM57, xVarO17.a(xVarR68).r().o(xVarA17, xVar54.b(), xVarM58), new x[]{xVarM58}, 16);
            case 17:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                if (xVar2.k()) {
                    return qVar;
                }
                x xVar55 = qVar.f4354b;
                x xVarJ17 = qVar.j();
                if (xVar55.k() || !xVarJ17.j()) {
                    return u().a(qVar);
                }
                x xVar56 = xVarArr[0];
                x xVar57 = qVar.c;
                x xVarR69 = xVar2.r();
                x xVarR70 = xVar.r();
                x xVarR71 = xVar56.r();
                x xVarA18 = xVarR70.a(xVar.m(xVar56));
                x xVarB13 = xVar57.b();
                x xVarO18 = xVarB13.m(xVarR71).a(xVarR70).o(xVarA18, xVarR69, xVarR71);
                x xVarM59 = xVar55.m(xVarR71);
                x xVarR72 = xVarM59.a(xVarA18).r();
                boolean zK10 = xVarR72.k();
                h hVar18 = this.f4353a;
                if (zK10) {
                    return xVarO18.k() ? qVar.u() : hVar18.j();
                }
                if (xVarO18.k()) {
                    return new o(hVar18, xVarO18, hVar18.c, 17);
                }
                x xVarM60 = xVarO18.r().m(xVarM59);
                x xVarM61 = xVarO18.m(xVarR72).m(xVarR71);
                return new o(hVar18, xVarM60, xVarO18.a(xVarR72).r().o(xVarA18, xVarB13, xVarM61), new x[]{xVarM61}, 17);
            default:
                if (l()) {
                    return qVar;
                }
                if (qVar.l()) {
                    return u();
                }
                X x = (X) xVar2;
                if (com.bumptech.glide.e.A(x.f4964h)) {
                    return qVar;
                }
                X x8 = (X) qVar.f4354b;
                X x10 = (X) qVar.j();
                if (com.bumptech.glide.e.A(x8.f4964h) || !x10.j()) {
                    return u().a(qVar);
                }
                X x11 = (X) xVar;
                X x12 = (X) xVarArr[0];
                X x13 = (X) qVar.c;
                long[] jArr = new long[9];
                long[] jArr2 = new long[9];
                long[] jArr3 = new long[9];
                long[] jArr4 = new long[9];
                AbstractC0251b.d1(x.f4964h, jArr);
                AbstractC0251b.d1(x11.f4964h, jArr2);
                AbstractC0251b.d1(x12.f4964h, jArr3);
                AbstractC0251b.f0(x11.f4964h, x12.f4964h, jArr4);
                AbstractC0251b.f(jArr3, jArr2, jArr4);
                long[] jArrU0 = AbstractC0251b.u0(jArr3);
                AbstractC0251b.t0(x13.f4964h, jArrU0, jArr3);
                AbstractC0251b.b(jArr3, jArr2, jArr3);
                int i15 = 18;
                long[] jArr5 = new long[18];
                AbstractC0251b.s0(jArr3, jArr4, jArr5);
                long[] jArr6 = new long[18];
                AbstractC0251b.H(jArr, jArrU0, jArr6);
                AbstractC0251b.j(jArr5, jArr6, jArr5);
                AbstractC0251b.D0(jArr5, jArr3);
                AbstractC0251b.t0(x8.f4964h, jArrU0, jArr);
                AbstractC0251b.b(jArr, jArr4, jArr2);
                AbstractC0251b.d1(jArr2, jArr2);
                boolean zA = com.bumptech.glide.e.A(jArr2);
                h hVar19 = this.f4353a;
                if (zA) {
                    return com.bumptech.glide.e.A(jArr3) ? qVar.u() : hVar19.j();
                }
                if (com.bumptech.glide.e.A(jArr3)) {
                    return new o(hVar19, new X(jArr3), a0.j, i15);
                }
                X x14 = new X(2);
                long[] jArr7 = new long[9];
                x14.f4964h = jArr7;
                AbstractC0251b.d1(jArr3, jArr7);
                AbstractC0251b.f0(jArr7, jArr, jArr7);
                X x15 = new X(jArr);
                AbstractC0251b.f0(jArr3, jArr2, jArr);
                AbstractC0251b.t0(jArr, jArrU0, jArr);
                X x16 = new X(jArr2);
                AbstractC0251b.b(jArr3, jArr2, jArr2);
                AbstractC0251b.d1(jArr2, jArr2);
                for (int i16 = 0; i16 < 18; i16++) {
                    jArr5[i16] = 0;
                }
                AbstractC0251b.s0(x16.f4964h, jArr4, jArr5);
                long[] jArr8 = x13.f4964h;
                jArr4[0] = jArr8[0] ^ 1;
                for (int i17 = 1; i17 < 9; i17++) {
                    jArr4[i17] = jArr8[i17];
                }
                AbstractC0251b.s0(jArr4, x15.f4964h, jArr5);
                AbstractC0251b.D0(jArr5, x16.f4964h);
                return new o(hVar19, x14, x16, new x[]{x15}, 18);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(h hVar, x xVar, x xVar2, x[] xVarArr, int i3) {
        super(hVar, xVar, xVar2, xVarArr, 0);
        this.f4350h = i3;
    }
}
