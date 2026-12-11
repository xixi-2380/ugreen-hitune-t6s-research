package io.mimi.sdk.profile.processing;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/mimi/sdk/profile/processing/p;", "it", "Lkotlin/m;", "<anonymous>", "(Lio/mimi/sdk/profile/processing/p;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.processing.FineTuningPresetRepositoryImpl$_fineTuningSettings$2", f = "FineTuningPresetRepository.kt", l = {}, m = "invokeSuspend")
final class FineTuningPresetRepositoryImpl$_fineTuningSettings$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FineTuningPresetRepositoryImpl$_fineTuningSettings$2(o oVar, Continuation<? super FineTuningPresetRepositoryImpl$_fineTuningSettings$2> continuation) {
        super(2, continuation);
        this.this$0 = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        FineTuningPresetRepositoryImpl$_fineTuningSettings$2 fineTuningPresetRepositoryImpl$_fineTuningSettings$2 = new FineTuningPresetRepositoryImpl$_fineTuningSettings$2(this.this$0, continuation);
        fineTuningPresetRepositoryImpl$_fineTuningSettings$2.L$0 = obj;
        return fineTuningPresetRepositoryImpl$_fineTuningSettings$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p pVar, Continuation<? super kotlin.m> continuation) {
        return ((FineTuningPresetRepositoryImpl$_fineTuningSettings$2) create(pVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        p pVar = (p) this.L$0;
        o oVar = this.this$0;
        y[] yVarArr = o.f31892d;
        p031c5.e.t(oVar.d().f4320a, 4, "FineTuningSettings changed: " + pVar, null);
        return kotlin.m.f33901a;
    }
}
