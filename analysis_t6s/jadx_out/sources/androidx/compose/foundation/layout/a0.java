package androidx.compose.foundation.layout;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.layout.InterfaceC0756m;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LayoutOrientation f8677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0457h f8678b;
    public final InterfaceC0459j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SizeMode f8680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC0451b f8681f;

    public a0(LayoutOrientation layoutOrientation, InterfaceC0457h interfaceC0457h, InterfaceC0459j interfaceC0459j, float f10, SizeMode sizeMode, AbstractC0451b abstractC0451b) {
        this.f8677a = layoutOrientation;
        this.f8678b = interfaceC0457h;
        this.c = interfaceC0459j;
        this.f8679d = f10;
        this.f8680e = sizeMode;
        this.f8681f = abstractC0451b;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x039a A[LOOP:1: B:125:0x0398->B:126:0x039a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:129:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:131:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:132:0x03af  */
    /* JADX WARN: Code duplicated, block: B:136:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:138:0x03be  */
    /* JADX WARN: Code duplicated, block: B:139:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:141:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:143:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:147:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:150:0x03f6  */
    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(androidx.compose.ui.layout.J j, List list, long j2) throws Throwable {
        LayoutOrientation layoutOrientation;
        androidx.compose.ui.layout.V[] vArr;
        c0[] c0VarArr;
        LayoutOrientation layoutOrientation2;
        float f10;
        LayoutOrientation layoutOrientation3;
        float f11;
        float f12;
        long j3;
        int i3;
        LayoutOrientation layoutOrientation4;
        long j9;
        LayoutOrientation layoutOrientation5;
        int iR;
        int i10;
        long j10;
        LayoutOrientation layoutOrientation6;
        long j11;
        LayoutOrientation layoutOrientation7;
        boolean z10;
        final b0 b0Var;
        int i11;
        int iMax;
        int i12;
        int[] iArr;
        int i13;
        int[] iArr2;
        final androidx.compose.ui.layout.J j12;
        InterfaceC0457h interfaceC0457h;
        InterfaceC0459j interfaceC0459j;
        androidx.compose.ui.layout.V v3;
        int i14;
        int i15;
        androidx.compose.ui.layout.V[] vArr2 = new androidx.compose.ui.layout.V[list.size()];
        SizeMode sizeMode = this.f8680e;
        AbstractC0451b abstractC0451b = this.f8681f;
        LayoutOrientation layoutOrientation8 = this.f8677a;
        InterfaceC0457h interfaceC0457h2 = this.f8678b;
        InterfaceC0459j interfaceC0459j2 = this.c;
        float f13 = this.f8679d;
        List list2 = list;
        b0 b0Var2 = new b0(layoutOrientation8, interfaceC0457h2, interfaceC0459j2, f13, sizeMode, abstractC0451b, list2, vArr2);
        int size = list2.size();
        LayoutOrientation layoutOrientation9 = LayoutOrientation.Horizontal;
        long jA = kotlin.reflect.full.a.a(layoutOrientation8 == layoutOrientation9 ? T.a.k(j2) : T.a.j(j2), layoutOrientation8 == layoutOrientation9 ? T.a.i(j2) : T.a.h(j2), layoutOrientation8 == layoutOrientation9 ? T.a.j(j2) : T.a.k(j2), layoutOrientation8 == layoutOrientation9 ? T.a.h(j2) : T.a.i(j2));
        long jL = j.L(f13);
        long j13 = 0;
        float f14 = CropImageView.DEFAULT_ASPECT_RATIO;
        int iMax2 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            layoutOrientation = b0Var2.f8687a;
            vArr = vArr2;
            c0VarArr = b0Var2.f8693h;
            if (i16 >= size) {
                break;
            }
            androidx.compose.ui.layout.G g3 = (androidx.compose.ui.layout.G) list2.get(i16);
            float fI = AbstractC0451b.i(c0VarArr[i16]);
            if (fI > CropImageView.DEFAULT_ASPECT_RATIO) {
                f14 += fI;
                i17++;
                b0Var2 = b0Var2;
                i16 = i16;
            } else {
                int i19 = T.a.i(jA);
                androidx.compose.ui.layout.V vC = vArr[i16];
                if (vC == null) {
                    if (i19 == Integer.MAX_VALUE) {
                        i15 = Integer.MAX_VALUE;
                    } else {
                        long j14 = ((long) i19) - j13;
                        if (j14 < 0) {
                            j14 = 0;
                        }
                        i15 = (int) j14;
                    }
                    vC = g3.C(AbstractC0451b.s(kotlin.reflect.full.a.a(0, i15, 0, T.a.h(jA)), layoutOrientation8));
                }
                androidx.compose.ui.layout.V v8 = vC;
                int i20 = (int) jL;
                long j15 = ((long) i19) - j13;
                LayoutOrientation layoutOrientation10 = LayoutOrientation.Horizontal;
                long j16 = j15 - ((long) (layoutOrientation == layoutOrientation10 ? v8.f11483a : v8.f11484b));
                if (j16 < 0) {
                    j16 = 0;
                }
                int iMin = Math.min(i20, (int) j16);
                j13 += (long) ((layoutOrientation == layoutOrientation10 ? v8.f11483a : v8.f11484b) + iMin);
                iMax2 = Math.max(iMax2, layoutOrientation == layoutOrientation10 ? v8.f11484b : v8.f11483a);
                vArr[i16] = v8;
                i18 = iMin;
            }
            i16++;
            list2 = list;
            vArr2 = vArr;
            b0Var2 = b0Var2;
        }
        b0 b0Var3 = b0Var2;
        if (i17 == 0) {
            j9 = j13 - ((long) i18);
            layoutOrientation5 = layoutOrientation8;
            i3 = size;
            iR = 0;
            layoutOrientation4 = layoutOrientation;
        } else {
            int iK = (f14 <= CropImageView.DEFAULT_ASPECT_RATIO || T.a.i(jA) == Integer.MAX_VALUE) ? T.a.k(jA) : T.a.i(jA);
            long j17 = ((long) (i17 - 1)) * jL;
            int i21 = iMax2;
            long j18 = (((long) iK) - j13) - j17;
            if (j18 < 0) {
                j18 = 0;
            }
            if (f14 > CropImageView.DEFAULT_ASPECT_RATIO) {
                f10 = j18 / f14;
                layoutOrientation2 = layoutOrientation;
            } else {
                layoutOrientation2 = layoutOrientation;
                f10 = 0.0f;
            }
            LayoutOrientation layoutOrientation11 = layoutOrientation2;
            long jX = j18;
            int i22 = 0;
            while (true) {
                layoutOrientation3 = layoutOrientation8;
                f11 = f10;
                f12 = f14;
                j3 = j18;
                if (i22 >= size) {
                    break;
                }
                int i23 = size;
                float fI2 = AbstractC0451b.i(c0VarArr[i22]);
                float f15 = f11 * fI2;
                try {
                    jX -= (long) p078fc.b.X(f15);
                    i22++;
                    layoutOrientation8 = layoutOrientation3;
                    f10 = f11;
                    f14 = f12;
                    j18 = j3;
                    size = i23;
                } catch (IllegalArgumentException e10) {
                    StringBuilder sb2 = new StringBuilder("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax ");
                    sb2.append(T.a.i(jA));
                    sb2.append("mainAxisMin ");
                    sb2.append(T.a.k(jA));
                    sb2.append("targetSpace ");
                    sb2.append(iK);
                    d1.C(sb2, "arrangementSpacingPx ", jL, "weightChildrenCount ");
                    sb2.append(i17);
                    sb2.append("fixedSpace ");
                    sb2.append(j13);
                    d1.C(sb2, "arrangementSpacingTotal ", j17, "remainingToTarget ");
                    sb2.append(j3);
                    sb2.append("totalWeight ");
                    sb2.append(f12);
                    sb2.append("weightUnitSpace ");
                    sb2.append(f11);
                    sb2.append("itemWeight ");
                    sb2.append(fI2);
                    sb2.append("weightedSize ");
                    sb2.append(f15);
                    throw new IllegalArgumentException(sb2.toString()).initCause(e10);
                }
            }
            int iMax3 = i21;
            int i24 = 0;
            int i25 = 0;
            float f16 = f12;
            while (i24 < size) {
                if (vArr[i24] == null) {
                    i10 = i24;
                    androidx.compose.ui.layout.G g10 = (androidx.compose.ui.layout.G) list.get(i24);
                    c0 c0Var = c0VarArr[i10];
                    j10 = j17;
                    float fI3 = AbstractC0451b.i(c0Var);
                    if (fI3 <= CropImageView.DEFAULT_ASPECT_RATIO) {
                        throw new IllegalStateException("All weights <= 0 should have placeables");
                    }
                    int iSignum = Long.signum(jX);
                    long j19 = j13;
                    jX -= (long) iSignum;
                    float f17 = f11 * fI3;
                    int iMax4 = Math.max(0, p078fc.b.X(f17) + iSignum);
                    if (c0Var != null) {
                        try {
                            z10 = c0Var.f8698b;
                        } catch (IllegalArgumentException e11) {
                            e = e11;
                            StringBuilder sb3 = new StringBuilder("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax ");
                            sb3.append(T.a.i(jA));
                            sb3.append("mainAxisMin ");
                            sb3.append(T.a.k(jA));
                            sb3.append("targetSpace ");
                            sb3.append(iK);
                            d1.C(sb3, "arrangementSpacingPx ", jL, "weightChildrenCount ");
                            sb3.append(i17);
                            sb3.append("fixedSpace ");
                            sb3.append(j19);
                            d1.C(sb3, "arrangementSpacingTotal ", j10, "remainingToTarget ");
                            sb3.append(j3);
                            sb3.append("totalWeight ");
                            sb3.append(f16);
                            sb3.append("weightUnitSpace ");
                            sb3.append(f11);
                            sb3.append("weight ");
                            sb3.append(fI3);
                            sb3.append("weightedSize ");
                            sb3.append(f17);
                            sb3.append("remainderUnit ");
                            sb3.append(iSignum);
                            throw new IllegalArgumentException(d1.r(sb3, iMax4, "childMainAxisSize ")).initCause(e);
                        }
                    } else {
                        z10 = true;
                    }
                    try {
                        layoutOrientation7 = layoutOrientation3;
                        androidx.compose.ui.layout.V vC2 = g10.C(AbstractC0451b.s(kotlin.reflect.full.a.a((!z10 || iMax4 == Integer.MAX_VALUE) ? 0 : iMax4, iMax4, 0, T.a.h(jA)), layoutOrientation7));
                        LayoutOrientation layoutOrientation12 = LayoutOrientation.Horizontal;
                        layoutOrientation6 = layoutOrientation11;
                        int i26 = (layoutOrientation6 == layoutOrientation12 ? vC2.f11483a : vC2.f11484b) + i25;
                        iMax3 = Math.max(iMax3, layoutOrientation6 == layoutOrientation12 ? vC2.f11484b : vC2.f11483a);
                        vArr[i10] = vC2;
                        i25 = i26;
                        j11 = j19;
                    } catch (IllegalArgumentException e12) {
                        e = e12;
                        StringBuilder sb4 = new StringBuilder("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax ");
                        sb4.append(T.a.i(jA));
                        sb4.append("mainAxisMin ");
                        sb4.append(T.a.k(jA));
                        sb4.append("targetSpace ");
                        sb4.append(iK);
                        d1.C(sb4, "arrangementSpacingPx ", jL, "weightChildrenCount ");
                        sb4.append(i17);
                        sb4.append("fixedSpace ");
                        sb4.append(j19);
                        d1.C(sb4, "arrangementSpacingTotal ", j10, "remainingToTarget ");
                        sb4.append(j3);
                        sb4.append("totalWeight ");
                        sb4.append(f16);
                        sb4.append("weightUnitSpace ");
                        sb4.append(f11);
                        sb4.append("weight ");
                        sb4.append(fI3);
                        sb4.append("weightedSize ");
                        sb4.append(f17);
                        sb4.append("remainderUnit ");
                        sb4.append(iSignum);
                        throw new IllegalArgumentException(d1.r(sb4, iMax4, "childMainAxisSize ")).initCause(e);
                    }
                } else {
                    i10 = i24;
                    j10 = j17;
                    layoutOrientation6 = layoutOrientation11;
                    j11 = j13;
                    layoutOrientation7 = layoutOrientation3;
                }
                i24 = i10 + 1;
                layoutOrientation3 = layoutOrientation7;
                layoutOrientation11 = layoutOrientation6;
                j13 = j11;
                j17 = j10;
                f16 = f16;
                size = size;
            }
            i3 = size;
            long j20 = j17;
            layoutOrientation4 = layoutOrientation11;
            j9 = j13;
            layoutOrientation5 = layoutOrientation3;
            iR = (int) p000a.a.r(((long) i25) + j20, 0L, ((long) T.a.i(jA)) - j9);
            iMax2 = iMax3;
        }
        long j21 = j9 + ((long) iR);
        if (j21 < 0) {
            j21 = 0;
        }
        int iMax5 = Math.max((int) j21, T.a.k(jA));
        if (T.a.h(jA) != Integer.MAX_VALUE) {
            b0Var = b0Var3;
            if (b0Var.f8689d == SizeMode.Expand) {
                iMax = T.a.h(jA);
                i11 = 0;
            }
            i12 = i3;
            iArr = new int[i12];
            for (i13 = i11; i13 < i12; i13++) {
                iArr[i13] = i11;
            }
            iArr2 = new int[i12];
            while (i11 < i12) {
                v3 = vArr[i11];
                kotlin.jvm.internal.h.d(v3);
                if (layoutOrientation4 == LayoutOrientation.Horizontal) {
                    i14 = v3.f11483a;
                } else {
                    i14 = v3.f11484b;
                }
                iArr2[i11] = i14;
                i11++;
            }
            if (layoutOrientation5 == LayoutOrientation.Vertical) {
                interfaceC0459j = b0Var.c;
                if (interfaceC0459j != null) {
                    throw new IllegalArgumentException("null verticalArrangement in Column");
                }
                j12 = j;
                interfaceC0459j.c(j12, iMax5, iArr2, iArr);
            } else {
                j12 = j;
                interfaceC0457h = b0Var.f8688b;
                if (interfaceC0457h != null) {
                    throw new IllegalArgumentException("null horizontalArrangement in Row");
                }
                interfaceC0457h.b(j12, iMax5, iArr2, j12.getLayoutDirection(), iArr);
            }
            final Z z11 = new Z(iArr, iMax, iMax5, i12);
            if (this.f8677a != LayoutOrientation.Horizontal) {
                iMax5 = iMax;
                iMax = iMax5;
            }
            return j12.S(iMax5, iMax, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.RowColumnMeasurePolicy$measure$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.layout.U) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.layout.U u3) {
                    AbstractC0451b abstractC0451b2;
                    b0 b0Var4 = b0Var;
                    Z z12 = z11;
                    LayoutDirection layoutDirection = j12.getLayoutDirection();
                    LayoutOrientation layoutOrientation13 = b0Var4.f8687a;
                    z12.getClass();
                    int i27 = z12.f8674b;
                    for (int i28 = 0; i28 < i27; i28++) {
                        androidx.compose.ui.layout.V v10 = b0Var4.f8692g[i28];
                        kotlin.jvm.internal.h.d(v10);
                        int[] iArr3 = z12.c;
                        Object objQ = ((androidx.compose.ui.layout.G) b0Var4.f8691f.get(i28)).q();
                        c0 c0Var2 = objQ instanceof c0 ? (c0) objQ : null;
                        int i29 = z12.f8673a;
                        if (c0Var2 == null || (abstractC0451b2 = c0Var2.c) == null) {
                            abstractC0451b2 = b0Var4.f8690e;
                        }
                        LayoutOrientation layoutOrientation14 = LayoutOrientation.Horizontal;
                        int iF = abstractC0451b2.f(i29 - (layoutOrientation13 == layoutOrientation14 ? v10.f11484b : v10.f11483a), layoutOrientation13 == layoutOrientation14 ? LayoutDirection.Ltr : layoutDirection);
                        if (layoutOrientation13 == layoutOrientation14) {
                            androidx.compose.ui.layout.U.d(u3, v10, iArr3[i28], iF);
                        } else {
                            androidx.compose.ui.layout.U.d(u3, v10, iF, iArr3[i28]);
                        }
                    }
                }
            });
        }
        b0Var = b0Var3;
        i11 = 0;
        iMax = Math.max(iMax2, Math.max(T.a.j(jA), 0));
        i12 = i3;
        iArr = new int[i12];
        while (i13 < i12) {
            iArr[i13] = i11;
        }
        iArr2 = new int[i12];
        while (i11 < i12) {
            v3 = vArr[i11];
            kotlin.jvm.internal.h.d(v3);
            if (layoutOrientation4 == LayoutOrientation.Horizontal) {
                i14 = v3.f11483a;
            } else {
                i14 = v3.f11484b;
            }
            iArr2[i11] = i14;
            i11++;
        }
        if (layoutOrientation5 == LayoutOrientation.Vertical) {
            interfaceC0459j = b0Var.c;
            if (interfaceC0459j != null) {
                throw new IllegalArgumentException("null verticalArrangement in Column");
            }
            j12 = j;
            interfaceC0459j.c(j12, iMax5, iArr2, iArr);
        } else {
            j12 = j;
            interfaceC0457h = b0Var.f8688b;
            if (interfaceC0457h != null) {
                throw new IllegalArgumentException("null horizontalArrangement in Row");
            }
            interfaceC0457h.b(j12, iMax5, iArr2, j12.getLayoutDirection(), iArr);
        }
        final Z z12 = new Z(iArr, iMax, iMax5, i12);
        if (this.f8677a != LayoutOrientation.Horizontal) {
            iMax5 = iMax;
            iMax = iMax5;
        }
        return j12.S(iMax5, iMax, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.RowColumnMeasurePolicy$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.layout.U u3) {
                AbstractC0451b abstractC0451b2;
                b0 b0Var4 = b0Var;
                Z z13 = z12;
                LayoutDirection layoutDirection = j12.getLayoutDirection();
                LayoutOrientation layoutOrientation13 = b0Var4.f8687a;
                z13.getClass();
                int i27 = z13.f8674b;
                for (int i28 = 0; i28 < i27; i28++) {
                    androidx.compose.ui.layout.V v10 = b0Var4.f8692g[i28];
                    kotlin.jvm.internal.h.d(v10);
                    int[] iArr3 = z13.c;
                    Object objQ = ((androidx.compose.ui.layout.G) b0Var4.f8691f.get(i28)).q();
                    c0 c0Var2 = objQ instanceof c0 ? (c0) objQ : null;
                    int i29 = z13.f8673a;
                    if (c0Var2 == null || (abstractC0451b2 = c0Var2.c) == null) {
                        abstractC0451b2 = b0Var4.f8690e;
                    }
                    LayoutOrientation layoutOrientation14 = LayoutOrientation.Horizontal;
                    int iF = abstractC0451b2.f(i29 - (layoutOrientation13 == layoutOrientation14 ? v10.f11484b : v10.f11483a), layoutOrientation13 == layoutOrientation14 ? LayoutDirection.Ltr : layoutDirection);
                    if (layoutOrientation13 == layoutOrientation14) {
                        androidx.compose.ui.layout.U.d(u3, v10, iArr3[i28], iF);
                    } else {
                        androidx.compose.ui.layout.U.d(u3, v10, iF, iArr3[i28]);
                    }
                }
            }
        });
    }

    @Override // androidx.compose.ui.layout.H
    public final int b(InterfaceC0756m interfaceC0756m, List list, int i3) {
        return ((Number) (this.f8677a == LayoutOrientation.Horizontal ? L.f8627e : L.f8628f).invoke(list, Integer.valueOf(i3), Integer.valueOf(interfaceC0756m.L(this.f8679d)))).intValue();
    }

    @Override // androidx.compose.ui.layout.H
    public final int c(InterfaceC0756m interfaceC0756m, List list, int i3) {
        return ((Number) (this.f8677a == LayoutOrientation.Horizontal ? L.c : L.f8626d).invoke(list, Integer.valueOf(i3), Integer.valueOf(interfaceC0756m.L(this.f8679d)))).intValue();
    }

    @Override // androidx.compose.ui.layout.H
    public final int d(InterfaceC0756m interfaceC0756m, List list, int i3) {
        return ((Number) (this.f8677a == LayoutOrientation.Horizontal ? L.f8624a : L.f8625b).invoke(list, Integer.valueOf(i3), Integer.valueOf(interfaceC0756m.L(this.f8679d)))).intValue();
    }

    @Override // androidx.compose.ui.layout.H
    public final int e(InterfaceC0756m interfaceC0756m, List list, int i3) {
        return ((Number) (this.f8677a == LayoutOrientation.Horizontal ? L.f8629g : L.f8630h).invoke(list, Integer.valueOf(i3), Integer.valueOf(interfaceC0756m.L(this.f8679d)))).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f8677a == a0Var.f8677a && kotlin.jvm.internal.h.b(this.f8678b, a0Var.f8678b) && kotlin.jvm.internal.h.b(this.c, a0Var.c) && T.e.a(this.f8679d, a0Var.f8679d) && this.f8680e == a0Var.f8680e && this.f8681f.equals(a0Var.f8681f);
    }

    public final int hashCode() {
        int iHashCode = this.f8677a.hashCode() * 31;
        InterfaceC0457h interfaceC0457h = this.f8678b;
        int iHashCode2 = (iHashCode + (interfaceC0457h == null ? 0 : interfaceC0457h.hashCode())) * 31;
        InterfaceC0459j interfaceC0459j = this.c;
        return this.f8681f.hashCode() + ((this.f8680e.hashCode() + d1.b((iHashCode2 + (interfaceC0459j != null ? interfaceC0459j.hashCode() : 0)) * 31, this.f8679d, 31)) * 31);
    }

    public final String toString() {
        return "RowColumnMeasurePolicy(orientation=" + this.f8677a + ", horizontalArrangement=" + this.f8678b + ", verticalArrangement=" + this.c + ", arrangementSpacing=" + ((Object) T.e.b(this.f8679d)) + ", crossAxisSize=" + this.f8680e + ", crossAxisAlignment=" + this.f8681f + ')';
    }
}
