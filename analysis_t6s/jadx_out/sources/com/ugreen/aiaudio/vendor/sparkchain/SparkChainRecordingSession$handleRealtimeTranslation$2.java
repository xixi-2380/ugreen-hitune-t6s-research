package com.ugreen.aiaudio.vendor.sparkchain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.vendor.sparkchain.SparkChainRecordingSession$handleRealtimeTranslation$2", f = "SparkChainSessions.kt", l = {316, 322}, m = "invokeSuspend")
final class SparkChainRecordingSession$handleRealtimeTranslation$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ boolean $firstHopEnded;
    final /* synthetic */ n $result;
    int label;
    final /* synthetic */ y this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SparkChainRecordingSession$handleRealtimeTranslation$2(y yVar, n nVar, boolean z10, Continuation<? super SparkChainRecordingSession$handleRealtimeTranslation$2> continuation) {
        super(1, continuation);
        this.this$0 = yVar;
        this.$result = nVar;
        this.$firstHopEnded = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new SparkChainRecordingSession$handleRealtimeTranslation$2(this.this$0, this.$result, this.$firstHopEnded, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r1.i(r3, r6, r5) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.f.b(r6)
            goto L70
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            kotlin.f.b(r6)
            goto L3a
        L1c:
            kotlin.f.b(r6)
            com.ugreen.aiaudio.vendor.sparkchain.y r6 = r5.this$0
            com.ugreen.aiaudio.vendor.sparkchain.E r1 = r6.f27451d
            com.ugreen.aiaudio.vendor.sparkchain.n r4 = r5.$result
            java.lang.String r4 = r4.f27431d
            com.ugreen.aiaudio.contract.B0 r6 = r6.f27452e
            java.lang.String r6 = r6.f26968e
            if (r6 != 0) goto L2f
            java.lang.String r6 = ""
        L2f:
            r5.label = r3
            java.lang.String r3 = "zh-CN"
            java.lang.Object r6 = r1.n(r4, r3, r6, r5)
            if (r6 != r0) goto L3a
            goto L50
        L3a:
            com.ugreen.aiaudio.contract.G r6 = (com.ugreen.aiaudio.contract.G) r6
            boolean r1 = r6 instanceof com.ugreen.aiaudio.contract.E
            if (r1 == 0) goto L51
            com.ugreen.aiaudio.vendor.sparkchain.y r1 = r5.this$0
            com.ugreen.aiaudio.vendor.sparkchain.SparkChainTerminalOwner r3 = com.ugreen.aiaudio.vendor.sparkchain.SparkChainTerminalOwner.SDK_ERROR
            com.ugreen.aiaudio.contract.E r6 = (com.ugreen.aiaudio.contract.E) r6
            com.ugreen.aiaudio.contract.v r6 = r6.f26980a
            r5.label = r2
            java.lang.Object r6 = r1.i(r3, r6, r5)
            if (r6 != r0) goto L70
        L50:
            return r0
        L51:
            boolean r0 = r6 instanceof com.ugreen.aiaudio.contract.F
            if (r0 == 0) goto L73
            com.ugreen.aiaudio.vendor.sparkchain.y r0 = r5.this$0
            boolean r0 = r0.d()
            if (r0 == 0) goto L70
            com.ugreen.aiaudio.vendor.sparkchain.y r0 = r5.this$0
            com.ugreen.aiaudio.contract.F r6 = (com.ugreen.aiaudio.contract.F) r6
            java.lang.Object r6 = r6.f26982a
            java.lang.String r6 = (java.lang.String) r6
            com.ugreen.aiaudio.vendor.sparkchain.n r1 = r5.$result
            int r2 = r1.c
            java.lang.String r1 = r1.f27432e
            boolean r3 = r5.$firstHopEnded
            r0.k(r2, r6, r1, r3)
        L70:
            kotlin.m r6 = kotlin.m.f33901a
            return r6
        L73:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.vendor.sparkchain.SparkChainRecordingSession$handleRealtimeTranslation$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super kotlin.m> continuation) {
        return ((SparkChainRecordingSession$handleRealtimeTranslation$2) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
