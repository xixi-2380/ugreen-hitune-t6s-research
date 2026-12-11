package Y;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends k {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f5775s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f5776t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f5777u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f5778v0;

    @Override // Y.e
    public final boolean A() {
        return this.f5778v0;
    }

    @Override // Y.e
    public final boolean B() {
        return this.f5778v0;
    }

    public final boolean T() {
        int i3;
        int i10;
        int i11;
        boolean z10 = true;
        int i12 = 0;
        while (true) {
            i3 = this.f5942r0;
            if (i12 >= i3) {
                break;
            }
            e eVar = this.f5941q0[i12];
            if ((this.f5776t0 || eVar.c()) && ((((i10 = this.f5775s0) == 0 || i10 == 1) && !eVar.A()) || (((i11 = this.f5775s0) == 2 || i11 == 3) && !eVar.B()))) {
                z10 = false;
            }
            i12++;
        }
        if (!z10 || i3 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z11 = false;
        for (int i13 = 0; i13 < this.f5942r0; i13++) {
            e eVar2 = this.f5941q0[i13];
            if (this.f5776t0 || eVar2.c()) {
                if (!z11) {
                    int i14 = this.f5775s0;
                    if (i14 == 0) {
                        iMax = eVar2.i(ConstraintAnchor$Type.LEFT).d();
                    } else if (i14 == 1) {
                        iMax = eVar2.i(ConstraintAnchor$Type.RIGHT).d();
                    } else if (i14 == 2) {
                        iMax = eVar2.i(ConstraintAnchor$Type.TOP).d();
                    } else if (i14 == 3) {
                        iMax = eVar2.i(ConstraintAnchor$Type.BOTTOM).d();
                    }
                    z11 = true;
                }
                int i15 = this.f5775s0;
                if (i15 == 0) {
                    iMax = Math.min(iMax, eVar2.i(ConstraintAnchor$Type.LEFT).d());
                } else if (i15 == 1) {
                    iMax = Math.max(iMax, eVar2.i(ConstraintAnchor$Type.RIGHT).d());
                } else if (i15 == 2) {
                    iMax = Math.min(iMax, eVar2.i(ConstraintAnchor$Type.TOP).d());
                } else if (i15 == 3) {
                    iMax = Math.max(iMax, eVar2.i(ConstraintAnchor$Type.BOTTOM).d());
                }
            }
        }
        int i16 = iMax + this.f5777u0;
        int i17 = this.f5775s0;
        if (i17 == 0 || i17 == 1) {
            J(i16, i16);
        } else {
            K(i16, i16);
        }
        this.f5778v0 = true;
        return true;
    }

    public final int U() {
        int i3 = this.f5775s0;
        if (i3 == 0 || i3 == 1) {
            return 0;
        }
        return (i3 == 2 || i3 == 3) ? 1 : -1;
    }

    @Override // Y.e
    public final void b(W.c cVar, boolean z10) {
        boolean z11;
        int i3;
        int i10;
        c[] cVarArr = this.f5818Q;
        c cVar2 = this.f5810I;
        cVarArr[0] = cVar2;
        int i11 = 2;
        c cVar3 = this.f5811J;
        cVarArr[2] = cVar3;
        c cVar4 = this.f5812K;
        cVarArr[1] = cVar4;
        c cVar5 = this.f5813L;
        cVarArr[3] = cVar5;
        for (c cVar6 : cVarArr) {
            cVar6.f5800i = cVar.k(cVar6);
        }
        int i12 = this.f5775s0;
        if (i12 < 0 || i12 >= 4) {
            return;
        }
        c cVar7 = cVarArr[i12];
        if (!this.f5778v0) {
            T();
        }
        if (this.f5778v0) {
            this.f5778v0 = false;
            int i13 = this.f5775s0;
            if (i13 == 0 || i13 == 1) {
                cVar.d(cVar2.f5800i, this.f5826Z);
                cVar.d(cVar4.f5800i, this.f5826Z);
                return;
            } else {
                if (i13 == 2 || i13 == 3) {
                    cVar.d(cVar3.f5800i, this.f5828a0);
                    cVar.d(cVar5.f5800i, this.f5828a0);
                    return;
                }
                return;
            }
        }
        int i14 = 0;
        while (true) {
            if (i14 >= this.f5942r0) {
                z11 = false;
                break;
            }
            e eVar = this.f5941q0[i14];
            if ((this.f5776t0 || eVar.c()) && ((((i10 = this.f5775s0) == 0 || i10 == 1) && eVar.f5821T[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && eVar.f5810I.f5797f != null && eVar.f5812K.f5797f != null) || ((i10 == 2 || i10 == 3) && eVar.f5821T[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && eVar.f5811J.f5797f != null && eVar.f5813L.f5797f != null))) {
                z11 = true;
                break;
            }
            i14++;
        }
        boolean z12 = cVar2.g() || cVar4.g();
        boolean z13 = cVar3.g() || cVar5.g();
        int i15 = !(!z11 && (((i3 = this.f5775s0) == 0 && z12) || ((i3 == 2 && z13) || ((i3 == 1 && z12) || (i3 == 3 && z13))))) ? 4 : 5;
        int i16 = 0;
        while (i16 < this.f5942r0) {
            e eVar2 = this.f5941q0[i16];
            if (this.f5776t0 || eVar2.c()) {
                W.e eVarK = cVar.k(eVar2.f5818Q[this.f5775s0]);
                c[] cVarArr2 = eVar2.f5818Q;
                int i17 = this.f5775s0;
                c cVar8 = cVarArr2[i17];
                cVar8.f5800i = eVarK;
                c cVar9 = cVar8.f5797f;
                int i18 = (cVar9 == null || cVar9.f5795d != this) ? 0 : cVar8.f5798g;
                if (i17 == 0 || i17 == i11) {
                    W.e eVar3 = cVar7.f5800i;
                    int i19 = this.f5777u0 - i18;
                    W.b bVarL = cVar.l();
                    W.e eVarM = cVar.m();
                    eVarM.f5430d = 0;
                    bVarL.c(eVar3, eVarK, eVarM, i19);
                    cVar.c(bVarL);
                } else {
                    W.e eVar4 = cVar7.f5800i;
                    int i20 = this.f5777u0 + i18;
                    W.b bVarL2 = cVar.l();
                    W.e eVarM2 = cVar.m();
                    eVarM2.f5430d = 0;
                    bVarL2.b(eVar4, eVarK, eVarM2, i20);
                    cVar.c(bVarL2);
                }
                cVar.e(cVar7.f5800i, eVarK, this.f5777u0 + i18, i15);
            }
            i16++;
            i11 = 2;
        }
        int i21 = this.f5775s0;
        if (i21 == 0) {
            cVar.e(cVar4.f5800i, cVar2.f5800i, 0, 8);
            cVar.e(cVar2.f5800i, this.f5822U.f5812K.f5800i, 0, 4);
            cVar.e(cVar2.f5800i, this.f5822U.f5810I.f5800i, 0, 0);
            return;
        }
        if (i21 == 1) {
            cVar.e(cVar2.f5800i, cVar4.f5800i, 0, 8);
            cVar.e(cVar2.f5800i, this.f5822U.f5810I.f5800i, 0, 4);
            cVar.e(cVar2.f5800i, this.f5822U.f5812K.f5800i, 0, 0);
        } else if (i21 == 2) {
            cVar.e(cVar5.f5800i, cVar3.f5800i, 0, 8);
            cVar.e(cVar3.f5800i, this.f5822U.f5813L.f5800i, 0, 4);
            cVar.e(cVar3.f5800i, this.f5822U.f5811J.f5800i, 0, 0);
        } else if (i21 == 3) {
            cVar.e(cVar3.f5800i, cVar5.f5800i, 0, 8);
            cVar.e(cVar3.f5800i, this.f5822U.f5811J.f5800i, 0, 4);
            cVar.e(cVar3.f5800i, this.f5822U.f5813L.f5800i, 0, 0);
        }
    }

    @Override // Y.e
    public final boolean c() {
        return true;
    }

    @Override // Y.e
    public final String toString() {
        String strP = d1.p(this.f5843i0, " {", new StringBuilder("[Barrier] "));
        for (int i3 = 0; i3 < this.f5942r0; i3++) {
            e eVar = this.f5941q0[i3];
            if (i3 > 0) {
                strP = o.m(strP, ", ");
            }
            StringBuilder sbW = o.w(strP);
            sbW.append(eVar.f5843i0);
            strP = sbW.toString();
        }
        return o.m(strP, "}");
    }
}
