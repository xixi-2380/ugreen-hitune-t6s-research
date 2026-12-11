package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends r {
    public static final int[] k = new int[2];

    public l(Y.e eVar) {
        super(eVar);
        this.f12611h.f12586e = DependencyNode$Type.LEFT;
        this.f12612i.f12586e = DependencyNode$Type.RIGHT;
        this.f12609f = 0;
    }

    public static void m(int[] iArr, int i3, int i10, int i11, int i12, float f10, int i13) {
        int i14 = i10 - i3;
        int i15 = i12 - i11;
        if (i13 != -1) {
            if (i13 == 0) {
                iArr[0] = (int) ((i15 * f10) + 0.5f);
                iArr[1] = i15;
                return;
            } else {
                if (i13 != 1) {
                    return;
                }
                iArr[0] = i14;
                iArr[1] = (int) ((i14 * f10) + 0.5f);
                return;
            }
        }
        int i16 = (int) ((i15 * f10) + 0.5f);
        int i17 = (int) ((i14 / f10) + 0.5f);
        if (i16 <= i14) {
            iArr[0] = i16;
            iArr[1] = i15;
        } else if (i17 <= i15) {
            iArr[0] = i14;
            iArr[1] = i17;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0262  */
    /* JADX WARN: Code duplicated, block: B:117:0x0271  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.d
    public final void a(d dVar) {
        int iG;
        int i3;
        int iG2;
        float f10;
        float f11;
        float f12;
        int i10;
        if (k.f12594a[this.j.ordinal()] == 3) {
            Y.e eVar = this.f12606b;
            l(eVar.f5810I, eVar.f5812K, 0);
            return;
        }
        g gVar = this.f12608e;
        boolean z10 = gVar.j;
        f fVar = this.f12611h;
        f fVar2 = this.f12612i;
        if (!z10 && this.f12607d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            Y.e eVar2 = this.f12606b;
            int i11 = eVar2.f5856r;
            if (i11 == 2) {
                Y.e eVar3 = eVar2.f5822U;
                if (eVar3 != null) {
                    g gVar2 = eVar3.f5832d.f12608e;
                    if (gVar2.j) {
                        gVar.d((int) ((gVar2.f12588g * eVar2.w) + 0.5f));
                    }
                }
            } else if (i11 == 3) {
                int i12 = eVar2.f5857s;
                if (i12 == 0 || i12 == 3) {
                    o oVar = eVar2.f5834e;
                    f fVar3 = oVar.f12611h;
                    f fVar4 = oVar.f12612i;
                    boolean z11 = eVar2.f5810I.f5797f != null;
                    boolean z12 = eVar2.f5811J.f5797f != null;
                    boolean z13 = eVar2.f5812K.f5797f != null;
                    boolean z14 = eVar2.f5813L.f5797f != null;
                    int i13 = eVar2.f5825Y;
                    if (z11 && z12 && z13 && z14) {
                        float f13 = eVar2.f5824X;
                        boolean z15 = fVar3.j;
                        ArrayList arrayList = fVar3.f12591l;
                        int[] iArr = k;
                        if (z15 && fVar4.j) {
                            if (fVar.c && fVar2.c) {
                                m(iArr, ((f) fVar.f12591l.get(0)).f12588g + fVar.f12587f, ((f) fVar2.f12591l.get(0)).f12588g - fVar2.f12587f, fVar3.f12588g + fVar3.f12587f, fVar4.f12588g - fVar4.f12587f, f13, i13);
                                gVar.d(iArr[0]);
                                this.f12606b.f5834e.f12608e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        if (fVar.j && fVar2.j) {
                            if (!fVar3.c || !fVar4.c) {
                                return;
                            }
                            m(iArr, fVar.f12588g + fVar.f12587f, fVar2.f12588g - fVar2.f12587f, ((f) arrayList.get(0)).f12588g + fVar3.f12587f, ((f) fVar4.f12591l.get(0)).f12588g - fVar4.f12587f, f13, i13);
                            gVar.d(iArr[0]);
                            this.f12606b.f5834e.f12608e.d(iArr[1]);
                        }
                        if (!fVar.c || !fVar2.c || !fVar3.c || !fVar4.c) {
                            return;
                        }
                        m(iArr, ((f) fVar.f12591l.get(0)).f12588g + fVar.f12587f, ((f) fVar2.f12591l.get(0)).f12588g - fVar2.f12587f, ((f) arrayList.get(0)).f12588g + fVar3.f12587f, ((f) fVar4.f12591l.get(0)).f12588g - fVar4.f12587f, f13, i13);
                        gVar.d(iArr[0]);
                        this.f12606b.f5834e.f12608e.d(iArr[1]);
                    } else if (z11 && z13) {
                        if (!fVar.c || !fVar2.c) {
                            return;
                        }
                        float f14 = eVar2.f5824X;
                        int i14 = ((f) fVar.f12591l.get(0)).f12588g + fVar.f12587f;
                        int i15 = ((f) fVar2.f12591l.get(0)).f12588g - fVar2.f12587f;
                        if (i13 == -1 || i13 == 0) {
                            int iG3 = g(i15 - i14, 0);
                            int i16 = (int) ((iG3 * f14) + 0.5f);
                            int iG4 = g(i16, 1);
                            if (i16 != iG4) {
                                iG3 = (int) ((iG4 / f14) + 0.5f);
                            }
                            gVar.d(iG3);
                            this.f12606b.f5834e.f12608e.d(iG4);
                        } else if (i13 == 1) {
                            int iG5 = g(i15 - i14, 0);
                            int i17 = (int) ((iG5 / f14) + 0.5f);
                            int iG6 = g(i17, 1);
                            if (i17 != iG6) {
                                iG5 = (int) ((iG6 * f14) + 0.5f);
                            }
                            gVar.d(iG5);
                            this.f12606b.f5834e.f12608e.d(iG6);
                        }
                    } else if (z12 && z14) {
                        if (!fVar3.c || !fVar4.c) {
                            return;
                        }
                        float f15 = eVar2.f5824X;
                        int i18 = ((f) fVar3.f12591l.get(0)).f12588g + fVar3.f12587f;
                        int i19 = ((f) fVar4.f12591l.get(0)).f12588g - fVar4.f12587f;
                        if (i13 == -1) {
                            iG = g(i19 - i18, 1);
                            i3 = (int) ((iG / f15) + 0.5f);
                            iG2 = g(i3, 0);
                            if (i3 != iG2) {
                                iG = (int) ((iG2 * f15) + 0.5f);
                            }
                            gVar.d(iG2);
                            this.f12606b.f5834e.f12608e.d(iG);
                        } else if (i13 == 0) {
                            int iG7 = g(i19 - i18, 1);
                            int i20 = (int) ((iG7 * f15) + 0.5f);
                            int iG8 = g(i20, 0);
                            if (i20 != iG8) {
                                iG7 = (int) ((iG8 / f15) + 0.5f);
                            }
                            gVar.d(iG8);
                            this.f12606b.f5834e.f12608e.d(iG7);
                        } else if (i13 == 1) {
                            iG = g(i19 - i18, 1);
                            i3 = (int) ((iG / f15) + 0.5f);
                            iG2 = g(i3, 0);
                            if (i3 != iG2) {
                                iG = (int) ((iG2 * f15) + 0.5f);
                            }
                            gVar.d(iG2);
                            this.f12606b.f5834e.f12608e.d(iG);
                        }
                    }
                } else {
                    int i21 = eVar2.f5825Y;
                    if (i21 != -1) {
                        if (i21 == 0) {
                            f12 = eVar2.f5834e.f12608e.f12588g / eVar2.f5824X;
                            i10 = (int) (f12 + 0.5f);
                        } else if (i21 != 1) {
                            i10 = 0;
                        } else {
                            f10 = eVar2.f5834e.f12608e.f12588g;
                            f11 = eVar2.f5824X;
                        }
                        gVar.d(i10);
                    } else {
                        f10 = eVar2.f5834e.f12608e.f12588g;
                        f11 = eVar2.f5824X;
                    }
                    f12 = f10 * f11;
                    i10 = (int) (f12 + 0.5f);
                    gVar.d(i10);
                }
            }
        }
        boolean z16 = fVar.c;
        ArrayList arrayList2 = fVar.f12591l;
        if (z16) {
            boolean z17 = fVar2.c;
            ArrayList arrayList3 = fVar2.f12591l;
            if (z17) {
                if (fVar.j && fVar2.j && gVar.j) {
                    return;
                }
                if (!gVar.j && this.f12607d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    Y.e eVar4 = this.f12606b;
                    if (eVar4.f5856r == 0 && !eVar4.x()) {
                        f fVar5 = (f) arrayList2.get(0);
                        f fVar6 = (f) arrayList3.get(0);
                        int i22 = fVar5.f12588g + fVar.f12587f;
                        int i23 = fVar6.f12588g + fVar2.f12587f;
                        fVar.d(i22);
                        fVar2.d(i23);
                        gVar.d(i23 - i22);
                        return;
                    }
                }
                if (!gVar.j && this.f12607d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && this.f12605a == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                    int iMin = Math.min((((f) arrayList3.get(0)).f12588g + fVar2.f12587f) - (((f) arrayList2.get(0)).f12588g + fVar.f12587f), gVar.f12592m);
                    Y.e eVar5 = this.f12606b;
                    int i24 = eVar5.f5860v;
                    int iMax = Math.max(eVar5.f5859u, iMin);
                    if (i24 > 0) {
                        iMax = Math.min(i24, iMax);
                    }
                    gVar.d(iMax);
                }
                if (gVar.j) {
                    f fVar7 = (f) arrayList2.get(0);
                    f fVar8 = (f) arrayList3.get(0);
                    int i25 = fVar7.f12588g;
                    int i26 = fVar.f12587f + i25;
                    int i27 = fVar8.f12588g;
                    int i28 = fVar2.f12587f + i27;
                    float f16 = this.f12606b.f5835e0;
                    if (fVar7 == fVar8) {
                        f16 = 0.5f;
                    } else {
                        i25 = i26;
                        i27 = i28;
                    }
                    fVar.d((int) ((((i27 - i25) - gVar.f12588g) * f16) + i25 + 0.5f));
                    fVar2.d(fVar.f12588g + gVar.f12588g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void d() {
        Y.e eVar;
        Y.e eVar2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        Y.e eVar3;
        Y.e eVar4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        Y.e eVar5 = this.f12606b;
        boolean z10 = eVar5.f5827a;
        g gVar = this.f12608e;
        if (z10) {
            gVar.d(eVar5.q());
        }
        boolean z11 = gVar.j;
        ArrayList arrayList = gVar.k;
        ArrayList arrayList2 = gVar.f12591l;
        f fVar = this.f12612i;
        f fVar2 = this.f12611h;
        if (z11) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = this.f12607d;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
            if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && (eVar2 = (eVar = this.f12606b).f5822U) != null && ((constraintWidget$DimensionBehaviour = eVar2.f5821T[0]) == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour4)) {
                r.b(fVar2, eVar2.f5832d.f12611h, eVar.f5810I.e());
                r.b(fVar, eVar2.f5832d.f12612i, -this.f12606b.f5812K.e());
                return;
            }
        } else {
            Y.e eVar6 = this.f12606b;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = eVar6.f5821T[0];
            this.f12607d = constraintWidget$DimensionBehaviour5;
            if (constraintWidget$DimensionBehaviour5 != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6 && (eVar4 = eVar6.f5822U) != null && ((constraintWidget$DimensionBehaviour2 = eVar4.f5821T[0]) == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour6)) {
                    int iQ = (eVar4.q() - this.f12606b.f5810I.e()) - this.f12606b.f5812K.e();
                    r.b(fVar2, eVar4.f5832d.f12611h, this.f12606b.f5810I.e());
                    r.b(fVar, eVar4.f5832d.f12612i, -this.f12606b.f5812K.e());
                    gVar.d(iQ);
                    return;
                }
                if (constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.FIXED) {
                    gVar.d(eVar6.q());
                }
            }
        }
        if (gVar.j) {
            Y.e eVar7 = this.f12606b;
            if (eVar7.f5827a) {
                Y.c[] cVarArr = eVar7.f5818Q;
                Y.c cVar = cVarArr[0];
                Y.c cVar2 = cVar.f5797f;
                if (cVar2 != null && cVarArr[1].f5797f != null) {
                    if (eVar7.x()) {
                        fVar2.f12587f = this.f12606b.f5818Q[0].e();
                        fVar.f12587f = -this.f12606b.f5818Q[1].e();
                        return;
                    }
                    f fVarH = r.h(this.f12606b.f5818Q[0]);
                    if (fVarH != null) {
                        r.b(fVar2, fVarH, this.f12606b.f5818Q[0].e());
                    }
                    f fVarH2 = r.h(this.f12606b.f5818Q[1]);
                    if (fVarH2 != null) {
                        r.b(fVar, fVarH2, -this.f12606b.f5818Q[1].e());
                    }
                    fVar2.f12584b = true;
                    fVar.f12584b = true;
                    return;
                }
                if (cVar2 != null) {
                    f fVarH3 = r.h(cVar);
                    if (fVarH3 != null) {
                        r.b(fVar2, fVarH3, this.f12606b.f5818Q[0].e());
                        r.b(fVar, fVar2, gVar.f12588g);
                        return;
                    }
                    return;
                }
                Y.c cVar3 = cVarArr[1];
                if (cVar3.f5797f != null) {
                    f fVarH4 = r.h(cVar3);
                    if (fVarH4 != null) {
                        r.b(fVar, fVarH4, -this.f12606b.f5818Q[1].e());
                        r.b(fVar2, fVar, -gVar.f12588g);
                        return;
                    }
                    return;
                }
                if ((eVar7 instanceof Y.k) || eVar7.f5822U == null || eVar7.i(ConstraintAnchor$Type.CENTER).f5797f != null) {
                    return;
                }
                Y.e eVar8 = this.f12606b;
                r.b(fVar2, eVar8.f5822U.f5832d.f12611h, eVar8.r());
                r.b(fVar, fVar2, gVar.f12588g);
                return;
            }
        }
        if (this.f12607d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            Y.e eVar9 = this.f12606b;
            int i3 = eVar9.f5856r;
            if (i3 == 2) {
                Y.e eVar10 = eVar9.f5822U;
                if (eVar10 != null) {
                    g gVar2 = eVar10.f5834e.f12608e;
                    arrayList2.add(gVar2);
                    gVar2.k.add(gVar);
                    gVar.f12584b = true;
                    arrayList.add(fVar2);
                    arrayList.add(fVar);
                }
            } else if (i3 == 3) {
                if (eVar9.f5857s == 3) {
                    fVar2.f12583a = this;
                    fVar.f12583a = this;
                    o oVar = eVar9.f5834e;
                    oVar.f12611h.f12583a = this;
                    oVar.f12612i.f12583a = this;
                    gVar.f12583a = this;
                    if (eVar9.y()) {
                        arrayList2.add(this.f12606b.f5834e.f12608e);
                        this.f12606b.f5834e.f12608e.k.add(gVar);
                        o oVar2 = this.f12606b.f5834e;
                        oVar2.f12608e.f12583a = this;
                        arrayList2.add(oVar2.f12611h);
                        arrayList2.add(this.f12606b.f5834e.f12612i);
                        this.f12606b.f5834e.f12611h.k.add(gVar);
                        this.f12606b.f5834e.f12612i.k.add(gVar);
                    } else if (this.f12606b.x()) {
                        this.f12606b.f5834e.f12608e.f12591l.add(gVar);
                        arrayList.add(this.f12606b.f5834e.f12608e);
                    } else {
                        this.f12606b.f5834e.f12608e.f12591l.add(gVar);
                    }
                } else {
                    g gVar3 = eVar9.f5834e.f12608e;
                    arrayList2.add(gVar3);
                    gVar3.k.add(gVar);
                    this.f12606b.f5834e.f12611h.k.add(gVar);
                    this.f12606b.f5834e.f12612i.k.add(gVar);
                    gVar.f12584b = true;
                    arrayList.add(fVar2);
                    arrayList.add(fVar);
                    fVar2.f12591l.add(gVar);
                    fVar.f12591l.add(gVar);
                }
            }
        }
        Y.e eVar11 = this.f12606b;
        Y.c[] cVarArr2 = eVar11.f5818Q;
        Y.c cVar4 = cVarArr2[0];
        Y.c cVar5 = cVar4.f5797f;
        if (cVar5 != null && cVarArr2[1].f5797f != null) {
            if (eVar11.x()) {
                fVar2.f12587f = this.f12606b.f5818Q[0].e();
                fVar.f12587f = -this.f12606b.f5818Q[1].e();
                return;
            }
            f fVarH5 = r.h(this.f12606b.f5818Q[0]);
            f fVarH6 = r.h(this.f12606b.f5818Q[1]);
            if (fVarH5 != null) {
                fVarH5.b(this);
            }
            if (fVarH6 != null) {
                fVarH6.b(this);
            }
            this.j = WidgetRun$RunType.CENTER;
            return;
        }
        if (cVar5 != null) {
            f fVarH7 = r.h(cVar4);
            if (fVarH7 != null) {
                r.b(fVar2, fVarH7, this.f12606b.f5818Q[0].e());
                c(fVar, fVar2, 1, gVar);
                return;
            }
            return;
        }
        Y.c cVar6 = cVarArr2[1];
        if (cVar6.f5797f != null) {
            f fVarH8 = r.h(cVar6);
            if (fVarH8 != null) {
                r.b(fVar, fVarH8, -this.f12606b.f5818Q[1].e());
                c(fVar2, fVar, -1, gVar);
                return;
            }
            return;
        }
        if ((eVar11 instanceof Y.k) || (eVar3 = eVar11.f5822U) == null) {
            return;
        }
        r.b(fVar2, eVar3.f5832d.f12611h, eVar11.r());
        c(fVar, fVar2, 1, gVar);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void e() {
        f fVar = this.f12611h;
        if (fVar.j) {
            this.f12606b.f5826Z = fVar.f12588g;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void f() {
        this.c = null;
        this.f12611h.c();
        this.f12612i.c();
        this.f12608e.c();
        this.f12610g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final boolean k() {
        return this.f12607d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || this.f12606b.f5856r == 0;
    }

    public final void n() {
        this.f12610g = false;
        f fVar = this.f12611h;
        fVar.c();
        fVar.j = false;
        f fVar2 = this.f12612i;
        fVar2.c();
        fVar2.j = false;
        this.f12608e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f12606b.f5843i0;
    }
}
