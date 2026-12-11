package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.R0;
import androidx.compose.runtime.T;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class H implements androidx.compose.runtime.saveable.g, androidx.compose.runtime.saveable.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.saveable.h f8932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0682i0 f8933b;
    public final LinkedHashSet c;

    public H(final androidx.compose.runtime.saveable.g gVar, Map map) {
        Function1 function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Object obj) {
                androidx.compose.runtime.saveable.g gVar2 = gVar;
                return Boolean.valueOf(gVar2 != null ? gVar2.c(obj) : true);
            }
        };
        R0 r3 = androidx.compose.runtime.saveable.i.f10892a;
        this.f8932a = new androidx.compose.runtime.saveable.h(map, function1);
        this.f8933b = C0663c.J(null, T.f10671f);
        this.c = new LinkedHashSet();
    }

    @Override // androidx.compose.runtime.saveable.c
    public final void a(Object obj) {
        androidx.compose.runtime.saveable.c cVar = (androidx.compose.runtime.saveable.c) this.f8933b.getValue();
        if (cVar == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        cVar.a(obj);
    }

    @Override // androidx.compose.runtime.saveable.c
    public final void b(final Object obj, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-697180401);
        androidx.compose.runtime.saveable.c cVar = (androidx.compose.runtime.saveable.c) this.f8933b.getValue();
        if (cVar == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        cVar.b(obj, function2, c0691n, (i3 & 112) | 520);
        C0663c.d(obj, new Function1() { // from class: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$SaveableStateProvider$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                this.this$0.c.remove(obj);
                return new androidx.compose.animation.core.E(5, this.this$0, obj);
            }
        }, c0691n);
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$SaveableStateProvider$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i10) {
                    this.$tmp0_rcvr.b(obj, function2, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    @Override // androidx.compose.runtime.saveable.g
    public final boolean c(Object obj) {
        return this.f8932a.c(obj);
    }

    @Override // androidx.compose.runtime.saveable.g
    public final Object d(String str) {
        return this.f8932a.d(str);
    }

    @Override // androidx.compose.runtime.saveable.g
    public final androidx.compose.runtime.saveable.f e(String str, p051dc.a aVar) {
        return this.f8932a.e(str, aVar);
    }
}
