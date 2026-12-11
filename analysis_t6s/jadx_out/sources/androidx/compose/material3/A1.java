package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.ui.layout.AbstractC0745b;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A1 implements androidx.compose.ui.layout.L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9784b;

    public /* synthetic */ A1(Object obj, int i3) {
        this.f9783a = i3;
        this.f9784b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.layout.L
    public final androidx.compose.ui.layout.I a(final androidx.compose.ui.layout.J j, ArrayList arrayList, long j2) {
        int i3;
        androidx.compose.ui.layout.V vC;
        final int iL;
        int i10 = this.f9783a;
        int i11 = 2;
        Object obj = this.f9784b;
        switch (i10) {
            case 0:
                List list = (List) arrayList.get(0);
                List list2 = (List) arrayList.get(1);
                List list3 = (List) arrayList.get(2);
                List list4 = (List) arrayList.get(3);
                List list5 = (List) arrayList.get(4);
                long jB = T.a.b(0, j2, 0, 0, 0, 10);
                float f10 = B1.c;
                float f11 = B1.f9801d;
                int i12 = -j.L(f10 + f11);
                float f12 = B1.f9799a;
                long jM = kotlin.reflect.full.a.M(i12, -j.L(2 * f12), jB);
                androidx.compose.ui.layout.G g3 = (androidx.compose.ui.layout.G) kotlin.collections.s.E0(list4);
                androidx.compose.ui.layout.V vC2 = g3 != null ? g3.C(jM) : null;
                float f13 = u3.f10515b;
                int i13 = vC2 != null ? vC2.f11483a : 0;
                androidx.compose.ui.layout.G g10 = (androidx.compose.ui.layout.G) kotlin.collections.s.E0(list5);
                androidx.compose.ui.layout.V vC3 = g10 != null ? g10.C(kotlin.reflect.full.a.N(-i13, 0, 2, jM)) : null;
                int i14 = i13 + (vC3 != null ? vC3.f11483a : 0);
                androidx.compose.ui.layout.G g11 = (androidx.compose.ui.layout.G) kotlin.collections.s.E0(list);
                if (g11 != null) {
                    i3 = 0;
                    vC = g11.C(kotlin.reflect.full.a.N(-i14, 0, 2, jM));
                } else {
                    i3 = 0;
                    vC = null;
                }
                int i15 = vC != null ? vC.f11484b : i3;
                androidx.compose.ui.layout.G g12 = (androidx.compose.ui.layout.G) kotlin.collections.s.E0(list3);
                androidx.compose.ui.layout.V vC4 = g12 != null ? g12.C(kotlin.reflect.full.a.M(-i14, -i15, jM)) : null;
                int i16 = i15 + (vC4 != null ? vC4.f11484b : i3);
                int i17 = (vC4 == null || vC4.P(AbstractC0745b.f11493a) == vC4.P(AbstractC0745b.f11494b)) ? i3 : 1;
                androidx.compose.ui.layout.G g13 = (androidx.compose.ui.layout.G) kotlin.collections.s.E0(list2);
                final androidx.compose.ui.layout.V vC5 = g13 != null ? g13.C(kotlin.reflect.full.a.M(-i14, -i16, jM)) : null;
                int i18 = vC5 != null ? 1 : i3;
                int i19 = vC4 != null ? 1 : i3;
                char c = ((i18 == 0 || i19 == 0) && i17 == 0) ? (i18 == 0 && i19 == 0) ? (char) 1 : (char) 2 : (char) 3;
                int i20 = c == 3 ? 1 : i3;
                float f14 = i20 != 0 ? B1.f9800b : f12;
                float f15 = i20 != 0 ? B1.f9800b : f12;
                final androidx.compose.foundation.layout.W w = new androidx.compose.foundation.layout.W(f10, f14, f11, f15);
                LayoutDirection layoutDirection = (LayoutDirection) obj;
                if (T.a.e(j2)) {
                    iL = T.a.i(j2);
                } else {
                    iL = j.L(w.c(layoutDirection) + w.b(layoutDirection)) + (vC2 != null ? vC2.f11483a : 0) + Math.max(vC != null ? vC.f11483a : i3, Math.max(vC5 != null ? vC5.f11483a : i3, vC4 != null ? vC4.f11483a : 0)) + (vC3 != null ? vC3.f11483a : 0);
                }
                int iMax = Math.max(Math.max(T.a.j(j2), j.L(c == 1 ? p285y.A.f38505m : c == 2 ? p285y.A.f38513u : p285y.A.f38510r)), Math.max(vC2 != null ? vC2.f11484b : 0, Math.max((vC != null ? vC.f11484b : 0) + (vC5 != null ? vC5.f11484b : 0) + (vC4 != null ? vC4.f11484b : 0), vC3 != null ? vC3.f11484b : 0)) + j.L(f15 + f14));
                int iH = T.a.h(j2);
                if (iMax > iH) {
                    iMax = iH;
                }
                final LayoutDirection layoutDirection2 = (LayoutDirection) obj;
                final androidx.compose.ui.layout.V v3 = vC4;
                final boolean z10 = i20;
                final androidx.compose.ui.layout.V v8 = vC;
                final androidx.compose.ui.layout.V v10 = vC2;
                final int i21 = iMax;
                final androidx.compose.ui.layout.V v11 = vC3;
                return j.S(iL, i21, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.ListItemKt$place$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((androidx.compose.ui.layout.U) obj2);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.layout.U u3) {
                        int iB;
                        int iB2;
                        int iL2 = j.L(AbstractC0451b.h(w, layoutDirection2));
                        int iL3 = j.L(AbstractC0451b.g(w, layoutDirection2));
                        int iL4 = j.L(w.d());
                        androidx.compose.ui.layout.V v12 = v10;
                        if (v12 != null) {
                            boolean z11 = z10;
                            int i22 = i21;
                            if (z11) {
                                iB2 = iL4;
                            } else {
                                iB2 = androidx.compose.foundation.text.o.b(1, CropImageView.DEFAULT_ASPECT_RATIO, (i22 - v12.f11484b) / 2.0f);
                            }
                            androidx.compose.ui.layout.U.g(u3, v12, iL2, iB2);
                        }
                        androidx.compose.ui.layout.V v13 = v11;
                        if (v13 != null) {
                            int i23 = iL;
                            boolean z12 = z10;
                            int i24 = i21;
                            int i25 = (i23 - iL3) - v13.f11483a;
                            if (z12) {
                                iB = iL4;
                            } else {
                                iB = androidx.compose.foundation.text.o.b(1, CropImageView.DEFAULT_ASPECT_RATIO, (i24 - v13.f11484b) / 2.0f);
                            }
                            androidx.compose.ui.layout.U.g(u3, v13, i25, iB);
                        }
                        androidx.compose.ui.layout.V v14 = v10;
                        float f16 = u3.f10515b;
                        int i26 = iL2 + (v14 != null ? v14.f11483a : 0);
                        if (!z10) {
                            androidx.compose.ui.layout.V v15 = v8;
                            int i27 = v15 != null ? v15.f11484b : 0;
                            androidx.compose.ui.layout.V v16 = vC5;
                            int i28 = i27 + (v16 != null ? v16.f11484b : 0);
                            androidx.compose.ui.layout.V v17 = v3;
                            iL4 = androidx.compose.foundation.text.o.b(1, CropImageView.DEFAULT_ASPECT_RATIO, (i21 - (i28 + (v17 != null ? v17.f11484b : 0))) / 2.0f);
                        }
                        androidx.compose.ui.layout.V v18 = vC5;
                        if (v18 != null) {
                            androidx.compose.ui.layout.U.g(u3, v18, i26, iL4);
                        }
                        androidx.compose.ui.layout.V v19 = vC5;
                        int i29 = iL4 + (v19 != null ? v19.f11484b : 0);
                        androidx.compose.ui.layout.V v20 = v8;
                        if (v20 != null) {
                            androidx.compose.ui.layout.U.g(u3, v20, i26, i29);
                        }
                        androidx.compose.ui.layout.V v21 = v8;
                        int i30 = i29 + (v21 != null ? v21.f11484b : 0);
                        androidx.compose.ui.layout.V v22 = v3;
                        if (v22 != null) {
                            androidx.compose.ui.layout.U.g(u3, v22, i26, i30);
                        }
                    }
                });
            default:
                List list6 = (List) arrayList.get(0);
                List list7 = (List) arrayList.get(1);
                List list8 = (List) arrayList.get(2);
                int i22 = T.a.i(j2);
                int size = list6.size();
                final Ref$IntRef ref$IntRef = new Ref$IntRef();
                if (size > 0) {
                    ref$IntRef.element = i22 / size;
                }
                Integer numValueOf = 0;
                int size2 = list6.size();
                for (int i23 = 0; i23 < size2; i23++) {
                    numValueOf = Integer.valueOf(Math.max(((androidx.compose.ui.layout.G) list6.get(i23)).d(ref$IntRef.element), numValueOf.intValue()));
                }
                int iIntValue = numValueOf.intValue();
                C0615p3 c0615p3 = (C0615p3) obj;
                ArrayList arrayList2 = new ArrayList(size);
                int i24 = 0;
                while (i24 < size) {
                    T.e eVar = new T.e(j.b0(Math.min(((androidx.compose.ui.layout.G) list6.get(i24)).B(iIntValue), ref$IntRef.element)) - (AbstractC0600m3.c * i11));
                    T.e eVar2 = new T.e(24);
                    if (eVar.compareTo(eVar2) < 0) {
                        eVar = eVar2;
                    }
                    arrayList2.add(new C0605n3(j.b0(ref$IntRef.element) * i24, j.b0(ref$IntRef.element), eVar.f4783a));
                    i24++;
                    i11 = 2;
                }
                c0615p3.f10393a.setValue(arrayList2);
                final ArrayList arrayList3 = new ArrayList(list6.size());
                int size3 = list6.size();
                int iF = 0;
                while (iF < size3) {
                    androidx.compose.ui.layout.G g14 = (androidx.compose.ui.layout.G) list6.get(iF);
                    int i25 = ref$IntRef.element;
                    iF = androidx.appcompat.widget.d1.f(g14, T.a.a(i25, i25, iIntValue, iIntValue), arrayList3, iF, 1);
                    iIntValue = iIntValue;
                }
                final int i26 = iIntValue;
                final ArrayList arrayList4 = new ArrayList(list7.size());
                int size4 = list7.size();
                int iF2 = 0;
                while (iF2 < size4) {
                    iF2 = androidx.appcompat.widget.d1.f((androidx.compose.ui.layout.G) list7.get(iF2), T.a.b(0, j2, 0, 0, 0, 11), arrayList4, iF2, 1);
                }
                final ArrayList arrayList5 = new ArrayList(list8.size());
                int size5 = list8.size();
                int iF3 = 0;
                while (iF3 < size5) {
                    androidx.compose.ui.layout.G g15 = (androidx.compose.ui.layout.G) list8.get(iF3);
                    int i27 = ref$IntRef.element;
                    int i28 = i26;
                    i26 = i28;
                    iF3 = androidx.appcompat.widget.d1.f(g15, T.a.b(i27, j2, i27, 0, i28, 4), arrayList5, iF3, 1);
                }
                return j.S(i22, i26, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.TabRowKt$TabRowImpl$1$2$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((androidx.compose.ui.layout.U) obj2);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.layout.U u3) {
                        List<androidx.compose.ui.layout.V> list9 = arrayList3;
                        Ref$IntRef ref$IntRef2 = ref$IntRef;
                        int size6 = list9.size();
                        for (int i29 = 0; i29 < size6; i29++) {
                            androidx.compose.ui.layout.U.g(u3, list9.get(i29), ref$IntRef2.element * i29, 0);
                        }
                        List<androidx.compose.ui.layout.V> list10 = arrayList4;
                        int i30 = i26;
                        int size7 = list10.size();
                        for (int i31 = 0; i31 < size7; i31++) {
                            androidx.compose.ui.layout.V v12 = list10.get(i31);
                            androidx.compose.ui.layout.U.g(u3, v12, 0, i30 - v12.f11484b);
                        }
                        List<androidx.compose.ui.layout.V> list11 = arrayList5;
                        int i32 = i26;
                        int size8 = list11.size();
                        for (int i33 = 0; i33 < size8; i33++) {
                            androidx.compose.ui.layout.V v13 = list11.get(i33);
                            androidx.compose.ui.layout.U.g(u3, v13, 0, i32 - v13.f11484b);
                        }
                    }
                });
        }
    }
}
