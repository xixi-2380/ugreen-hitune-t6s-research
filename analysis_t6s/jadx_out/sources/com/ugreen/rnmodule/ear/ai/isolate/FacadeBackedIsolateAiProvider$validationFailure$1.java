package com.ugreen.rnmodule.ear.ai.isolate;

import com.ugreen.aiaudio.contract.InterfaceC1473v;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/j;", "Lcom/ugreen/rnmodule/ear/ai/r;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.ai.isolate.FacadeBackedIsolateAiProvider$validationFailure$1", f = "FacadeBackedIsolateAiProvider.kt", l = {806, 807}, m = "invokeSuspend")
final class FacadeBackedIsolateAiProvider$validationFailure$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ InterfaceC1473v $error;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacadeBackedIsolateAiProvider$validationFailure$1(InterfaceC1473v interfaceC1473v, Continuation<? super FacadeBackedIsolateAiProvider$validationFailure$1> continuation) {
        super(2, continuation);
        this.$error = interfaceC1473v;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        FacadeBackedIsolateAiProvider$validationFailure$1 facadeBackedIsolateAiProvider$validationFailure$1 = new FacadeBackedIsolateAiProvider$validationFailure$1(this.$error, continuation);
        facadeBackedIsolateAiProvider$validationFailure$1.L$0 = obj;
        return facadeBackedIsolateAiProvider$validationFailure$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r1.emit(com.ugreen.rnmodule.ear.ai.g.f29449a, r4) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.f.b(r5)
            goto L47
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L18:
            java.lang.Object r1 = r4.L$0
            kotlinx.coroutines.flow.j r1 = (kotlinx.coroutines.flow.InterfaceC2084j) r1
            kotlin.f.b(r5)
            goto L39
        L20:
            kotlin.f.b(r5)
            java.lang.Object r5 = r4.L$0
            r1 = r5
            kotlinx.coroutines.flow.j r1 = (kotlinx.coroutines.flow.InterfaceC2084j) r1
            com.ugreen.aiaudio.contract.v r5 = r4.$error
            com.ugreen.rnmodule.ear.ai.h r5 = p195p6.a.e(r5)
            r4.L$0 = r1
            r4.label = r3
            java.lang.Object r5 = r1.emit(r5, r4)
            if (r5 != r0) goto L39
            goto L46
        L39:
            r5 = 0
            r4.L$0 = r5
            r4.label = r2
            com.ugreen.rnmodule.ear.ai.g r5 = com.ugreen.rnmodule.ear.ai.g.f29449a
            java.lang.Object r5 = r1.emit(r5, r4)
            if (r5 != r0) goto L47
        L46:
            return r0
        L47:
            kotlin.m r5 = kotlin.m.f33901a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.rnmodule.ear.ai.isolate.FacadeBackedIsolateAiProvider$validationFailure$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC2084j interfaceC2084j, Continuation<? super kotlin.m> continuation) {
        return ((FacadeBackedIsolateAiProvider$validationFailure$1) create(interfaceC2084j, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
