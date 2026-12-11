package io.mimi.sdk.core.internal.scenario;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00032.\u0010\u0004\u001a*\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00030\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "LOa/a;", "Lio/mimi/sdk/core/model/personalization/PersonalizationVisualization;", "Lkotlin/m;", "onUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.scenario.ClearPersonalizationVisualizationOnUserLogoutScenario$apply$2$1", f = "ClearPersonalizationVisualizationOnUserLogoutScenario.kt", l = {}, m = "invokeSuspend")
final class ClearPersonalizationVisualizationOnUserLogoutScenario$apply$2$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    public ClearPersonalizationVisualizationOnUserLogoutScenario$apply$2$1(Continuation<? super ClearPersonalizationVisualizationOnUserLogoutScenario$apply$2$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        ClearPersonalizationVisualizationOnUserLogoutScenario$apply$2$1 clearPersonalizationVisualizationOnUserLogoutScenario$apply$2$1 = new ClearPersonalizationVisualizationOnUserLogoutScenario$apply$2$1(continuation);
        clearPersonalizationVisualizationOnUserLogoutScenario$apply$2$1.L$0 = obj;
        return clearPersonalizationVisualizationOnUserLogoutScenario$apply$2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        ((Function1) this.L$0).invoke(new Function1() { // from class: io.mimi.sdk.core.internal.scenario.ClearPersonalizationVisualizationOnUserLogoutScenario$apply$2$1.1
            @Override // kotlin.jvm.functions.Function1
            public final Oa.a invoke(Oa.a it) {
                kotlin.jvm.internal.h.g(it, "it");
                return new Oa.a(null, Oa.b.f3918a);
            }
        });
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<? super m> continuation) {
        return ((ClearPersonalizationVisualizationOnUserLogoutScenario$apply$2$1) create(function1, continuation)).invokeSuspend(m.f33901a);
    }
}
