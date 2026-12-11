package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.OperationCloseReason;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/aiaudio/contract/OperationCloseReason;", "closeReason", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/aiaudio/contract/OperationCloseReason;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.core.DefaultAiAdapterManager$createTerminalCleanup$1", f = "DefaultAiAdapterManager.kt", l = {874, 188}, m = "invokeSuspend")
final class DefaultAiAdapterManager$createTerminalCleanup$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ u $operation;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultAiAdapterManager$createTerminalCleanup$1(h hVar, u uVar, Continuation<? super DefaultAiAdapterManager$createTerminalCleanup$1> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$operation = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DefaultAiAdapterManager$createTerminalCleanup$1(this.this$0, this.$operation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(OperationCloseReason operationCloseReason, Continuation<? super kotlin.m> continuation) {
        return ((DefaultAiAdapterManager$createTerminalCleanup$1) create(operationCloseReason, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        if (r9.p(r14, r4, r18) == r0) goto L33;
     */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r1 = r18
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r1.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L37
            if (r2 == r4) goto L24
            if (r2 != r3) goto L1c
            java.lang.Object r0 = r1.L$0
            r2 = r0
            kotlinx.coroutines.sync.a r2 = (kotlinx.coroutines.sync.a) r2
            kotlin.f.b(r19)     // Catch: java.lang.Throwable -> L19
            goto L8c
        L19:
            r0 = move-exception
            goto L94
        L1c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L24:
            java.lang.Object r2 = r1.L$2
            com.ugreen.aiaudio.core.u r2 = (com.ugreen.aiaudio.core.u) r2
            java.lang.Object r6 = r1.L$1
            com.ugreen.aiaudio.core.h r6 = (com.ugreen.aiaudio.core.h) r6
            java.lang.Object r7 = r1.L$0
            kotlinx.coroutines.sync.a r7 = (kotlinx.coroutines.sync.a) r7
            kotlin.f.b(r19)
            r14 = r2
            r2 = r7
        L35:
            r9 = r6
            goto L51
        L37:
            kotlin.f.b(r19)
            com.ugreen.aiaudio.core.h r6 = r1.this$0
            kotlinx.coroutines.sync.d r2 = r6.f27127g
            com.ugreen.aiaudio.core.u r7 = r1.$operation
            r1.L$0 = r2
            r1.L$1 = r6
            r1.L$2 = r7
            r1.label = r4
            java.lang.Object r8 = r2.c(r1)
            if (r8 != r0) goto L4f
            goto L8b
        L4f:
            r14 = r7
            goto L35
        L51:
            com.ugreen.aiaudio.core.u r6 = r9.k     // Catch: java.lang.Throwable -> L19
            if (r6 != r14) goto L57
            r9.k = r5     // Catch: java.lang.Throwable -> L19
        L57:
            com.ugreen.aiaudio.core.s r6 = r9.f27129i     // Catch: java.lang.Throwable -> L19
            if (r6 == 0) goto L7b
            java.util.concurrent.atomic.AtomicBoolean r6 = r6.c     // Catch: java.lang.Throwable -> L19
            boolean r6 = r6.get()     // Catch: java.lang.Throwable -> L19
            if (r6 != r4) goto L7b
            java.lang.String r10 = "runtime_resource_preserved"
            com.ugreen.aiaudio.contract.AiDiagnosticLevel r11 = com.ugreen.aiaudio.contract.AiDiagnosticLevel.INFO     // Catch: java.lang.Throwable -> L19
            com.ugreen.aiaudio.core.d r4 = r9.f27128h     // Catch: java.lang.Throwable -> L19
            if (r4 == 0) goto L71
            java.lang.String r4 = r4.a()     // Catch: java.lang.Throwable -> L19
            r12 = r4
            goto L72
        L71:
            r12 = r5
        L72:
            java.lang.String r16 = "owner=runtime,preserved=true"
            r17 = 40
            r13 = 0
            r15 = 0
            com.ugreen.aiaudio.core.h.i(r9, r10, r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L19
        L7b:
            com.ugreen.aiaudio.core.TransientReleaseReason r4 = com.ugreen.aiaudio.core.TransientReleaseReason.TERMINAL     // Catch: java.lang.Throwable -> L19
            r1.L$0 = r2     // Catch: java.lang.Throwable -> L19
            r1.L$1 = r5     // Catch: java.lang.Throwable -> L19
            r1.L$2 = r5     // Catch: java.lang.Throwable -> L19
            r1.label = r3     // Catch: java.lang.Throwable -> L19
            java.lang.Object r3 = r9.p(r14, r4, r1)     // Catch: java.lang.Throwable -> L19
            if (r3 != r0) goto L8c
        L8b:
            return r0
        L8c:
            kotlinx.coroutines.sync.d r2 = (kotlinx.coroutines.sync.d) r2
            r2.e(r5)
            kotlin.m r0 = kotlin.m.f33901a
            return r0
        L94:
            kotlinx.coroutines.sync.d r2 = (kotlinx.coroutines.sync.d) r2
            r2.e(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.core.DefaultAiAdapterManager$createTerminalCleanup$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
