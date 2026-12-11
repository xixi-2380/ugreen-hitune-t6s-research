package io.mimi.sdk.testflow.steps.volumeadjustment;

import Wb.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.testflow.steps.volumeadjustment.SetUpUserVolumeAdjustmentStep$showHelpButtonAfterDelay$1", f = "SetupUserVolumeAdjustmentStep.kt", l = {291}, m = "invokeSuspend")
final class SetUpUserVolumeAdjustmentStep$showHelpButtonAfterDelay$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetUpUserVolumeAdjustmentStep$showHelpButtonAfterDelay$1(b bVar, Continuation<? super SetUpUserVolumeAdjustmentStep$showHelpButtonAfterDelay$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new SetUpUserVolumeAdjustmentStep$showHelpButtonAfterDelay$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IllegalAccessException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            b bVar = this.this$0;
            e eVar = b.f32494D;
            long jR = bVar.r();
            this.label = 1;
            if (D.m(jR, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
        }
        io.mimi.sdk.testflow.shared.f fVar = this.this$0.f32510v;
        if (fVar.f32156b == SetUpUserVolumeAdjustmentStep$VolumeStepState.PLAYING_SOUND) {
            fVar.b(SetUpUserVolumeAdjustmentStep$VolumeStepState.SHOW_HELP_BUTTON);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((SetUpUserVolumeAdjustmentStep$showHelpButtonAfterDelay$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
