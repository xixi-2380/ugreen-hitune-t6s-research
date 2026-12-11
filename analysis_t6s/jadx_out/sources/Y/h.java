package Y;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends k {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f5900A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.b f5901B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public p001a0.f f5902C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f5903D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f5904E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f5905F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public int f5906G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public int f5907H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public int f5908I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public float f5909J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public float f5910K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public float f5911L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public float f5912M0;
    public float N0;
    public float O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public int f5913P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public int f5914Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public int f5915R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public int f5916S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public int f5917T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public int f5918U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f5919V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public ArrayList f5920W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public e[] f5921X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public e[] f5922Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public int[] f5923Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public e[] f5924a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public int f5925b1;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f5926s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f5927t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f5928u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f5929v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f5930w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f5931x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f5932y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f5933z0;

    @Override // Y.k
    public final void S() {
        for (int i3 = 0; i3 < this.f5942r0; i3++) {
            e eVar = this.f5941q0[i3];
            if (eVar != null) {
                eVar.f5807F = true;
            }
        }
    }

    public final int T(e eVar, int i3) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.f5821T;
        if (constraintWidget$DimensionBehaviourArr[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            int i10 = eVar.f5857s;
            if (i10 == 0) {
                return 0;
            }
            if (i10 == 2) {
                int i11 = (int) (eVar.f5862z * i3);
                if (i11 != eVar.k()) {
                    eVar.f5838g = true;
                    V(eVar, constraintWidget$DimensionBehaviourArr[0], eVar.q(), ConstraintWidget$DimensionBehaviour.FIXED, i11);
                }
                return i11;
            }
            eVar2 = eVar;
            if (i10 == 1) {
                return eVar2.k();
            }
            if (i10 == 3) {
                return (int) ((eVar2.q() * eVar2.f5824X) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.k();
    }

    public final int U(e eVar, int i3) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.f5821T;
        if (constraintWidget$DimensionBehaviourArr[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            int i10 = eVar.f5856r;
            if (i10 == 0) {
                return 0;
            }
            if (i10 == 2) {
                int i11 = (int) (eVar.w * i3);
                if (i11 != eVar.q()) {
                    eVar.f5838g = true;
                    V(eVar, ConstraintWidget$DimensionBehaviour.FIXED, i11, constraintWidget$DimensionBehaviourArr[1], eVar.k());
                }
                return i11;
            }
            eVar2 = eVar;
            if (i10 == 1) {
                return eVar2.q();
            }
            if (i10 == 3) {
                return (int) ((eVar2.k() * eVar2.f5824X) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.q();
    }

    public final void V(e eVar, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, int i3, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, int i10) {
        p001a0.f fVar;
        e eVar2;
        androidx.constraintlayout.core.widgets.analyzer.b bVar = this.f5901B0;
        while (true) {
            fVar = this.f5902C0;
            if (fVar != null || (eVar2 = this.f5822U) == null) {
                break;
            } else {
                this.f5902C0 = ((f) eVar2).f5879u0;
            }
        }
        bVar.f12567a = constraintWidget$DimensionBehaviour;
        bVar.f12568b = constraintWidget$DimensionBehaviour2;
        bVar.c = i3;
        bVar.f12569d = i10;
        fVar.b(eVar, bVar);
        eVar.O(bVar.f12570e);
        eVar.L(bVar.f12571f);
        eVar.f5806E = bVar.f12573h;
        eVar.I(bVar.f12572g);
    }

    @Override // Y.e
    public final void b(W.c cVar, boolean z10) {
        e eVar;
        float f10;
        int i3;
        ArrayList arrayList = this.f5920W0;
        super.b(cVar, z10);
        e eVar2 = this.f5822U;
        boolean z11 = eVar2 != null && ((f) eVar2).f5880v0;
        int i10 = this.f5917T0;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    ((g) arrayList.get(i11)).b(i11, z11, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 != 2) {
                if (i10 == 3) {
                    int size2 = arrayList.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        ((g) arrayList.get(i12)).b(i12, z11, i12 == size2 + (-1));
                        i12++;
                    }
                }
            } else if (this.f5923Z0 != null && this.f5922Y0 != null && this.f5921X0 != null) {
                for (int i13 = 0; i13 < this.f5925b1; i13++) {
                    this.f5924a1[i13].D();
                }
                int[] iArr = this.f5923Z0;
                int i14 = iArr[0];
                int i15 = iArr[1];
                float f11 = this.f5909J0;
                e eVar3 = null;
                int i16 = 0;
                while (i16 < i14) {
                    if (z11) {
                        i3 = (i14 - i16) - 1;
                        f10 = 1.0f - this.f5909J0;
                    } else {
                        f10 = f11;
                        i3 = i16;
                    }
                    e eVar4 = this.f5922Y0[i3];
                    if (eVar4 != null) {
                        c cVar2 = eVar4.f5810I;
                        if (eVar4.f5841h0 != 8) {
                            if (i16 == 0) {
                                eVar4.e(cVar2, this.f5810I, this.f5930w0);
                                eVar4.f5844j0 = this.f5903D0;
                                eVar4.f5835e0 = f10;
                            }
                            if (i16 == i14 - 1) {
                                eVar4.e(eVar4.f5812K, this.f5812K, this.f5931x0);
                            }
                            if (i16 > 0 && eVar3 != null) {
                                c cVar3 = eVar3.f5812K;
                                eVar4.e(cVar2, cVar3, this.f5913P0);
                                eVar3.e(cVar3, cVar2, 0);
                            }
                            eVar3 = eVar4;
                        }
                    }
                    i16++;
                    f11 = f10;
                }
                for (int i17 = 0; i17 < i15; i17++) {
                    e eVar5 = this.f5921X0[i17];
                    if (eVar5 != null) {
                        c cVar4 = eVar5.f5811J;
                        if (eVar5.f5841h0 != 8) {
                            if (i17 == 0) {
                                eVar5.e(cVar4, this.f5811J, this.f5926s0);
                                eVar5.k0 = this.f5904E0;
                                eVar5.f5837f0 = this.f5910K0;
                            }
                            if (i17 == i15 - 1) {
                                eVar5.e(eVar5.f5813L, this.f5813L, this.f5927t0);
                            }
                            if (i17 > 0 && eVar3 != null) {
                                c cVar5 = eVar3.f5813L;
                                eVar5.e(cVar4, cVar5, this.f5914Q0);
                                eVar3.e(cVar5, cVar4, 0);
                            }
                            eVar3 = eVar5;
                        }
                    }
                }
                for (int i18 = 0; i18 < i14; i18++) {
                    for (int i19 = 0; i19 < i15; i19++) {
                        int i20 = (i19 * i14) + i18;
                        if (this.f5919V0 == 1) {
                            i20 = (i18 * i15) + i19;
                        }
                        e[] eVarArr = this.f5924a1;
                        if (i20 < eVarArr.length && (eVar = eVarArr[i20]) != null && eVar.f5841h0 != 8) {
                            e eVar6 = this.f5922Y0[i18];
                            e eVar7 = this.f5921X0[i19];
                            if (eVar != eVar6) {
                                eVar.e(eVar.f5810I, eVar6.f5810I, 0);
                                eVar.e(eVar.f5812K, eVar6.f5812K, 0);
                            }
                            if (eVar != eVar7) {
                                eVar.e(eVar.f5811J, eVar7.f5811J, 0);
                                eVar.e(eVar.f5813L, eVar7.f5813L, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((g) arrayList.get(0)).b(0, z11, true);
        }
        this.f5932y0 = false;
    }
}
