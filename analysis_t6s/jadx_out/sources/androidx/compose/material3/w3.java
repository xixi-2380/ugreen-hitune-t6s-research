package androidx.compose.material3;

import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0755l;
import androidx.compose.ui.layout.InterfaceC0756m;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w3 implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10540b;
    public final androidx.compose.foundation.layout.U c;

    public w3(boolean z10, float f10, androidx.compose.foundation.layout.U u3) {
        this.f10539a = z10;
        this.f10540b = f10;
        this.c = u3;
    }

    public static int g(List list, int i3, Function2 function2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj7 = list.get(i10);
            if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj7), "TextField")) {
                int iIntValue = ((Number) function2.invoke(obj7, Integer.valueOf(i3))).intValue();
                int size2 = list.size();
                int i11 = 0;
                while (true) {
                    obj = null;
                    if (i11 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i11);
                    if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj2), "Label")) {
                        break;
                    }
                    i11++;
                }
                InterfaceC0755l interfaceC0755l = (InterfaceC0755l) obj2;
                int iIntValue2 = interfaceC0755l != null ? ((Number) function2.invoke(interfaceC0755l, Integer.valueOf(i3))).intValue() : 0;
                int size3 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i12);
                    if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj3), "Trailing")) {
                        break;
                    }
                    i12++;
                }
                InterfaceC0755l interfaceC0755l2 = (InterfaceC0755l) obj3;
                int iIntValue3 = interfaceC0755l2 != null ? ((Number) function2.invoke(interfaceC0755l2, Integer.valueOf(i3))).intValue() : 0;
                int size4 = list.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i13);
                    if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj4), "Prefix")) {
                        break;
                    }
                    i13++;
                }
                InterfaceC0755l interfaceC0755l3 = (InterfaceC0755l) obj4;
                int iIntValue4 = interfaceC0755l3 != null ? ((Number) function2.invoke(interfaceC0755l3, Integer.valueOf(i3))).intValue() : 0;
                int size5 = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i14);
                    if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj5), "Suffix")) {
                        break;
                    }
                    i14++;
                }
                InterfaceC0755l interfaceC0755l4 = (InterfaceC0755l) obj5;
                int iIntValue5 = interfaceC0755l4 != null ? ((Number) function2.invoke(interfaceC0755l4, Integer.valueOf(i3))).intValue() : 0;
                int size6 = list.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i15);
                    if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj6), "Leading")) {
                        break;
                    }
                    i15++;
                }
                InterfaceC0755l interfaceC0755l5 = (InterfaceC0755l) obj6;
                int iIntValue6 = interfaceC0755l5 != null ? ((Number) function2.invoke(interfaceC0755l5, Integer.valueOf(i3))).intValue() : 0;
                int size7 = list.size();
                for (int i16 = 0; i16 < size7; i16++) {
                    Object obj8 = list.get(i16);
                    if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                InterfaceC0755l interfaceC0755l6 = (InterfaceC0755l) obj;
                int iIntValue7 = interfaceC0755l6 != null ? ((Number) function2.invoke(interfaceC0755l6, Integer.valueOf(i3))).intValue() : 0;
                long j = u3.f10514a;
                float f10 = v3.f10528a;
                int i17 = iIntValue4 + iIntValue5;
                return Math.max(Math.max(iIntValue + i17, Math.max(iIntValue7 + i17, iIntValue2)) + iIntValue6 + iIntValue3, T.a.k(j));
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(final androidx.compose.ui.layout.J j, List list, long j2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        int i3;
        Object obj5;
        Object obj6;
        Object obj7;
        final w3 w3Var = this;
        List list2 = list;
        androidx.compose.foundation.layout.U u3 = w3Var.c;
        final int iL = j.L(u3.d());
        int iL2 = j.L(u3.a());
        long jB = T.a.b(0, j2, 0, 0, 0, 10);
        int size = list2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i10);
            if (kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj), "Leading")) {
                break;
            }
            i10++;
        }
        androidx.compose.ui.layout.G g3 = (androidx.compose.ui.layout.G) obj;
        androidx.compose.ui.layout.V vC = g3 != null ? g3.C(jB) : null;
        float f10 = u3.f10515b;
        int i11 = vC != null ? vC.f11483a : 0;
        int iMax = Math.max(0, vC != null ? vC.f11484b : 0);
        int size2 = list2.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list2.get(i12);
            if (kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj2), "Trailing")) {
                break;
            }
            i12++;
        }
        androidx.compose.ui.layout.G g10 = (androidx.compose.ui.layout.G) obj2;
        androidx.compose.ui.layout.V vC2 = g10 != null ? g10.C(kotlin.reflect.full.a.N(-i11, 0, 2, jB)) : null;
        int i13 = i11 + (vC2 != null ? vC2.f11483a : 0);
        int iMax2 = Math.max(iMax, vC2 != null ? vC2.f11484b : 0);
        int size3 = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list2.get(i14);
            if (kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj3), "Prefix")) {
                break;
            }
            i14++;
        }
        androidx.compose.ui.layout.G g11 = (androidx.compose.ui.layout.G) obj3;
        androidx.compose.ui.layout.V vC3 = g11 != null ? g11.C(kotlin.reflect.full.a.N(-i13, 0, 2, jB)) : null;
        int i15 = (vC3 != null ? vC3.f11483a : 0) + i13;
        int iMax3 = Math.max(iMax2, vC3 != null ? vC3.f11484b : 0);
        int size4 = list2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list2.get(i16);
            int i17 = size4;
            if (kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj4), "Suffix")) {
                break;
            }
            i16++;
            size4 = i17;
        }
        androidx.compose.ui.layout.G g12 = (androidx.compose.ui.layout.G) obj4;
        androidx.compose.ui.layout.V vC4 = g12 != null ? g12.C(kotlin.reflect.full.a.N(-i15, 0, 2, jB)) : null;
        int i18 = i15 + (vC4 != null ? vC4.f11483a : 0);
        int iMax4 = Math.max(iMax3, vC4 != null ? vC4.f11484b : 0);
        int i19 = -i18;
        long jM = kotlin.reflect.full.a.M(i19, -iL2, jB);
        int size5 = list2.size();
        int i20 = 0;
        while (true) {
            if (i20 >= size5) {
                i3 = iL2;
                obj5 = null;
                break;
            }
            obj5 = list2.get(i20);
            i3 = iL2;
            int i21 = size5;
            if (kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj5), "Label")) {
                break;
            }
            i20++;
            size5 = i21;
            iL2 = i3;
        }
        androidx.compose.ui.layout.G g13 = (androidx.compose.ui.layout.G) obj5;
        androidx.compose.ui.layout.V vC5 = g13 != null ? g13.C(jM) : null;
        int size6 = list2.size();
        int i22 = 0;
        while (true) {
            if (i22 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list2.get(i22);
            if (kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj6), "Supporting")) {
                break;
            }
            i22++;
        }
        androidx.compose.ui.layout.G g14 = (androidx.compose.ui.layout.G) obj6;
        int iT = g14 != null ? g14.t(T.a.k(j2)) : 0;
        int i23 = iL + (vC5 != null ? vC5.f11484b : 0);
        long jM2 = kotlin.reflect.full.a.M(i19, ((-i23) - i3) - iT, T.a.b(0, j2, 0, 0, 0, 11));
        int size7 = list2.size();
        int i24 = 0;
        while (i24 < size7) {
            int i25 = size7;
            androidx.compose.ui.layout.G g15 = (androidx.compose.ui.layout.G) list2.get(i24);
            int i26 = i24;
            if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g15), "TextField")) {
                final androidx.compose.ui.layout.V vC6 = g15.C(jM2);
                long jB2 = T.a.b(0, jM2, 0, 0, 0, 14);
                int size8 = list2.size();
                int i27 = 0;
                while (true) {
                    if (i27 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list2.get(i27);
                    int i28 = size8;
                    int i29 = i27;
                    if (kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj7), "Hint")) {
                        break;
                    }
                    i27 = i29 + 1;
                    size8 = i28;
                }
                androidx.compose.ui.layout.G g16 = (androidx.compose.ui.layout.G) obj7;
                androidx.compose.ui.layout.V vC7 = g16 != null ? g16.C(jB2) : null;
                int iMax5 = Math.max(iMax4, Math.max(vC6.f11484b, vC7 != null ? vC7.f11484b : 0) + i23 + i3);
                int i30 = vC != null ? vC.f11483a : 0;
                int i31 = vC2 != null ? vC2.f11483a : 0;
                int i32 = i30;
                int i33 = (vC3 != null ? vC3.f11483a : 0) + (vC4 != null ? vC4.f11483a : 0);
                final int iMax6 = Math.max(Math.max(vC6.f11483a + i33, Math.max((vC7 != null ? vC7.f11483a : 0) + i33, vC5 != null ? vC5.f11483a : 0)) + i32 + i31, T.a.k(j2));
                final androidx.compose.ui.layout.V vC8 = g14 != null ? g14.C(T.a.b(0, kotlin.reflect.full.a.N(0, -iMax5, 1, jB), iMax6, 0, 0, 9)) : null;
                int i34 = vC8 != null ? vC8.f11484b : 0;
                final int iD = v3.d(vC6.f11484b, vC5 != null ? vC5.f11484b : 0, vC != null ? vC.f11484b : 0, vC2 != null ? vC2.f11484b : 0, vC3 != null ? vC3.f11484b : 0, vC4 != null ? vC4.f11484b : 0, vC7 != null ? vC7.f11484b : 0, vC8 != null ? vC8.f11484b : 0, w3Var.f10540b, j2, j.b(), w3Var.c);
                int i35 = iD - i34;
                int size9 = list2.size();
                int i36 = 0;
                while (i36 < size9) {
                    androidx.compose.ui.layout.G g17 = (androidx.compose.ui.layout.G) list2.get(i36);
                    final androidx.compose.ui.layout.V v3 = vC5;
                    if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g17), "Container")) {
                        final androidx.compose.ui.layout.V vC9 = g17.C(kotlin.reflect.full.a.a(iMax6 != Integer.MAX_VALUE ? iMax6 : 0, iMax6, i35 != Integer.MAX_VALUE ? i35 : 0, i35));
                        final androidx.compose.ui.layout.V v8 = vC7;
                        final androidx.compose.ui.layout.V v10 = vC;
                        final androidx.compose.ui.layout.V v11 = vC2;
                        final androidx.compose.ui.layout.V v12 = vC4;
                        final androidx.compose.ui.layout.V v13 = vC3;
                        return j.S(iMax6, iD, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$measure$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj8) {
                                invoke((androidx.compose.ui.layout.U) obj8);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.layout.U u5) {
                                float f11;
                                int iX;
                                androidx.compose.ui.layout.V v14 = v3;
                                if (v14 == null) {
                                    int i37 = iMax6;
                                    int i38 = iD;
                                    androidx.compose.ui.layout.V v15 = vC6;
                                    androidx.compose.ui.layout.V v16 = v8;
                                    androidx.compose.ui.layout.V v17 = v10;
                                    androidx.compose.ui.layout.V v18 = v11;
                                    androidx.compose.ui.layout.V v19 = v13;
                                    androidx.compose.ui.layout.V v20 = v12;
                                    androidx.compose.ui.layout.V v21 = vC9;
                                    androidx.compose.ui.layout.V v22 = vC8;
                                    boolean z10 = w3Var.f10539a;
                                    float fB = j.b();
                                    androidx.compose.foundation.layout.U u9 = w3Var.c;
                                    float f12 = v3.f10528a;
                                    androidx.compose.ui.layout.U.f(u5, v21, T.i.f4791b);
                                    float f13 = u3.f10515b;
                                    int i39 = i38 - (v22 != null ? v22.f11484b : 0);
                                    int iX2 = p078fc.b.X(u9.d() * fB);
                                    if (v17 != null) {
                                        androidx.compose.ui.layout.U.g(u5, v17, 0, androidx.compose.foundation.text.o.b(1, CropImageView.DEFAULT_ASPECT_RATIO, (i39 - v17.f11484b) / 2.0f));
                                    }
                                    if (v18 != null) {
                                        androidx.compose.ui.layout.U.g(u5, v18, i37 - v18.f11483a, androidx.compose.foundation.text.o.b(1, CropImageView.DEFAULT_ASPECT_RATIO, (i39 - v18.f11484b) / 2.0f));
                                    }
                                    if (v19 != null) {
                                        androidx.compose.ui.layout.U.g(u5, v19, v17 != null ? v17.f11483a : 0, v3.e(z10, i39, iX2, v19));
                                    }
                                    if (v20 != null) {
                                        androidx.compose.ui.layout.U.g(u5, v20, (i37 - (v18 != null ? v18.f11483a : 0)) - v20.f11483a, v3.e(z10, i39, iX2, v20));
                                    }
                                    int i40 = (v17 != null ? v17.f11483a : 0) + (v19 != null ? v19.f11483a : 0);
                                    androidx.compose.ui.layout.U.g(u5, v15, i40, v3.e(z10, i39, iX2, v15));
                                    if (v16 != null) {
                                        androidx.compose.ui.layout.U.g(u5, v16, i40, v3.e(z10, i39, iX2, v16));
                                    }
                                    if (v22 != null) {
                                        androidx.compose.ui.layout.U.g(u5, v22, 0, i39);
                                        return;
                                    }
                                    return;
                                }
                                int i41 = iMax6;
                                int i42 = iD;
                                androidx.compose.ui.layout.V v23 = vC6;
                                androidx.compose.ui.layout.V v24 = v8;
                                androidx.compose.ui.layout.V v25 = v10;
                                androidx.compose.ui.layout.V v26 = v11;
                                androidx.compose.ui.layout.V v27 = v13;
                                androidx.compose.ui.layout.V v28 = v12;
                                androidx.compose.ui.layout.V v29 = vC9;
                                androidx.compose.ui.layout.V v30 = vC8;
                                w3 w3Var2 = w3Var;
                                boolean z11 = w3Var2.f10539a;
                                int i43 = iL;
                                int i44 = i43 + v14.f11484b;
                                float f14 = w3Var2.f10540b;
                                float fB2 = j.b();
                                float f15 = v3.f10528a;
                                androidx.compose.ui.layout.U.f(u5, v29, T.i.f4791b);
                                float f16 = u3.f10515b;
                                int i45 = i42 - (v30 != null ? v30.f11484b : 0);
                                if (v25 != null) {
                                    androidx.compose.ui.layout.U.g(u5, v25, 0, androidx.compose.foundation.text.o.b(1, CropImageView.DEFAULT_ASPECT_RATIO, (i45 - v25.f11484b) / 2.0f));
                                }
                                if (v26 != null) {
                                    int i46 = i41 - v26.f11483a;
                                    float f17 = (i45 - v26.f11484b) / 2.0f;
                                    f11 = CropImageView.DEFAULT_ASPECT_RATIO;
                                    androidx.compose.ui.layout.U.g(u5, v26, i46, androidx.compose.foundation.text.o.b(1, CropImageView.DEFAULT_ASPECT_RATIO, f17));
                                } else {
                                    f11 = CropImageView.DEFAULT_ASPECT_RATIO;
                                }
                                if (z11) {
                                    iX = androidx.compose.foundation.text.o.b(1, f11, (i45 - v14.f11484b) / 2.0f);
                                } else {
                                    iX = p078fc.b.X(u3.f10515b * fB2);
                                }
                                androidx.compose.ui.layout.U.g(u5, v14, v25 != null ? v25.f11483a : 0, iX - p078fc.b.X((iX - i43) * f14));
                                if (v27 != null) {
                                    androidx.compose.ui.layout.U.g(u5, v27, v25 != null ? v25.f11483a : 0, i44);
                                }
                                if (v28 != null) {
                                    androidx.compose.ui.layout.U.g(u5, v28, (i41 - (v26 != null ? v26.f11483a : 0)) - v28.f11483a, i44);
                                }
                                int i47 = (v25 != null ? v25.f11483a : 0) + (v27 != null ? v27.f11483a : 0);
                                androidx.compose.ui.layout.U.g(u5, v23, i47, i44);
                                if (v24 != null) {
                                    androidx.compose.ui.layout.U.g(u5, v24, i47, i44);
                                }
                                if (v30 != null) {
                                    androidx.compose.ui.layout.U.g(u5, v30, 0, i45);
                                }
                            }
                        });
                    }
                    i36++;
                    w3Var = this;
                    vC3 = vC3;
                    vC = vC;
                    vC4 = vC4;
                    vC5 = v3;
                    list2 = list;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i24 = i26 + 1;
            w3Var = this;
            size7 = i25;
            jM2 = jM2;
            list2 = list;
            vC4 = vC4;
            vC5 = vC5;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.H
    public final int b(InterfaceC0756m interfaceC0756m, List list, int i3) {
        return g(list, i3, new Function2() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$maxIntrinsicWidth$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
            }

            public final Integer invoke(InterfaceC0755l interfaceC0755l, int i10) {
                return Integer.valueOf(interfaceC0755l.B(i10));
            }
        });
    }

    @Override // androidx.compose.ui.layout.H
    public final int c(InterfaceC0756m interfaceC0756m, List list, int i3) {
        return f(interfaceC0756m, list, i3, new Function2() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$minIntrinsicHeight$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
            }

            public final Integer invoke(InterfaceC0755l interfaceC0755l, int i10) {
                return Integer.valueOf(interfaceC0755l.t(i10));
            }
        });
    }

    @Override // androidx.compose.ui.layout.H
    public final int d(InterfaceC0756m interfaceC0756m, List list, int i3) {
        return g(list, i3, new Function2() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$minIntrinsicWidth$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
            }

            public final Integer invoke(InterfaceC0755l interfaceC0755l, int i10) {
                return Integer.valueOf(interfaceC0755l.A(i10));
            }
        });
    }

    @Override // androidx.compose.ui.layout.H
    public final int e(InterfaceC0756m interfaceC0756m, List list, int i3) {
        return f(interfaceC0756m, list, i3, new Function2() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$maxIntrinsicHeight$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
            }

            public final Integer invoke(InterfaceC0755l interfaceC0755l, int i10) {
                return Integer.valueOf(interfaceC0755l.d(i10));
            }
        });
    }

    public final int f(InterfaceC0756m interfaceC0756m, List list, int i3, Function2 function2) {
        Object obj;
        int iB;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int i10;
        Object obj5;
        int i11;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i12);
            if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj), "Leading")) {
                break;
            }
            i12++;
        }
        InterfaceC0755l interfaceC0755l = (InterfaceC0755l) obj;
        if (interfaceC0755l != null) {
            iB = i3 == Integer.MAX_VALUE ? i3 : i3 - interfaceC0755l.B(Integer.MAX_VALUE);
            iIntValue = ((Number) function2.invoke(interfaceC0755l, Integer.valueOf(i3))).intValue();
        } else {
            iB = i3;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i13);
            if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj2), "Trailing")) {
                break;
            }
            i13++;
        }
        InterfaceC0755l interfaceC0755l2 = (InterfaceC0755l) obj2;
        if (interfaceC0755l2 != null) {
            int iB2 = interfaceC0755l2.B(Integer.MAX_VALUE);
            if (iB != Integer.MAX_VALUE) {
                iB -= iB2;
            }
            iIntValue2 = ((Number) function2.invoke(interfaceC0755l2, Integer.valueOf(i3))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i14);
            if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj3), "Label")) {
                break;
            }
            i14++;
        }
        Object obj8 = (InterfaceC0755l) obj3;
        int iIntValue3 = obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(iB))).intValue() : 0;
        int size4 = list.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i15);
            if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj4), "Prefix")) {
                break;
            }
            i15++;
        }
        InterfaceC0755l interfaceC0755l3 = (InterfaceC0755l) obj4;
        if (interfaceC0755l3 != null) {
            int iIntValue4 = ((Number) function2.invoke(interfaceC0755l3, Integer.valueOf(iB))).intValue();
            int iB3 = interfaceC0755l3.B(Integer.MAX_VALUE);
            if (iB != Integer.MAX_VALUE) {
                iB -= iB3;
            }
            i10 = iIntValue4;
        } else {
            i10 = 0;
        }
        int size5 = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i16);
            if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj5), "Suffix")) {
                break;
            }
            i16++;
        }
        InterfaceC0755l interfaceC0755l4 = (InterfaceC0755l) obj5;
        if (interfaceC0755l4 != null) {
            int iIntValue5 = ((Number) function2.invoke(interfaceC0755l4, Integer.valueOf(iB))).intValue();
            int iB4 = interfaceC0755l4.B(Integer.MAX_VALUE);
            if (iB != Integer.MAX_VALUE) {
                iB -= iB4;
            }
            i11 = iIntValue5;
        } else {
            i11 = 0;
        }
        int size6 = list.size();
        for (int i17 = 0; i17 < size6; i17++) {
            Object obj9 = list.get(i17);
            if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj9), "TextField")) {
                int iIntValue6 = ((Number) function2.invoke(obj9, Integer.valueOf(iB))).intValue();
                int size7 = list.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i18);
                    if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj6), "Hint")) {
                        break;
                    }
                    i18++;
                }
                Object obj10 = (InterfaceC0755l) obj6;
                int iIntValue7 = obj10 != null ? ((Number) function2.invoke(obj10, Integer.valueOf(iB))).intValue() : 0;
                int size8 = list.size();
                int i19 = 0;
                while (true) {
                    if (i19 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj11 = list.get(i19);
                    if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj11), "Supporting")) {
                        obj7 = obj11;
                        break;
                    }
                    i19++;
                }
                Object obj12 = (InterfaceC0755l) obj7;
                return v3.d(iIntValue6, iIntValue3, iIntValue, iIntValue2, i10, i11, iIntValue7, obj12 != null ? ((Number) function2.invoke(obj12, Integer.valueOf(i3))).intValue() : 0, this.f10540b, u3.f10514a, interfaceC0756m.b(), this.c);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
