package androidx.constraintlayout.core.widgets.analyzer;

import androidx.appcompat.widget.d1;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Y.f f12576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12577b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Y.f f12578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f12579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p001a0.f f12580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f12581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f12582h;

    public final void a(f fVar, int i3, ArrayList arrayList, m mVar) {
        r rVar = fVar.f12585d;
        m mVar2 = rVar.c;
        f fVar2 = rVar.f12612i;
        f fVar3 = rVar.f12611h;
        if (mVar2 == null) {
            Y.f fVar4 = this.f12576a;
            if (rVar == fVar4.f5832d || rVar == fVar4.f5834e) {
                return;
            }
            if (mVar == null) {
                mVar = new m();
                mVar.f12595a = null;
                mVar.f12596b = new ArrayList();
                mVar.f12595a = rVar;
                arrayList.add(mVar);
            }
            rVar.c = mVar;
            mVar.f12596b.add(rVar);
            for (d dVar : fVar3.k) {
                if (dVar instanceof f) {
                    a((f) dVar, i3, arrayList, mVar);
                }
            }
            for (d dVar2 : fVar2.k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i3, arrayList, mVar);
                }
            }
            if (i3 == 1 && (rVar instanceof o)) {
                for (d dVar3 : ((o) rVar).k.k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i3, arrayList, mVar);
                    }
                }
            }
            Iterator it = fVar3.f12591l.iterator();
            while (it.hasNext()) {
                a((f) it.next(), i3, arrayList, mVar);
            }
            Iterator it2 = fVar2.f12591l.iterator();
            while (it2.hasNext()) {
                a((f) it2.next(), i3, arrayList, mVar);
            }
            if (i3 == 1 && (rVar instanceof o)) {
                Iterator it3 = ((o) rVar).k.f12591l.iterator();
                while (it3.hasNext()) {
                    a((f) it3.next(), i3, arrayList, mVar);
                }
            }
        }
    }

    public final void b(Y.f fVar) {
        float f10;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        int i3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5;
        ArrayList arrayList = fVar.f5875q0;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = fVar.f5821T;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Y.e eVar = (Y.e) it.next();
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = eVar.f5821T;
            Y.c[] cVarArr = eVar.f5818Q;
            Y.c cVar = eVar.f5813L;
            Y.c cVar2 = eVar.f5811J;
            Y.c cVar3 = eVar.f5812K;
            Y.c cVar4 = eVar.f5810I;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviourArr2[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = constraintWidget$DimensionBehaviourArr2[1];
            if (eVar.f5841h0 == 8) {
                eVar.f5827a = true;
            } else {
                float f11 = eVar.w;
                if (f11 < 1.0f && constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    eVar.f5856r = 2;
                }
                float f12 = eVar.f5862z;
                if (f12 < 1.0f) {
                    f10 = 1.0f;
                    if (constraintWidget$DimensionBehaviour7 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                        eVar.f5857s = 2;
                    }
                } else {
                    f10 = 1.0f;
                }
                if (eVar.f5824X > CropImageView.DEFAULT_ASPECT_RATIO) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour8 && (constraintWidget$DimensionBehaviour7 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour7 == ConstraintWidget$DimensionBehaviour.FIXED)) {
                        eVar.f5856r = 3;
                    } else if (constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour8 && (constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.FIXED)) {
                        eVar.f5857s = 3;
                    } else if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour8 && constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour8) {
                        if (eVar.f5856r == 0) {
                            eVar.f5856r = 3;
                        }
                        if (eVar.f5857s == 0) {
                            eVar.f5857s = 3;
                        }
                    }
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour9 && eVar.f5856r == 1 && (cVar4.f5797f == null || cVar3.f5797f == null)) {
                    constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                }
                if (constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour9 && eVar.f5857s == 1 && (cVar2.f5797f == null || cVar.f5797f == null)) {
                    constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                }
                l lVar = eVar.f5832d;
                lVar.f12607d = constraintWidget$DimensionBehaviour6;
                int i10 = eVar.f5856r;
                lVar.f12605a = i10;
                o oVar = eVar.f5834e;
                oVar.f12607d = constraintWidget$DimensionBehaviour7;
                int i11 = eVar.f5857s;
                oVar.f12605a = i11;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                Iterator it2 = it;
                if ((constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour10 || constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) && (constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour10 || constraintWidget$DimensionBehaviour7 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour7 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT)) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = constraintWidget$DimensionBehaviour7;
                    int iQ = eVar.q();
                    if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour10) {
                        iQ = (fVar.q() - cVar4.f5798g) - cVar3.f5798g;
                        constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.FIXED;
                    }
                    int iK = eVar.k();
                    if (constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour10) {
                        int iK2 = (fVar.k() - cVar2.f5798g) - cVar.f5798g;
                        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.FIXED;
                        i3 = iK2;
                    } else {
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour11;
                        i3 = iK;
                    }
                    f(eVar, constraintWidget$DimensionBehaviour6, iQ, constraintWidget$DimensionBehaviour, i3);
                    eVar.f5832d.f12608e.d(eVar.q());
                    eVar.f5834e.f12608e.d(eVar.k());
                    eVar.f5827a = true;
                } else {
                    if (constraintWidget$DimensionBehaviour6 != constraintWidget$DimensionBehaviour9 || (constraintWidget$DimensionBehaviour7 != (constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) && constraintWidget$DimensionBehaviour7 != ConstraintWidget$DimensionBehaviour.FIXED)) {
                        constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour7;
                    } else if (i10 == 3) {
                        if (constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour5) {
                            f(eVar, constraintWidget$DimensionBehaviour5, 0, constraintWidget$DimensionBehaviour5, 0);
                        }
                        int iK3 = eVar.k();
                        int i12 = (int) ((iK3 * eVar.f5824X) + 0.5f);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour12 = ConstraintWidget$DimensionBehaviour.FIXED;
                        f(eVar, constraintWidget$DimensionBehaviour12, i12, constraintWidget$DimensionBehaviour12, iK3);
                        eVar.f5832d.f12608e.d(eVar.q());
                        eVar.f5834e.f12608e.d(eVar.k());
                        eVar.f5827a = true;
                    } else if (i10 == 1) {
                        f(eVar, constraintWidget$DimensionBehaviour5, 0, constraintWidget$DimensionBehaviour7, 0);
                        eVar.f5832d.f12608e.f12592m = eVar.q();
                    } else {
                        constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour7;
                        if (i10 == 2) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour13 = constraintWidget$DimensionBehaviourArr[0];
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour14 = ConstraintWidget$DimensionBehaviour.FIXED;
                            if (constraintWidget$DimensionBehaviour13 == constraintWidget$DimensionBehaviour14 || constraintWidget$DimensionBehaviour13 == constraintWidget$DimensionBehaviour10) {
                                f(eVar, constraintWidget$DimensionBehaviour14, (int) ((f11 * fVar.q()) + 0.5f), constraintWidget$DimensionBehaviour2, eVar.k());
                                eVar.f5832d.f12608e.d(eVar.q());
                                eVar.f5834e.f12608e.d(eVar.k());
                                eVar.f5827a = true;
                            }
                        } else if (cVarArr[0].f5797f == null || cVarArr[1].f5797f == null) {
                            f(eVar, constraintWidget$DimensionBehaviour5, 0, constraintWidget$DimensionBehaviour2, 0);
                            eVar.f5832d.f12608e.d(eVar.q());
                            eVar.f5834e.f12608e.d(eVar.k());
                            eVar.f5827a = true;
                        }
                    }
                    if (constraintWidget$DimensionBehaviour2 != constraintWidget$DimensionBehaviour9 || (constraintWidget$DimensionBehaviour6 != (constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) && constraintWidget$DimensionBehaviour6 != ConstraintWidget$DimensionBehaviour.FIXED)) {
                        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviour2;
                    } else if (i11 == 3) {
                        if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour4) {
                            f(eVar, constraintWidget$DimensionBehaviour4, 0, constraintWidget$DimensionBehaviour4, 0);
                        }
                        int iQ2 = eVar.q();
                        float f13 = eVar.f5824X;
                        if (eVar.f5825Y == -1) {
                            f13 = f10 / f13;
                        }
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour15 = ConstraintWidget$DimensionBehaviour.FIXED;
                        f(eVar, constraintWidget$DimensionBehaviour15, iQ2, constraintWidget$DimensionBehaviour15, (int) ((iQ2 * f13) + 0.5f));
                        eVar.f5832d.f12608e.d(eVar.q());
                        eVar.f5834e.f12608e.d(eVar.k());
                        eVar.f5827a = true;
                    } else if (i11 == 1) {
                        f(eVar, constraintWidget$DimensionBehaviour6, 0, constraintWidget$DimensionBehaviour4, 0);
                        eVar.f5834e.f12608e.f12592m = eVar.k();
                    } else {
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour16 = constraintWidget$DimensionBehaviour6;
                        if (i11 == 2) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour17 = constraintWidget$DimensionBehaviourArr[1];
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour18 = constraintWidget$DimensionBehaviour2;
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour19 = ConstraintWidget$DimensionBehaviour.FIXED;
                            if (constraintWidget$DimensionBehaviour17 == constraintWidget$DimensionBehaviour19 || constraintWidget$DimensionBehaviour17 == constraintWidget$DimensionBehaviour10) {
                                f(eVar, constraintWidget$DimensionBehaviour16, eVar.q(), constraintWidget$DimensionBehaviour19, (int) ((f12 * fVar.k()) + 0.5f));
                                eVar.f5832d.f12608e.d(eVar.q());
                                eVar.f5834e.f12608e.d(eVar.k());
                                eVar.f5827a = true;
                            } else {
                                constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviour18;
                                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour16;
                            }
                        } else {
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour16;
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour20 = constraintWidget$DimensionBehaviour2;
                            if (cVarArr[2].f5797f == null || cVarArr[3].f5797f == null) {
                                f(eVar, constraintWidget$DimensionBehaviour4, 0, constraintWidget$DimensionBehaviour20, 0);
                                eVar.f5832d.f12608e.d(eVar.q());
                                eVar.f5834e.f12608e.d(eVar.k());
                                eVar.f5827a = true;
                            } else {
                                constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviour20;
                            }
                        }
                    }
                    if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour9 && constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour9) {
                        if (i10 == 1 || i11 == 1) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour21 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            f(eVar, constraintWidget$DimensionBehaviour21, 0, constraintWidget$DimensionBehaviour21, 0);
                            eVar.f5832d.f12608e.f12592m = eVar.q();
                            eVar.f5834e.f12608e.f12592m = eVar.k();
                        } else if (i11 == 2 && i10 == 2) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour22 = constraintWidget$DimensionBehaviourArr[0];
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour23 = ConstraintWidget$DimensionBehaviour.FIXED;
                            if (constraintWidget$DimensionBehaviour22 == constraintWidget$DimensionBehaviour23 && constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour23) {
                                f(eVar, constraintWidget$DimensionBehaviour23, (int) ((f11 * fVar.q()) + 0.5f), constraintWidget$DimensionBehaviour23, (int) ((f12 * fVar.k()) + 0.5f));
                                eVar.f5832d.f12608e.d(eVar.q());
                                eVar.f5834e.f12608e.d(eVar.k());
                                eVar.f5827a = true;
                            }
                        }
                    }
                }
                it = it2;
            }
        }
    }

    public final void c() {
        Y.f fVar = this.f12576a;
        ArrayList arrayList = this.f12582h;
        ArrayList<r> arrayList2 = this.f12579e;
        arrayList2.clear();
        Y.f fVar2 = this.f12578d;
        fVar2.f5832d.f();
        fVar2.f5834e.f();
        arrayList2.add(fVar2.f5832d);
        arrayList2.add(fVar2.f5834e);
        HashSet hashSet = null;
        for (Y.e eVar : fVar2.f5875q0) {
            if (eVar instanceof Y.j) {
                i iVar = new i(eVar);
                eVar.f5832d.f();
                eVar.f5834e.f();
                iVar.f12609f = ((Y.j) eVar).f5939u0;
                arrayList2.add(iVar);
            } else {
                if (eVar.x()) {
                    if (eVar.f5829b == null) {
                        eVar.f5829b = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f5829b);
                } else {
                    arrayList2.add(eVar.f5832d);
                }
                if (eVar.y()) {
                    if (eVar.c == null) {
                        eVar.c = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.c);
                } else {
                    arrayList2.add(eVar.f5834e);
                }
                if (eVar instanceof Y.k) {
                    arrayList2.add(new j(eVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((r) it.next()).f();
        }
        for (r rVar : arrayList2) {
            if (rVar.f12606b != fVar2) {
                rVar.d();
            }
        }
        arrayList.clear();
        e(fVar.f5832d, 0, arrayList);
        e(fVar.f5834e, 1, arrayList);
        this.f12577b = false;
    }

    public final int d(Y.f fVar, int i3) {
        ArrayList arrayList;
        int i10;
        long j;
        float f10;
        long j2;
        ArrayList arrayList2 = this.f12582h;
        int size = arrayList2.size();
        long j3 = 0;
        int i11 = 0;
        long jMax = 0;
        while (i11 < size) {
            r rVar = ((m) arrayList2.get(i11)).f12595a;
            if (!(rVar instanceof c) ? !(i3 != 0 ? (rVar instanceof o) : (rVar instanceof l)) : ((c) rVar).f12609f != i3) {
                f fVar2 = (i3 == 0 ? fVar.f5832d : fVar.f5834e).f12611h;
                f fVar3 = (i3 == 0 ? fVar.f5832d : fVar.f5834e).f12612i;
                f fVar4 = rVar.f12611h;
                f fVar5 = rVar.f12612i;
                boolean zContains = fVar4.f12591l.contains(fVar2);
                boolean zContains2 = fVar5.f12591l.contains(fVar3);
                long j9 = rVar.j();
                if (zContains && zContains2) {
                    long jB = m.b(fVar4, j3);
                    long jA = m.a(fVar5, j3);
                    long j10 = jB - j9;
                    int i12 = fVar5.f12587f;
                    arrayList = arrayList2;
                    i10 = size;
                    if (j10 >= (-i12)) {
                        j10 += (long) i12;
                    }
                    long j11 = fVar4.f12587f;
                    long j12 = ((-jA) - j9) - j11;
                    if (j12 >= j11) {
                        j12 -= j11;
                    }
                    Y.e eVar = rVar.f12606b;
                    if (i3 == 0) {
                        f10 = eVar.f5835e0;
                    } else if (i3 == 1) {
                        f10 = eVar.f5837f0;
                    } else {
                        eVar.getClass();
                        f10 = -1.0f;
                    }
                    if (f10 > CropImageView.DEFAULT_ASPECT_RATIO) {
                        j2 = (long) ((j10 / (1.0f - f10)) + (j12 / f10));
                    } else {
                        j2 = 0;
                    }
                    float f11 = j2;
                    j = (((long) fVar4.f12587f) + ((((long) ((f11 * f10) + 0.5f)) + j9) + ((long) d1.a(1.0f, f10, f11, 0.5f)))) - ((long) fVar5.f12587f);
                } else {
                    arrayList = arrayList2;
                    i10 = size;
                    if (zContains) {
                        j = Math.max(m.b(fVar4, fVar4.f12587f), ((long) fVar4.f12587f) + j9);
                    } else if (zContains2) {
                        j = Math.max(-m.a(fVar5, fVar5.f12587f), ((long) (-fVar5.f12587f)) + j9);
                    } else {
                        j = (rVar.j() + ((long) fVar4.f12587f)) - ((long) fVar5.f12587f);
                    }
                }
            } else {
                arrayList = arrayList2;
                i10 = size;
                j = j3;
            }
            jMax = Math.max(jMax, j);
            i11++;
            arrayList2 = arrayList;
            size = i10;
            j3 = 0;
        }
        return (int) jMax;
    }

    public final void e(r rVar, int i3, ArrayList arrayList) {
        f fVar = rVar.f12611h;
        f fVar2 = rVar.f12612i;
        for (d dVar : fVar.k) {
            if (dVar instanceof f) {
                a((f) dVar, i3, arrayList, null);
            } else if (dVar instanceof r) {
                a(((r) dVar).f12611h, i3, arrayList, null);
            }
        }
        for (d dVar2 : fVar2.k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i3, arrayList, null);
            } else if (dVar2 instanceof r) {
                a(((r) dVar2).f12612i, i3, arrayList, null);
            }
        }
        if (i3 == 1) {
            for (d dVar3 : ((o) rVar).k.k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i3, arrayList, null);
                }
            }
        }
    }

    public final void f(Y.e eVar, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, int i3, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, int i10) {
        b bVar = this.f12581g;
        bVar.f12567a = constraintWidget$DimensionBehaviour;
        bVar.f12568b = constraintWidget$DimensionBehaviour2;
        bVar.c = i3;
        bVar.f12569d = i10;
        this.f12580f.b(eVar, bVar);
        eVar.O(bVar.f12570e);
        eVar.L(bVar.f12571f);
        eVar.f5806E = bVar.f12573h;
        eVar.I(bVar.f12572g);
    }

    public final void g() {
        a aVar;
        for (Y.e eVar : this.f12576a.f5875q0) {
            if (!eVar.f5827a) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.f5821T;
                boolean z10 = false;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
                int i3 = eVar.f5856r;
                int i10 = eVar.f5857s;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                boolean z11 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3 || (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && i3 == 1);
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 || (constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && i10 == 1)) {
                    z10 = true;
                }
                g gVar = eVar.f5832d.f12608e;
                boolean z12 = gVar.j;
                g gVar2 = eVar.f5834e.f12608e;
                boolean z13 = gVar2.j;
                if (z12 && z13) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.FIXED;
                    f(eVar, constraintWidget$DimensionBehaviour4, gVar.f12588g, constraintWidget$DimensionBehaviour4, gVar2.f12588g);
                    eVar.f5827a = true;
                } else if (z12 && z10) {
                    f(eVar, ConstraintWidget$DimensionBehaviour.FIXED, gVar.f12588g, constraintWidget$DimensionBehaviour3, gVar2.f12588g);
                    if (constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                        eVar.f5834e.f12608e.f12592m = eVar.k();
                    } else {
                        eVar.f5834e.f12608e.d(eVar.k());
                        eVar.f5827a = true;
                    }
                } else if (z13 && z11) {
                    f(eVar, constraintWidget$DimensionBehaviour3, gVar.f12588g, ConstraintWidget$DimensionBehaviour.FIXED, gVar2.f12588g);
                    if (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                        eVar.f5832d.f12608e.f12592m = eVar.q();
                    } else {
                        eVar.f5832d.f12608e.d(eVar.q());
                        eVar.f5827a = true;
                    }
                }
                if (eVar.f5827a && (aVar = eVar.f5834e.f12598l) != null) {
                    aVar.d(eVar.f5830b0);
                }
            }
        }
    }
}
