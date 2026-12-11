package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0755l;
import androidx.compose.ui.layout.InterfaceC0756m;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.material3.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0589k2 implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f10314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10315b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.foundation.layout.U f10316d;

    public C0589k2(Function1 function1, boolean z10, float f10, androidx.compose.foundation.layout.U u3) {
        this.f10314a = function1;
        this.f10315b = z10;
        this.c = f10;
        this.f10316d = u3;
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
        String str;
        final androidx.compose.ui.layout.V vC;
        final C0589k2 c0589k2 = this;
        List list2 = list;
        androidx.compose.foundation.layout.U u3 = c0589k2.f10316d;
        int iL = j.L(u3.a());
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
        androidx.compose.ui.layout.V vC2 = g3 != null ? g3.C(jB) : null;
        float f10 = u3.f10515b;
        int i11 = vC2 != null ? vC2.f11483a : 0;
        int iMax = Math.max(0, vC2 != null ? vC2.f11484b : 0);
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
        androidx.compose.ui.layout.V vC3 = g10 != null ? g10.C(kotlin.reflect.full.a.N(-i11, 0, 2, jB)) : null;
        int i13 = i11 + (vC3 != null ? vC3.f11483a : 0);
        int iMax2 = Math.max(iMax, vC3 != null ? vC3.f11484b : 0);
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
        androidx.compose.ui.layout.V vC4 = g11 != null ? g11.C(kotlin.reflect.full.a.N(-i13, 0, 2, jB)) : null;
        int i15 = (vC4 != null ? vC4.f11483a : 0) + i13;
        int iMax3 = Math.max(iMax2, vC4 != null ? vC4.f11484b : 0);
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
        androidx.compose.ui.layout.V vC5 = g12 != null ? g12.C(kotlin.reflect.full.a.N(-i15, 0, 2, jB)) : null;
        int i18 = i15 + (vC5 != null ? vC5.f11483a : 0);
        int iMax4 = Math.max(iMax3, vC5 != null ? vC5.f11484b : 0);
        int iL2 = j.L(u3.c(j.getLayoutDirection())) + j.L(u3.b(j.getLayoutDirection()));
        int i19 = -i18;
        int iL3 = ve.a.L(i19 - iL2, c0589k2.c, -iL2);
        int i20 = -iL;
        long jM = kotlin.reflect.full.a.M(iL3, i20, jB);
        int size5 = list2.size();
        int i21 = 0;
        while (true) {
            if (i21 >= size5) {
                i3 = iL;
                obj5 = null;
                break;
            }
            obj5 = list2.get(i21);
            int i22 = i21;
            i3 = iL;
            if (kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj5), "Label")) {
                break;
            }
            i21 = i22 + 1;
            iL = i3;
        }
        androidx.compose.ui.layout.G g13 = (androidx.compose.ui.layout.G) obj5;
        androidx.compose.ui.layout.V vC6 = g13 != null ? g13.C(jM) : null;
        if (vC6 != null) {
            c0589k2.f10314a.invoke(new F.f(com.bumptech.glide.d.a(vC6.f11483a, vC6.f11484b)));
        }
        int size6 = list2.size();
        int i23 = 0;
        while (true) {
            if (i23 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list2.get(i23);
            int i24 = size6;
            if (kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj6), "Supporting")) {
                break;
            }
            i23++;
            size6 = i24;
        }
        androidx.compose.ui.layout.G g14 = (androidx.compose.ui.layout.G) obj6;
        int iT = g14 != null ? g14.t(T.a.k(j2)) : 0;
        int iMax5 = Math.max((vC6 != null ? vC6.f11484b : 0) / 2, j.L(u3.d()));
        int i25 = (i20 - iMax5) - iT;
        int i26 = iMax5;
        long jB2 = T.a.b(0, kotlin.reflect.full.a.M(i19, i25, j2), 0, 0, 0, 11);
        int size7 = list2.size();
        int i27 = 0;
        while (i27 < size7) {
            int i28 = size7;
            androidx.compose.ui.layout.G g15 = (androidx.compose.ui.layout.G) list2.get(i27);
            int i29 = i26;
            int i30 = i27;
            if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g15), "TextField")) {
                androidx.compose.ui.layout.V vC7 = g15.C(jB2);
                long jB3 = T.a.b(0, jB2, 0, 0, 0, 14);
                int size8 = list2.size();
                int i31 = 0;
                while (true) {
                    if (i31 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list2.get(i31);
                    int i32 = size8;
                    int i33 = i31;
                    if (kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj7), "Hint")) {
                        break;
                    }
                    i31 = i33 + 1;
                    size8 = i32;
                }
                androidx.compose.ui.layout.G g16 = (androidx.compose.ui.layout.G) obj7;
                final androidx.compose.ui.layout.V vC8 = g16 != null ? g16.C(jB3) : null;
                int iMax6 = Math.max(iMax4, Math.max(vC7.f11484b, vC8 != null ? vC8.f11484b : 0) + i29 + i3);
                int i34 = vC2 != null ? vC2.f11483a : 0;
                int i35 = vC3 != null ? vC3.f11483a : 0;
                androidx.compose.ui.layout.V v3 = vC4;
                int i36 = vC4 != null ? v3.f11483a : 0;
                int i37 = vC5 != null ? vC5.f11483a : 0;
                final int iE = AbstractC0584j2.e(i34, i35, i36, i37, vC7.f11483a, vC6 != null ? vC6.f11483a : 0, vC8 != null ? vC8.f11483a : 0, c0589k2.c, j2, j.b(), c0589k2.f10316d);
                int i38 = 0;
                long jB4 = T.a.b(0, kotlin.reflect.full.a.N(0, -iMax6, 1, jB), iE, 0, 0, 9);
                if (g14 != null) {
                    vC = g14.C(jB4);
                    str = "Collection contains no element matching the predicate.";
                } else {
                    str = "Collection contains no element matching the predicate.";
                    vC = null;
                }
                int i39 = vC != null ? vC.f11484b : 0;
                int i40 = vC2 != null ? vC2.f11484b : 0;
                if (vC3 != null) {
                    i38 = vC3.f11484b;
                }
                final androidx.compose.ui.layout.V v8 = vC2;
                final androidx.compose.ui.layout.V v10 = vC6;
                final int iD = AbstractC0584j2.d(i40, i38, v3 != null ? v3.f11484b : i38, vC5 != null ? vC5.f11484b : i38, vC7.f11484b, vC6 != null ? vC6.f11484b : i38, vC8 != null ? vC8.f11484b : i38, vC != null ? vC.f11484b : i38, c0589k2.c, j2, j.b(), c0589k2.f10316d);
                int i41 = iD - i39;
                int size9 = list2.size();
                int i42 = i38;
                while (i42 < size9) {
                    androidx.compose.ui.layout.G g17 = (androidx.compose.ui.layout.G) list2.get(i42);
                    if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g17), "Container")) {
                        final androidx.compose.ui.layout.V vC9 = g17.C(kotlin.reflect.full.a.a(iE != Integer.MAX_VALUE ? iE : i38, iE, i41 != Integer.MAX_VALUE ? i41 : 0, i41));
                        final androidx.compose.ui.layout.V v11 = vC5;
                        final androidx.compose.ui.layout.V v12 = vC3;
                        final androidx.compose.ui.layout.V v13 = vC7;
                        final androidx.compose.ui.layout.V v14 = v3;
                        return j.S(iE, iD, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$measure$2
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
                                int iB;
                                int i43 = iD;
                                int i44 = iE;
                                androidx.compose.ui.layout.V v15 = v8;
                                androidx.compose.ui.layout.V v16 = v12;
                                androidx.compose.ui.layout.V v17 = v14;
                                androidx.compose.ui.layout.V v18 = v11;
                                androidx.compose.ui.layout.V v19 = v13;
                                androidx.compose.ui.layout.V v20 = v10;
                                androidx.compose.ui.layout.V v21 = vC8;
                                androidx.compose.ui.layout.V v22 = vC9;
                                androidx.compose.ui.layout.V v23 = vC;
                                C0589k2 c0589k3 = c0589k2;
                                float f12 = c0589k3.c;
                                boolean z10 = c0589k3.f10315b;
                                float fB = j.b();
                                LayoutDirection layoutDirection = j.getLayoutDirection();
                                androidx.compose.foundation.layout.U u9 = c0589k2.f10316d;
                                float f13 = AbstractC0584j2.f10299a;
                                androidx.compose.ui.layout.U.f(u5, v22, T.i.f4791b);
                                float f14 = u3.f10515b;
                                int i45 = i43 - (v23 != null ? v23.f11484b : 0);
                                int iX = p078fc.b.X(u9.d() * fB);
                                int iX2 = p078fc.b.X(AbstractC0451b.h(u9, layoutDirection) * fB);
                                float f15 = u3.c * fB;
                                if (v15 != null) {
                                    androidx.compose.ui.layout.U.g(u5, v15, 0, androidx.compose.foundation.text.o.b(1, CropImageView.DEFAULT_ASPECT_RATIO, (i45 - v15.f11484b) / 2.0f));
                                }
                                if (v16 != null) {
                                    int i46 = i44 - v16.f11483a;
                                    float f16 = (i45 - v16.f11484b) / 2.0f;
                                    f11 = CropImageView.DEFAULT_ASPECT_RATIO;
                                    androidx.compose.ui.layout.U.g(u5, v16, i46, androidx.compose.foundation.text.o.b(1, CropImageView.DEFAULT_ASPECT_RATIO, f16));
                                } else {
                                    f11 = CropImageView.DEFAULT_ASPECT_RATIO;
                                }
                                if (v20 != null) {
                                    if (z10) {
                                        iB = androidx.compose.foundation.text.o.b(1, f11, (i45 - v20.f11484b) / 2.0f);
                                    } else {
                                        iB = iX;
                                    }
                                    int iL4 = ve.a.L(iB, f12, -(v20.f11484b / 2));
                                    if (v15 != null) {
                                        f11 = (1 - f12) * (v15.f11483a - f15);
                                    }
                                    androidx.compose.ui.layout.U.g(u5, v20, p078fc.b.X(f11) + iX2, iL4);
                                }
                                if (v17 != null) {
                                    androidx.compose.ui.layout.U.g(u5, v17, v15 != null ? v15.f11483a : 0, AbstractC0584j2.f(z10, i45, iX, v20, v17));
                                }
                                if (v18 != null) {
                                    androidx.compose.ui.layout.U.g(u5, v18, (i44 - (v16 != null ? v16.f11483a : 0)) - v18.f11483a, AbstractC0584j2.f(z10, i45, iX, v20, v18));
                                }
                                int i47 = (v15 != null ? v15.f11483a : 0) + (v17 != null ? v17.f11483a : 0);
                                androidx.compose.ui.layout.U.g(u5, v19, i47, AbstractC0584j2.f(z10, i45, iX, v20, v19));
                                if (v21 != null) {
                                    androidx.compose.ui.layout.U.g(u5, v21, i47, AbstractC0584j2.f(z10, i45, iX, v20, v21));
                                }
                                if (v23 != null) {
                                    androidx.compose.ui.layout.U.g(u5, v23, 0, i45);
                                }
                            }
                        });
                    }
                    i42++;
                    c0589k2 = this;
                    v3 = v3;
                    vC7 = vC7;
                    vC8 = vC8;
                    vC5 = vC5;
                    list2 = list;
                }
                throw new NoSuchElementException(str);
            }
            i27 = i30 + 1;
            c0589k2 = this;
            i26 = i29;
            jB2 = jB2;
            vC5 = vC5;
            vC4 = vC4;
            size7 = i28;
            list2 = list;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.H
    public final int b(InterfaceC0756m interfaceC0756m, List list, int i3) {
        return g(interfaceC0756m, list, i3, new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$maxIntrinsicWidth$1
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
        return f(interfaceC0756m, list, i3, new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$minIntrinsicHeight$1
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
        return g(interfaceC0756m, list, i3, new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$minIntrinsicWidth$1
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
        return f(interfaceC0756m, list, i3, new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$maxIntrinsicHeight$1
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
        int iIntValue3;
        Object obj5;
        int i10;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i11);
            if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj), "Leading")) {
                break;
            }
            i11++;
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
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i12);
            if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj2), "Trailing")) {
                break;
            }
            i12++;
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
        int i13 = 0;
        while (true) {
            if (i13 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i13);
            if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj3), "Label")) {
                break;
            }
            i13++;
        }
        Object obj8 = (InterfaceC0755l) obj3;
        int iIntValue4 = obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(ve.a.L(iB, this.c, i3)))).intValue() : 0;
        int size4 = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i14);
            if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj4), "Prefix")) {
                break;
            }
            i14++;
        }
        InterfaceC0755l interfaceC0755l3 = (InterfaceC0755l) obj4;
        if (interfaceC0755l3 != null) {
            iIntValue3 = ((Number) function2.invoke(interfaceC0755l3, Integer.valueOf(iB))).intValue();
            int iB3 = interfaceC0755l3.B(Integer.MAX_VALUE);
            if (iB != Integer.MAX_VALUE) {
                iB -= iB3;
            }
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i15);
            if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj5), "Suffix")) {
                break;
            }
            i15++;
        }
        InterfaceC0755l interfaceC0755l4 = (InterfaceC0755l) obj5;
        if (interfaceC0755l4 != null) {
            int iIntValue5 = ((Number) function2.invoke(interfaceC0755l4, Integer.valueOf(iB))).intValue();
            int iB4 = interfaceC0755l4.B(Integer.MAX_VALUE);
            if (iB != Integer.MAX_VALUE) {
                iB -= iB4;
            }
            i10 = iIntValue5;
        } else {
            i10 = 0;
        }
        int size6 = list.size();
        for (int i16 = 0; i16 < size6; i16++) {
            Object obj9 = list.get(i16);
            if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj9), "TextField")) {
                int iIntValue6 = ((Number) function2.invoke(obj9, Integer.valueOf(iB))).intValue();
                int size7 = list.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i17);
                    if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj6), "Hint")) {
                        break;
                    }
                    i17++;
                }
                Object obj10 = (InterfaceC0755l) obj6;
                int iIntValue7 = obj10 != null ? ((Number) function2.invoke(obj10, Integer.valueOf(iB))).intValue() : 0;
                int size8 = list.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj11 = list.get(i18);
                    if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj11), "Supporting")) {
                        obj7 = obj11;
                        break;
                    }
                    i18++;
                }
                Object obj12 = (InterfaceC0755l) obj7;
                return AbstractC0584j2.d(iIntValue, iIntValue2, iIntValue3, i10, iIntValue6, iIntValue4, iIntValue7, obj12 != null ? ((Number) function2.invoke(obj12, Integer.valueOf(i3))).intValue() : 0, this.c, u3.f10514a, interfaceC0756m.b(), this.f10316d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int g(InterfaceC0756m interfaceC0756m, List list, int i3, Function2 function2) {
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
                    if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj4), "Leading")) {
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
                    if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj5), "Prefix")) {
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
                    if (kotlin.jvm.internal.h.b(u3.d((InterfaceC0755l) obj6), "Suffix")) {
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
                return AbstractC0584j2.e(iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, interfaceC0755l6 != null ? ((Number) function2.invoke(interfaceC0755l6, Integer.valueOf(i3))).intValue() : 0, this.c, u3.f10514a, interfaceC0756m.b(), this.f10316d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
