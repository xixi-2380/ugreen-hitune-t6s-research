package io.mimi.sdk.core.internal.scenario;

import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.securestore.Tokens;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.m;
import kotlin.reflect.y;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements io.mimi.sdk.common.observable.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31538b;

    public /* synthetic */ b(Object obj, int i3) {
        this.f31537a = i3;
        this.f31538b = obj;
    }

    @Override // io.mimi.sdk.common.observable.f
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        int i3 = this.f31537a;
        Oa.b bVar = Oa.b.f3918a;
        Object obj2 = this.f31538b;
        m mVar = m.f33901a;
        switch (i3) {
            case 0:
                Oa.a aVar = (Oa.a) obj;
                if (aVar.f3916a != null || !kotlin.jvm.internal.h.b(aVar.f3917b, bVar)) {
                    return mVar;
                }
                p082g1.c cVar = (p082g1.c) obj2;
                Object objD = ((fb.b) cVar.c).f30398b.d((String) cVar.f30464a, new ClearLatestTestResultsOnUserLogoutScenario$apply$2$1(null), continuation);
                return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : mVar;
            case 1:
                Oa.a aVar2 = (Oa.a) obj;
                if (aVar2.f3916a != null) {
                    return mVar;
                }
                Oa.e eVar = aVar2.f3917b;
                if (!(eVar instanceof Oa.b) && !(eVar instanceof Oa.c)) {
                    return mVar;
                }
                J j = (J) obj2;
                Object objD2 = ((ab.b) j.c).f7377a.d((String) j.f30881d, new ClearPersonalizationVisualizationOnUserLogoutScenario$apply$2$1(null), continuation);
                return objD2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objD2 : mVar;
            case 2:
                p095h3.c cVar2 = (p095h3.c) obj2;
                io.mimi.sdk.common.observable.c cVarA = ((io.mimi.sdk.core.internal.user.b) cVar2.f30783b).a();
                Object objD3 = cVarA.d((String) cVar2.c, new ClearUserOnTokenInvalidationScenario$apply$2$1(cVarA, (Tokens) obj, null), continuation);
                return objD3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objD3 : mVar;
            case 3:
                io.mimi.sdk.common.observable.c cVarA2 = ((j) obj2).f31550a.a();
                UpdateActiveGroupByMimiGroupsScenario$apply$2$1 updateActiveGroupByMimiGroupsScenario$apply$2$1 = new UpdateActiveGroupByMimiGroupsScenario$apply$2$1((Oa.a) obj, null);
                y[] yVarArr = io.mimi.sdk.common.observable.c.f31321e;
                Object objD4 = cVarA2.d(null, updateActiveGroupByMimiGroupsScenario$apply$2$1, continuation);
                return objD4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objD4 : mVar;
            default:
                Oa.a aVar3 = (Oa.a) obj;
                k kVar = (k) obj2;
                MimiUser mimiUser = (MimiUser) aVar3.f3916a;
                if (mimiUser == null || !kotlin.jvm.internal.h.b(aVar3.f3917b, bVar)) {
                    return mVar;
                }
                io.mimi.sdk.common.observable.c cVarB = kVar.f31552b.b();
                UpdateGroupsOnUserChangeScenario$apply$2$1 updateGroupsOnUserChangeScenario$apply$2$1 = new UpdateGroupsOnUserChangeScenario$apply$2$1(kVar, mimiUser, null);
                y[] yVarArr2 = io.mimi.sdk.common.observable.c.f31321e;
                Object objD5 = cVarB.d(null, updateGroupsOnUserChangeScenario$apply$2$1, continuation);
                return objD5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objD5 : mVar;
        }
    }
}
