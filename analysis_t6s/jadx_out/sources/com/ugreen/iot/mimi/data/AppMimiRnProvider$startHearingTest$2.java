package com.ugreen.iot.mimi.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.mimi.data.AppMimiRnProvider$startHearingTest$2", f = "AppMimiRnProvider.kt", l = {325, 327}, m = "invokeSuspend")
final class AppMimiRnProvider$startHearingTest$2 extends SuspendLambda implements Function1 {
    int label;

    public AppMimiRnProvider$startHearingTest$2(Continuation<? super AppMimiRnProvider$startHearingTest$2> continuation) {
        super(1, continuation);
    }

    private static final a invokeSuspend$lambda$0(a aVar) {
        return a.a(aVar, null, null, false, true, false, false, 223);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new AppMimiRnProvider$startHearingTest$2(continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        if (com.ugreen.iot.mimi.data.d.r(r1, "hearingTestStarted", r7) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.f.b(r8)
            goto L50
        L10:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L18:
            kotlin.f.b(r8)
            goto L35
        L1c:
            kotlin.f.b(r8)
            com.ugreen.iot.mimi.data.d r8 = com.ugreen.iot.mimi.data.d.f28412a
            java.lang.String r1 = "startHearingTest..."
            com.ugreen.iot.mimi.data.d.u(r1)
            com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation r1 = com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation.START_HEARING_TEST
            java.util.Map r4 = kotlin.collections.E.J()
            r7.label = r3
            java.lang.Object r8 = com.ugreen.iot.mimi.data.d.k(r8, r1, r4, r7)
            if (r8 != r0) goto L35
            goto L4f
        L35:
            com.ugreen.iot.mimi.data.d r8 = com.ugreen.iot.mimi.data.d.f28412a
            java.lang.Object r8 = com.ugreen.iot.mimi.data.d.f28413b
            monitor-enter(r8)
            com.ugreen.iot.mimi.data.a r1 = com.ugreen.iot.mimi.data.d.f28419i     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L55
            com.ugreen.iot.mimi.data.a r1 = invokeSuspend$lambda$0(r1)     // Catch: java.lang.Throwable -> L53
            com.ugreen.iot.mimi.data.d.f28419i = r1     // Catch: java.lang.Throwable -> L53
            monitor-exit(r8)
            java.lang.String r8 = "hearingTestStarted"
            r7.label = r2
            java.lang.Object r8 = com.ugreen.iot.mimi.data.d.r(r1, r8, r7)
            if (r8 != r0) goto L50
        L4f:
            return r0
        L50:
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        L53:
            r0 = move-exception
            goto L62
        L55:
            com.ugreen.rnmodule.ear.mimi.MimiRnException r1 = new com.ugreen.rnmodule.ear.mimi.MimiRnException     // Catch: java.lang.Throwable -> L53
            java.lang.String r3 = "No active Mimi device session"
            r5 = 4
            r6 = 0
            r2 = 1706(0x6aa, float:2.39E-42)
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L53
            throw r1     // Catch: java.lang.Throwable -> L53
        L62:
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.mimi.data.AppMimiRnProvider$startHearingTest$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super m> continuation) {
        return ((AppMimiRnProvider$startHearingTest$2) create(continuation)).invokeSuspend(m.f33901a);
    }
}
