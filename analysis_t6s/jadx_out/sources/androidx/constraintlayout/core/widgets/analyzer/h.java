package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f12593a = new b();

    public static boolean a(Y.e eVar) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.f5821T;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviourArr[1];
        Y.e eVar2 = eVar.f5822U;
        Y.f fVar = eVar2 != null ? (Y.f) eVar2 : null;
        if (fVar != null) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = fVar.f5821T[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        if (fVar != null) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = fVar.f5821T[1];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.FIXED;
        boolean z10 = constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour9 || eVar.A() || constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || (constraintWidget$DimensionBehaviour3 == (constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) && eVar.f5856r == 0 && eVar.f5824X == CropImageView.DEFAULT_ASPECT_RATIO && eVar.t(0)) || (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2 && eVar.f5856r == 1 && eVar.u(0, eVar.q()));
        boolean z11 = constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour9 || eVar.B() || constraintWidget$DimensionBehaviour4 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || (constraintWidget$DimensionBehaviour4 == (constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) && eVar.f5857s == 0 && eVar.f5824X == CropImageView.DEFAULT_ASPECT_RATIO && eVar.t(1)) || (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour && eVar.f5857s == 1 && eVar.u(1, eVar.k()));
        return (eVar.f5824X > CropImageView.DEFAULT_ASPECT_RATIO && (z10 || z11)) || (z10 && z11);
    }

    public static p b(Y.e eVar, int i3, ArrayList arrayList, p pVar) {
        int i10;
        int i11 = i3 == 0 ? eVar.f5852o0 : eVar.f5854p0;
        if (i11 != -1 && (pVar == null || i11 != pVar.f12601b)) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                p pVar2 = (p) arrayList.get(i12);
                if (pVar2.f12601b == i11) {
                    if (pVar != null) {
                        pVar.c(i3, pVar2);
                        arrayList.remove(pVar);
                    }
                    pVar = pVar2;
                    break;
                }
            }
        } else if (i11 != -1) {
            return pVar;
        }
        if (pVar == null) {
            if (eVar instanceof Y.k) {
                Y.k kVar = (Y.k) eVar;
                int i13 = 0;
                while (true) {
                    if (i13 >= kVar.f5942r0) {
                        i10 = -1;
                        break;
                    }
                    Y.e eVar2 = kVar.f5941q0[i13];
                    if ((i3 == 0 && (i10 = eVar2.f5852o0) != -1) || (i3 == 1 && (i10 = eVar2.f5854p0) != -1)) {
                        break;
                    }
                    i13++;
                }
                if (i10 != -1) {
                    for (int i14 = 0; i14 < arrayList.size(); i14++) {
                        p pVar3 = (p) arrayList.get(i14);
                        if (pVar3.f12601b == i10) {
                            pVar = pVar3;
                            break;
                        }
                    }
                }
            }
            if (pVar == null) {
                pVar = new p();
                pVar.f12600a = new ArrayList();
                pVar.f12602d = null;
                pVar.f12603e = -1;
                int i15 = p.f12599f;
                p.f12599f = i15 + 1;
                pVar.f12601b = i15;
                pVar.c = i3;
            }
            arrayList.add(pVar);
        }
        int i16 = pVar.f12601b;
        ArrayList arrayList2 = pVar.f12600a;
        if (arrayList2.contains(eVar)) {
            return pVar;
        }
        arrayList2.add(eVar);
        if (eVar instanceof Y.j) {
            Y.j jVar = (Y.j) eVar;
            jVar.f5938t0.c(jVar.f5939u0 == 0 ? 1 : 0, pVar, arrayList);
        }
        if (i3 == 0) {
            eVar.f5852o0 = i16;
            eVar.f5810I.c(i3, pVar, arrayList);
            eVar.f5812K.c(i3, pVar, arrayList);
        } else {
            eVar.f5854p0 = i16;
            eVar.f5811J.c(i3, pVar, arrayList);
            eVar.f5814M.c(i3, pVar, arrayList);
            eVar.f5813L.c(i3, pVar, arrayList);
        }
        eVar.f5817P.c(i3, pVar, arrayList);
        return pVar;
    }

    public static void c(int i3, Y.e eVar, p001a0.f fVar, boolean z10) {
        Y.c cVar;
        Y.c cVar2;
        char c;
        Y.c cVar3;
        Y.c cVar4;
        if (eVar.f5847m) {
            return;
        }
        if (!(eVar instanceof Y.f) && eVar.z() && a(eVar)) {
            Y.f.V(eVar, fVar, new b());
        }
        Y.c cVarI = eVar.i(ConstraintAnchor$Type.LEFT);
        Y.c cVarI2 = eVar.i(ConstraintAnchor$Type.RIGHT);
        int iD = cVarI.d();
        int iD2 = cVarI2.d();
        HashSet<Y.c> hashSet = cVarI.f5793a;
        if (hashSet != null && cVarI.c) {
            for (Y.c cVar5 : hashSet) {
                Y.e eVar2 = cVar5.f5795d;
                int i10 = i3 + 1;
                boolean zA = a(eVar2);
                Y.c cVar6 = eVar2.f5810I;
                Y.c cVar7 = eVar2.f5812K;
                if (eVar2.z() && zA) {
                    c = 0;
                    Y.f.V(eVar2, fVar, new b());
                } else {
                    c = 0;
                }
                char c10 = ((cVar5 == cVar6 && (cVar4 = cVar7.f5797f) != null && cVar4.c) || (cVar5 == cVar7 && (cVar3 = cVar6.f5797f) != null && cVar3.c)) ? (char) 1 : c;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = eVar2.f5821T[c];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 || zA) {
                    if (!eVar2.z()) {
                        if (cVar5 == cVar6 && cVar7.f5797f == null) {
                            int iE = cVar6.e() + iD;
                            eVar2.J(iE, eVar2.q() + iE);
                            c(i10, eVar2, fVar, z10);
                        } else if (cVar5 == cVar7 && cVar6.f5797f == null) {
                            int iE2 = iD - cVar7.e();
                            eVar2.J(iE2 - eVar2.q(), iE2);
                            c(i10, eVar2, fVar, z10);
                        } else if (c10 != 0 && !eVar2.x()) {
                            d(i10, eVar2, fVar, z10);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && eVar2.f5860v >= 0 && eVar2.f5859u >= 0 && (eVar2.f5841h0 == 8 || (eVar2.f5856r == 0 && eVar2.f5824X == CropImageView.DEFAULT_ASPECT_RATIO))) {
                    if (!eVar2.x() && !eVar2.f5807F && c10 != 0 && !eVar2.x()) {
                        e(i10, eVar, fVar, eVar2, z10);
                    }
                }
            }
        }
        if (eVar instanceof Y.j) {
            return;
        }
        HashSet<Y.c> hashSet2 = cVarI2.f5793a;
        if (hashSet2 != null && cVarI2.c) {
            for (Y.c cVar8 : hashSet2) {
                Y.e eVar3 = cVar8.f5795d;
                int i11 = i3 + 1;
                boolean zA2 = a(eVar3);
                Y.c cVar9 = eVar3.f5810I;
                Y.c cVar10 = eVar3.f5812K;
                if (eVar3.z() && zA2) {
                    Y.f.V(eVar3, fVar, new b());
                }
                boolean z11 = (cVar8 == cVar9 && (cVar2 = cVar10.f5797f) != null && cVar2.c) || (cVar8 == cVar10 && (cVar = cVar9.f5797f) != null && cVar.c);
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = eVar3.f5821T[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4 || zA2) {
                    if (!eVar3.z()) {
                        if (cVar8 == cVar9 && cVar10.f5797f == null) {
                            int iE3 = cVar9.e() + iD2;
                            eVar3.J(iE3, eVar3.q() + iE3);
                            c(i11, eVar3, fVar, z10);
                        } else if (cVar8 == cVar10 && cVar9.f5797f == null) {
                            int iE4 = iD2 - cVar10.e();
                            eVar3.J(iE4 - eVar3.q(), iE4);
                            c(i11, eVar3, fVar, z10);
                        } else if (z11 && !eVar3.x()) {
                            d(i11, eVar3, fVar, z10);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && eVar3.f5860v >= 0 && eVar3.f5859u >= 0) {
                    if (eVar3.f5841h0 == 8 || (eVar3.f5856r == 0 && eVar3.f5824X == CropImageView.DEFAULT_ASPECT_RATIO)) {
                        if (!eVar3.x() && !eVar3.f5807F && z11 && !eVar3.x()) {
                            e(i11, eVar, fVar, eVar3, z10);
                        }
                    }
                }
            }
        }
        eVar.f5847m = true;
    }

    public static void d(int i3, Y.e eVar, p001a0.f fVar, boolean z10) {
        float f10 = eVar.f5835e0;
        Y.c cVar = eVar.f5810I;
        int iD = cVar.f5797f.d();
        Y.c cVar2 = eVar.f5812K;
        int iD2 = cVar2.f5797f.d();
        int iE = cVar.e() + iD;
        int iE2 = iD2 - cVar2.e();
        if (iD == iD2) {
            f10 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iQ = eVar.q();
        int i10 = (iD2 - iD) - iQ;
        if (iD > iD2) {
            i10 = (iD - iD2) - iQ;
        }
        int i11 = ((int) (i10 > 0 ? (f10 * i10) + 0.5f : f10 * i10)) + iD;
        int i12 = i11 + iQ;
        if (iD > iD2) {
            i12 = i11 - iQ;
        }
        eVar.J(i11, i12);
        c(i3 + 1, eVar, fVar, z10);
    }

    public static void e(int i3, Y.e eVar, p001a0.f fVar, Y.e eVar2, boolean z10) {
        float f10 = eVar2.f5835e0;
        Y.c cVar = eVar2.f5810I;
        int iE = cVar.e() + cVar.f5797f.d();
        Y.c cVar2 = eVar2.f5812K;
        int iD = cVar2.f5797f.d() - cVar2.e();
        if (iD >= iE) {
            int iQ = eVar2.q();
            if (eVar2.f5841h0 != 8) {
                int i10 = eVar2.f5856r;
                if (i10 == 2) {
                    iQ = (int) (eVar2.f5835e0 * 0.5f * (eVar instanceof Y.f ? eVar.q() : eVar.f5822U.q()));
                } else if (i10 == 0) {
                    iQ = iD - iE;
                }
                iQ = Math.max(eVar2.f5859u, iQ);
                int i11 = eVar2.f5860v;
                if (i11 > 0) {
                    iQ = Math.min(i11, iQ);
                }
            }
            int i12 = iE + ((int) ((f10 * ((iD - iE) - iQ)) + 0.5f));
            eVar2.J(i12, iQ + i12);
            c(i3 + 1, eVar2, fVar, z10);
        }
    }

    public static void f(int i3, Y.e eVar, p001a0.f fVar) {
        float f10 = eVar.f5837f0;
        Y.c cVar = eVar.f5811J;
        int iD = cVar.f5797f.d();
        Y.c cVar2 = eVar.f5813L;
        int iD2 = cVar2.f5797f.d();
        int iE = cVar.e() + iD;
        int iE2 = iD2 - cVar2.e();
        if (iD == iD2) {
            f10 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iK = eVar.k();
        int i10 = (iD2 - iD) - iK;
        if (iD > iD2) {
            i10 = (iD - iD2) - iK;
        }
        int i11 = (int) (i10 > 0 ? (f10 * i10) + 0.5f : f10 * i10);
        int i12 = iD + i11;
        int i13 = i12 + iK;
        if (iD > iD2) {
            i12 = iD - i11;
            i13 = i12 - iK;
        }
        eVar.K(i12, i13);
        i(i3 + 1, eVar, fVar);
    }

    public static void g(int i3, Y.e eVar, p001a0.f fVar, Y.e eVar2) {
        float f10 = eVar2.f5837f0;
        Y.c cVar = eVar2.f5811J;
        int iE = cVar.e() + cVar.f5797f.d();
        Y.c cVar2 = eVar2.f5813L;
        int iD = cVar2.f5797f.d() - cVar2.e();
        if (iD >= iE) {
            int iK = eVar2.k();
            if (eVar2.f5841h0 != 8) {
                int i10 = eVar2.f5857s;
                if (i10 == 2) {
                    iK = (int) (f10 * 0.5f * (eVar instanceof Y.f ? eVar.k() : eVar.f5822U.k()));
                } else if (i10 == 0) {
                    iK = iD - iE;
                }
                iK = Math.max(eVar2.x, iK);
                int i11 = eVar2.f5861y;
                if (i11 > 0) {
                    iK = Math.min(i11, iK);
                }
            }
            int i12 = iE + ((int) ((f10 * ((iD - iE) - iK)) + 0.5f));
            eVar2.K(i12, iK + i12);
            i(i3 + 1, eVar2, fVar);
        }
    }

    public static boolean h(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.FIXED;
        return (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour7 || constraintWidget$DimensionBehaviour3 == (constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || (constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour6)) || (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour7 || constraintWidget$DimensionBehaviour4 == (constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || (constraintWidget$DimensionBehaviour4 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && constraintWidget$DimensionBehaviour2 != constraintWidget$DimensionBehaviour5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    public static void i(int i3, Y.e eVar, p001a0.f fVar) {
        boolean z10;
        Y.c cVar;
        Y.c cVar2;
        float f10;
        Y.c cVar3;
        Y.c cVar4;
        if (eVar.f5849n) {
            return;
        }
        if (!(eVar instanceof Y.f) && eVar.z() && a(eVar)) {
            Y.f.V(eVar, fVar, new b());
        }
        Y.c cVarI = eVar.i(ConstraintAnchor$Type.TOP);
        Y.c cVarI2 = eVar.i(ConstraintAnchor$Type.BOTTOM);
        int iD = cVarI.d();
        int iD2 = cVarI2.d();
        HashSet<Y.c> hashSet = cVarI.f5793a;
        char c = 1;
        if (hashSet != null && cVarI.c) {
            for (Y.c cVar5 : hashSet) {
                Y.e eVar2 = cVar5.f5795d;
                int i10 = i3 + 1;
                boolean zA = a(eVar2);
                Y.c cVar6 = eVar2.f5811J;
                Y.c cVar7 = eVar2.f5813L;
                if (eVar2.z() && zA) {
                    f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                    Y.f.V(eVar2, fVar, new b());
                } else {
                    f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                }
                char c10 = ((cVar5 == cVar6 && (cVar4 = cVar7.f5797f) != null && cVar4.c) || (cVar5 == cVar7 && (cVar3 = cVar6.f5797f) != null && cVar3.c)) ? c : (char) 0;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = eVar2.f5821T[c];
                char c11 = c;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 || zA) {
                    if (!eVar2.z()) {
                        if (cVar5 == cVar6 && cVar7.f5797f == null) {
                            int iE = cVar6.e() + iD;
                            eVar2.K(iE, eVar2.k() + iE);
                            i(i10, eVar2, fVar);
                        } else if (cVar5 == cVar7 && cVar6.f5797f == null) {
                            int iE2 = iD - cVar7.e();
                            eVar2.K(iE2 - eVar2.k(), iE2);
                            i(i10, eVar2, fVar);
                        } else if (c10 != 0 && !eVar2.y()) {
                            f(i10, eVar2, fVar);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && eVar2.f5861y >= 0 && eVar2.x >= 0 && ((eVar2.f5841h0 == 8 || (eVar2.f5857s == 0 && eVar2.f5824X == f10)) && !eVar2.y() && !eVar2.f5807F && c10 != 0 && !eVar2.y())) {
                    g(i10, eVar, fVar, eVar2);
                }
                c = c11;
            }
        }
        ?? r17 = c;
        if (eVar instanceof Y.j) {
            return;
        }
        HashSet<Y.c> hashSet2 = cVarI2.f5793a;
        if (hashSet2 != null && cVarI2.c) {
            for (Y.c cVar8 : hashSet2) {
                Y.e eVar3 = cVar8.f5795d;
                int i11 = i3 + 1;
                boolean zA2 = a(eVar3);
                Y.c cVar9 = eVar3.f5811J;
                Y.c cVar10 = eVar3.f5813L;
                if (eVar3.z() && zA2) {
                    Y.f.V(eVar3, fVar, new b());
                }
                ?? r11 = ((cVar8 == cVar9 && (cVar2 = cVar10.f5797f) != null && cVar2.c) || (cVar8 == cVar10 && (cVar = cVar9.f5797f) != null && cVar.c)) ? r17 == true ? 1 : 0 : 0;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = eVar3.f5821T[r17 == true ? 1 : 0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4 || zA2) {
                    if (!eVar3.z()) {
                        if (cVar8 == cVar9 && cVar10.f5797f == null) {
                            int iE3 = cVar9.e() + iD2;
                            eVar3.K(iE3, eVar3.k() + iE3);
                            i(i11, eVar3, fVar);
                        } else if (cVar8 == cVar10 && cVar9.f5797f == null) {
                            int iE4 = iD2 - cVar10.e();
                            eVar3.K(iE4 - eVar3.k(), iE4);
                            i(i11, eVar3, fVar);
                        } else if (r11 != 0 && !eVar3.y()) {
                            f(i11, eVar3, fVar);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && eVar3.f5861y >= 0 && eVar3.x >= 0 && (eVar3.f5841h0 == 8 || (eVar3.f5857s == 0 && eVar3.f5824X == CropImageView.DEFAULT_ASPECT_RATIO))) {
                    if (!eVar3.y() && !eVar3.f5807F && r11 != 0 && !eVar3.y()) {
                        g(i11, eVar, fVar, eVar3);
                    }
                }
            }
        }
        Y.c cVarI3 = eVar.i(ConstraintAnchor$Type.BASELINE);
        if (cVarI3.f5793a != null && cVarI3.c) {
            int iD3 = cVarI3.d();
            for (Y.c cVar11 : cVarI3.f5793a) {
                Y.e eVar4 = cVar11.f5795d;
                int i12 = i3 + 1;
                boolean zA3 = a(eVar4);
                Y.c cVar12 = eVar4.f5814M;
                if (eVar4.z() && zA3) {
                    Y.f.V(eVar4, fVar, new b());
                }
                if (eVar4.f5821T[r17 == true ? 1 : 0] != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || zA3) {
                    if (!eVar4.z()) {
                        if (cVar11 == cVar12) {
                            int iE5 = cVar11.e() + iD3;
                            if (eVar4.f5806E) {
                                int i13 = iE5 - eVar4.f5830b0;
                                int i14 = eVar4.f5823W + i13;
                                eVar4.f5828a0 = i13;
                                eVar4.f5811J.l(i13);
                                eVar4.f5813L.l(i14);
                                cVar12.l(iE5);
                                z10 = r17 == true ? 1 : 0;
                                eVar4.f5845l = z10;
                            } else {
                                z10 = r17 == true ? 1 : 0;
                            }
                            i(i12, eVar4, fVar);
                        }
                        r17 = z10;
                    }
                }
                z10 = r17 == true ? 1 : 0;
                r17 = z10;
            }
        }
        eVar.f5849n = r17;
    }
}
