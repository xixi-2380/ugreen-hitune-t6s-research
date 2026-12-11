package com.ugreen.aiaudio.vendor.joygem;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.InterfaceC2127p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Z"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.vendor.joygem.JoyGemSdkRuntime$awaitSdkAuthentication$2", f = "JoyGemSdkRuntime.kt", l = {318, 319, 325}, m = "invokeSuspend")
final class JoyGemSdkRuntime$awaitSdkAuthentication$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $authEpoch;
    final /* synthetic */ InterfaceC2127p $authInfoReady;
    final /* synthetic */ InterfaceC2127p $connectionTerminal;
    int label;
    final /* synthetic */ w this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoyGemSdkRuntime$awaitSdkAuthentication$2(long j, w wVar, InterfaceC2127p interfaceC2127p, InterfaceC2127p interfaceC2127p2, Continuation<? super JoyGemSdkRuntime$awaitSdkAuthentication$2> continuation) {
        super(2, continuation);
        this.$authEpoch = j;
        this.this$0 = wVar;
        this.$connectionTerminal = interfaceC2127p;
        this.$authInfoReady = interfaceC2127p2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new JoyGemSdkRuntime$awaitSdkAuthentication$2(this.$authEpoch, this.this$0, this.$connectionTerminal, this.$authInfoReady, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00a9 -> B:13:0x0023). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L20
            if (r1 == r4) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            goto L20
        L10:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L18:
            kotlin.f.b(r12)
            goto L71
        L1c:
            kotlin.f.b(r12)
            goto L4d
        L20:
            kotlin.f.b(r12)
        L23:
            long r5 = r11.$authEpoch
            com.ugreen.aiaudio.vendor.joygem.w r12 = r11.this$0
            java.util.concurrent.atomic.AtomicLong r12 = r12.f27354m
            long r7 = r12.get()
            int r12 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r12 == 0) goto L34
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            return r12
        L34:
            kotlinx.coroutines.p r12 = r11.$connectionTerminal
            kotlinx.coroutines.p0 r12 = (kotlinx.coroutines.p0) r12
            boolean r12 = r12.W()
            if (r12 == 0) goto L58
            kotlinx.coroutines.p r12 = r11.$connectionTerminal
            r11.label = r4
            kotlinx.coroutines.q r12 = (kotlinx.coroutines.C2128q) r12
            java.lang.Object r12 = r12.A(r11)
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r12 != r0) goto L4d
            goto Lab
        L4d:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto L58
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            return r12
        L58:
            kotlinx.coroutines.p r12 = r11.$authInfoReady
            kotlinx.coroutines.p0 r12 = (kotlinx.coroutines.p0) r12
            boolean r12 = r12.W()
            if (r12 == 0) goto L7c
            kotlinx.coroutines.p r12 = r11.$authInfoReady
            r11.label = r3
            kotlinx.coroutines.q r12 = (kotlinx.coroutines.C2128q) r12
            java.lang.Object r12 = r12.A(r11)
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r12 != r0) goto L71
            goto Lab
        L71:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto L7c
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            return r12
        L7c:
            kotlinx.coroutines.p r12 = r11.$authInfoReady
            kotlinx.coroutines.p0 r12 = (kotlinx.coroutines.p0) r12
            boolean r12 = r12.W()
            if (r12 == 0) goto La1
            com.ugreen.aiaudio.vendor.joygem.w r12 = r11.this$0
            com.ugreen.aiaudio.vendor.joygem.d r12 = r12.f27345a
            boolean r12 = r12.d()
            if (r12 == 0) goto La1
            com.ugreen.aiaudio.vendor.joygem.w r5 = r11.this$0
            com.ugreen.aiaudio.contract.AiDiagnosticLevel r6 = com.ugreen.aiaudio.contract.AiDiagnosticLevel.INFO
            r9 = 0
            r10 = 24
            java.lang.String r7 = "JOYGEM_DEVICE_AUTH"
            java.lang.String r8 = "sdk_auth_state_polled"
            com.ugreen.aiaudio.vendor.joygem.w.e(r5, r6, r7, r8, r9, r10)
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            return r12
        La1:
            r11.label = r2
            r5 = 50
            java.lang.Object r12 = kotlinx.coroutines.D.m(r5, r11)
            if (r12 != r0) goto L23
        Lab:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.vendor.joygem.JoyGemSdkRuntime$awaitSdkAuthentication$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Boolean> continuation) {
        return ((JoyGemSdkRuntime$awaitSdkAuthentication$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
