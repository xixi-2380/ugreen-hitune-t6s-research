package io.mimi.sdk.core.internal.graph;

import com.google.android.exoplayer2.AbstractC1141j;
import io.mimi.sdk.core.internal.usecase.D;
import io.mimi.sdk.core.internal.usecase.J;
import io.mimi.sdk.core.internal.usecase.w;
import io.mimi.sdk.core.internal.usecase.x;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f31427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f31428b;
    public final Lazy c;

    public l(k kVar, m mVar) {
        this.f31427a = kVar;
        this.f31428b = mVar;
        final Qa.b bVarA = Za.a.f6800a.a();
        final String str = null;
        this.c = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ScenarioModule$special$$inlined$lazyLogged$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final D invoke() {
                l lVar = this;
                io.mimi.sdk.core.internal.user.b userRepository = lVar.f31427a.b();
                J updateGroupsUseCase = (J) lVar.f31428b.f31432e.getValue();
                kotlin.jvm.internal.h.g(userRepository, "userRepository");
                kotlin.jvm.internal.h.g(updateGroupsUseCase, "updateGroupsUseCase");
                p082g1.c cVar = new p082g1.c();
                cVar.f30464a = userRepository;
                cVar.f30465b = updateGroupsUseCase;
                l lVar2 = this;
                p107i.J j = new p107i.J(lVar2.f31427a.b(), (w) lVar2.f31428b.c.getValue());
                l lVar3 = this;
                io.mimi.sdk.core.internal.scenario.h hVar = new io.mimi.sdk.core.internal.scenario.h(lVar3.f31427a.b(), (x) lVar3.f31428b.f31434g.getValue(), 1);
                l lVar4 = this;
                io.mimi.sdk.core.internal.scenario.f fVar = new io.mimi.sdk.core.internal.scenario.f((fb.b) lVar4.f31427a.f31424b.getValue(), (x) lVar4.f31428b.f31434g.getValue());
                l lVar5 = this;
                io.mimi.sdk.core.internal.scenario.h hVar2 = new io.mimi.sdk.core.internal.scenario.h(lVar5.f31427a.b(), (x) lVar5.f31428b.f31434g.getValue(), 0);
                io.mimi.sdk.core.internal.scenario.j jVar = new io.mimi.sdk.core.internal.scenario.j(this.f31427a.a());
                k kVar2 = this.f31427a;
                io.mimi.sdk.core.internal.scenario.k kVar3 = new io.mimi.sdk.core.internal.scenario.k(kVar2.b(), kVar2.a());
                p095h3.c cVar2 = new p095h3.c(this.f31427a.b());
                k kVar4 = this.f31427a;
                p107i.J j2 = new p107i.J(kVar4.b(), kVar4.a());
                k kVar5 = this.f31427a;
                io.mimi.sdk.core.internal.user.b userRepository2 = kVar5.b();
                fb.b testsRepository = (fb.b) kVar5.f31424b.getValue();
                kotlin.jvm.internal.h.g(userRepository2, "userRepository");
                kotlin.jvm.internal.h.g(testsRepository, "testsRepository");
                p082g1.c cVar3 = new p082g1.c();
                cVar3.f30465b = userRepository2;
                cVar3.c = testsRepository;
                cVar3.f30464a = p095h3.d.B(cVar3);
                k kVar6 = this.f31427a;
                D d10 = new D(cVar, j, hVar, fVar, hVar2, jVar, kVar3, cVar2, j2, cVar3, new p107i.J(kVar6.b(), (ab.b) kVar6.f31425d.getValue()));
                Object objValueOf = str;
                Qa.b bVar = bVarA;
                String simpleName = D.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(d10.hashCode());
                }
                Qa.b.a(bVar, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return d10;
            }
        });
    }
}
