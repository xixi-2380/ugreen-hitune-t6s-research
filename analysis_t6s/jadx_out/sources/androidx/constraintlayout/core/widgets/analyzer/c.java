package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import com.google.android.exoplayer2.AbstractC1141j;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends r {
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12575l;

    public c(Y.e eVar, int i3) {
        Y.e eVar2;
        super(eVar);
        ArrayList<r> arrayList = new ArrayList();
        this.k = arrayList;
        this.f12609f = i3;
        Y.e eVar3 = this.f12606b;
        Y.e eVarM = eVar3.m(i3);
        while (true) {
            eVar2 = eVar3;
            eVar3 = eVarM;
            if (eVar3 == null) {
                break;
            } else {
                eVarM = eVar3.m(this.f12609f);
            }
        }
        this.f12606b = eVar2;
        int i10 = this.f12609f;
        arrayList.add(i10 == 0 ? eVar2.f5832d : i10 == 1 ? eVar2.f5834e : null);
        Y.e eVarL = eVar2.l(this.f12609f);
        while (eVarL != null) {
            int i11 = this.f12609f;
            arrayList.add(i11 == 0 ? eVarL.f5832d : i11 == 1 ? eVarL.f5834e : null);
            eVarL = eVarL.l(this.f12609f);
        }
        for (r rVar : arrayList) {
            int i12 = this.f12609f;
            if (i12 == 0) {
                rVar.f12606b.f5829b = this;
            } else if (i12 == 1) {
                rVar.f12606b.c = this;
            }
        }
        if (this.f12609f == 0 && ((Y.f) this.f12606b.f5822U).f5880v0 && arrayList.size() > 1) {
            this.f12606b = ((r) AbstractC1141j.k(1, arrayList)).f12606b;
        }
        this.f12575l = this.f12609f == 0 ? this.f12606b.f5844j0 : this.f12606b.k0;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x00ea A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e2 A[ADDED_TO_REGION] */
    @Override // androidx.constraintlayout.core.widgets.analyzer.d
    public final void a(d dVar) {
        int i3;
        int i10;
        boolean z10;
        float f10;
        float f11;
        int i11;
        int i12;
        int i13;
        int i14;
        float f12;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        float f13;
        f fVar = this.f12611h;
        if (fVar.j) {
            f fVar2 = this.f12612i;
            if (fVar2.j) {
                Y.e eVar = this.f12606b.f5822U;
                boolean z11 = eVar instanceof Y.f ? ((Y.f) eVar).f5880v0 : false;
                int i20 = fVar2.f12588g - fVar.f12588g;
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i21 = 0;
                while (true) {
                    i3 = -1;
                    i10 = 8;
                    if (i21 >= size) {
                        i21 = -1;
                        break;
                    } else if (((r) arrayList.get(i21)).f12606b.f5841h0 != 8) {
                        break;
                    } else {
                        i21++;
                    }
                }
                int i22 = size - 1;
                for (int i23 = i22; i23 >= 0; i23--) {
                    if (((r) arrayList.get(i23)).f12606b.f5841h0 != 8) {
                        i3 = i23;
                        break;
                    }
                }
                int i24 = 0;
                while (true) {
                    if (i24 >= 2) {
                        z10 = z11;
                        f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                        f11 = 0.0f;
                        i11 = 0;
                        i12 = 0;
                        i13 = 0;
                        break;
                    }
                    f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                    i12 = 0;
                    int i25 = 0;
                    int i26 = 0;
                    int i27 = 0;
                    f11 = CropImageView.DEFAULT_ASPECT_RATIO;
                    while (i25 < size) {
                        r rVar = (r) arrayList.get(i25);
                        Y.e eVar2 = rVar.f12606b;
                        boolean z12 = z11;
                        if (eVar2.f5841h0 != i10) {
                            i27++;
                            if (i25 > 0 && i25 >= i21) {
                                i12 += rVar.f12611h.f12587f;
                            }
                            g gVar = rVar.f12608e;
                            int i28 = gVar.f12588g;
                            int i29 = i12;
                            boolean z13 = rVar.f12607d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                            if (z13) {
                                int i30 = this.f12609f;
                                if (i30 == 0 && !eVar2.f5832d.f12608e.j) {
                                    return;
                                }
                                if (i30 == 1 && !eVar2.f5834e.f12608e.j) {
                                    return;
                                }
                            } else {
                                if (rVar.f12605a == 1 && i24 == 0) {
                                    i19 = gVar.f12592m;
                                    i26++;
                                } else {
                                    if (gVar.j) {
                                        i19 = i28;
                                    }
                                    if (z13) {
                                        i12 = i29 + i19;
                                    } else {
                                        i26++;
                                        f13 = eVar2.f5846l0[this.f12609f];
                                        if (f13 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                                            f11 += f13;
                                        }
                                        i12 = i29;
                                    }
                                    if (i25 >= i22 && i25 < i3) {
                                        i12 += -rVar.f12612i.f12587f;
                                    }
                                }
                                z13 = true;
                                if (z13) {
                                    i26++;
                                    f13 = eVar2.f5846l0[this.f12609f];
                                    if (f13 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                                        f11 += f13;
                                    }
                                    i12 = i29;
                                } else {
                                    i12 = i29 + i19;
                                }
                                if (i25 >= i22) {
                                }
                            }
                            i19 = i28;
                            if (z13) {
                                i26++;
                                f13 = eVar2.f5846l0[this.f12609f];
                                if (f13 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                                    f11 += f13;
                                }
                                i12 = i29;
                            } else {
                                i12 = i29 + i19;
                            }
                            if (i25 >= i22) {
                            }
                        }
                        i25++;
                        z11 = z12;
                        i10 = 8;
                    }
                    z10 = z11;
                    if (i12 < i20 || i26 == 0) {
                        i11 = i26;
                        i13 = i27;
                        break;
                    } else {
                        i24++;
                        z11 = z10;
                        i10 = 8;
                    }
                }
                int i31 = fVar.f12588g;
                if (z10) {
                    i31 = fVar2.f12588g;
                }
                float f14 = 0.5f;
                if (i12 > i20) {
                    i31 = z10 ? i31 + ((int) (((i12 - i20) / 2.0f) + 0.5f)) : i31 - ((int) (((i12 - i20) / 2.0f) + 0.5f));
                }
                if (i11 > 0) {
                    float f15 = i20 - i12;
                    int i32 = (int) ((f15 / i11) + 0.5f);
                    int i33 = 0;
                    int i34 = 0;
                    while (i33 < size) {
                        float f16 = f14;
                        r rVar2 = (r) arrayList.get(i33);
                        int i35 = i31;
                        Y.e eVar3 = rVar2.f12606b;
                        int i36 = i11;
                        g gVar2 = rVar2.f12608e;
                        int i37 = i12;
                        float f17 = f15;
                        if (eVar3.f5841h0 != 8 && rVar2.f12607d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && !gVar2.j) {
                            int i38 = f11 > f10 ? (int) (((eVar3.f5846l0[this.f12609f] * f17) / f11) + f16) : i32;
                            if (this.f12609f == 0) {
                                i17 = eVar3.f5860v;
                                i18 = eVar3.f5859u;
                            } else {
                                i17 = eVar3.f5861y;
                                i18 = eVar3.x;
                            }
                            int iMax = Math.max(i18, rVar2.f12605a == 1 ? Math.min(i38, gVar2.f12592m) : i38);
                            if (i17 > 0) {
                                iMax = Math.min(i17, iMax);
                            }
                            if (iMax != i38) {
                                i34++;
                                i38 = iMax;
                            }
                            gVar2.d(i38);
                        }
                        i33++;
                        i31 = i35;
                        f14 = f16;
                        i11 = i36;
                        i12 = i37;
                        f15 = f17;
                        i32 = i32;
                    }
                    i14 = i31;
                    f12 = f14;
                    int i39 = i11;
                    int i40 = i12;
                    if (i34 > 0) {
                        i11 = i39 - i34;
                        i12 = 0;
                        for (int i41 = 0; i41 < size; i41++) {
                            r rVar3 = (r) arrayList.get(i41);
                            if (rVar3.f12606b.f5841h0 != 8) {
                                if (i41 > 0 && i41 >= i21) {
                                    i12 += rVar3.f12611h.f12587f;
                                }
                                i12 += rVar3.f12608e.f12588g;
                                if (i41 < i22 && i41 < i3) {
                                    i12 += -rVar3.f12612i.f12587f;
                                }
                            }
                        }
                    } else {
                        i11 = i39;
                        i12 = i40;
                    }
                    i16 = 2;
                    if (this.f12575l == 2 && i34 == 0) {
                        i15 = 0;
                        this.f12575l = 0;
                    } else {
                        i15 = 0;
                    }
                } else {
                    i14 = i31;
                    f12 = 0.5f;
                    i15 = 0;
                    i16 = 2;
                }
                if (i12 > i20) {
                    this.f12575l = i16;
                }
                if (i13 > 0 && i11 == 0 && i21 == i3) {
                    this.f12575l = i16;
                }
                int i42 = this.f12575l;
                if (i42 == 1) {
                    int i43 = i13 > 1 ? (i20 - i12) / (i13 - 1) : i13 == 1 ? (i20 - i12) / 2 : i15;
                    if (i11 > 0) {
                        i43 = i15;
                    }
                    int i44 = i14;
                    for (int i45 = i15; i45 < size; i45++) {
                        r rVar4 = (r) arrayList.get(z10 ? size - (i45 + 1) : i45);
                        Y.e eVar4 = rVar4.f12606b;
                        f fVar3 = rVar4.f12612i;
                        f fVar4 = rVar4.f12611h;
                        if (eVar4.f5841h0 == 8) {
                            fVar4.d(i44);
                            fVar3.d(i44);
                        } else {
                            if (i45 > 0) {
                                i44 = z10 ? i44 - i43 : i44 + i43;
                            }
                            if (i45 > 0 && i45 >= i21) {
                                i44 = z10 ? i44 - fVar4.f12587f : i44 + fVar4.f12587f;
                            }
                            if (z10) {
                                fVar3.d(i44);
                            } else {
                                fVar4.d(i44);
                            }
                            g gVar3 = rVar4.f12608e;
                            int i46 = gVar3.f12588g;
                            if (rVar4.f12607d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && rVar4.f12605a == 1) {
                                i46 = gVar3.f12592m;
                            }
                            i44 = z10 ? i44 - i46 : i44 + i46;
                            if (z10) {
                                fVar4.d(i44);
                            } else {
                                fVar3.d(i44);
                            }
                            rVar4.f12610g = true;
                            if (i45 < i22 && i45 < i3) {
                                i44 = z10 ? i44 - (-fVar3.f12587f) : i44 + (-fVar3.f12587f);
                            }
                        }
                    }
                    return;
                }
                if (i42 == 0) {
                    int i47 = (i20 - i12) / (i13 + 1);
                    if (i11 > 0) {
                        i47 = i15;
                    }
                    int i48 = i14;
                    for (int i49 = i15; i49 < size; i49++) {
                        r rVar5 = (r) arrayList.get(z10 ? size - (i49 + 1) : i49);
                        Y.e eVar5 = rVar5.f12606b;
                        f fVar5 = rVar5.f12612i;
                        f fVar6 = rVar5.f12611h;
                        if (eVar5.f5841h0 == 8) {
                            fVar6.d(i48);
                            fVar5.d(i48);
                        } else {
                            int i50 = z10 ? i48 - i47 : i48 + i47;
                            if (i49 > 0 && i49 >= i21) {
                                i50 = z10 ? i50 - fVar6.f12587f : i50 + fVar6.f12587f;
                            }
                            if (z10) {
                                fVar5.d(i50);
                            } else {
                                fVar6.d(i50);
                            }
                            g gVar4 = rVar5.f12608e;
                            int iMin = gVar4.f12588g;
                            if (rVar5.f12607d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && rVar5.f12605a == 1) {
                                iMin = Math.min(iMin, gVar4.f12592m);
                            }
                            i48 = z10 ? i50 - iMin : i50 + iMin;
                            if (z10) {
                                fVar6.d(i48);
                            } else {
                                fVar5.d(i48);
                            }
                            if (i49 < i22 && i49 < i3) {
                                i48 = z10 ? i48 - (-fVar5.f12587f) : i48 + (-fVar5.f12587f);
                            }
                        }
                    }
                    return;
                }
                if (i42 == 2) {
                    float f18 = this.f12609f == 0 ? this.f12606b.f5835e0 : this.f12606b.f5837f0;
                    if (z10) {
                        f18 = 1.0f - f18;
                    }
                    int i51 = (int) (((i20 - i12) * f18) + f12);
                    if (i51 < 0 || i11 > 0) {
                        i51 = i15;
                    }
                    int i52 = z10 ? i14 - i51 : i14 + i51;
                    for (int i53 = i15; i53 < size; i53++) {
                        r rVar6 = (r) arrayList.get(z10 ? size - (i53 + 1) : i53);
                        Y.e eVar6 = rVar6.f12606b;
                        f fVar7 = rVar6.f12612i;
                        f fVar8 = rVar6.f12611h;
                        if (eVar6.f5841h0 == 8) {
                            fVar8.d(i52);
                            fVar7.d(i52);
                        } else {
                            if (i53 > 0 && i53 >= i21) {
                                i52 = z10 ? i52 - fVar8.f12587f : i52 + fVar8.f12587f;
                            }
                            if (z10) {
                                fVar7.d(i52);
                            } else {
                                fVar8.d(i52);
                            }
                            g gVar5 = rVar6.f12608e;
                            int i54 = gVar5.f12588g;
                            if (rVar6.f12607d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && rVar6.f12605a == 1) {
                                i54 = gVar5.f12592m;
                            }
                            i52 = z10 ? i52 - i54 : i52 + i54;
                            if (z10) {
                                fVar8.d(i52);
                            } else {
                                fVar7.d(i52);
                            }
                            if (i53 < i22 && i53 < i3) {
                                i52 = z10 ? i52 - (-fVar7.f12587f) : i52 + (-fVar7.f12587f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void d() {
        ArrayList arrayList = this.k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((r) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        Y.e eVar = ((r) arrayList.get(0)).f12606b;
        Y.e eVar2 = ((r) arrayList.get(size - 1)).f12606b;
        int i3 = this.f12609f;
        f fVar = this.f12612i;
        f fVar2 = this.f12611h;
        if (i3 == 0) {
            Y.c cVar = eVar.f5810I;
            Y.c cVar2 = eVar2.f5812K;
            f fVarI = r.i(cVar, 0);
            int iE = cVar.e();
            Y.e eVarM = m();
            if (eVarM != null) {
                iE = eVarM.f5810I.e();
            }
            if (fVarI != null) {
                r.b(fVar2, fVarI, iE);
            }
            f fVarI2 = r.i(cVar2, 0);
            int iE2 = cVar2.e();
            Y.e eVarN = n();
            if (eVarN != null) {
                iE2 = eVarN.f5812K.e();
            }
            if (fVarI2 != null) {
                r.b(fVar, fVarI2, -iE2);
            }
        } else {
            Y.c cVar3 = eVar.f5811J;
            Y.c cVar4 = eVar2.f5813L;
            f fVarI3 = r.i(cVar3, 1);
            int iE3 = cVar3.e();
            Y.e eVarM2 = m();
            if (eVarM2 != null) {
                iE3 = eVarM2.f5811J.e();
            }
            if (fVarI3 != null) {
                r.b(fVar2, fVarI3, iE3);
            }
            f fVarI4 = r.i(cVar4, 1);
            int iE4 = cVar4.e();
            Y.e eVarN2 = n();
            if (eVarN2 != null) {
                iE4 = eVarN2.f5813L.e();
            }
            if (fVarI4 != null) {
                r.b(fVar, fVarI4, -iE4);
            }
        }
        fVar2.f12583a = this;
        fVar.f12583a = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void e() {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((r) arrayList.get(i3)).e();
            i3++;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void f() {
        this.c = null;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((r) it.next()).f();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i3 = 0; i3 < size; i3++) {
            r rVar = (r) arrayList.get(i3);
            j = ((long) rVar.f12612i.f12587f) + rVar.j() + j + ((long) rVar.f12611h.f12587f);
        }
        return j;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!((r) arrayList.get(i3)).k()) {
                return false;
            }
        }
        return true;
    }

    public final Y.e m() {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i3 >= arrayList.size()) {
                return null;
            }
            Y.e eVar = ((r) arrayList.get(i3)).f12606b;
            if (eVar.f5841h0 != 8) {
                return eVar;
            }
            i3++;
        }
    }

    public final Y.e n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Y.e eVar = ((r) arrayList.get(size)).f12606b;
            if (eVar.f5841h0 != 8) {
                return eVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.f12609f == 0 ? "horizontal : " : "vertical : ");
        for (r rVar : this.k) {
            sb2.append("<");
            sb2.append(rVar);
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
