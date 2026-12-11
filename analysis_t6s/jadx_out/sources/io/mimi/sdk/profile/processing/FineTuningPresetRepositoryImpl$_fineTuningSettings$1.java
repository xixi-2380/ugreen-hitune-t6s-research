package io.mimi.sdk.profile.processing;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/mimi/sdk/profile/processing/p;", "current", "Lio/mimi/sdk/profile/processing/k;", "event", "<anonymous>", "(Lio/mimi/sdk/profile/processing/p;Lio/mimi/sdk/profile/processing/k;)Lio/mimi/sdk/profile/processing/p;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.processing.FineTuningPresetRepositoryImpl$_fineTuningSettings$1", f = "FineTuningPresetRepository.kt", l = {}, m = "invokeSuspend")
final class FineTuningPresetRepositoryImpl$_fineTuningSettings$1 extends SuspendLambda implements p051dc.o {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FineTuningPresetRepositoryImpl$_fineTuningSettings$1(o oVar, Continuation<? super FineTuningPresetRepositoryImpl$_fineTuningSettings$1> continuation) {
        super(3, continuation);
        this.this$0 = oVar;
    }

    @Override // p051dc.o
    public final Object invoke(p pVar, k kVar, Continuation<? super p> continuation) {
        FineTuningPresetRepositoryImpl$_fineTuningSettings$1 fineTuningPresetRepositoryImpl$_fineTuningSettings$1 = new FineTuningPresetRepositoryImpl$_fineTuningSettings$1(this.this$0, continuation);
        fineTuningPresetRepositoryImpl$_fineTuningSettings$1.L$0 = pVar;
        fineTuningPresetRepositoryImpl$_fineTuningSettings$1.L$1 = kVar;
        return fineTuningPresetRepositoryImpl$_fineTuningSettings$1.invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        p pVar = (p) this.L$0;
        return this.this$0.f31894b.invoke((k) this.L$1, pVar);
    }
}
