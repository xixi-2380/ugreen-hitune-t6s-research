package com.ugreen.rnmodule.ear.ai.isolate;

import com.ugreen.aiaudio.contract.D;
import com.ugreen.aiaudio.core.u;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.C2072d;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/j;", "Lcom/ugreen/rnmodule/ear/ai/r;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.ai.isolate.FacadeBackedIsolateAiProvider$operationFlow$2", f = "FacadeBackedIsolateAiProvider.kt", l = {791}, m = "invokeSuspend")
final class FacadeBackedIsolateAiProvider$operationFlow$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $afterMappedEvent;
    final /* synthetic */ Function2 $mapper;
    final /* synthetic */ D $request;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacadeBackedIsolateAiProvider$operationFlow$2(c cVar, D d10, Function2 function2, Function1 function1, Continuation<? super FacadeBackedIsolateAiProvider$operationFlow$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$request = d10;
        this.$mapper = function2;
        this.$afterMappedEvent = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        FacadeBackedIsolateAiProvider$operationFlow$2 facadeBackedIsolateAiProvider$operationFlow$2 = new FacadeBackedIsolateAiProvider$operationFlow$2(this.this$0, this.$request, this.$mapper, this.$afterMappedEvent, continuation);
        facadeBackedIsolateAiProvider$operationFlow$2.L$0 = obj;
        return facadeBackedIsolateAiProvider$operationFlow$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            InterfaceC2084j interfaceC2084j = (InterfaceC2084j) this.L$0;
            u uVarC = this.this$0.f29460a.c(this.$request);
            this.this$0.f29470n = uVarC;
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            C2072d c2072d = uVarC.j;
            b bVar = new b(this.$mapper, atomicBoolean, this.$afterMappedEvent, interfaceC2084j);
            this.label = 1;
            if (c2072d.c(bVar, this) == coroutineSingletons) {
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
        return ((FacadeBackedIsolateAiProvider$operationFlow$2) create(interfaceC2084j, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
