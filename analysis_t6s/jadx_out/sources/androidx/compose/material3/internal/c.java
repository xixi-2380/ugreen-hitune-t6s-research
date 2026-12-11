package androidx.compose.material3.internal;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.layout.G;
import androidx.compose.ui.layout.H;
import androidx.compose.ui.layout.I;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.E;
import kotlin.collections.t;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f10280a = new c();

    @Override // androidx.compose.ui.layout.H
    public final I a(J j, List list, long j2) {
        int iMax;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return j.S(0, 0, E.J(), new Function1() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$SimpleStack$1$1
                public final void invoke(U u3) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((U) obj);
                    return m.f33901a;
                }
            });
        }
        if (size == 1) {
            final V vC = ((G) list.get(0)).C(j2);
            return j.S(vC.f11483a, vC.f11484b, E.J(), new Function1() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$SimpleStack$1$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((U) obj);
                    return m.f33901a;
                }

                public final void invoke(U u3) {
                    U.g(u3, vC, 0, 0);
                }
            });
        }
        final ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iF = 0;
        while (iF < size2) {
            iF = d1.f((G) list.get(iF), j2, arrayList, iF, 1);
        }
        int iA0 = t.a0(arrayList);
        if (iA0 >= 0) {
            int iMax2 = 0;
            iMax = 0;
            while (true) {
                V v3 = (V) arrayList.get(i3);
                iMax2 = Math.max(iMax2, v3.f11483a);
                iMax = Math.max(iMax, v3.f11484b);
                if (i3 == iA0) {
                    break;
                }
                i3++;
            }
            i3 = iMax2;
        } else {
            iMax = 0;
        }
        return j.S(i3, iMax, E.J(), new Function1() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$SimpleStack$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U) obj);
                return m.f33901a;
            }

            public final void invoke(U u3) {
                int iA1 = t.a0(arrayList);
                if (iA1 < 0) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    U.g(u3, arrayList.get(i10), 0, 0);
                    if (i10 == iA1) {
                        return;
                    } else {
                        i10++;
                    }
                }
            }
        });
    }
}
