package io.mimi.sdk.testflow.steps.volumeadjustmentinfo;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/mimi/sdk/testflow/steps/volumeadjustmentinfo/d;", "it", "Lkotlin/m;", "<anonymous>", "(Lio/mimi/sdk/testflow/steps/volumeadjustmentinfo/d;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.steps.volumeadjustmentinfo.SetUpVolumeAdjustmentInfoStepViewModel$uiState$2", f = "SetUpVolumeAdjustmentInfoStepViewModel.kt", l = {}, m = "invokeSuspend")
final class SetUpVolumeAdjustmentInfoStepViewModel$uiState$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetUpVolumeAdjustmentInfoStepViewModel$uiState$2(f fVar, Continuation<? super SetUpVolumeAdjustmentInfoStepViewModel$uiState$2> continuation) {
        super(2, continuation);
        this.this$0 = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        SetUpVolumeAdjustmentInfoStepViewModel$uiState$2 setUpVolumeAdjustmentInfoStepViewModel$uiState$2 = new SetUpVolumeAdjustmentInfoStepViewModel$uiState$2(this.this$0, continuation);
        setUpVolumeAdjustmentInfoStepViewModel$uiState$2.L$0 = obj;
        return setUpVolumeAdjustmentInfoStepViewModel$uiState$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(d dVar, Continuation<? super m> continuation) {
        return ((SetUpVolumeAdjustmentInfoStepViewModel$uiState$2) create(dVar, continuation)).invokeSuspend(m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        d dVar = (d) this.L$0;
        f fVar = this.this$0;
        y[] yVarArr = f.f32528f;
        fVar.getClass();
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(fVar, f.f32528f[0]).f4320a, 3, "uiState: " + dVar, null);
        return m.f33901a;
    }
}
