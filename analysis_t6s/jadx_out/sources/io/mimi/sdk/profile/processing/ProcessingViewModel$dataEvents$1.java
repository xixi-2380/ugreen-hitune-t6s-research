package io.mimi.sdk.profile.processing;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/mimi/sdk/profile/processing/g;", "it", "Lkotlin/m;", "<anonymous>", "(Lio/mimi/sdk/profile/processing/g;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.processing.ProcessingViewModel$dataEvents$1", f = "ProcessingViewModel.kt", l = {}, m = "invokeSuspend")
final class ProcessingViewModel$dataEvents$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ u this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessingViewModel$dataEvents$1(u uVar, Continuation<? super ProcessingViewModel$dataEvents$1> continuation) {
        super(2, continuation);
        this.this$0 = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ProcessingViewModel$dataEvents$1 processingViewModel$dataEvents$1 = new ProcessingViewModel$dataEvents$1(this.this$0, continuation);
        processingViewModel$dataEvents$1.L$0 = obj;
        return processingViewModel$dataEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g gVar, Continuation<? super kotlin.m> continuation) {
        return ((ProcessingViewModel$dataEvents$1) create(gVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        g gVar = (g) this.L$0;
        u uVar = this.this$0;
        y[] yVarArr = u.k;
        uVar.getClass();
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(uVar, u.k[0]).f4320a, 3, "Received Processing Data Event: " + gVar, null);
        return kotlin.m.f33901a;
    }
}
