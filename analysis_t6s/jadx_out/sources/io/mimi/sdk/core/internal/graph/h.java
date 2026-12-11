package io.mimi.sdk.core.internal.graph;

import com.google.android.exoplayer2.AbstractC1141j;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f31411a;

    public h(final e eVar, final c cVar) {
        final Qa.b bVarA = Za.a.f6800a.a();
        final String str = null;
        this.f31411a = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.MimiCoreModule$special$$inlined$lazyLogged$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.usecase.m invoke() {
                io.mimi.sdk.core.internal.usecase.m mVar = new io.mimi.sdk.core.internal.usecase.m((io.mimi.sdk.core.securestore.a) eVar.c.getValue(), (Xa.a) cVar.f31399f.getValue());
                Object objValueOf = str;
                Qa.b bVar = bVarA;
                String simpleName = io.mimi.sdk.core.internal.usecase.m.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(mVar.hashCode());
                }
                Qa.b.a(bVar, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return mVar;
            }
        });
    }
}
