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
@Wb.c(c = "com.ugreen.rnmodule.ear.ai.isolate.FacadeBackedIsolateAiProvider$recordingValidationFailure$1", f = "FacadeBackedIsolateAiProvider.kt", l = {799, 800, 801}, m = "invokeSuspend")
final class FacadeBackedIsolateAiProvider$recordingValidationFailure$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ InterfaceC1473v $error;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacadeBackedIsolateAiProvider$recordingValidationFailure$1(InterfaceC1473v interfaceC1473v, Continuation<? super FacadeBackedIsolateAiProvider$recordingValidationFailure$1> continuation) {
        super(2, continuation);
        this.$error = interfaceC1473v;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        FacadeBackedIsolateAiProvider$recordingValidationFailure$1 facadeBackedIsolateAiProvider$recordingValidationFailure$1 = new FacadeBackedIsolateAiProvider$recordingValidationFailure$1(this.$error, continuation);
        facadeBackedIsolateAiProvider$recordingValidationFailure$1.L$0 = obj;
        return facadeBackedIsolateAiProvider$recordingValidationFailure$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (r1.emit(com.ugreen.rnmodule.ear.ai.g.f29449a, r6) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L23
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.f.b(r7)
            goto L63
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1b:
            java.lang.Object r1 = r6.L$0
            kotlinx.coroutines.flow.j r1 = (kotlinx.coroutines.flow.InterfaceC2084j) r1
            kotlin.f.b(r7)
            goto L55
        L23:
            java.lang.Object r1 = r6.L$0
            kotlinx.coroutines.flow.j r1 = (kotlinx.coroutines.flow.InterfaceC2084j) r1
            kotlin.f.b(r7)
            goto L44
        L2b:
            kotlin.f.b(r7)
            java.lang.Object r7 = r6.L$0
            kotlinx.coroutines.flow.j r7 = (kotlinx.coroutines.flow.InterfaceC2084j) r7
            com.ugreen.rnmodule.ear.ai.l r1 = new com.ugreen.rnmodule.ear.ai.l
            r5 = 0
            r1.<init>(r5)
            r6.L$0 = r7
            r6.label = r4
            java.lang.Object r1 = r7.emit(r1, r6)
            if (r1 != r0) goto L43
            goto L62
        L43:
            r1 = r7
        L44:
            com.ugreen.aiaudio.contract.v r7 = r6.$error
            com.ugreen.rnmodule.ear.ai.h r7 = p195p6.a.e(r7)
            r6.L$0 = r1
            r6.label = r3
            java.lang.Object r7 = r1.emit(r7, r6)
            if (r7 != r0) goto L55
            goto L62
        L55:
            r7 = 0
            r6.L$0 = r7
            r6.label = r2
            com.ugreen.rnmodule.ear.ai.g r7 = com.ugreen.rnmodule.ear.ai.g.f29449a
            java.lang.Object r7 = r1.emit(r7, r6)
            if (r7 != r0) goto L63
        L62:
            return r0
        L63:
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.rnmodule.ear.ai.isolate.FacadeBackedIsolateAiProvider$recordingValidationFailure$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC2084j interfaceC2084j, Continuation<? super kotlin.m> continuation) {
        return ((FacadeBackedIsolateAiProvider$recordingValidationFailure$1) create(interfaceC2084j, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
