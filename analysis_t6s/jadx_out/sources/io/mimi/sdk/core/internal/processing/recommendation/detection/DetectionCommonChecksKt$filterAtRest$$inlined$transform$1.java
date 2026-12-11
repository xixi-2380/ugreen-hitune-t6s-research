package io.mimi.sdk.core.internal.processing.recommendation.detection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "R", "Lkotlinx/coroutines/flow/j;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V", "kotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.processing.recommendation.detection.DetectionCommonChecksKt$filterAtRest$$inlined$transform$1", f = "DetectionCommonChecks.kt", l = {40}, m = "invokeSuspend")
public final class DetectionCommonChecksKt$filterAtRest$$inlined$transform$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ InterfaceC2082i $this_transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectionCommonChecksKt$filterAtRest$$inlined$transform$1(InterfaceC2082i interfaceC2082i, Continuation continuation) {
        super(2, continuation);
        this.$this_transform = interfaceC2082i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        DetectionCommonChecksKt$filterAtRest$$inlined$transform$1 detectionCommonChecksKt$filterAtRest$$inlined$transform$1 = new DetectionCommonChecksKt$filterAtRest$$inlined$transform$1(this.$this_transform, continuation);
        detectionCommonChecksKt$filterAtRest$$inlined$transform$1.L$0 = obj;
        return detectionCommonChecksKt$filterAtRest$$inlined$transform$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            InterfaceC2084j interfaceC2084j = (InterfaceC2084j) this.L$0;
            InterfaceC2082i interfaceC2082i = this.$this_transform;
            C1838f c1838f = new C1838f(interfaceC2084j);
            this.label = 1;
            if (interfaceC2082i.c(c1838f, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC2084j interfaceC2084j, Continuation<? super kotlin.m> continuation) {
        return ((DetectionCommonChecksKt$filterAtRest$$inlined$transform$1) create(interfaceC2084j, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
