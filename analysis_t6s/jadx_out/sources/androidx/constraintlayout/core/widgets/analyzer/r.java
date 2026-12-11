package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Y.e f12606b;
    public m c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ConstraintWidget$DimensionBehaviour f12607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f12608e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12609f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12610g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f12611h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f12612i = new f(this);
    public WidgetRun$RunType j = WidgetRun$RunType.NONE;

    public r(Y.e eVar) {
        this.f12606b = eVar;
    }

    public static void b(f fVar, f fVar2, int i3) {
        fVar.f12591l.add(fVar2);
        fVar.f12587f = i3;
        fVar2.k.add(fVar);
    }

    public static f h(Y.c cVar) {
        Y.c cVar2 = cVar.f5797f;
        if (cVar2 == null) {
            return null;
        }
        Y.e eVar = cVar2.f5795d;
        int i3 = q.f12604a[cVar2.f5796e.ordinal()];
        if (i3 == 1) {
            return eVar.f5832d.f12611h;
        }
        if (i3 == 2) {
            return eVar.f5832d.f12612i;
        }
        if (i3 == 3) {
            return eVar.f5834e.f12611h;
        }
        if (i3 == 4) {
            return eVar.f5834e.k;
        }
        if (i3 != 5) {
            return null;
        }
        return eVar.f5834e.f12612i;
    }

    public static f i(Y.c cVar, int i3) {
        Y.c cVar2 = cVar.f5797f;
        if (cVar2 == null) {
            return null;
        }
        Y.e eVar = cVar2.f5795d;
        r rVar = i3 == 0 ? eVar.f5832d : eVar.f5834e;
        int i10 = q.f12604a[cVar2.f5796e.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 5) {
                        return null;
                    }
                }
            }
            return rVar.f12612i;
        }
        return rVar.f12611h;
    }

    public final void c(f fVar, f fVar2, int i3, g gVar) {
        fVar.f12591l.add(fVar2);
        fVar.f12591l.add(this.f12608e);
        fVar.f12589h = i3;
        fVar.f12590i = gVar;
        fVar2.k.add(fVar);
        gVar.k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i3, int i10) {
        if (i10 == 0) {
            Y.e eVar = this.f12606b;
            int i11 = eVar.f5860v;
            int iMax = Math.max(eVar.f5859u, i3);
            if (i11 > 0) {
                iMax = Math.min(i11, i3);
            }
            if (iMax != i3) {
                return iMax;
            }
        } else {
            Y.e eVar2 = this.f12606b;
            int i12 = eVar2.f5861y;
            int iMax2 = Math.max(eVar2.x, i3);
            if (i12 > 0) {
                iMax2 = Math.min(i12, i3);
            }
            if (iMax2 != i3) {
                return iMax2;
            }
        }
        return i3;
    }

    public long j() {
        g gVar = this.f12608e;
        if (gVar.j) {
            return gVar.f12588g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:29:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    public final void l(Y.c cVar, Y.c cVar2, int i3) {
        g gVar;
        float f10;
        int i10;
        f fVarH = h(cVar);
        f fVarH2 = h(cVar2);
        if (fVarH.j && fVarH2.j) {
            int iE = cVar.e() + fVarH.f12588g;
            int iE2 = fVarH2.f12588g - cVar2.e();
            int i11 = iE2 - iE;
            g gVar2 = this.f12608e;
            if (!gVar2.j) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = this.f12607d;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2) {
                    int i12 = this.f12605a;
                    if (i12 == 0) {
                        gVar2.d(g(i11, i3));
                    } else if (i12 == 1) {
                        gVar2.d(Math.min(g(gVar2.f12592m, i3), i11));
                    } else if (i12 == 2) {
                        Y.e eVar = this.f12606b;
                        Y.e eVar2 = eVar.f5822U;
                        if (eVar2 != null) {
                            g gVar3 = (i3 == 0 ? eVar2.f5832d : eVar2.f5834e).f12608e;
                            if (gVar3.j) {
                                gVar2.d(g((int) ((gVar3.f12588g * (i3 == 0 ? eVar.w : eVar.f5862z)) + 0.5f), i3));
                            }
                        }
                    } else if (i12 == 3) {
                        Y.e eVar3 = this.f12606b;
                        r rVar = eVar3.f5832d;
                        if (rVar.f12607d == constraintWidget$DimensionBehaviour2 && rVar.f12605a == 3) {
                            o oVar = eVar3.f5834e;
                            if (oVar.f12607d != constraintWidget$DimensionBehaviour2 || oVar.f12605a != 3) {
                                if (i3 == 0) {
                                    rVar = eVar3.f5834e;
                                }
                                gVar = rVar.f12608e;
                                if (gVar.j) {
                                    f10 = eVar3.f5824X;
                                    if (i3 == 1) {
                                        i10 = (int) ((gVar.f12588g / f10) + 0.5f);
                                    } else {
                                        i10 = (int) ((f10 * gVar.f12588g) + 0.5f);
                                    }
                                    gVar2.d(i10);
                                }
                            }
                        } else {
                            if (i3 == 0) {
                                rVar = eVar3.f5834e;
                            }
                            gVar = rVar.f12608e;
                            if (gVar.j) {
                                f10 = eVar3.f5824X;
                                if (i3 == 1) {
                                    i10 = (int) ((gVar.f12588g / f10) + 0.5f);
                                } else {
                                    i10 = (int) ((f10 * gVar.f12588g) + 0.5f);
                                }
                                gVar2.d(i10);
                            }
                        }
                    }
                }
            }
            if (gVar2.j) {
                int i13 = gVar2.f12588g;
                f fVar = this.f12612i;
                f fVar2 = this.f12611h;
                if (i13 == i11) {
                    fVar2.d(iE);
                    fVar.d(iE2);
                    return;
                }
                float f11 = i3 == 0 ? this.f12606b.f5835e0 : this.f12606b.f5837f0;
                if (fVarH == fVarH2) {
                    iE = fVarH.f12588g;
                    iE2 = fVarH2.f12588g;
                    f11 = 0.5f;
                }
                fVar2.d((int) ((((iE2 - iE) - i13) * f11) + iE + 0.5f));
                fVar.d(fVar2.f12588g + gVar2.f12588g);
            }
        }
    }
}
