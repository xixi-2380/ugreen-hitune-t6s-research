package androidx.compose.foundation.pager;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0674e0;
import androidx.compose.runtime.C0676f0;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import java.util.List;
import kotlin.collections.t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends o {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final C0682i0 f9147E;

    static {
        androidx.compose.runtime.saveable.a.b(new Function1() { // from class: androidx.compose.foundation.pager.PagerStateImpl$Companion$Saver$2
            @Override // kotlin.jvm.functions.Function1
            public final p invoke(final List<? extends Object> list) {
                Object obj = list.get(0);
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj).intValue();
                Object obj2 = list.get(1);
                kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.Float");
                return new p(iIntValue, ((Float) obj2).floatValue(), new p051dc.a() { // from class: androidx.compose.foundation.pager.PagerStateImpl$Companion$Saver$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Integer invoke() {
                        Object obj3 = list.get(2);
                        kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type kotlin.Int");
                        return (Integer) obj3;
                    }
                });
            }
        }, new Function2() { // from class: androidx.compose.foundation.pager.PagerStateImpl$Companion$Saver$1
            @Override // kotlin.jvm.functions.Function2
            public final List<Object> invoke(androidx.compose.runtime.saveable.l lVar, p pVar) {
                return t.b0(Integer.valueOf(((C0676f0) pVar.f9129e.c).k()), Float.valueOf(((C0674e0) pVar.f9129e.f3956d).k()), Integer.valueOf(pVar.j()));
            }
        });
    }

    public p(int i3, float f10, p051dc.a aVar) {
        super(i3, f10);
        this.f9147E = C0663c.J(aVar, T.f10671f);
    }

    @Override // androidx.compose.foundation.pager.o
    public final int j() {
        return ((Number) ((p051dc.a) this.f9147E.getValue()).invoke()).intValue();
    }
}
