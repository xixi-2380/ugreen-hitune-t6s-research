package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/aiaudio/contract/G;", "Lkotlin/m;", "<anonymous>", "()Lcom/ugreen/aiaudio/contract/G;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.core.ManagedAiOperation$forceStopFromManager$forceStopResult$1", f = "ManagedAiOperation.kt", l = {386}, m = "invokeSuspend")
final class ManagedAiOperation$forceStopFromManager$forceStopResult$1 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ u this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManagedAiOperation$forceStopFromManager$forceStopResult$1(u uVar, Continuation<? super ManagedAiOperation$forceStopFromManager$forceStopResult$1> continuation) {
        super(1, continuation);
        this.this$0 = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new ManagedAiOperation$forceStopFromManager$forceStopResult$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            e eVar = this.this$0.f27181u;
            if (eVar != null) {
                this.label = 1;
                obj = eVar.b(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return new F(kotlin.m.f33901a);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        G g3 = (G) obj;
        if (g3 != null) {
            return g3;
        }
        return new F(kotlin.m.f33901a);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super G> continuation) {
        return ((ManagedAiOperation$forceStopFromManager$forceStopResult$1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
