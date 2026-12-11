package io.mimi.sdk.testflow.activity;

import Cb.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LCb/g;", "it", "Lkotlin/m;", "<anonymous>", "(LCb/g;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.activity.TestFlowViewModel$navigationFlow$1", f = "TestFlowViewModel.kt", l = {}, m = "invokeSuspend")
final class TestFlowViewModel$navigationFlow$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestFlowViewModel$navigationFlow$1(c cVar, Continuation<? super TestFlowViewModel$navigationFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        TestFlowViewModel$navigationFlow$1 testFlowViewModel$navigationFlow$1 = new TestFlowViewModel$navigationFlow$1(this.this$0, continuation);
        testFlowViewModel$navigationFlow$1.L$0 = obj;
        return testFlowViewModel$navigationFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g gVar, Continuation<? super m> continuation) {
        return ((TestFlowViewModel$navigationFlow$1) create(gVar, continuation)).invokeSuspend(m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        g gVar = (g) this.L$0;
        e.t(c.i(this.this$0).f4320a, 3, "TestFlow Navigation event: " + gVar, null);
        return m.f33901a;
    }
}
