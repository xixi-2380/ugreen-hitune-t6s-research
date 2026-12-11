package Qd;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class n extends q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4349g;

    /* JADX WARN: Illegal instructions before constructor call */
    public n(h hVar, x xVar, x xVar2, int i3) {
        x[] xVarArr;
        this.f4349g = i3;
        int i10 = hVar == null ? 0 : hVar.f4342f;
        if (i10 == 0 || i10 == 5) {
            xVarArr = q.f4352f;
        } else {
            x xVarH = hVar.h(a.f4324b);
            if (i10 == 1 || i10 == 2) {
                xVarArr = new x[]{xVarH};
            } else if (i10 == 3) {
                xVarArr = new x[]{xVarH, xVarH, xVarH};
            } else if (i10 != 4) {
                if (i10 != 6) {
                    throw new IllegalArgumentException("unknown coordinate system");
                }
                xVarArr = new x[]{xVarH};
            } else {
                xVarArr = new x[]{xVarH, hVar.f4339b};
            }
        }
        super(hVar, xVar, xVar2, xVarArr);
    }

    @Override // Qd.q
    public boolean f() {
        return e().v();
    }

    @Override // Qd.q
    public final boolean q() {
        x xVarO;
        x xVarS;
        switch (this.f4349g) {
            case 0:
                h hVar = this.f4353a;
                x xVarM = hVar.f4339b;
                x xVarM2 = hVar.c;
                int i3 = hVar.f4342f;
                x[] xVarArr = this.f4355d;
                x xVar = this.c;
                x xVar2 = this.f4354b;
                if (i3 != 6) {
                    x xVarM3 = xVar.a(xVar2).m(xVar);
                    if (i3 != 0) {
                        if (i3 != 1) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                        x xVar3 = xVarArr[0];
                        if (!xVar3.j()) {
                            x xVarM4 = xVar3.m(xVar3.r());
                            xVarM3 = xVarM3.m(xVar3);
                            xVarM = xVarM.m(xVar3);
                            xVarM2 = xVarM2.m(xVarM4);
                        }
                    }
                    return xVarM3.equals(xVar2.a(xVarM).m(xVar2.r()).a(xVarM2));
                }
                x xVar4 = xVarArr[0];
                boolean zJ = xVar4.j();
                if (xVar2.k()) {
                    x xVarR = xVar.r();
                    if (!zJ) {
                        xVarM2 = xVarM2.m(xVar4.r());
                    }
                    return xVarR.equals(xVarM2);
                }
                x xVarR2 = xVar2.r();
                if (zJ) {
                    xVarO = D0.c.d(xVar, xVar, xVarM);
                    xVarS = xVarR2.r().a(xVarM2);
                } else {
                    x xVarR3 = xVar4.r();
                    x xVarR4 = xVarR3.r();
                    xVarO = xVar.a(xVar4).o(xVar, xVarM, xVarR3);
                    xVarS = xVarR2.s(xVarM2, xVarR4);
                }
                return xVarO.m(xVarR2).equals(xVarS);
            default:
                h hVar2 = this.f4353a;
                x xVarM5 = hVar2.f4339b;
                x xVarM6 = hVar2.c;
                x xVarR5 = this.c.r();
                int iG = g();
                if (iG != 0) {
                    x[] xVarArr2 = this.f4355d;
                    if (iG == 1) {
                        x xVar5 = xVarArr2[0];
                        if (!xVar5.j()) {
                            x xVarR6 = xVar5.r();
                            x xVarM7 = xVar5.m(xVarR6);
                            xVarR5 = xVarR5.m(xVar5);
                            xVarM5 = xVarM5.m(xVarR6);
                            xVarM6 = xVarM6.m(xVarM7);
                        }
                    } else {
                        if (iG != 2 && iG != 3 && iG != 4) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                        x xVar6 = xVarArr2[0];
                        if (!xVar6.j()) {
                            x xVarR7 = xVar6.r();
                            x xVarR8 = xVarR7.r();
                            x xVarM8 = xVarR7.m(xVarR8);
                            xVarM5 = xVarM5.m(xVarR8);
                            xVarM6 = xVarM6.m(xVarM8);
                        }
                    }
                }
                x xVar7 = this.f4354b;
                return xVarR5.equals(xVar7.r().a(xVarM5).m(xVar7).a(xVarM6));
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005d A[RETURN, SYNTHETIC] */
    @Override // Qd.q
    public boolean r() {
        switch (this.f4349g) {
            case 0:
                h hVar = this.f4353a;
                BigInteger bigInteger = hVar.f4341e;
                if (a.c.equals(bigInteger)) {
                    q qVarO = o();
                    qVarO.b();
                    if (((i) qVarO.f4354b).z() != 0) {
                        return true;
                    }
                    return false;
                }
                if (!a.f4326e.equals(bigInteger)) {
                    return super.r();
                }
                q qVarO2 = o();
                qVarO2.b();
                x xVar = qVarO2.f4354b;
                x xVarQ = ((c) hVar).q(xVar.a(hVar.f4339b));
                if (xVarQ != null) {
                    if (((i) xVar.m(xVarQ).a(qVarO2.e())).z() == 0) {
                        return true;
                    }
                }
                return false;
            default:
                return super.r();
        }
    }

    @Override // Qd.q
    public final q s(q qVar) {
        switch (this.f4349g) {
            case 0:
                return qVar.l() ? this : a(qVar.n());
            default:
                return qVar.l() ? this : a(qVar.n());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(h hVar, x xVar, x xVar2, x[] xVarArr, int i3) {
        super(hVar, xVar, xVar2, xVarArr);
        this.f4349g = i3;
    }
}
