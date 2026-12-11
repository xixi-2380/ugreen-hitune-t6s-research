package Y;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean[] f5943a = new boolean[3];

    /* JADX WARN: Code duplicated, block: B:188:0x029b  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:207:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:209:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:211:0x0313  */
    /* JADX WARN: Code duplicated, block: B:233:0x0380  */
    /* JADX WARN: Code duplicated, block: B:235:0x039c  */
    /* JADX WARN: Code duplicated, block: B:237:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:241:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:252:0x0435  */
    /* JADX WARN: Code duplicated, block: B:406:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:409:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:410:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:413:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:414:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:416:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:418:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:421:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:423:0x06d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:433:0x06f0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:74:0x0117  */
    public static void a(f fVar, W.c cVar, ArrayList arrayList, int i3) {
        int i10;
        b[] bVarArr;
        int i11;
        int i12;
        c[] cVarArr;
        float f10;
        boolean z10;
        boolean z11;
        boolean z12;
        int i13;
        e eVar;
        W.c cVar2;
        W.e eVar2;
        c cVar3;
        W.e eVar3;
        int i14;
        c cVar4;
        W.e eVar4;
        e eVar5;
        int i15;
        c[] cVarArr2;
        int i16;
        c cVar5;
        c cVar6;
        W.e eVar6;
        c cVar7;
        W.e eVar7;
        int size;
        ArrayList arrayList2;
        float f11;
        W.e eVar8;
        W.e eVar9;
        W.e eVar10;
        W.e eVar11;
        W.b bVarL;
        float f12;
        c cVar8;
        e eVar12;
        int i17;
        int i18;
        int i19;
        e eVar13;
        float f13;
        f fVar2 = fVar;
        if (i3 == 0) {
            i10 = fVar2.f5884z0;
            bVarArr = fVar2.f5865C0;
            i11 = 0;
        } else {
            i10 = fVar2.f5863A0;
            bVarArr = fVar2.f5864B0;
            i11 = 2;
        }
        int i20 = i10;
        b[] bVarArr2 = bVarArr;
        int i21 = 0;
        while (i21 < i20) {
            b bVar = bVarArr2[i21];
            boolean z13 = bVar.f5792q;
            e eVar14 = bVar.f5779a;
            c[] cVarArr3 = eVar14.f5818Q;
            int i22 = 8;
            if (z13) {
                i12 = i21;
                cVarArr = cVarArr3;
                f10 = CropImageView.DEFAULT_ASPECT_RATIO;
            } else {
                int i23 = bVar.f5787l;
                int i24 = i23 * 2;
                e eVar15 = eVar14;
                e eVar16 = eVar15;
                boolean z14 = false;
                f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                while (!z14) {
                    bVar.f5786i++;
                    e[] eVarArr = eVar15.f5850n0;
                    c[] cVarArr4 = eVar15.f5818Q;
                    eVarArr[i23] = null;
                    eVar15.f5848m0[i23] = null;
                    if (eVar15.f5841h0 != i22) {
                        eVar15.j(i23);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                        cVarArr4[i24].e();
                        int i25 = i24 + 1;
                        cVarArr4[i25].e();
                        cVarArr4[i24].e();
                        cVarArr4[i25].e();
                        if (bVar.f5780b == null) {
                            bVar.f5780b = eVar15;
                        }
                        bVar.f5781d = eVar15;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = eVar15.f5821T[i23];
                        if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                            i18 = i21;
                            int i26 = eVar15.f5858t[i23];
                            i19 = i23;
                            if (i26 == 0 || i26 == 3 || i26 == 2) {
                                bVar.j++;
                                float f14 = eVar15.f5846l0[i19];
                                if (f14 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                    f13 = f14;
                                    bVar.k += f13;
                                } else {
                                    f13 = f14;
                                }
                                if (eVar15.f5841h0 != 8 && constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour && (i26 == 0 || i26 == 3)) {
                                    if (f13 < CropImageView.DEFAULT_ASPECT_RATIO) {
                                        bVar.f5789n = true;
                                    } else {
                                        bVar.f5790o = true;
                                    }
                                    if (bVar.f5785h == null) {
                                        bVar.f5785h = new ArrayList();
                                    }
                                    bVar.f5785h.add(eVar15);
                                }
                                if (bVar.f5783f == null) {
                                    bVar.f5783f = eVar15;
                                }
                                e eVar17 = bVar.f5784g;
                                if (eVar17 != null) {
                                    eVar17.f5848m0[i19] = eVar15;
                                }
                                bVar.f5784g = eVar15;
                            }
                            if (i19 == 0) {
                                if (eVar15.f5856r == 0 && eVar15.f5859u == 0) {
                                    int i27 = eVar15.f5860v;
                                }
                            } else if (eVar15.f5857s == 0 && eVar15.x == 0) {
                                int i28 = eVar15.f5861y;
                            }
                        } else {
                            i18 = i21;
                            i19 = i23;
                            cVarArr3 = cVarArr3;
                        }
                    } else {
                        i18 = i21;
                        i19 = i23;
                        cVarArr3 = cVarArr3;
                    }
                    if (eVar16 != eVar15) {
                        eVar16.f5850n0[i19] = eVar15;
                    }
                    c cVar9 = cVarArr4[i24 + 1].f5797f;
                    if (cVar9 != null) {
                        eVar13 = cVar9.f5795d;
                        c cVar10 = eVar13.f5818Q[i24].f5797f;
                        if (cVar10 == null || cVar10.f5795d != eVar15) {
                            eVar13 = null;
                        }
                    } else {
                        eVar13 = null;
                    }
                    if (eVar13 == null) {
                        eVar13 = eVar15;
                        z14 = true;
                    }
                    eVar16 = eVar15;
                    i23 = i19;
                    cVarArr3 = cVarArr3;
                    i22 = 8;
                    eVar15 = eVar13;
                    i21 = i18;
                }
                i12 = i21;
                int i29 = i23;
                cVarArr = cVarArr3;
                e eVar18 = bVar.f5780b;
                if (eVar18 != null) {
                    eVar18.f5818Q[i24].e();
                }
                e eVar19 = bVar.f5781d;
                if (eVar19 != null) {
                    eVar19.f5818Q[i24 + 1].e();
                }
                bVar.c = eVar15;
                if (i29 == 0 && bVar.f5788m) {
                    bVar.f5782e = eVar15;
                } else {
                    bVar.f5782e = eVar14;
                }
                bVar.f5791p = bVar.f5790o && bVar.f5789n;
            }
            bVar.f5792q = true;
            if (arrayList == 0 || arrayList.contains(eVar14)) {
                e eVar20 = bVar.c;
                e eVar21 = bVar.f5780b;
                e eVar22 = bVar.f5781d;
                e eVar23 = bVar.f5782e;
                float f15 = bVar.k;
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = fVar2.f5821T;
                c[] cVarArr5 = fVar2.f5818Q;
                boolean z15 = constraintWidget$DimensionBehaviourArr[i3] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (i3 == 0) {
                    int i30 = eVar23.f5844j0;
                    boolean z16 = i30 == 0;
                    z10 = i30 == 1;
                    z11 = i30 == 2;
                    z12 = z16;
                } else {
                    int i31 = eVar23.k0;
                    boolean z17 = i31 == 0;
                    z10 = i31 == 1;
                    z11 = i31 == 2;
                    z12 = z17;
                }
                boolean z18 = false;
                while (!z18) {
                    c[] cVarArr6 = eVar14.f5818Q;
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = eVar14.f5821T;
                    c cVar11 = cVarArr6[i11];
                    int i32 = z11 ? 1 : 4;
                    int iE = cVar11.e();
                    c[] cVarArr7 = cVarArr5;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr2[i3];
                    boolean z19 = z11;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    boolean z20 = constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && eVar14.f5858t[i3] == 0;
                    c cVar12 = cVar11.f5797f;
                    if (cVar12 != null && eVar14 != eVar14) {
                        iE = cVar12.e() + iE;
                    }
                    int i33 = iE;
                    if (z19 && eVar14 != eVar14 && eVar14 != eVar21) {
                        i32 = 8;
                    }
                    e eVar24 = eVar14;
                    c cVar13 = cVar11.f5797f;
                    if (cVar13 != null) {
                        if (eVar14 == eVar21) {
                            cVar.f(cVar11.f5800i, cVar13.f5800i, i33, 6);
                        } else {
                            cVar.f(cVar11.f5800i, cVar13.f5800i, i33, 8);
                        }
                        if (z20 && !z19) {
                            i32 = 5;
                        }
                        cVar.e(cVar11.f5800i, cVar11.f5797f.f5800i, i33, (eVar14 == eVar21 && z19 && eVar14.f5820S[i3]) ? 5 : i32);
                    } else {
                        i20 = i20;
                    }
                    if (z15) {
                        if (eVar14.f5841h0 == 8 || constraintWidget$DimensionBehaviourArr2[i3] != constraintWidget$DimensionBehaviour4) {
                            i17 = 0;
                        } else {
                            i17 = 0;
                            cVar.f(cVarArr6[i11 + 1].f5800i, cVarArr6[i11].f5800i, 0, 5);
                        }
                        cVar.f(cVarArr6[i11].f5800i, cVarArr7[i11].f5800i, i17, 8);
                    }
                    c cVar14 = cVarArr6[i11 + 1].f5797f;
                    if (cVar14 != null) {
                        eVar12 = cVar14.f5795d;
                        c cVar15 = eVar12.f5818Q[i11].f5797f;
                        if (cVar15 == null || cVar15.f5795d != eVar14) {
                            eVar12 = null;
                        }
                    } else {
                        eVar12 = null;
                    }
                    if (eVar12 != null) {
                        eVar14 = eVar12;
                    } else {
                        z18 = true;
                    }
                    eVar14 = eVar24;
                    cVarArr5 = cVarArr7;
                    z11 = z19;
                    i20 = i20;
                }
                c[] cVarArr8 = cVarArr5;
                boolean z21 = z11;
                i13 = i20;
                if (eVar22 != null) {
                    int i34 = i11 + 1;
                    if (eVar20.f5818Q[i34].f5797f != null) {
                        c cVar16 = eVar22.f5818Q[i34];
                        if (eVar22.f5821T[i3] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && eVar22.f5858t[i3] == 0 && !z21) {
                            c cVar17 = cVar16.f5797f;
                            if (cVar17.f5795d == fVar2) {
                                cVar.e(cVar16.f5800i, cVar17.f5800i, -cVar16.e(), 5);
                            } else if (z21) {
                                cVar8 = cVar16.f5797f;
                                if (cVar8.f5795d == fVar2) {
                                    cVar.e(cVar16.f5800i, cVar8.f5800i, -cVar16.e(), 4);
                                }
                            }
                        } else if (z21) {
                            cVar8 = cVar16.f5797f;
                            if (cVar8.f5795d == fVar2) {
                                cVar.e(cVar16.f5800i, cVar8.f5800i, -cVar16.e(), 4);
                            }
                        }
                        cVar.g(cVar16.f5800i, eVar20.f5818Q[i34].f5797f.f5800i, -cVar16.e(), 6);
                    }
                }
                if (z15 != 0) {
                    int i35 = i11 + 1;
                    W.e eVar25 = cVarArr8[i35].f5800i;
                    c cVar18 = eVar20.f5818Q[i35];
                    cVar.f(eVar25, cVar18.f5800i, cVar18.e(), 8);
                }
                ArrayList arrayList3 = bVar.f5785h;
                if (arrayList3 != null && (size = arrayList3.size()) > 1) {
                    if (bVar.f5789n && !bVar.f5791p) {
                        f15 = bVar.j;
                    }
                    e eVar26 = null;
                    float f16 = f10;
                    int i36 = 0;
                    while (i36 < size) {
                        e eVar27 = (e) arrayList3.get(i36);
                        float[] fArr = eVar27.f5846l0;
                        c[] cVarArr9 = eVar27.f5818Q;
                        float f17 = fArr[i3];
                        if (f17 >= f10) {
                            arrayList2 = arrayList3;
                            if (f17 == f10) {
                                cVar.e(cVarArr9[i11 + 1].f5800i, cVarArr9[i11].f5800i, 0, 8);
                                size = size;
                                i36 = i36;
                                f11 = f10;
                                f16 = f16;
                            } else {
                                float f18 = f16;
                                if (eVar26 != null) {
                                    c[] cVarArr10 = eVar26.f5818Q;
                                    eVar8 = cVarArr10[i11].f5800i;
                                    int i37 = i11 + 1;
                                    eVar9 = cVarArr10[i37].f5800i;
                                    eVar10 = cVarArr9[i11].f5800i;
                                    eVar11 = cVarArr9[i37].f5800i;
                                    bVarL = cVar.l();
                                    f12 = f10;
                                    bVarL.f5407b = f12;
                                    f11 = f12;
                                    if (f15 != f12 || f18 == f17) {
                                        bVarL.f5408d.g(eVar8, 1.0f);
                                        bVarL.f5408d.g(eVar9, -1.0f);
                                        bVarL.f5408d.g(eVar11, 1.0f);
                                        bVarL.f5408d.g(eVar10, -1.0f);
                                    } else if (f18 == f11) {
                                        bVarL.f5408d.g(eVar8, 1.0f);
                                        bVarL.f5408d.g(eVar9, -1.0f);
                                    } else if (f17 == f10) {
                                        bVarL.f5408d.g(eVar10, 1.0f);
                                        bVarL.f5408d.g(eVar11, -1.0f);
                                    } else {
                                        float f19 = (f18 / f15) / (f17 / f15);
                                        bVarL.f5408d.g(eVar8, 1.0f);
                                        bVarL.f5408d.g(eVar9, -1.0f);
                                        bVarL.f5408d.g(eVar11, f19);
                                        bVarL.f5408d.g(eVar10, -f19);
                                    }
                                    cVar.c(bVarL);
                                } else {
                                    i36 = i36;
                                    f11 = f10;
                                    f17 = f17;
                                }
                                f16 = f17;
                                eVar26 = eVar27;
                            }
                        } else {
                            if (bVar.f5791p) {
                                arrayList2 = arrayList3;
                                cVar.e(cVarArr9[i11 + 1].f5800i, cVarArr9[i11].f5800i, 0, 4);
                            } else {
                                f17 = 1.0f;
                                arrayList2 = arrayList3;
                                if (f17 == f10) {
                                    cVar.e(cVarArr9[i11 + 1].f5800i, cVarArr9[i11].f5800i, 0, 8);
                                } else {
                                    float f110 = f16;
                                    if (eVar26 != null) {
                                        c[] cVarArr11 = eVar26.f5818Q;
                                        eVar8 = cVarArr11[i11].f5800i;
                                        int i38 = i11 + 1;
                                        eVar9 = cVarArr11[i38].f5800i;
                                        eVar10 = cVarArr9[i11].f5800i;
                                        eVar11 = cVarArr9[i38].f5800i;
                                        bVarL = cVar.l();
                                        f12 = f10;
                                        bVarL.f5407b = f12;
                                        f11 = f12;
                                        if (f15 != f12) {
                                            bVarL.f5408d.g(eVar8, 1.0f);
                                            bVarL.f5408d.g(eVar9, -1.0f);
                                            bVarL.f5408d.g(eVar11, 1.0f);
                                            bVarL.f5408d.g(eVar10, -1.0f);
                                        } else {
                                            bVarL.f5408d.g(eVar8, 1.0f);
                                            bVarL.f5408d.g(eVar9, -1.0f);
                                            bVarL.f5408d.g(eVar11, 1.0f);
                                            bVarL.f5408d.g(eVar10, -1.0f);
                                        }
                                        cVar.c(bVarL);
                                    } else {
                                        i36 = i36;
                                        f11 = f10;
                                        f17 = f17;
                                    }
                                    f16 = f17;
                                    eVar26 = eVar27;
                                }
                            }
                            size = size;
                            i36 = i36;
                            f11 = f10;
                            f16 = f16;
                        }
                        i36++;
                        arrayList3 = arrayList2;
                        size = size;
                        f10 = f11;
                    }
                }
                if (eVar21 == null || !(eVar21 == eVar22 || z21)) {
                    eVar = eVar22;
                    if (!z12 || eVar21 == null) {
                        int i39 = 8;
                        if (z10 && eVar21 != null) {
                            int i40 = bVar.j;
                            boolean z22 = i40 > 0 && bVar.f5786i == i40;
                            e eVar28 = eVar21;
                            e eVar29 = eVar28;
                            while (eVar29 != null) {
                                c[] cVarArr12 = eVar29.f5818Q;
                                e eVar30 = eVar29.f5850n0[i3];
                                while (eVar30 != null && eVar30.f5841h0 == i39) {
                                    eVar30 = eVar30.f5850n0[i3];
                                }
                                if (eVar29 == eVar21 || eVar29 == eVar || eVar30 == null) {
                                    eVar28 = eVar28;
                                } else {
                                    if (eVar30 == eVar) {
                                        eVar30 = null;
                                    }
                                    c cVar19 = cVarArr12[i11];
                                    W.e eVar31 = cVar19.f5800i;
                                    int i41 = i11 + 1;
                                    W.e eVar32 = eVar28.f5818Q[i41].f5800i;
                                    int iE2 = cVar19.e();
                                    int iE3 = cVarArr12[i41].e();
                                    if (eVar30 != null) {
                                        cVar3 = eVar30.f5818Q[i11];
                                        eVar3 = cVar3.f5800i;
                                        c cVar20 = cVar3.f5797f;
                                        eVar2 = cVar20 != null ? cVar20.f5800i : null;
                                    } else {
                                        c cVar21 = eVar.f5818Q[i11];
                                        W.e eVar33 = cVar21 != null ? cVar21.f5800i : null;
                                        eVar2 = cVarArr12[i41].f5800i;
                                        cVar3 = cVar21;
                                        eVar3 = eVar33;
                                    }
                                    if (cVar3 != null) {
                                        iE3 += cVar3.e();
                                    }
                                    int iE4 = iE2 + eVar28.f5818Q[i41].e();
                                    int i42 = z22 ? 8 : 4;
                                    if (eVar31 != null && eVar32 != null && eVar3 != null && eVar2 != null) {
                                        cVar.b(eVar31, eVar32, iE4, 0.5f, eVar3, eVar2, iE3, i42);
                                    }
                                    eVar30 = eVar30;
                                }
                                if (eVar29.f5841h0 != 8) {
                                    eVar28 = eVar29;
                                }
                                eVar29 = eVar30;
                                eVar28 = eVar28;
                                i39 = 8;
                            }
                            cVar2 = cVar;
                            c cVar22 = eVar21.f5818Q[i11];
                            c cVar23 = cVarArr[i11].f5797f;
                            int i43 = i11 + 1;
                            c cVar24 = eVar.f5818Q[i43];
                            c cVar25 = eVar20.f5818Q[i43].f5797f;
                            if (cVar23 != null) {
                                if (eVar21 != eVar) {
                                    cVar2.e(cVar22.f5800i, cVar23.f5800i, cVar22.e(), 5);
                                } else if (cVar25 != null) {
                                    cVar2.b(cVar22.f5800i, cVar23.f5800i, cVar22.e(), 0.5f, cVar24.f5800i, cVar25.f5800i, cVar24.e(), 5);
                                }
                            }
                            if (cVar25 != null && eVar21 != eVar) {
                                cVar2.e(cVar24.f5800i, cVar25.f5800i, -cVar24.e(), 5);
                            }
                        }
                        if ((z12 || z10) && eVar21 != null && eVar21 != eVar) {
                            cVarArr2 = eVar21.f5818Q;
                            c cVar26 = cVarArr2[i11];
                            if (eVar == null) {
                                eVar = eVar21;
                            }
                            c[] cVarArr13 = eVar.f5818Q;
                            i16 = i11 + 1;
                            cVar5 = cVarArr13[i16];
                            cVar6 = cVar26.f5797f;
                            if (cVar6 != null) {
                                eVar6 = cVar6.f5800i;
                            } else {
                                eVar6 = null;
                            }
                            cVar7 = cVar5.f5797f;
                            if (cVar7 != null) {
                                eVar7 = cVar7.f5800i;
                            } else {
                                eVar7 = null;
                            }
                            if (eVar20 != eVar) {
                                c cVar27 = eVar20.f5818Q[i16].f5797f;
                                eVar7 = cVar27 != null ? cVar27.f5800i : null;
                            }
                            if (eVar21 == eVar) {
                                cVar5 = cVarArr2[i16];
                            }
                            if (eVar6 == null && eVar7 != null) {
                                cVar2.b(cVar26.f5800i, eVar6, cVar26.e(), 0.5f, eVar7, cVar5.f5800i, cVarArr13[i16].e(), 5);
                            }
                        }
                    } else {
                        int i44 = bVar.j;
                        boolean z23 = i44 > 0 && bVar.f5786i == i44;
                        e eVar34 = eVar21;
                        e eVar35 = eVar34;
                        while (eVar34 != null) {
                            c[] cVarArr14 = eVar34.f5818Q;
                            e eVar36 = eVar34.f5850n0[i3];
                            while (true) {
                                if (eVar36 == null) {
                                    i14 = 8;
                                    break;
                                }
                                i14 = 8;
                                if (eVar36.f5841h0 != 8) {
                                    break;
                                } else {
                                    eVar36 = eVar36.f5850n0[i3];
                                }
                            }
                            if (eVar36 != null || eVar34 == eVar) {
                                c cVar28 = cVarArr14[i11];
                                W.e eVar37 = cVar28.f5800i;
                                c cVar29 = cVar28.f5797f;
                                W.e eVar38 = cVar29 != null ? cVar29.f5800i : null;
                                if (eVar35 != eVar34) {
                                    eVar38 = eVar35.f5818Q[i11 + 1].f5800i;
                                } else if (eVar34 == eVar21) {
                                    c cVar30 = cVarArr[i11].f5797f;
                                    eVar38 = cVar30 != null ? cVar30.f5800i : null;
                                }
                                int iE5 = cVar28.e();
                                int i45 = i11 + 1;
                                int iE6 = cVarArr14[i45].e();
                                if (eVar36 != null) {
                                    cVar4 = eVar36.f5818Q[i11];
                                    eVar4 = cVar4.f5800i;
                                } else {
                                    cVar4 = eVar20.f5818Q[i45].f5797f;
                                    eVar4 = cVar4 != null ? cVar4.f5800i : null;
                                }
                                W.e eVar39 = cVarArr14[i45].f5800i;
                                if (cVar4 != null) {
                                    iE6 += cVar4.e();
                                }
                                int iE7 = eVar35.f5818Q[i45].e() + iE5;
                                if (eVar37 == null || eVar38 == null || eVar4 == null || eVar39 == null) {
                                    eVar5 = eVar36;
                                    i15 = 8;
                                } else {
                                    if (eVar34 == eVar21) {
                                        iE7 = eVar21.f5818Q[i11].e();
                                    }
                                    if (eVar34 == eVar) {
                                        iE6 = eVar.f5818Q[i45].e();
                                    }
                                    eVar5 = eVar36;
                                    i15 = 8;
                                    cVar.b(eVar37, eVar38, iE7, 0.5f, eVar4, eVar39, iE6, z23 ? 8 : 5);
                                }
                            } else {
                                eVar5 = eVar36;
                                i15 = i14;
                            }
                            if (eVar34.f5841h0 != i15) {
                                eVar35 = eVar34;
                            }
                            eVar34 = eVar5;
                            eVar35 = eVar35;
                        }
                    }
                } else {
                    c cVar31 = cVarArr[i11];
                    int i46 = i11 + 1;
                    c cVar32 = eVar20.f5818Q[i46];
                    c cVar33 = cVar31.f5797f;
                    W.e eVar40 = cVar33 != null ? cVar33.f5800i : null;
                    c cVar34 = cVar32.f5797f;
                    W.e eVar41 = cVar34 != null ? cVar34.f5800i : null;
                    c cVar35 = eVar21.f5818Q[i11];
                    if (eVar22 != null) {
                        cVar32 = eVar22.f5818Q[i46];
                    }
                    if (eVar40 == null || eVar41 == null) {
                        eVar = eVar22;
                    } else {
                        float f20 = i3 == 0 ? eVar23.f5835e0 : eVar23.f5837f0;
                        int iE8 = cVar35.e();
                        int iE9 = cVar32.e();
                        W.e eVar42 = cVar35.f5800i;
                        W.e eVar43 = cVar32.f5800i;
                        W.e eVar44 = eVar40;
                        eVar = eVar22;
                        cVar.b(eVar42, eVar44, iE8, f20, eVar41, eVar43, iE9, 7);
                    }
                }
                cVar2 = cVar;
                if (z12) {
                    cVarArr2 = eVar21.f5818Q;
                    c cVar210 = cVarArr2[i11];
                    if (eVar == null) {
                        eVar = eVar21;
                    }
                    c[] cVarArr15 = eVar.f5818Q;
                    i16 = i11 + 1;
                    cVar5 = cVarArr15[i16];
                    cVar6 = cVar210.f5797f;
                    if (cVar6 != null) {
                        eVar6 = cVar6.f5800i;
                    } else {
                        eVar6 = null;
                    }
                    cVar7 = cVar5.f5797f;
                    if (cVar7 != null) {
                        eVar7 = cVar7.f5800i;
                    } else {
                        eVar7 = null;
                    }
                    if (eVar20 != eVar) {
                        c cVar211 = eVar20.f5818Q[i16].f5797f;
                        eVar7 = cVar211 != null ? cVar211.f5800i : null;
                    }
                    if (eVar21 == eVar) {
                        cVar5 = cVarArr2[i16];
                    }
                    if (eVar6 == null) {
                    }
                } else {
                    cVarArr2 = eVar21.f5818Q;
                    c cVar212 = cVarArr2[i11];
                    if (eVar == null) {
                        eVar = eVar21;
                    }
                    c[] cVarArr16 = eVar.f5818Q;
                    i16 = i11 + 1;
                    cVar5 = cVarArr16[i16];
                    cVar6 = cVar212.f5797f;
                    if (cVar6 != null) {
                        eVar6 = cVar6.f5800i;
                    } else {
                        eVar6 = null;
                    }
                    cVar7 = cVar5.f5797f;
                    if (cVar7 != null) {
                        eVar7 = cVar7.f5800i;
                    } else {
                        eVar7 = null;
                    }
                    if (eVar20 != eVar) {
                        c cVar213 = eVar20.f5818Q[i16].f5797f;
                        eVar7 = cVar213 != null ? cVar213.f5800i : null;
                    }
                    if (eVar21 == eVar) {
                        cVar5 = cVarArr2[i16];
                    }
                    if (eVar6 == null) {
                    }
                }
            } else {
                i13 = i20;
            }
            i21 = i12 + 1;
            fVar2 = fVar;
            i20 = i13;
        }
    }

    public static void b(f fVar, W.c cVar, e eVar) {
        eVar.f5851o = -1;
        c cVar2 = eVar.f5814M;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.f5821T;
        c cVar3 = eVar.f5813L;
        c cVar4 = eVar.f5811J;
        c cVar5 = eVar.f5812K;
        c cVar6 = eVar.f5810I;
        eVar.f5853p = -1;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = fVar.f5821T;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr2[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 && constraintWidget$DimensionBehaviourArr[0] == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
            int i3 = cVar6.f5798g;
            int iQ = fVar.q() - cVar5.f5798g;
            cVar6.f5800i = cVar.k(cVar6);
            cVar5.f5800i = cVar.k(cVar5);
            cVar.d(cVar6.f5800i, i3);
            cVar.d(cVar5.f5800i, iQ);
            eVar.f5851o = 2;
            eVar.f5826Z = i3;
            int i10 = iQ - i3;
            eVar.V = i10;
            int i11 = eVar.f5831c0;
            if (i10 < i11) {
                eVar.V = i11;
            }
        }
        if (constraintWidget$DimensionBehaviourArr2[1] == constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviourArr[1] != ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
            return;
        }
        int i12 = cVar4.f5798g;
        int iK = fVar.k() - cVar3.f5798g;
        cVar4.f5800i = cVar.k(cVar4);
        cVar3.f5800i = cVar.k(cVar3);
        cVar.d(cVar4.f5800i, i12);
        cVar.d(cVar3.f5800i, iK);
        if (eVar.f5830b0 > 0 || eVar.f5841h0 == 8) {
            W.e eVarK = cVar.k(cVar2);
            cVar2.f5800i = eVarK;
            cVar.d(eVarK, eVar.f5830b0 + i12);
        }
        eVar.f5853p = 2;
        eVar.f5828a0 = i12;
        int i13 = iK - i12;
        eVar.f5823W = i13;
        int i14 = eVar.f5833d0;
        if (i13 < i14) {
            eVar.f5823W = i14;
        }
    }

    public static final boolean c(int i3, int i10) {
        return (i3 & i10) == i10;
    }
}
