package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.saveable.c f8961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f8962b;
    public final LinkedHashMap c = new LinkedHashMap();

    public s(androidx.compose.runtime.saveable.c cVar, p051dc.a aVar) {
        this.f8961a = cVar;
        this.f8962b = aVar;
    }

    public final Function2 a(int i3, Object obj, Object obj2) {
        LinkedHashMap linkedHashMap = this.c;
        final r rVar = (r) linkedHashMap.get(obj);
        if (rVar != null && rVar.c == i3 && kotlin.jvm.internal.h.b(rVar.f8958b, obj2)) {
            androidx.compose.runtime.internal.a aVar = rVar.f8959d;
            if (aVar != null) {
                return aVar;
            }
            final s sVar = rVar.f8960e;
            androidx.compose.runtime.internal.a aVar2 = new androidx.compose.runtime.internal.a(1403994769, new Function2() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) throws Throwable {
                    invoke((InterfaceC0683j) obj3, ((Number) obj4).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j, int i10) throws Throwable {
                    if ((i10 & 11) == 2) {
                        C0691n c0691n = (C0691n) interfaceC0683j;
                        if (c0691n.z()) {
                            c0691n.N();
                            return;
                        }
                    }
                    u uVar = (u) this.this$0.f8962b.invoke();
                    int iB = rVar.c;
                    if ((iB >= uVar.a() || !uVar.d(iB).equals(rVar.f8957a)) && (iB = uVar.b(rVar.f8957a)) != -1) {
                        rVar.c = iB;
                    }
                    boolean z10 = iB != -1;
                    s sVar2 = this.this$0;
                    r rVar2 = rVar;
                    C0691n c0691n2 = (C0691n) interfaceC0683j;
                    c0691n2.W(Boolean.valueOf(z10));
                    boolean zG = c0691n2.g(z10);
                    if (z10) {
                        t.g(uVar, sVar2.f8961a, iB, rVar2.f8957a, c0691n2, 0);
                    } else {
                        c0691n2.n(zG);
                    }
                    c0691n2.t();
                    final r rVar3 = rVar;
                    C0663c.d(rVar3.f8957a, new Function1() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1.2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                            return new androidx.activity.compose.c(rVar3, 4);
                        }
                    }, c0691n2);
                }
            }, true);
            rVar.f8959d = aVar2;
            return aVar2;
        }
        final r rVar2 = new r(this, i3, obj, obj2);
        linkedHashMap.put(obj, rVar2);
        androidx.compose.runtime.internal.a aVar3 = rVar2.f8959d;
        if (aVar3 != null) {
            return aVar3;
        }
        androidx.compose.runtime.internal.a aVar4 = new androidx.compose.runtime.internal.a(1403994769, new Function2() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) throws Throwable {
                invoke((InterfaceC0683j) obj3, ((Number) obj4).intValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0683j interfaceC0683j, int i10) throws Throwable {
                if ((i10 & 11) == 2) {
                    C0691n c0691n = (C0691n) interfaceC0683j;
                    if (c0691n.z()) {
                        c0691n.N();
                        return;
                    }
                }
                u uVar = (u) this.this$0.f8962b.invoke();
                int iB = rVar2.c;
                if ((iB >= uVar.a() || !uVar.d(iB).equals(rVar2.f8957a)) && (iB = uVar.b(rVar2.f8957a)) != -1) {
                    rVar2.c = iB;
                }
                boolean z10 = iB != -1;
                s sVar2 = this.this$0;
                r rVar3 = rVar2;
                C0691n c0691n2 = (C0691n) interfaceC0683j;
                c0691n2.W(Boolean.valueOf(z10));
                boolean zG = c0691n2.g(z10);
                if (z10) {
                    t.g(uVar, sVar2.f8961a, iB, rVar3.f8957a, c0691n2, 0);
                } else {
                    c0691n2.n(zG);
                }
                c0691n2.t();
                final r rVar4 = rVar2;
                C0663c.d(rVar4.f8957a, new Function1() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1.2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                        return new androidx.activity.compose.c(rVar4, 4);
                    }
                }, c0691n2);
            }
        }, true);
        rVar2.f8959d = aVar4;
        return aVar4;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        r rVar = (r) this.c.get(obj);
        if (rVar != null) {
            return rVar.f8958b;
        }
        u uVar = (u) this.f8962b.invoke();
        int iB = uVar.b(obj);
        if (iB != -1) {
            return uVar.c(iB);
        }
        return null;
    }
}
