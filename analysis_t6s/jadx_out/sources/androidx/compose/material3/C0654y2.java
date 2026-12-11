package androidx.compose.material3;

import androidx.compose.animation.core.C0373a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.material3.y2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0654y2 implements androidx.compose.ui.layout.L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f10570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0373a f10571b;
    public Integer c;

    public C0654y2(kotlinx.coroutines.internal.e eVar) {
        this.f10570a = eVar;
    }

    @Override // androidx.compose.ui.layout.L
    public final androidx.compose.ui.layout.I a(final androidx.compose.ui.layout.J j, ArrayList arrayList, long j2) {
        Object obj;
        Object obj2;
        Object obj3;
        int i3 = 0;
        List list = (List) arrayList.get(0);
        int i10 = 1;
        List list2 = (List) arrayList.get(1);
        final ArrayList arrayList2 = new ArrayList(list.size());
        int size = list.size();
        int iF = 0;
        while (iF < size) {
            iF = androidx.appcompat.widget.d1.f((androidx.compose.ui.layout.G) list.get(iF), j2, arrayList2, iF, 1);
        }
        if (!arrayList2.isEmpty()) {
            obj = arrayList2.get(0);
            int i11 = ((androidx.compose.ui.layout.V) obj).f11483a;
            int iA0 = kotlin.collections.t.a0(arrayList2);
            if (1 <= iA0) {
                int i12 = 1;
                while (true) {
                    Object obj4 = arrayList2.get(i12);
                    int i13 = ((androidx.compose.ui.layout.V) obj4).f11483a;
                    if (i11 < i13) {
                        obj = obj4;
                        i11 = i13;
                    }
                    if (i12 == iA0) {
                        break;
                    }
                    i12++;
                }
            }
        } else {
            obj = null;
        }
        androidx.compose.ui.layout.V v3 = (androidx.compose.ui.layout.V) obj;
        int i14 = v3 != null ? v3.f11483a : 0;
        final ArrayList arrayList3 = new ArrayList(list2.size());
        int size2 = list2.size();
        int iF2 = 0;
        while (iF2 < size2) {
            ArrayList arrayList4 = arrayList3;
            iF2 = androidx.appcompat.widget.d1.f((androidx.compose.ui.layout.G) list2.get(iF2), j2, arrayList4, iF2, 1);
            arrayList3 = arrayList4;
        }
        if (!arrayList3.isEmpty()) {
            obj2 = arrayList3.get(0);
            int i15 = ((androidx.compose.ui.layout.V) obj2).f11483a;
            int iA1 = kotlin.collections.t.a0(arrayList3);
            if (1 <= iA1) {
                int i16 = 1;
                while (true) {
                    Object obj5 = arrayList3.get(i16);
                    int i17 = ((androidx.compose.ui.layout.V) obj5).f11483a;
                    if (i15 < i17) {
                        obj2 = obj5;
                        i15 = i17;
                    }
                    if (i16 == iA1) {
                        break;
                    }
                    i16++;
                }
            }
        } else {
            obj2 = null;
        }
        androidx.compose.ui.layout.V v8 = (androidx.compose.ui.layout.V) obj2;
        Integer numValueOf = v8 != null ? Integer.valueOf(v8.f11483a) : null;
        if (!arrayList3.isEmpty()) {
            obj3 = arrayList3.get(0);
            int i18 = ((androidx.compose.ui.layout.V) obj3).f11484b;
            int iA2 = kotlin.collections.t.a0(arrayList3);
            if (1 <= iA2) {
                while (true) {
                    Object obj6 = arrayList3.get(i10);
                    int i19 = ((androidx.compose.ui.layout.V) obj6).f11484b;
                    if (i18 < i19) {
                        obj3 = obj6;
                        i18 = i19;
                    }
                    if (i10 == iA2) {
                        break;
                    }
                    i10++;
                }
            }
        } else {
            obj3 = null;
        }
        androidx.compose.ui.layout.V v10 = (androidx.compose.ui.layout.V) obj3;
        final int i20 = v10 != null ? v10.f11484b : 0;
        float f10 = C0658z2.c;
        int iMax = Math.max(j.L(f10), i14);
        float f11 = A2.f9785a;
        int iL = j.L(f11) + iMax + (numValueOf != null ? numValueOf.intValue() : 0);
        if (i14 == 0) {
            i3 = (-(j.L(f11) + j.L(f10))) / 2;
        }
        final int i21 = i3;
        Integer num = this.c;
        if (num == null) {
            this.c = Integer.valueOf(i21);
        } else {
            C0373a c0373a = this.f10571b;
            if (c0373a == null) {
                c0373a = new C0373a(num, androidx.compose.animation.core.b0.f8221b, null, 12);
                this.f10571b = c0373a;
            }
            if (((Number) c0373a.f8204e.getValue()).intValue() != i21) {
                kotlinx.coroutines.D.A(this.f10570a, null, null, new SegmentedButtonContentMeasurePolicy$measure$1(c0373a, i21, null), 3);
            }
        }
        return j.S(iL, i20, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.SegmentedButtonContentMeasurePolicy$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj7) {
                invoke((androidx.compose.ui.layout.U) obj7);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.layout.U u3) {
                List<androidx.compose.ui.layout.V> list3 = arrayList2;
                int i22 = i20;
                int size3 = list3.size();
                for (int i23 = 0; i23 < size3; i23++) {
                    androidx.compose.ui.layout.V v11 = list3.get(i23);
                    androidx.compose.ui.layout.U.d(u3, v11, 0, (i22 - v11.f11484b) / 2);
                }
                int iL2 = j.L(A2.f9785a) + j.L(C0658z2.c);
                C0373a c0373a2 = this.f10571b;
                int iIntValue = iL2 + (c0373a2 != null ? ((Number) c0373a2.d()).intValue() : i21);
                List<androidx.compose.ui.layout.V> list4 = arrayList3;
                int i24 = i20;
                int size4 = list4.size();
                for (int i25 = 0; i25 < size4; i25++) {
                    androidx.compose.ui.layout.V v12 = list4.get(i25);
                    androidx.compose.ui.layout.U.d(u3, v12, iIntValue, (i24 - v12.f11484b) / 2);
                }
            }
        });
    }
}
