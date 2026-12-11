package androidx.compose.foundation.text;

import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p051dc.a f9219a;

    public K(p051dc.a aVar) {
        this.f9219a = aVar;
    }

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(androidx.compose.ui.layout.J j, List list, long j2) {
        List list2 = (List) this.f9219a.invoke();
        final ArrayList arrayList = null;
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size = list2.size();
            for (int i3 = 0; i3 < size; i3++) {
                F.d dVar = (F.d) list2.get(i3);
                Pair pair = dVar != null ? new Pair(((androidx.compose.ui.layout.G) list.get(i3)).C(kotlin.reflect.full.a.b((int) Math.floor(dVar.g()), (int) Math.floor(dVar.d()), 5)), new T.i(ve.a.k(p078fc.b.X(dVar.f1555a), p078fc.b.X(dVar.f1556b)))) : null;
                if (pair != null) {
                    arrayList2.add(pair);
                }
            }
            arrayList = arrayList2;
        }
        return j.S(T.a.i(j2), T.a.h(j2), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.text.TextMeasurePolicy$measure$1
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
                List<Pair<V, T.i>> list3 = arrayList;
                if (list3 != null) {
                    int size2 = list3.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        Pair<V, T.i> pair2 = list3.get(i10);
                        U.f(u3, pair2.component1(), pair2.component2().f4792a);
                    }
                }
            }
        });
    }
}
