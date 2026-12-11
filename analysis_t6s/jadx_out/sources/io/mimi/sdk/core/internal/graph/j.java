package io.mimi.sdk.core.internal.graph;

import C4.C0171f;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.P;
import com.swmansion.rnscreens.Y;
import com.ugreen.uikit.dialog.C1708g;
import io.mimi.sdk.core.internal.processing.recommendation.detection.C1834b;
import io.mimi.sdk.core.internal.processing.recommendation.detection.s;
import io.mimi.sdk.core.internal.processing.recommendation.n;
import io.mimi.sdk.core.internal.processing.recommendation.p;
import io.mimi.sdk.core.internal.processing.recommendation.t;
import io.mimi.sdk.processing.o;
import java.util.List;
import kotlin.Lazy;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.L;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C2074e;
import kotlinx.coroutines.flow.X;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f31420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f31421b;
    public final P c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f31422d;

    public j(e eVar, k kVar, P p3) {
        this.f31420a = eVar;
        this.f31421b = kVar;
        this.c = p3;
        final Qa.b bVarA = Za.a.f6800a.a();
        final String str = null;
        this.f31422d = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ProcessingModule$special$$inlined$lazyLogged$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.processing.b invoke() {
                j jVar = this;
                Y y6 = new Y(new io.mimi.sdk.core.internal.processing.basic.features.b(jVar.c.f(), (io.mimi.sdk.core.internal.processing.basic.persistence.a) jVar.f31420a.f31409f.getValue()), 8);
                j jVar2 = this;
                jVar2.getClass();
                P p10 = jVar2.c;
                p10.f();
                p10.f();
                io.mimi.sdk.core.internal.processing.automatic.a aVar = new io.mimi.sdk.core.internal.processing.automatic.a(new io.mimi.sdk.core.internal.processing.automatic.features.a(), new io.mimi.sdk.core.internal.processing.automatic.features.b(p10.f()));
                final j jVar3 = this;
                k kVar2 = jVar3.f31421b;
                io.mimi.sdk.core.internal.user.b userRepository = kVar2.b();
                fb.b testsRepository = (fb.b) kVar2.f31424b.getValue();
                io.mimi.sdk.core.internal.group.b groupRepository = kVar2.a();
                Pa.a aVar2 = new Pa.a();
                p095h3.c cVar = new p095h3.c(new io.mimi.sdk.core.internal.processing.recommendation.c(null, null, null), 12, new Function1() { // from class: io.mimi.sdk.core.internal.graph.ProcessingModule$provideRecommendationStateEngineFactory$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final t invoke(o it) {
                        kotlin.jvm.internal.h.g(it, "it");
                        jVar3.getClass();
                        p082g1.a aVar3 = new p082g1.a(it, 5);
                        Zc.e eVar2 = L.f35054a;
                        kotlinx.coroutines.android.d Main = kotlinx.coroutines.internal.m.f35302a;
                        Zc.d IO = L.f35055b;
                        Zc.e Default = L.f35054a;
                        kotlin.jvm.internal.h.g(Main, "Main");
                        kotlin.jvm.internal.h.g(IO, "IO");
                        kotlin.jvm.internal.h.g(Default, "Default");
                        io.mimi.sdk.core.internal.processing.recommendation.k kVar3 = new io.mimi.sdk.core.internal.processing.recommendation.k(aVar3, Default);
                        jVar3.getClass();
                        io.mimi.sdk.core.internal.processing.recommendation.transition.usecase.a aVar4 = new io.mimi.sdk.core.internal.processing.recommendation.transition.usecase.a(kVar3);
                        t tVar = new t();
                        tVar.a(io.mimi.sdk.core.internal.processing.recommendation.b.class, n.class, new io.mimi.sdk.core.internal.processing.recommendation.transition.b(kVar3));
                        tVar.a(io.mimi.sdk.core.internal.processing.recommendation.b.class, io.mimi.sdk.core.internal.processing.recommendation.o.class, new io.mimi.sdk.core.internal.processing.recommendation.transition.c(kVar3));
                        tVar.a(io.mimi.sdk.core.internal.processing.recommendation.b.class, p.class, new io.mimi.sdk.core.internal.processing.recommendation.transition.d(kVar3));
                        tVar.a(io.mimi.sdk.core.internal.processing.recommendation.b.class, io.mimi.sdk.core.internal.processing.recommendation.m.class, new io.mimi.sdk.core.internal.processing.recommendation.transition.a(kVar3));
                        tVar.a(io.mimi.sdk.core.internal.processing.recommendation.c.class, p.class, new io.mimi.sdk.core.internal.processing.recommendation.transition.e(aVar4, 2));
                        tVar.a(io.mimi.sdk.core.internal.processing.recommendation.c.class, io.mimi.sdk.core.internal.processing.recommendation.o.class, new io.mimi.sdk.core.internal.processing.recommendation.transition.e(aVar4, 1));
                        tVar.a(io.mimi.sdk.core.internal.processing.recommendation.c.class, io.mimi.sdk.core.internal.processing.recommendation.m.class, new io.mimi.sdk.core.internal.processing.recommendation.transition.e(aVar4, 0));
                        tVar.a(io.mimi.sdk.core.internal.processing.recommendation.d.class, io.mimi.sdk.core.internal.processing.recommendation.o.class, new io.mimi.sdk.core.internal.processing.recommendation.transition.h(kVar3));
                        tVar.a(io.mimi.sdk.core.internal.processing.recommendation.d.class, p.class, new io.mimi.sdk.core.internal.processing.recommendation.transition.i(kVar3));
                        tVar.a(io.mimi.sdk.core.internal.processing.recommendation.d.class, io.mimi.sdk.core.internal.processing.recommendation.m.class, new io.mimi.sdk.core.internal.processing.recommendation.transition.g(kVar3));
                        return tVar;
                    }
                }, false);
                kotlin.jvm.internal.h.g(userRepository, "userRepository");
                kotlin.jvm.internal.h.g(testsRepository, "testsRepository");
                kotlin.jvm.internal.h.g(groupRepository, "groupRepository");
                C2074e c2074eA = io.mimi.sdk.common.observable.e.a(userRepository.a());
                com.ugreen.unisdk.h6magic.utlis.f fVar = new com.ugreen.unisdk.h6magic.utlis.f(c2074eA);
                C2074e c2074eA2 = io.mimi.sdk.common.observable.e.a(testsRepository.f30398b);
                s sVar = new s();
                C2074e c2074eA3 = io.mimi.sdk.common.observable.e.a(userRepository.a());
                com.ugreen.unisdk.h6magic.custom.ota.e eVar2 = new com.ugreen.unisdk.h6magic.custom.ota.e(c2074eA3);
                C2074e c2074eA4 = io.mimi.sdk.common.observable.e.a(groupRepository.a());
                C0171f c0171f = new C0171f(c2074eA4);
                List listB0 = kotlin.collections.t.b0(new C1834b(new C1834b(new C1834b(io.mimi.sdk.core.internal.processing.recommendation.detection.g.a(c2074eA), fVar, 7), fVar, 6), fVar, 8), new C1834b(new C1834b(new C1834b(io.mimi.sdk.core.internal.processing.recommendation.detection.g.a(c2074eA2), sVar, 4), sVar, 3), sVar, 5), new C1708g(new C1834b(io.mimi.sdk.core.internal.processing.recommendation.detection.g.a(c2074eA3), eVar2, 2), 1), new C1834b(new C1834b(c2074eA4, c0171f, 0), c0171f, 1));
                int i3 = X.f35200a;
                io.mimi.sdk.core.internal.processing.b bVar = new io.mimi.sdk.core.internal.processing.b(y6, aVar, new io.mimi.sdk.core.internal.processing.recommendation.j(new kotlinx.coroutines.flow.internal.j(listB0, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND), aVar2, cVar));
                Object objValueOf = str;
                Qa.b bVar2 = bVarA;
                String simpleName = io.mimi.sdk.core.internal.processing.b.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(bVar.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return bVar;
            }
        });
    }
}
