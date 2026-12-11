package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.C0482e;
import androidx.compose.foundation.lazy.layout.I;
import androidx.compose.foundation.lazy.layout.t;
import androidx.compose.foundation.lazy.layout.u;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f9108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f9109b;
    public final I c;

    public l(o oVar, k kVar, I i3) {
        this.f9108a = oVar;
        this.f9109b = kVar;
        this.c = i3;
    }

    @Override // androidx.compose.foundation.lazy.layout.u
    public final int a() {
        return this.f9109b.m().f319a;
    }

    @Override // androidx.compose.foundation.lazy.layout.u
    public final int b(Object obj) {
        return this.c.b(obj);
    }

    @Override // androidx.compose.foundation.lazy.layout.u
    public final Object d(int i3) {
        Object objA = this.c.a(i3);
        return objA == null ? this.f9109b.n(i3) : objA;
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.foundation.pager.PagerLazyLayoutItemProvider$Item$1, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.foundation.lazy.layout.u
    public final void e(final int i3, final Object obj, InterfaceC0683j interfaceC0683j, final int i10) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1201380429);
        t.d(obj, i3, this.f9108a.f9122A, androidx.compose.runtime.internal.b.b(c0691n, 1142237095, new Function2() { // from class: androidx.compose.foundation.pager.PagerLazyLayoutItemProvider$Item$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                if ((i11 & 11) == 2) {
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    if (c0691n2.z()) {
                        c0691n2.N();
                        return;
                    }
                }
                t tVar = this.this$0.f9109b;
                int i12 = i3;
                C0482e c0482eI = tVar.m().i(i12);
                ((j) c0482eI.c).f9105b.invoke(e.f9098b, Integer.valueOf(i12 - c0482eI.f8940a), interfaceC0683j2, 0);
            }
        }), c0691n, ((i10 << 3) & 112) | 3592);
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.pager.PagerLazyLayoutItemProvider$Item$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                    this.$tmp0_rcvr.e(i3, obj, interfaceC0683j2, C0663c.V(i10 | 1));
                }
            };
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        return kotlin.jvm.internal.h.b(this.f9109b, ((l) obj).f9109b);
    }

    public final int hashCode() {
        return this.f9109b.hashCode();
    }
}
