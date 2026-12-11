package io.mimi.sdk.core.internal.scenario;

import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u000426\u0010\u0005\u001a2\u0012(\u0012&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00040\u0000H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/Function1;", "LOa/a;", "", "Lio/mimi/sdk/core/model/group/MimiGroup;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.scenario.ClearGroupsOnUserLogoutScenario$apply$2$2", f = "ClearGroupsOnUserLogoutScenario.kt", l = {}, m = "invokeSuspend")
final class ClearGroupsOnUserLogoutScenario$apply$2$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    public ClearGroupsOnUserLogoutScenario$apply$2$2(Continuation<? super ClearGroupsOnUserLogoutScenario$apply$2$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        ClearGroupsOnUserLogoutScenario$apply$2$2 clearGroupsOnUserLogoutScenario$apply$2$2 = new ClearGroupsOnUserLogoutScenario$apply$2$2(continuation);
        clearGroupsOnUserLogoutScenario$apply$2$2.L$0 = obj;
        return clearGroupsOnUserLogoutScenario$apply$2$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        ((Function1) this.L$0).invoke(new Function1() { // from class: io.mimi.sdk.core.internal.scenario.ClearGroupsOnUserLogoutScenario$apply$2$2.1
            @Override // kotlin.jvm.functions.Function1
            public final Oa.a invoke(Oa.a it) {
                kotlin.jvm.internal.h.g(it, "it");
                return new Oa.a(EmptyList.INSTANCE);
            }
        });
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<? super m> continuation) {
        return ((ClearGroupsOnUserLogoutScenario$apply$2$2) create(function1, continuation)).invokeSuspend(m.f33901a);
    }
}
