package com.ugreen.iot.mimi.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.mimi.data.AppMimiRnProvider$clearUserData$2", f = "AppMimiRnProvider.kt", l = {339, 342}, m = "invokeSuspend")
final class AppMimiRnProvider$clearUserData$2 extends SuspendLambda implements Function1 {
    double D$0;
    int label;

    public AppMimiRnProvider$clearUserData$2(Continuation<? super AppMimiRnProvider$clearUserData$2> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new AppMimiRnProvider$clearUserData$2(continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (com.ugreen.iot.mimi.data.d.k(r8, r1, r3, r7) == r0) goto L16;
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
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.f.b(r8)
            goto L5a
        L10:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L18:
            double r3 = r7.D$0
            kotlin.f.b(r8)
            goto L3d
        L1e:
            kotlin.f.b(r8)
            com.ugreen.iot.mimi.data.d r8 = com.ugreen.iot.mimi.data.d.f28412a
            com.ugreen.iot.mimi.data.a r1 = com.ugreen.iot.mimi.data.d.j()
            U9.g r1 = r1.f28399a
            double r4 = r1.f5255e
            com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation r1 = com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation.CLEAR_USER_DATA
            java.util.Map r6 = kotlin.collections.E.J()
            r7.D$0 = r4
            r7.label = r3
            java.lang.Object r8 = com.ugreen.iot.mimi.data.d.k(r8, r1, r6, r7)
            if (r8 != r0) goto L3c
            goto L59
        L3c:
            r3 = r4
        L3d:
            com.ugreen.iot.mimi.data.d r8 = com.ugreen.iot.mimi.data.d.f28412a
            com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation r1 = com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation.SET_INTENSITY
            java.lang.Double r5 = new java.lang.Double
            r5.<init>(r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "intensity"
            r3.<init>(r4, r5)
            java.util.Map r3 = kotlin.collections.E.N(r3)
            r7.label = r2
            java.lang.Object r8 = com.ugreen.iot.mimi.data.d.k(r8, r1, r3, r7)
            if (r8 != r0) goto L5a
        L59:
            return r0
        L5a:
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.mimi.data.AppMimiRnProvider$clearUserData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super m> continuation) {
        return ((AppMimiRnProvider$clearUserData$2) create(continuation)).invokeSuspend(m.f33901a);
    }
}
