package androidx.compose.ui.layout;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.node.AbstractC0793z;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Y extends AbstractC0793z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y f11489b = new Y("Undefined intrinsics block and it is required");

    @Override // androidx.compose.ui.layout.H
    public final I a(J j, List list, long j2) {
        if (list.isEmpty()) {
            return j.S(T.a.k(j2), T.a.j(j2), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$1
                public final void invoke(U u3) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((U) obj);
                    return kotlin.m.f33901a;
                }
            });
        }
        if (list.size() == 1) {
            final V vC = ((G) list.get(0)).C(j2);
            return j.S(kotlin.reflect.full.a.n(vC.f11483a, j2), kotlin.reflect.full.a.m(vC.f11484b, j2), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((U) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(U u3) {
                    U.h(u3, vC, 0, 0);
                }
            });
        }
        final ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iF = 0;
        while (iF < size) {
            iF = d1.f((G) list.get(iF), j2, arrayList, iF, 1);
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i3 = 0; i3 < size2; i3++) {
            V v3 = (V) arrayList.get(i3);
            iMax = Math.max(v3.f11483a, iMax);
            iMax2 = Math.max(v3.f11484b, iMax2);
        }
        return j.S(kotlin.reflect.full.a.n(iMax, j2), kotlin.reflect.full.a.m(iMax2, j2), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(U u3) {
                List<V> list2 = arrayList;
                int size3 = list2.size();
                for (int i10 = 0; i10 < size3; i10++) {
                    U.h(u3, list2.get(i10), 0, 0);
                }
            }
        });
    }
}
