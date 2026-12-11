package io.mimi.sdk.testflow.steps.volumeadjustment;

import Wb.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.testflow.steps.volumeadjustment.SetUpUserVolumeAdjustmentStep$setEnableNextButton$1", f = "SetupUserVolumeAdjustmentStep.kt", l = {396}, m = "invokeSuspend")
final class SetUpUserVolumeAdjustmentStep$setEnableNextButton$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $enable;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetUpUserVolumeAdjustmentStep$setEnableNextButton$1(b bVar, boolean z10, Continuation<? super SetUpUserVolumeAdjustmentStep$setEnableNextButton$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$enable = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new SetUpUserVolumeAdjustmentStep$setEnableNextButton$1(this.this$0, this.$enable, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            b bVar = this.this$0;
            boolean z10 = this.$enable;
            this.label = 1;
            if (b.p(bVar, z10, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
        }
        Gb.a aVar = this.this$0.f32498B;
        if (aVar != null) {
            aVar.f2323b = 3500L;
            return m.f33901a;
        }
        h.n("volumeRampUpTimeMeasurer");
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((SetUpUserVolumeAdjustmentStep$setEnableNextButton$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
