package io.mimi.sdk.testflow.hte;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.hte.HtSequenceExecutorOrchestrator$performHtEndSequence$2", f = "HtSequenceExecutorOrchestrator.kt", l = {32}, m = "invokeSuspend")
final class HtSequenceExecutorOrchestrator$performHtEndSequence$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Wa.a $applicator;
    final /* synthetic */ Function1 $responseCallback;
    Object L$0;
    int label;
    final /* synthetic */ i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HtSequenceExecutorOrchestrator$performHtEndSequence$2(i iVar, Function1 function1, Wa.a aVar, Continuation<? super HtSequenceExecutorOrchestrator$performHtEndSequence$2> continuation) {
        super(2, continuation);
        this.this$0 = iVar;
        this.$responseCallback = function1;
        this.$applicator = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new HtSequenceExecutorOrchestrator$performHtEndSequence$2(this.this$0, this.$responseCallback, this.$applicator, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Function1 function1;
        Object value;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            i iVar = this.this$0;
            y[] yVarArr = i.f32113d;
            p031c5.e.t(iVar.a().f4320a, 3, "Executing end sequence.", null);
            Function1 function2 = this.$responseCallback;
            h hVar = this.this$0.f32114a;
            Wa.a aVar = this.$applicator;
            this.L$0 = function2;
            this.label = 1;
            Object objB = hVar.b(aVar, this);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
            function1 = function2;
            value = objB;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) this.L$0;
            kotlin.f.b(obj);
            value = ((Result) obj).getValue();
        }
        function1.invoke(Result.m707boximpl(value));
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((HtSequenceExecutorOrchestrator$performHtEndSequence$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
