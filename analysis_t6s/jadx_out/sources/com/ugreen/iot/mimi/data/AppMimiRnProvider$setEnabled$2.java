package com.ugreen.iot.mimi.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.mimi.data.AppMimiRnProvider$setEnabled$2", f = "AppMimiRnProvider.kt", l = {290, 298}, m = "invokeSuspend")
final class AppMimiRnProvider$setEnabled$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ boolean $enabled;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppMimiRnProvider$setEnabled$2(boolean z10, Continuation<? super AppMimiRnProvider$setEnabled$2> continuation) {
        super(1, continuation);
        this.$enabled = z10;
    }

    private static final a invokeSuspend$lambda$0(boolean z10, a aVar) {
        return a.a(aVar, U9.g.a(aVar.f28399a, z10, 0.0d, 55), null, false, false, false, false, 254);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new AppMimiRnProvider$setEnabled$2(this.$enabled, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (com.ugreen.iot.mimi.data.d.r(r9, "enableApplied", r8) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.f.b(r9)
            goto L64
        L10:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L18:
            kotlin.f.b(r9)
            goto L47
        L1c:
            kotlin.f.b(r9)
            com.ugreen.iot.mimi.data.d r9 = com.ugreen.iot.mimi.data.d.f28412a
            com.ugreen.iot.mimi.data.a r1 = com.ugreen.iot.mimi.data.d.j()
            U9.g r1 = r1.f28399a
            boolean r1 = r1.f5254d
            boolean r4 = r8.$enabled
            if (r1 == r4) goto L47
            com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation r1 = com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation.SET_ENABLE
            java.lang.String r5 = "isEnabled"
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r5, r4)
            java.util.Map r4 = kotlin.collections.E.N(r6)
            r8.label = r3
            java.lang.Object r9 = com.ugreen.iot.mimi.data.d.k(r9, r1, r4, r8)
            if (r9 != r0) goto L47
            goto L63
        L47:
            com.ugreen.iot.mimi.data.d r9 = com.ugreen.iot.mimi.data.d.f28412a
            boolean r9 = r8.$enabled
            java.lang.Object r1 = com.ugreen.iot.mimi.data.d.f28413b
            monitor-enter(r1)
            com.ugreen.iot.mimi.data.a r3 = com.ugreen.iot.mimi.data.d.f28419i     // Catch: java.lang.Throwable -> L67
            if (r3 == 0) goto L6a
            com.ugreen.iot.mimi.data.a r9 = invokeSuspend$lambda$0(r9, r3)     // Catch: java.lang.Throwable -> L67
            com.ugreen.iot.mimi.data.d.f28419i = r9     // Catch: java.lang.Throwable -> L67
            monitor-exit(r1)
            java.lang.String r1 = "enableApplied"
            r8.label = r2
            java.lang.Object r9 = com.ugreen.iot.mimi.data.d.r(r9, r1, r8)
            if (r9 != r0) goto L64
        L63:
            return r0
        L64:
            kotlin.m r9 = kotlin.m.f33901a
            return r9
        L67:
            r0 = move-exception
            r9 = r0
            goto L77
        L6a:
            com.ugreen.rnmodule.ear.mimi.MimiRnException r2 = new com.ugreen.rnmodule.ear.mimi.MimiRnException     // Catch: java.lang.Throwable -> L67
            java.lang.String r4 = "No active Mimi device session"
            r6 = 4
            r7 = 0
            r3 = 1706(0x6aa, float:2.39E-42)
            r5 = 0
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L67
            throw r2     // Catch: java.lang.Throwable -> L67
        L77:
            monitor-exit(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.mimi.data.AppMimiRnProvider$setEnabled$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super m> continuation) {
        return ((AppMimiRnProvider$setEnabled$2) create(continuation)).invokeSuspend(m.f33901a);
    }
}
