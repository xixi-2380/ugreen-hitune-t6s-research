package Y;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5885a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f5887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f5888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f5889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f5890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5891h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5892i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5898q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ h f5899r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f5886b = null;
    public int c = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5893l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5894m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5895n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5896o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5897p = 0;

    public g(h hVar, int i3, c cVar, c cVar2, c cVar3, c cVar4, int i10) {
        this.f5899r = hVar;
        this.f5885a = i3;
        this.f5887d = cVar;
        this.f5888e = cVar2;
        this.f5889f = cVar3;
        this.f5890g = cVar4;
        this.f5891h = hVar.f5930w0;
        this.f5892i = hVar.f5926s0;
        this.j = hVar.f5931x0;
        this.k = hVar.f5927t0;
        this.f5898q = i10;
    }

    public final void a(e eVar) {
        int i3 = this.f5885a;
        h hVar = this.f5899r;
        if (i3 == 0) {
            int iU = hVar.U(eVar, this.f5898q);
            if (eVar.f5821T[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                this.f5897p++;
                iU = 0;
            }
            this.f5893l = iU + (eVar.f5841h0 != 8 ? hVar.f5913P0 : 0) + this.f5893l;
            int iT = hVar.T(eVar, this.f5898q);
            if (this.f5886b == null || this.c < iT) {
                this.f5886b = eVar;
                this.c = iT;
                this.f5894m = iT;
            }
        } else {
            int iU2 = hVar.U(eVar, this.f5898q);
            int iT2 = hVar.T(eVar, this.f5898q);
            if (eVar.f5821T[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                this.f5897p++;
                iT2 = 0;
            }
            this.f5894m = iT2 + (eVar.f5841h0 != 8 ? hVar.f5914Q0 : 0) + this.f5894m;
            if (this.f5886b == null || this.c < iU2) {
                this.f5886b = eVar;
                this.c = iU2;
                this.f5893l = iU2;
            }
        }
        this.f5896o++;
    }

    public final void b(int i3, boolean z10, boolean z11) {
        h hVar;
        int i10;
        int i11;
        e eVar;
        boolean z12;
        char c;
        float f10;
        float f11;
        int i12;
        float f12;
        float f13;
        int i13;
        int i14 = this.f5896o;
        int i15 = 0;
        while (true) {
            hVar = this.f5899r;
            if (i15 >= i14 || (i13 = this.f5895n + i15) >= hVar.f5925b1) {
                break;
            }
            e eVar2 = hVar.f5924a1[i13];
            if (eVar2 != null) {
                eVar2.D();
            }
            i15++;
        }
        if (i14 == 0 || this.f5886b == null) {
            return;
        }
        boolean z13 = z11 && i3 == 0;
        int i16 = -1;
        int i17 = -1;
        for (int i18 = 0; i18 < i14; i18++) {
            int i19 = this.f5895n + (z10 ? (i14 - 1) - i18 : i18);
            if (i19 >= hVar.f5925b1) {
                break;
            }
            e eVar3 = hVar.f5924a1[i19];
            if (eVar3 != null && eVar3.f5841h0 == 0) {
                if (i16 == -1) {
                    i16 = i18;
                }
                i17 = i18;
            }
        }
        if (this.f5885a == 0) {
            e eVar4 = this.f5886b;
            eVar4.k0 = hVar.f5904E0;
            c cVar = eVar4.f5813L;
            c cVar2 = eVar4.f5811J;
            int i20 = this.f5892i;
            if (i3 > 0) {
                i20 += hVar.f5914Q0;
            }
            cVar2.a(this.f5888e, i20);
            if (z11) {
                cVar.a(this.f5890g, this.k);
            }
            if (i3 > 0) {
                this.f5888e.f5795d.f5813L.a(cVar2, 0);
            }
            if (hVar.f5916S0 != 3 || eVar4.f5806E) {
                eVar = eVar4;
                break;
            }
            int i21 = 0;
            while (true) {
                if (i21 < i14) {
                    int i22 = this.f5895n + (z10 ? (i14 - 1) - i21 : i21);
                    if (i22 < hVar.f5925b1) {
                        eVar = hVar.f5924a1[i22];
                        if (eVar.f5806E) {
                            break;
                        } else {
                            i21++;
                        }
                    }
                }
                eVar = eVar4;
                break;
            }
            int i23 = 0;
            e eVar5 = null;
            while (i23 < i14) {
                int i24 = z10 ? (i14 - 1) - i23 : i23;
                int i25 = this.f5895n + i24;
                if (i25 >= hVar.f5925b1) {
                    return;
                }
                e eVar6 = hVar.f5924a1[i25];
                if (eVar6 == null) {
                    i14 = i14;
                    z12 = z13;
                    i17 = i17;
                    c = 3;
                } else {
                    c cVar3 = eVar6.f5813L;
                    c cVar4 = eVar6.f5811J;
                    c cVar5 = eVar6.f5810I;
                    z12 = z13;
                    if (i23 == 0) {
                        eVar6.e(cVar5, this.f5887d, this.f5891h);
                    }
                    if (i24 == 0) {
                        int i26 = hVar.f5903D0;
                        if (z10) {
                            f10 = 1.0f;
                            f11 = 1.0f - hVar.f5909J0;
                        } else {
                            f10 = 1.0f;
                            f11 = hVar.f5909J0;
                        }
                        if (this.f5895n != 0 || (i12 = hVar.f5905F0) == -1) {
                            if (!z11 || (i12 = hVar.f5907H0) == -1) {
                                i12 = i26;
                                f12 = f11;
                            } else if (z10) {
                                f13 = hVar.N0;
                                f12 = f10 - f13;
                            } else {
                                f12 = hVar.N0;
                            }
                        } else if (z10) {
                            f13 = hVar.f5911L0;
                            f12 = f10 - f13;
                        } else {
                            f12 = hVar.f5911L0;
                        }
                        eVar6.f5844j0 = i12;
                        eVar6.f5835e0 = f12;
                    }
                    if (i23 == i14 - 1) {
                        eVar6.e(eVar6.f5812K, this.f5889f, this.j);
                    }
                    if (eVar5 != null) {
                        c cVar6 = eVar5.f5812K;
                        cVar5.a(cVar6, hVar.f5913P0);
                        if (i23 == i16) {
                            int i27 = this.f5891h;
                            if (cVar5.h()) {
                                cVar5.f5799h = i27;
                            }
                        }
                        cVar6.a(cVar5, 0);
                        if (i23 == i17 + 1) {
                            int i28 = this.j;
                            if (cVar6.h()) {
                                cVar6.f5799h = i28;
                            }
                        }
                    }
                    if (eVar6 != eVar4) {
                        int i29 = hVar.f5916S0;
                        c = 3;
                        if (i29 == 3 && eVar.f5806E && eVar6 != eVar && eVar6.f5806E) {
                            eVar6.f5814M.a(eVar.f5814M, 0);
                        } else if (i29 == 0) {
                            cVar4.a(cVar2, 0);
                        } else if (i29 == 1) {
                            cVar3.a(cVar, 0);
                        } else if (z12) {
                            cVar4.a(this.f5888e, this.f5892i);
                            cVar3.a(this.f5890g, this.k);
                        } else {
                            cVar4.a(cVar2, 0);
                            cVar3.a(cVar, 0);
                        }
                    } else {
                        c = 3;
                    }
                    eVar5 = eVar6;
                }
                i23++;
                z13 = z12;
                i17 = i17;
                i14 = i14;
            }
            return;
        }
        int i30 = i14;
        boolean z14 = z13;
        int i31 = i17;
        e eVar7 = this.f5886b;
        eVar7.f5844j0 = hVar.f5903D0;
        c cVar7 = eVar7.f5810I;
        c cVar8 = eVar7.f5812K;
        int i32 = this.f5891h;
        if (i3 > 0) {
            i32 += hVar.f5913P0;
        }
        if (z10) {
            cVar8.a(this.f5889f, i32);
            if (z11) {
                cVar7.a(this.f5887d, this.j);
            }
            if (i3 > 0) {
                this.f5889f.f5795d.f5810I.a(cVar8, 0);
            }
        } else {
            cVar7.a(this.f5887d, i32);
            if (z11) {
                cVar8.a(this.f5889f, this.j);
            }
            if (i3 > 0) {
                this.f5887d.f5795d.f5812K.a(cVar7, 0);
            }
        }
        int i33 = 0;
        e eVar8 = null;
        while (true) {
            int i34 = i30;
            if (i33 >= i34 || (i10 = this.f5895n + i33) >= hVar.f5925b1) {
                return;
            }
            e eVar9 = hVar.f5924a1[i10];
            if (eVar9 == null) {
                i30 = i34;
            } else {
                c cVar9 = eVar9.f5811J;
                c cVar10 = eVar9.f5812K;
                c cVar11 = eVar9.f5810I;
                if (i33 == 0) {
                    eVar9.e(cVar9, this.f5888e, this.f5892i);
                    int i35 = hVar.f5904E0;
                    float f14 = hVar.f5910K0;
                    if (this.f5895n == 0) {
                        int i36 = hVar.f5906G0;
                        i30 = i34;
                        i11 = -1;
                        if (i36 != -1) {
                            f14 = hVar.f5912M0;
                        }
                        i35 = i36;
                        eVar9.k0 = i35;
                        eVar9.f5837f0 = f14;
                    } else {
                        i30 = i34;
                        i11 = -1;
                    }
                    if (z11 && (i36 = hVar.f5908I0) != i11) {
                        f14 = hVar.O0;
                        i35 = i36;
                    }
                    eVar9.k0 = i35;
                    eVar9.f5837f0 = f14;
                } else {
                    i30 = i34;
                }
                if (i33 == i30 - 1) {
                    eVar9.e(eVar9.f5813L, this.f5890g, this.k);
                }
                if (eVar8 != null) {
                    c cVar12 = eVar8.f5813L;
                    cVar9.a(cVar12, hVar.f5914Q0);
                    if (i33 == i16) {
                        int i37 = this.f5892i;
                        if (cVar9.h()) {
                            cVar9.f5799h = i37;
                        }
                    }
                    cVar12.a(cVar9, 0);
                    if (i33 == i31 + 1) {
                        int i38 = this.k;
                        if (cVar12.h()) {
                            cVar12.f5799h = i38;
                        }
                    }
                }
                if (eVar9 != eVar7) {
                    if (z10) {
                        int i39 = hVar.f5915R0;
                        if (i39 == 0) {
                            cVar10.a(cVar8, 0);
                        } else if (i39 == 1) {
                            cVar11.a(cVar7, 0);
                        } else if (i39 == 2) {
                            cVar11.a(cVar7, 0);
                            cVar10.a(cVar8, 0);
                        }
                    } else {
                        int i40 = hVar.f5915R0;
                        if (i40 == 0) {
                            cVar11.a(cVar7, 0);
                        } else if (i40 == 1) {
                            cVar10.a(cVar8, 0);
                        } else if (i40 == 2) {
                            if (z14) {
                                cVar11.a(this.f5887d, this.f5891h);
                                cVar10.a(this.f5889f, this.j);
                            } else {
                                cVar11.a(cVar7, 0);
                                cVar10.a(cVar8, 0);
                            }
                        }
                    }
                }
                eVar8 = eVar9;
            }
            i33++;
        }
    }

    public final int c() {
        return this.f5885a == 1 ? this.f5894m - this.f5899r.f5914Q0 : this.f5894m;
    }

    public final int d() {
        return this.f5885a == 0 ? this.f5893l - this.f5899r.f5913P0 : this.f5893l;
    }

    public final void e(int i3) {
        int i10 = this.f5897p;
        if (i10 == 0) {
            return;
        }
        int i11 = this.f5896o;
        int i12 = i3 / i10;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = this.f5895n;
            int i15 = i14 + i13;
            h hVar = this.f5899r;
            if (i15 >= hVar.f5925b1) {
                break;
            }
            e eVar = hVar.f5924a1[i14 + i13];
            if (this.f5885a == 0) {
                if (eVar != null) {
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.f5821T;
                    if (constraintWidget$DimensionBehaviourArr[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && eVar.f5856r == 0) {
                        hVar.V(eVar, ConstraintWidget$DimensionBehaviour.FIXED, i12, constraintWidget$DimensionBehaviourArr[1], eVar.k());
                    }
                }
            } else if (eVar != null) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = eVar.f5821T;
                if (constraintWidget$DimensionBehaviourArr2[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && eVar.f5857s == 0) {
                    int i16 = i12;
                    hVar.V(eVar, constraintWidget$DimensionBehaviourArr2[0], eVar.q(), ConstraintWidget$DimensionBehaviour.FIXED, i16);
                    i12 = i16;
                }
            }
        }
        this.f5893l = 0;
        this.f5894m = 0;
        this.f5886b = null;
        this.c = 0;
        int i17 = this.f5896o;
        for (int i18 = 0; i18 < i17; i18++) {
            int i19 = this.f5895n + i18;
            h hVar2 = this.f5899r;
            if (i19 >= hVar2.f5925b1) {
                return;
            }
            e eVar2 = hVar2.f5924a1[i19];
            if (this.f5885a == 0) {
                int iQ = eVar2.q();
                int i20 = hVar2.f5913P0;
                if (eVar2.f5841h0 == 8) {
                    i20 = 0;
                }
                this.f5893l = iQ + i20 + this.f5893l;
                int iT = hVar2.T(eVar2, this.f5898q);
                if (this.f5886b == null || this.c < iT) {
                    this.f5886b = eVar2;
                    this.c = iT;
                    this.f5894m = iT;
                }
            } else {
                int iU = hVar2.U(eVar2, this.f5898q);
                int iT2 = hVar2.T(eVar2, this.f5898q);
                int i21 = hVar2.f5914Q0;
                if (eVar2.f5841h0 == 8) {
                    i21 = 0;
                }
                this.f5894m = iT2 + i21 + this.f5894m;
                if (this.f5886b == null || this.c < iU) {
                    this.f5886b = eVar2;
                    this.c = iU;
                    this.f5893l = iU;
                }
            }
        }
    }

    public final void f(int i3, c cVar, c cVar2, c cVar3, c cVar4, int i10, int i11, int i12, int i13, int i14) {
        this.f5885a = i3;
        this.f5887d = cVar;
        this.f5888e = cVar2;
        this.f5889f = cVar3;
        this.f5890g = cVar4;
        this.f5891h = i10;
        this.f5892i = i11;
        this.j = i12;
        this.k = i13;
        this.f5898q = i14;
    }
}
