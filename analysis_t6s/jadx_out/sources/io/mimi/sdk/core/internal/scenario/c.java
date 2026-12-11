package io.mimi.sdk.core.internal.scenario;

import io.mimi.sdk.core.internal.usecase.J;
import io.mimi.sdk.core.model.MimiUser;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements io.mimi.sdk.common.observable.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p082g1.c f31539a;

    public c(p082g1.c cVar) {
        this.f31539a = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.mimi.sdk.common.observable.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object emit(Oa.a aVar, Continuation continuation) {
        LoadGroupsOnUserLoginScenario$apply$2$emit$1 loadGroupsOnUserLoginScenario$apply$2$emit$1;
        c cVar;
        if (continuation instanceof LoadGroupsOnUserLoginScenario$apply$2$emit$1) {
            loadGroupsOnUserLoginScenario$apply$2$emit$1 = (LoadGroupsOnUserLoginScenario$apply$2$emit$1) continuation;
            int i3 = loadGroupsOnUserLoginScenario$apply$2$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loadGroupsOnUserLoginScenario$apply$2$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                loadGroupsOnUserLoginScenario$apply$2$emit$1 = new LoadGroupsOnUserLoginScenario$apply$2$emit$1(this, continuation);
            }
        } else {
            loadGroupsOnUserLoginScenario$apply$2$emit$1 = new LoadGroupsOnUserLoginScenario$apply$2$emit$1(this, continuation);
        }
        Object obj = loadGroupsOnUserLoginScenario$apply$2$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = loadGroupsOnUserLoginScenario$apply$2$emit$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            p082g1.c cVar2 = this.f31539a;
            if (p095h3.d.G(aVar, (MimiUser) cVar2.c) || p095h3.d.H(aVar, (MimiUser) cVar2.c)) {
                J j = (J) cVar2.f30465b;
                loadGroupsOnUserLoginScenario$apply$2$emit$1.L$0 = this;
                loadGroupsOnUserLoginScenario$apply$2$emit$1.L$1 = aVar;
                loadGroupsOnUserLoginScenario$apply$2$emit$1.label = 1;
                if (j.a(loadGroupsOnUserLoginScenario$apply$2$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            cVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (Oa.a) loadGroupsOnUserLoginScenario$apply$2$emit$1.L$1;
            cVar = (c) loadGroupsOnUserLoginScenario$apply$2$emit$1.L$0;
            kotlin.f.b(obj);
        }
        cVar.f31539a.c = (MimiUser) aVar.f3916a;
        return m.f33901a;
    }
}
