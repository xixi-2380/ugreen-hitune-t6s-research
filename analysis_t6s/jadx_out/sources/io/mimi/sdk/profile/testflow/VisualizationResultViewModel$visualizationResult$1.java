package io.mimi.sdk.profile.testflow;

import Wb.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlin.reflect.y;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lsb/c;", "it", "Lkotlin/m;", "<anonymous>", "(Lsb/c;)V"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.profile.testflow.VisualizationResultViewModel$visualizationResult$1", f = "VisualizationResultViewModel.kt", l = {}, m = "invokeSuspend")
public final class VisualizationResultViewModel$visualizationResult$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VisualizationResultViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualizationResultViewModel$visualizationResult$1(VisualizationResultViewModel visualizationResultViewModel, Continuation<? super VisualizationResultViewModel$visualizationResult$1> continuation) {
        super(2, continuation);
        this.this$0 = visualizationResultViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        VisualizationResultViewModel$visualizationResult$1 visualizationResultViewModel$visualizationResult$1 = new VisualizationResultViewModel$visualizationResult$1(this.this$0, continuation);
        visualizationResultViewModel$visualizationResult$1.L$0 = obj;
        return visualizationResultViewModel$visualizationResult$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        sb.c cVar = (sb.c) this.L$0;
        VisualizationResultViewModel visualizationResultViewModel = this.this$0;
        y[] yVarArr = VisualizationResultViewModel.f32009d;
        visualizationResultViewModel.getClass();
        e eVar = Qa.b.f4319b;
        e.t(e.y(visualizationResultViewModel, VisualizationResultViewModel.f32009d[0]).f4320a, 3, "visualizationResult event: " + cVar, null);
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(sb.c cVar, Continuation<? super m> continuation) {
        return ((VisualizationResultViewModel$visualizationResult$1) create(cVar, continuation)).invokeSuspend(m.f33901a);
    }
}
