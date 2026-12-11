package com.ugreen.rnmodule.ear.ai.isolate;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.ai.isolate.UnifiedAiAssistantController$startAiChat$1", f = "UnifiedAiAssistantController.kt", l = {225}, m = "invokeSuspend")
final class UnifiedAiAssistantController$startAiChat$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $isOnceChat;
    final /* synthetic */ d $p;
    int label;
    final /* synthetic */ n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifiedAiAssistantController$startAiChat$1(d dVar, boolean z10, n nVar, Continuation<? super UnifiedAiAssistantController$startAiChat$1> continuation) {
        super(2, continuation);
        this.$p = dVar;
        this.$isOnceChat = z10;
        this.this$0 = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UnifiedAiAssistantController$startAiChat$1(this.$p, this.$isOnceChat, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            InterfaceC2082i interfaceC2082iF = this.$p.f(this.$isOnceChat);
            m mVar = new m(this.this$0, 1);
            this.label = 1;
            if (interfaceC2082iF.c(mVar, this) == coroutineSingletons) {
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
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((UnifiedAiAssistantController$startAiChat$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
