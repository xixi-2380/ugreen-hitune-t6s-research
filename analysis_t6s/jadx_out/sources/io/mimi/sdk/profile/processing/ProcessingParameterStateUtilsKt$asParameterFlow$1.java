package io.mimi.sdk.profile.processing;

import io.mimi.sdk.core.controller.processing.exception.ProcessingRecommendationSupersededException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlinx/coroutines/channels/p;", "Lio/mimi/sdk/processing/j;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/channels/p;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.processing.ProcessingParameterStateUtilsKt$asParameterFlow$1", f = "ProcessingParameterStateUtils.kt", l = {15}, m = "invokeSuspend")
final class ProcessingParameterStateUtilsKt$asParameterFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ io.mimi.sdk.processing.e $this_asParameterFlow;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessingParameterStateUtilsKt$asParameterFlow$1(io.mimi.sdk.processing.e eVar, Continuation<? super ProcessingParameterStateUtilsKt$asParameterFlow$1> continuation) {
        super(2, continuation);
        this.$this_asParameterFlow = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ProcessingParameterStateUtilsKt$asParameterFlow$1 processingParameterStateUtilsKt$asParameterFlow$1 = new ProcessingParameterStateUtilsKt$asParameterFlow$1(this.$this_asParameterFlow, continuation);
        processingParameterStateUtilsKt$asParameterFlow$1.L$0 = obj;
        return processingParameterStateUtilsKt$asParameterFlow$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            final kotlinx.coroutines.channels.p pVar = (kotlinx.coroutines.channels.p) this.L$0;
            io.mimi.sdk.processing.e eVar = this.$this_asParameterFlow;
            Function1 function1 = new Function1() { // from class: io.mimi.sdk.profile.processing.ProcessingParameterStateUtilsKt$asParameterFlow$1.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((io.mimi.sdk.processing.j) obj2);
                    return kotlin.m.f33901a;
                }

                public final void invoke(io.mimi.sdk.processing.j state) {
                    Throwable cause;
                    kotlin.jvm.internal.h.g(state, "state");
                    io.mimi.sdk.processing.n nVar = state.f31681b;
                    if (!(nVar instanceof io.mimi.sdk.processing.m)) {
                        kotlinx.coroutines.channels.l.h(pVar, state);
                        return;
                    }
                    Exception exc = ((io.mimi.sdk.processing.m) nVar).f31686b;
                    if ((exc instanceof ProcessingRecommendationSupersededException) || ((cause = exc.getCause()) != null && (cause instanceof ProcessingRecommendationSupersededException))) {
                        exc = null;
                    }
                    if (exc != null) {
                        kotlinx.coroutines.channels.l.h(pVar, state);
                    }
                }
            };
            this.label = 1;
            if (eVar.f(function1, this) == coroutineSingletons) {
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
    public final Object invoke(kotlinx.coroutines.channels.p pVar, Continuation<? super kotlin.m> continuation) {
        return ((ProcessingParameterStateUtilsKt$asParameterFlow$1) create(pVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
