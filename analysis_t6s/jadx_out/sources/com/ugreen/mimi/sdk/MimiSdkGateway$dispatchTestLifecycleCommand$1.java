package com.ugreen.mimi.sdk;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.mimi.sdk.MimiSdkGateway$dispatchTestLifecycleCommand$1", f = "MimiSdkGateway.kt", l = {252, 258}, m = "invokeSuspend")
final class MimiSdkGateway$dispatchTestLifecycleCommand$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $generation;
    final /* synthetic */ boolean $isStart;
    final /* synthetic */ J9.a $processorTransport;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiSdkGateway$dispatchTestLifecycleCommand$1(boolean z10, d dVar, J9.a aVar, long j, Continuation<? super MimiSdkGateway$dispatchTestLifecycleCommand$1> continuation) {
        super(2, continuation);
        this.$isStart = z10;
        this.this$0 = dVar;
        this.$processorTransport = aVar;
        this.$generation = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new MimiSdkGateway$dispatchTestLifecycleCommand$1(this.$isStart, this.this$0, this.$processorTransport, this.$generation, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r11 == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
    
        if (r11 == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto Lc
            if (r1 != r2) goto L17
        Lc:
            kotlin.f.b(r11)
            kotlin.Result r11 = (kotlin.Result) r11
            java.lang.Object r11 = r11.getValue()
            r6 = r10
            goto L4c
        L17:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1f:
            kotlin.f.b(r11)
            boolean r11 = r10.$isStart
            if (r11 == 0) goto L39
            com.ugreen.mimi.sdk.d r4 = r10.this$0
            J9.a r5 = r10.$processorTransport
            long r6 = r10.$generation
            r10.label = r3
            java.lang.String r8 = "TestFlow broadcast"
            r9 = r10
            java.lang.Object r11 = com.ugreen.mimi.sdk.d.c(r4, r5, r6, r8, r9)
            r6 = r9
            if (r11 != r0) goto L4c
            goto L4b
        L39:
            r6 = r10
            com.ugreen.mimi.sdk.d r1 = r6.this$0
            r11 = r2
            J9.a r2 = r6.$processorTransport
            long r3 = r6.$generation
            r6.label = r11
            java.lang.String r5 = "TestFlow broadcast"
            java.lang.Object r11 = com.ugreen.mimi.sdk.d.b(r1, r2, r3, r5, r6)
            if (r11 != r0) goto L4c
        L4b:
            return r0
        L4c:
            com.ugreen.mimi.sdk.d r0 = r6.this$0
            boolean r1 = r6.$isStart
            java.lang.Throwable r11 = kotlin.Result.m711exceptionOrNullimpl(r11)
            if (r11 == 0) goto L80
            if (r1 == 0) goto L5b
            java.lang.String r1 = "start"
            goto L5d
        L5b:
            java.lang.String r1 = "finish"
        L5d:
            java.lang.Class r2 = r11.getClass()
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r11 = r11.getMessage()
            java.lang.String r3 = " command failed: "
            java.lang.String r4 = ": "
            java.lang.String r5 = "TestFlow "
            java.lang.StringBuilder r1 = androidx.media3.common.d.o(r5, r1, r3, r2, r4)
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            r0.getClass()
            com.ugreen.mimi.sdk.d.i(r11)
        L80:
            kotlin.m r11 = kotlin.m.f33901a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.mimi.sdk.MimiSdkGateway$dispatchTestLifecycleCommand$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((MimiSdkGateway$dispatchTestLifecycleCommand$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
