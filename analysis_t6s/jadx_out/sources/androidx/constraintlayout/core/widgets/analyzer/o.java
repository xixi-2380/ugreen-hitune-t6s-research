package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends r {
    public final f k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f12598l;

    public o(Y.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.k = fVar;
        this.f12598l = null;
        this.f12611h.f12586e = DependencyNode$Type.TOP;
        this.f12612i.f12586e = DependencyNode$Type.BOTTOM;
        fVar.f12586e = DependencyNode$Type.BASELINE;
        this.f12609f = 1;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.d
    public final void a(d dVar) {
        float f10;
        float f11;
        float f12;
        int i3;
        if (n.f12597a[this.j.ordinal()] == 3) {
            Y.e eVar = this.f12606b;
            l(eVar.f5811J, eVar.f5813L, 1);
            return;
        }
        g gVar = this.f12608e;
        if (gVar.c && !gVar.j && this.f12607d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            Y.e eVar2 = this.f12606b;
            int i10 = eVar2.f5857s;
            if (i10 == 2) {
                Y.e eVar3 = eVar2.f5822U;
                if (eVar3 != null) {
                    g gVar2 = eVar3.f5834e.f12608e;
                    if (gVar2.j) {
                        gVar.d((int) ((gVar2.f12588g * eVar2.f5862z) + 0.5f));
                    }
                }
            } else if (i10 == 3) {
                g gVar3 = eVar2.f5832d.f12608e;
                if (gVar3.j) {
                    int i11 = eVar2.f5825Y;
                    if (i11 != -1) {
                        if (i11 == 0) {
                            f12 = gVar3.f12588g * eVar2.f5824X;
                            i3 = (int) (f12 + 0.5f);
                        } else if (i11 != 1) {
                            i3 = 0;
                        } else {
                            f10 = gVar3.f12588g;
                            f11 = eVar2.f5824X;
                        }
                        gVar.d(i3);
                    } else {
                        f10 = gVar3.f12588g;
                        f11 = eVar2.f5824X;
                    }
                    f12 = f10 / f11;
                    i3 = (int) (f12 + 0.5f);
                    gVar.d(i3);
                }
            }
        }
        f fVar = this.f12611h;
        boolean z10 = fVar.c;
        ArrayList arrayList = fVar.f12591l;
        if (z10) {
            f fVar2 = this.f12612i;
            boolean z11 = fVar2.c;
            ArrayList arrayList2 = fVar2.f12591l;
            if (z11) {
                if (fVar.j && fVar2.j && gVar.j) {
                    return;
                }
                if (!gVar.j && this.f12607d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    Y.e eVar4 = this.f12606b;
                    if (eVar4.f5856r == 0 && !eVar4.y()) {
                        f fVar3 = (f) arrayList.get(0);
                        f fVar4 = (f) arrayList2.get(0);
                        int i12 = fVar3.f12588g + fVar.f12587f;
                        int i13 = fVar4.f12588g + fVar2.f12587f;
                        fVar.d(i12);
                        fVar2.d(i13);
                        gVar.d(i13 - i12);
                        return;
                    }
                }
                if (!gVar.j && this.f12607d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && this.f12605a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    f fVar5 = (f) arrayList.get(0);
                    int i14 = (((f) arrayList2.get(0)).f12588g + fVar2.f12587f) - (fVar5.f12588g + fVar.f12587f);
                    int i15 = gVar.f12592m;
                    if (i14 < i15) {
                        gVar.d(i14);
                    } else {
                        gVar.d(i15);
                    }
                }
                if (gVar.j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    f fVar6 = (f) arrayList.get(0);
                    f fVar7 = (f) arrayList2.get(0);
                    int i16 = fVar6.f12588g;
                    int i17 = fVar.f12587f + i16;
                    int i18 = fVar7.f12588g;
                    int i19 = fVar2.f12587f + i18;
                    float f13 = this.f12606b.f5837f0;
                    if (fVar6 == fVar7) {
                        f13 = 0.5f;
                    } else {
                        i16 = i17;
                        i18 = i19;
                    }
                    fVar.d((int) ((((i18 - i16) - gVar.f12588g) * f13) + i16 + 0.5f));
                    fVar2.d(fVar.f12588g + gVar.f12588g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void d() {
        Y.e eVar;
        Y.e eVar2;
        Y.e eVar3;
        Y.e eVar4;
        Y.e eVar5 = this.f12606b;
        boolean z10 = eVar5.f5827a;
        g gVar = this.f12608e;
        if (z10) {
            gVar.d(eVar5.k());
        }
        boolean z11 = gVar.j;
        ArrayList arrayList = gVar.k;
        ArrayList arrayList2 = gVar.f12591l;
        f fVar = this.f12612i;
        f fVar2 = this.f12611h;
        if (!z11) {
            Y.e eVar6 = this.f12606b;
            this.f12607d = eVar6.f5821T[1];
            if (eVar6.f5806E) {
                this.f12598l = new a(this);
            }
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = this.f12607d;
            if (constraintWidget$DimensionBehaviour != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                if (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && (eVar4 = this.f12606b.f5822U) != null && eVar4.f5821T[1] == ConstraintWidget$DimensionBehaviour.FIXED) {
                    int iK = (eVar4.k() - this.f12606b.f5811J.e()) - this.f12606b.f5813L.e();
                    r.b(fVar2, eVar4.f5834e.f12611h, this.f12606b.f5811J.e());
                    r.b(fVar, eVar4.f5834e.f12612i, -this.f12606b.f5813L.e());
                    gVar.d(iK);
                    return;
                }
                if (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.FIXED) {
                    gVar.d(this.f12606b.k());
                }
            }
        } else if (this.f12607d == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && (eVar2 = (eVar = this.f12606b).f5822U) != null && eVar2.f5821T[1] == ConstraintWidget$DimensionBehaviour.FIXED) {
            r.b(fVar2, eVar2.f5834e.f12611h, eVar.f5811J.e());
            r.b(fVar, eVar2.f5834e.f12612i, -this.f12606b.f5813L.e());
            return;
        }
        boolean z12 = gVar.j;
        f fVar3 = this.k;
        if (z12) {
            Y.e eVar7 = this.f12606b;
            if (eVar7.f5827a) {
                Y.c[] cVarArr = eVar7.f5818Q;
                Y.c cVar = cVarArr[2];
                Y.c cVar2 = cVar.f5797f;
                if (cVar2 != null && cVarArr[3].f5797f != null) {
                    if (eVar7.y()) {
                        fVar2.f12587f = this.f12606b.f5818Q[2].e();
                        fVar.f12587f = -this.f12606b.f5818Q[3].e();
                    } else {
                        f fVarH = r.h(this.f12606b.f5818Q[2]);
                        if (fVarH != null) {
                            r.b(fVar2, fVarH, this.f12606b.f5818Q[2].e());
                        }
                        f fVarH2 = r.h(this.f12606b.f5818Q[3]);
                        if (fVarH2 != null) {
                            r.b(fVar, fVarH2, -this.f12606b.f5818Q[3].e());
                        }
                        fVar2.f12584b = true;
                        fVar.f12584b = true;
                    }
                    Y.e eVar8 = this.f12606b;
                    if (eVar8.f5806E) {
                        r.b(fVar3, fVar2, eVar8.f5830b0);
                        return;
                    }
                    return;
                }
                if (cVar2 != null) {
                    f fVarH3 = r.h(cVar);
                    if (fVarH3 != null) {
                        r.b(fVar2, fVarH3, this.f12606b.f5818Q[2].e());
                        r.b(fVar, fVar2, gVar.f12588g);
                        Y.e eVar9 = this.f12606b;
                        if (eVar9.f5806E) {
                            r.b(fVar3, fVar2, eVar9.f5830b0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                Y.c cVar3 = cVarArr[3];
                if (cVar3.f5797f != null) {
                    f fVarH4 = r.h(cVar3);
                    if (fVarH4 != null) {
                        r.b(fVar, fVarH4, -this.f12606b.f5818Q[3].e());
                        r.b(fVar2, fVar, -gVar.f12588g);
                    }
                    Y.e eVar10 = this.f12606b;
                    if (eVar10.f5806E) {
                        r.b(fVar3, fVar2, eVar10.f5830b0);
                        return;
                    }
                    return;
                }
                Y.c cVar4 = cVarArr[4];
                if (cVar4.f5797f != null) {
                    f fVarH5 = r.h(cVar4);
                    if (fVarH5 != null) {
                        r.b(fVar3, fVarH5, 0);
                        r.b(fVar2, fVar3, -this.f12606b.f5830b0);
                        r.b(fVar, fVar2, gVar.f12588g);
                        return;
                    }
                    return;
                }
                if ((eVar7 instanceof Y.k) || eVar7.f5822U == null || eVar7.i(ConstraintAnchor$Type.CENTER).f5797f != null) {
                    return;
                }
                Y.e eVar11 = this.f12606b;
                r.b(fVar2, eVar11.f5822U.f5834e.f12611h, eVar11.s());
                r.b(fVar, fVar2, gVar.f12588g);
                Y.e eVar12 = this.f12606b;
                if (eVar12.f5806E) {
                    r.b(fVar3, fVar2, eVar12.f5830b0);
                    return;
                }
                return;
            }
        }
        if (z12 || this.f12607d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            Y.e eVar13 = this.f12606b;
            int i3 = eVar13.f5857s;
            if (i3 == 2) {
                Y.e eVar14 = eVar13.f5822U;
                if (eVar14 != null) {
                    g gVar2 = eVar14.f5834e.f12608e;
                    arrayList2.add(gVar2);
                    gVar2.k.add(gVar);
                    gVar.f12584b = true;
                    arrayList.add(fVar2);
                    arrayList.add(fVar);
                }
            } else if (i3 == 3 && !eVar13.y()) {
                Y.e eVar15 = this.f12606b;
                if (eVar15.f5856r != 3) {
                    g gVar3 = eVar15.f5832d.f12608e;
                    arrayList2.add(gVar3);
                    gVar3.k.add(gVar);
                    gVar.f12584b = true;
                    arrayList.add(fVar2);
                    arrayList.add(fVar);
                }
            }
        }
        Y.e eVar16 = this.f12606b;
        Y.c[] cVarArr2 = eVar16.f5818Q;
        Y.c cVar5 = cVarArr2[2];
        Y.c cVar6 = cVar5.f5797f;
        if (cVar6 != null && cVarArr2[3].f5797f != null) {
            if (eVar16.y()) {
                fVar2.f12587f = this.f12606b.f5818Q[2].e();
                fVar.f12587f = -this.f12606b.f5818Q[3].e();
            } else {
                f fVarH6 = r.h(this.f12606b.f5818Q[2]);
                f fVarH7 = r.h(this.f12606b.f5818Q[3]);
                if (fVarH6 != null) {
                    fVarH6.b(this);
                }
                if (fVarH7 != null) {
                    fVarH7.b(this);
                }
                this.j = WidgetRun$RunType.CENTER;
            }
            if (this.f12606b.f5806E) {
                c(fVar3, fVar2, 1, this.f12598l);
            }
        } else if (cVar6 != null) {
            f fVarH8 = r.h(cVar5);
            if (fVarH8 != null) {
                r.b(fVar2, fVarH8, this.f12606b.f5818Q[2].e());
                c(fVar, fVar2, 1, gVar);
                if (this.f12606b.f5806E) {
                    c(fVar3, fVar2, 1, this.f12598l);
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = this.f12607d;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                    Y.e eVar17 = this.f12606b;
                    if (eVar17.f5824X > CropImageView.DEFAULT_ASPECT_RATIO) {
                        l lVar = eVar17.f5832d;
                        if (lVar.f12607d == constraintWidget$DimensionBehaviour3) {
                            lVar.f12608e.k.add(gVar);
                            arrayList2.add(this.f12606b.f5832d.f12608e);
                            gVar.f12583a = this;
                        }
                    }
                }
            }
        } else {
            Y.c cVar7 = cVarArr2[3];
            if (cVar7.f5797f != null) {
                f fVarH9 = r.h(cVar7);
                if (fVarH9 != null) {
                    r.b(fVar, fVarH9, -this.f12606b.f5818Q[3].e());
                    c(fVar2, fVar, -1, gVar);
                    if (this.f12606b.f5806E) {
                        c(fVar3, fVar2, 1, this.f12598l);
                    }
                }
            } else {
                Y.c cVar8 = cVarArr2[4];
                if (cVar8.f5797f != null) {
                    f fVarH10 = r.h(cVar8);
                    if (fVarH10 != null) {
                        r.b(fVar3, fVarH10, 0);
                        c(fVar2, fVar3, -1, this.f12598l);
                        c(fVar, fVar2, 1, gVar);
                    }
                } else if (!(eVar16 instanceof Y.k) && (eVar3 = eVar16.f5822U) != null) {
                    r.b(fVar2, eVar3.f5834e.f12611h, eVar16.s());
                    c(fVar, fVar2, 1, gVar);
                    if (this.f12606b.f5806E) {
                        c(fVar3, fVar2, 1, this.f12598l);
                    }
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = this.f12607d;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        Y.e eVar18 = this.f12606b;
                        if (eVar18.f5824X > CropImageView.DEFAULT_ASPECT_RATIO) {
                            l lVar2 = eVar18.f5832d;
                            if (lVar2.f12607d == constraintWidget$DimensionBehaviour5) {
                                lVar2.f12608e.k.add(gVar);
                                arrayList2.add(this.f12606b.f5832d.f12608e);
                                gVar.f12583a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            gVar.c = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void e() {
        f fVar = this.f12611h;
        if (fVar.j) {
            this.f12606b.f5828a0 = fVar.f12588g;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void f() {
        this.c = null;
        this.f12611h.c();
        this.f12612i.c();
        this.k.c();
        this.f12608e.c();
        this.f12610g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final boolean k() {
        return this.f12607d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || this.f12606b.f5857s == 0;
    }

    public final void m() {
        this.f12610g = false;
        f fVar = this.f12611h;
        fVar.c();
        fVar.j = false;
        f fVar2 = this.f12612i;
        fVar2.c();
        fVar2.j = false;
        f fVar3 = this.k;
        fVar3.c();
        fVar3.j = false;
        this.f12608e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f12606b.f5843i0;
    }
}
