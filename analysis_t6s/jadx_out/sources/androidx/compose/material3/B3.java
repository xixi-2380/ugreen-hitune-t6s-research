package androidx.compose.material3;

import androidx.compose.ui.layout.AbstractC0760q;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B3 implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f9814a;

    public B3(float f10) {
        this.f9814a = f10;
    }

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(androidx.compose.ui.layout.J j, List list, final long j2) {
        Object obj;
        Object obj2;
        final float fK0 = j.k0(this.f9814a);
        long jB = T.a.b(0, j2, 0, 0, 0, 10);
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i3 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj3 = list.get(i10);
            androidx.compose.ui.layout.G g3 = (androidx.compose.ui.layout.G) obj3;
            if (AbstractC0760q.h(g3) != LayoutId.Selector && AbstractC0760q.h(g3) != LayoutId.InnerCircle) {
                arrayList.add(obj3);
            }
        }
        final ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int iF = 0; iF < size2; iF = androidx.appcompat.widget.d1.f((androidx.compose.ui.layout.G) arrayList.get(iF), jB, arrayList2, iF, 1)) {
        }
        int size3 = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size3) {
                obj = null;
                break;
            }
            obj = list.get(i11);
            if (AbstractC0760q.h((androidx.compose.ui.layout.G) obj) == LayoutId.Selector) {
                break;
            }
            i11++;
        }
        androidx.compose.ui.layout.G g10 = (androidx.compose.ui.layout.G) obj;
        int size4 = list.size();
        while (true) {
            if (i3 >= size4) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i3);
            if (AbstractC0760q.h((androidx.compose.ui.layout.G) obj2) == LayoutId.InnerCircle) {
                break;
            }
            i3++;
        }
        androidx.compose.ui.layout.G g11 = (androidx.compose.ui.layout.G) obj2;
        final float size5 = 6.2831855f / arrayList2.size();
        final androidx.compose.ui.layout.V vC = g10 != null ? g10.C(jB) : null;
        final androidx.compose.ui.layout.V vC2 = g11 != null ? g11.C(jB) : null;
        return j.S(T.a.k(j2), T.a.j(j2), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.TimePickerKt$CircularLayout$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                invoke((androidx.compose.ui.layout.U) obj4);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.layout.U u3) {
                androidx.compose.ui.layout.V v3 = vC;
                int i12 = 0;
                if (v3 != null) {
                    androidx.compose.ui.layout.U.d(u3, v3, 0, 0);
                }
                List<androidx.compose.ui.layout.V> list2 = arrayList2;
                long j3 = j2;
                float f10 = fK0;
                float f11 = size5;
                int size6 = list2.size();
                while (i12 < size6) {
                    androidx.compose.ui.layout.V v8 = list2.get(i12);
                    double d10 = f10;
                    double d11 = ((double) (i12 * f11)) - 1.5707963267948966d;
                    androidx.compose.ui.layout.U.d(u3, v8, p078fc.b.W((Math.cos(d11) * d10) + ((double) ((T.a.i(j3) / 2) - (v8.f11483a / 2)))), p078fc.b.W((Math.sin(d11) * d10) + ((double) ((T.a.h(j3) / 2) - (v8.f11484b / 2)))));
                    i12++;
                    list2 = list2;
                }
                androidx.compose.ui.layout.V v10 = vC2;
                if (v10 != null) {
                    androidx.compose.ui.layout.U.d(u3, v10, (T.a.k(j2) - vC2.f11483a) / 2, (T.a.j(j2) - vC2.f11484b) / 2);
                }
            }
        });
    }
}
