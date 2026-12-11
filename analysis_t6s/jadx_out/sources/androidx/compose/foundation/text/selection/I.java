package androidx.compose.foundation.text.selection;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class I implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I f9395a = new I();

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(androidx.compose.ui.layout.J j, List list, long j2) {
        final ArrayList arrayList = new ArrayList(list.size());
        Integer numValueOf = 0;
        int size = list.size();
        int iF = 0;
        while (iF < size) {
            iF = d1.f((androidx.compose.ui.layout.G) list.get(iF), j2, arrayList, iF, 1);
        }
        int size2 = arrayList.size();
        Integer numValueOf2 = numValueOf;
        for (int i3 = 0; i3 < size2; i3++) {
            numValueOf2 = Integer.valueOf(Math.max(numValueOf2.intValue(), ((V) arrayList.get(i3)).f11483a));
        }
        int iIntValue = numValueOf2.intValue();
        int size3 = arrayList.size();
        for (int i10 = 0; i10 < size3; i10++) {
            numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((V) arrayList.get(i10)).f11484b));
        }
        return j.S(iIntValue, numValueOf.intValue(), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.text.selection.SimpleLayoutKt$SimpleLayout$1$1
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
                int size4 = list2.size();
                for (int i11 = 0; i11 < size4; i11++) {
                    U.d(u3, list2.get(i11), 0, 0);
                }
            }
        });
    }
}
