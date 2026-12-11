package io.mimi.sdk.core.internal.debug;

import com.google.android.exoplayer2.AbstractC1141j;
import kotlin.Lazy;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f31382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f31383b;

    public b(final io.mimi.sdk.core.internal.graph.c cVar) {
        Za.a aVar = Za.a.f6800a;
        final Qa.b bVarA = aVar.a();
        final String str = null;
        this.f31382a = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.debug.DebugModule$special$$inlined$lazyLogged$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final d invoke() {
                Xa.a apiBaseUrlRepository = (Xa.a) cVar.f31399f.getValue();
                h.g(apiBaseUrlRepository, "apiBaseUrlRepository");
                d dVar = new d();
                Object objValueOf = str;
                Qa.b bVar = bVarA;
                String simpleName = d.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(dVar.hashCode());
                }
                Qa.b.a(bVar, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return dVar;
            }
        });
        final Qa.b bVarA2 = aVar.a();
        this.f31383b = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.debug.DebugModule$special$$inlined$lazyLogged$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final c invoke() {
                ((d) this.f31382a.getValue()).getClass();
                e eVar = new e();
                Object objValueOf = str;
                Qa.b bVar = bVarA2;
                String simpleName = c.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(eVar.hashCode());
                }
                Qa.b.a(bVar, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return eVar;
            }
        });
    }
}
