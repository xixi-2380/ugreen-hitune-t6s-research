package io.mimi.sdk.core.internal.graph;

import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.P;
import io.mimi.sdk.core.api.auth.AuthApiClient;
import io.mimi.sdk.core.api.config.RemoteConfigApiClient;
import io.mimi.sdk.core.api.group.GroupApiClient;
import io.mimi.sdk.core.api.personalization.PersonalizationApiClient;
import io.mimi.sdk.core.api.tests.TestsApiClient;
import io.mimi.sdk.core.api.users.UsersApiClient;
import io.mimi.sdk.core.internal.usecase.I;
import io.mimi.sdk.core.internal.usecase.J;
import io.mimi.sdk.core.internal.usecase.L;
import io.mimi.sdk.core.internal.usecase.o;
import io.mimi.sdk.core.internal.usecase.t;
import io.mimi.sdk.core.internal.usecase.w;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p095h3.c f31400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f31401b;
    public final Lazy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f31402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f31403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f31404f;

    public d(final m mVar, final b bVar, final k kVar, final j jVar, p095h3.c cVar) {
        this.f31400a = cVar;
        Za.a aVar = Za.a.f6800a;
        final Qa.b bVarA = aVar.a();
        final String str = null;
        this.f31401b = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ControllerModule$special$$inlined$lazyLogged$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final ab.a invoke() {
                p095h3.c cVar2 = this.f31400a;
                ab.a aVar2 = new ab.a(new com.ugreen.unisdk.h6magic.custom.ota.e((PersonalizationApiClient) ((b) cVar2.f30783b).f31391e.getValue()), new P((ab.b) ((k) cVar2.c).f31425d.getValue()));
                Object objValueOf = str;
                Qa.b bVar2 = bVarA;
                String simpleName = ab.a.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(aVar2.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return aVar2;
            }
        });
        final Qa.b bVarA2 = aVar.a();
        final String str2 = null;
        this.c = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ControllerModule$special$$inlined$lazyLogged$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.user.a invoke() {
                io.mimi.sdk.core.internal.user.a aVar2 = new io.mimi.sdk.core.internal.user.a((UsersApiClient) bVar.c.getValue(), (AuthApiClient) bVar.f31389b.getValue(), (RemoteConfigApiClient) bVar.f31393g.getValue(), kVar.b(), (w) mVar.c.getValue());
                Object objValueOf = str2;
                Qa.b bVar2 = bVarA2;
                String simpleName = io.mimi.sdk.core.internal.user.a.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(aVar2.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return aVar2;
            }
        });
        final Qa.b bVarA3 = aVar.a();
        final String str3 = null;
        this.f31402d = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ControllerModule$special$$inlined$lazyLogged$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final fb.a invoke() {
                TestsApiClient testsApiClient = (TestsApiClient) bVar.f31390d.getValue();
                fb.b bVar2 = (fb.b) kVar.f31424b.getValue();
                w wVar = (w) mVar.c.getValue();
                this.getClass();
                fb.a aVar2 = new fb.a(testsApiClient, bVar2, wVar, new p082g1.c());
                Object objValueOf = str3;
                Qa.b bVar3 = bVarA3;
                String simpleName = fb.a.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(aVar2.hashCode());
                }
                Qa.b.a(bVar3, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return aVar2;
            }
        });
        final Qa.b bVarA4 = aVar.a();
        this.f31403e = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ControllerModule$special$$inlined$lazyLogged$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.processing.a invoke() {
                io.mimi.sdk.core.internal.processing.a aVar2 = new io.mimi.sdk.core.internal.processing.a((io.mimi.sdk.core.internal.processing.b) jVar.f31422d.getValue());
                Object objValueOf = str;
                Qa.b bVar2 = bVarA4;
                String simpleName = io.mimi.sdk.core.internal.processing.a.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(aVar2.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return aVar2;
            }
        });
        final Qa.b bVarA5 = aVar.a();
        this.f31404f = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ControllerModule$special$$inlined$lazyLogged$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.group.a invoke() {
                o deactivateGroupUseCase = (o) mVar.f31429a.getValue();
                t getGroupFromRepositoryUseCase = (t) mVar.f31430b.getValue();
                GroupApiClient groupsApiClient = (GroupApiClient) bVar.f31392f.getValue();
                io.mimi.sdk.core.internal.group.b groupRepository = kVar.a();
                I updateGroupInMimiGroupsUseCase = (I) mVar.f31431d.getValue();
                J updateGroupsUseCase = (J) mVar.f31432e.getValue();
                L verifyMemberInGroupUseCase = (L) mVar.f31433f.getValue();
                kotlin.jvm.internal.h.g(deactivateGroupUseCase, "deactivateGroupUseCase");
                kotlin.jvm.internal.h.g(getGroupFromRepositoryUseCase, "getGroupFromRepositoryUseCase");
                kotlin.jvm.internal.h.g(groupsApiClient, "groupsApiClient");
                kotlin.jvm.internal.h.g(groupRepository, "groupRepository");
                kotlin.jvm.internal.h.g(updateGroupInMimiGroupsUseCase, "updateGroupInMimiGroupsUseCase");
                kotlin.jvm.internal.h.g(updateGroupsUseCase, "updateGroupsUseCase");
                kotlin.jvm.internal.h.g(verifyMemberInGroupUseCase, "verifyMemberInGroupUseCase");
                io.mimi.sdk.core.internal.group.a aVar2 = new io.mimi.sdk.core.internal.group.a();
                groupRepository.a();
                groupRepository.b();
                Object objValueOf = str3;
                Qa.b bVar2 = bVarA5;
                String simpleName = io.mimi.sdk.core.internal.group.a.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(aVar2.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return aVar2;
            }
        });
    }
}
