package io.mimi.sdk.core.internal.graph;

import b3.s;
import com.google.android.exoplayer2.AbstractC1141j;
import io.mimi.sdk.core.api.group.GroupApiClient;
import io.mimi.sdk.core.api.personalization.PersonalizationApiClient;
import io.mimi.sdk.core.api.tests.TestsApiClient;
import io.mimi.sdk.core.internal.usecase.I;
import io.mimi.sdk.core.internal.usecase.J;
import io.mimi.sdk.core.internal.usecase.L;
import io.mimi.sdk.core.internal.usecase.o;
import io.mimi.sdk.core.internal.usecase.t;
import io.mimi.sdk.core.internal.usecase.w;
import io.mimi.sdk.core.internal.usecase.y;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f31429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f31430b;
    public final Lazy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f31431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f31432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f31433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f31434g;

    public m(final k kVar, final b bVar) {
        Za.a aVar = Za.a.f6800a;
        final Qa.b bVarA = aVar.a();
        final String str = null;
        this.f31429a = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.SharedInstanceUseCaseModule$special$$inlined$lazyLogged$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final o invoke() {
                io.mimi.sdk.core.internal.group.b groupRepository = kVar.a();
                kotlin.jvm.internal.h.g(groupRepository, "groupRepository");
                o oVar = new o();
                Object objValueOf = str;
                Qa.b bVar2 = bVarA;
                String simpleName = o.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(oVar.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return oVar;
            }
        });
        final Qa.b bVarA2 = aVar.a();
        this.f31430b = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.SharedInstanceUseCaseModule$special$$inlined$lazyLogged$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final t invoke() {
                io.mimi.sdk.core.internal.group.b groupRepository = kVar.a();
                kotlin.jvm.internal.h.g(groupRepository, "groupRepository");
                t tVar = new t();
                Object objValueOf = str;
                Qa.b bVar2 = bVarA2;
                String simpleName = t.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(tVar.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return tVar;
            }
        });
        final Qa.b bVarA3 = aVar.a();
        this.c = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.SharedInstanceUseCaseModule$special$$inlined$lazyLogged$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final w invoke() {
                w wVar = new w((TestsApiClient) bVar.f31390d.getValue(), (fb.b) kVar.f31424b.getValue(), new p103hb.d(new p103hb.j()));
                Object objValueOf = str;
                Qa.b bVar2 = bVarA3;
                String simpleName = w.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(wVar.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return wVar;
            }
        });
        final Qa.b bVarA4 = aVar.a();
        this.f31431d = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.SharedInstanceUseCaseModule$special$$inlined$lazyLogged$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final I invoke() {
                io.mimi.sdk.core.internal.group.b groupRepository = kVar.a();
                kotlin.jvm.internal.h.g(groupRepository, "groupRepository");
                I i3 = new I();
                Object objValueOf = str;
                Qa.b bVar2 = bVarA4;
                String simpleName = I.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(i3.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return i3;
            }
        });
        final Qa.b bVarA5 = aVar.a();
        this.f31432e = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.SharedInstanceUseCaseModule$special$$inlined$lazyLogged$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final J invoke() {
                J j = new J((GroupApiClient) bVar.f31392f.getValue(), kVar.a(), new com.ugreen.unisdk.h6magic.custom.ota.e(new com.ugreen.unisdk.h6magic.utlis.f(new s(21), 6), 7));
                Object objValueOf = str;
                Qa.b bVar2 = bVarA5;
                String simpleName = J.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(j.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return j;
            }
        });
        final Qa.b bVarA6 = aVar.a();
        this.f31433f = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.SharedInstanceUseCaseModule$special$$inlined$lazyLogged$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final L invoke() {
                L l3 = new L();
                Object objValueOf = str;
                Qa.b bVar2 = bVarA6;
                String simpleName = L.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(l3.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return l3;
            }
        });
        final Qa.b bVarA7 = aVar.a();
        this.f31434g = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.SharedInstanceUseCaseModule$special$$inlined$lazyLogged$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final y invoke() {
                y yVar = new y((PersonalizationApiClient) bVar.f31391e.getValue(), (ab.b) kVar.f31425d.getValue(), new p103hb.h());
                Object objValueOf = str;
                Qa.b bVar2 = bVarA7;
                String simpleName = y.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(yVar.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return yVar;
            }
        });
    }
}
