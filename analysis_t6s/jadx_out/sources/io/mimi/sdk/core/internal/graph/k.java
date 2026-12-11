package io.mimi.sdk.core.internal.graph;

import com.google.android.exoplayer2.AbstractC1141j;
import io.mimi.sdk.core.securestore.PersistentGroupStore;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f31423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f31424b;
    public final Lazy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f31425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f31426e;

    public k(final e eVar) {
        Za.a aVar = Za.a.f6800a;
        final Qa.b bVarA = aVar.a();
        final String str = null;
        this.f31423a = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.RepositoryModule$special$$inlined$lazyLogged$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.user.b invoke() {
                io.mimi.sdk.core.internal.user.b bVar = new io.mimi.sdk.core.internal.user.b((io.mimi.sdk.core.securestore.a) eVar.c.getValue());
                Object objValueOf = str;
                Qa.b bVar2 = bVarA;
                String simpleName = io.mimi.sdk.core.internal.user.b.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(bVar.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return bVar;
            }
        });
        final Qa.b bVarA2 = aVar.a();
        this.f31424b = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.RepositoryModule$special$$inlined$lazyLogged$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final fb.b invoke() {
                fb.b bVar = new fb.b();
                Object objValueOf = str;
                Qa.b bVar2 = bVarA2;
                String simpleName = fb.b.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(bVar.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return bVar;
            }
        });
        final Qa.b bVarA3 = aVar.a();
        this.c = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.RepositoryModule$special$$inlined$lazyLogged$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.group.b invoke() {
                io.mimi.sdk.core.internal.group.b bVar = new io.mimi.sdk.core.internal.group.b((PersistentGroupStore) eVar.f31407d.getValue());
                Object objValueOf = str;
                Qa.b bVar2 = bVarA3;
                String simpleName = io.mimi.sdk.core.internal.group.b.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(bVar.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return bVar;
            }
        });
        final Qa.b bVarA4 = aVar.a();
        this.f31425d = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.RepositoryModule$special$$inlined$lazyLogged$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final ab.b invoke() {
                ab.b bVar = new ab.b();
                Object objValueOf = str;
                Qa.b bVar2 = bVarA4;
                String simpleName = ab.b.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(bVar.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return bVar;
            }
        });
        this.f31426e = new Function1() { // from class: io.mimi.sdk.core.internal.graph.RepositoryModule$upDownPresetRepositoryFactory$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final io.mimi.sdk.core.internal.personalization.updownpreset.a invoke(p151lb.a fitting) {
                kotlin.jvm.internal.h.g(fitting, "fitting");
                return new io.mimi.sdk.core.internal.personalization.updownpreset.a((io.mimi.sdk.core.securestore.b) eVar.f31408e.invoke(fitting));
            }
        };
    }

    public final io.mimi.sdk.core.internal.group.b a() {
        return (io.mimi.sdk.core.internal.group.b) this.c.getValue();
    }

    public final io.mimi.sdk.core.internal.user.b b() {
        return (io.mimi.sdk.core.internal.user.b) this.f31423a.getValue();
    }
}
