package io.mimi.sdk.profile.processing;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/mimi/sdk/profile/processing/x;", "current", "Lio/mimi/sdk/profile/processing/g;", "event", "<anonymous>", "(Lio/mimi/sdk/profile/processing/x;Lio/mimi/sdk/profile/processing/g;)Lio/mimi/sdk/profile/processing/x;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.processing.ProcessingViewModel$uiState$1", f = "ProcessingViewModel.kt", l = {}, m = "invokeSuspend")
final class ProcessingViewModel$uiState$1 extends SuspendLambda implements p051dc.o {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ u this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessingViewModel$uiState$1(u uVar, Continuation<? super ProcessingViewModel$uiState$1> continuation) {
        super(3, continuation);
        this.this$0 = uVar;
    }

    @Override // p051dc.o
    public final Object invoke(x xVar, g gVar, Continuation<? super x> continuation) {
        ProcessingViewModel$uiState$1 processingViewModel$uiState$1 = new ProcessingViewModel$uiState$1(this.this$0, continuation);
        processingViewModel$uiState$1.L$0 = xVar;
        processingViewModel$uiState$1.L$1 = gVar;
        return processingViewModel$uiState$1.invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        x xVar = (x) this.L$0;
        return this.this$0.f31907g.invoke((g) this.L$1, xVar);
    }
}
