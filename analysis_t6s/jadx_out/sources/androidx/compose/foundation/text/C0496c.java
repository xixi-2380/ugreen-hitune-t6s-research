package androidx.compose.foundation.text;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.text.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0496c implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0496c f9231a = new C0496c();

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(androidx.compose.ui.layout.J j, List list, long j2) {
        final ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iF = 0;
        while (iF < size) {
            iF = d1.f((androidx.compose.ui.layout.G) list.get(iF), j2, arrayList, iF, 1);
        }
        return j.S(T.a.i(j2), T.a.h(j2), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$1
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
                int size2 = list2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    U.g(u3, list2.get(i3), 0, 0);
                }
            }
        });
    }
}
