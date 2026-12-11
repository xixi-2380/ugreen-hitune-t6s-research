package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.C0482e;
import androidx.compose.foundation.lazy.layout.I;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements androidx.compose.foundation.lazy.layout.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f8900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f8901b;
    public final c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I f8902d;

    public k(r rVar, g gVar, c cVar, I i3) {
        this.f8900a = rVar;
        this.f8901b = gVar;
        this.c = cVar;
        this.f8902d = i3;
    }

    @Override // androidx.compose.foundation.lazy.layout.u
    public final int a() {
        return this.f8901b.m().f319a;
    }

    @Override // androidx.compose.foundation.lazy.layout.u
    public final int b(Object obj) {
        return this.f8902d.b(obj);
    }

    @Override // androidx.compose.foundation.lazy.layout.u
    public final Object c(int i3) {
        return this.f8901b.l(i3);
    }

    @Override // androidx.compose.foundation.lazy.layout.u
    public final Object d(int i3) {
        Object objA = this.f8902d.a(i3);
        return objA == null ? this.f8901b.n(i3) : objA;
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.foundation.lazy.LazyListItemProviderImpl$Item$1, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.foundation.lazy.layout.u
    public final void e(final int i3, final Object obj, InterfaceC0683j interfaceC0683j, final int i10) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-462424778);
        androidx.compose.foundation.lazy.layout.t.d(obj, i3, this.f8900a.f9021t, androidx.compose.runtime.internal.b.b(c0691n, -824725566, new Function2() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderImpl$Item$1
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
                k kVar = this.this$0;
                g gVar = kVar.f8901b;
                int i12 = i3;
                C0482e c0482eI = gVar.f8802a.i(i12);
                ((f) c0482eI.c).f8801b.invoke(kVar.c, Integer.valueOf(i12 - c0482eI.f8940a), interfaceC0683j2, 0);
            }
        }), c0691n, ((i10 << 3) & 112) | 3592);
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderImpl$Item$2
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
        if (!(obj instanceof k)) {
            return false;
        }
        return kotlin.jvm.internal.h.b(this.f8901b, ((k) obj).f8901b);
    }

    public final int hashCode() {
        return this.f8901b.hashCode();
    }
}
