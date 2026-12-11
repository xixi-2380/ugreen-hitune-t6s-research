package com.ugreen.iot.mimi.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.mimi.data.AppMimiRnProvider$setIntensity$2$1", f = "AppMimiRnProvider.kt", l = {HttpStatusCodesKt.HTTP_PERM_REDIRECT, 319}, m = "invokeSuspend")
final class AppMimiRnProvider$setIntensity$2$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ double $intensity;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppMimiRnProvider$setIntensity$2$1(double d10, Continuation<? super AppMimiRnProvider$setIntensity$2$1> continuation) {
        super(1, continuation);
        this.$intensity = d10;
    }

    private static final a invokeSuspend$lambda$1(double d10, a aVar) {
        return a.a(aVar, U9.g.a(aVar.f28399a, false, d10, 47), null, false, false, false, false, 126);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new AppMimiRnProvider$setIntensity$2$1(this.$intensity, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        if (com.ugreen.iot.mimi.data.d.r(r1, "intensityApplied", r8) == r0) goto L32;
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
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            kotlin.f.b(r9)
            goto L8c
        L11:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L19:
            kotlin.f.b(r9)
            goto L6f
        L1d:
            kotlin.f.b(r9)
            double r4 = r8.$intensity
            double r4 = java.lang.Math.abs(r4)
            r6 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 > 0) goto La0
            double r4 = r8.$intensity
            r6 = 0
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 > 0) goto La0
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 > 0) goto La0
            com.ugreen.iot.mimi.data.d r9 = com.ugreen.iot.mimi.data.d.f28412a
            com.ugreen.iot.mimi.data.a r1 = com.ugreen.iot.mimi.data.d.j()
            boolean r4 = r1.f28405h
            if (r4 != 0) goto L52
            U9.g r1 = r1.f28399a
            double r4 = r1.f5255e
            double r6 = r8.$intensity
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 != 0) goto L52
            goto L6f
        L52:
            com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation r1 = com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation.SET_INTENSITY
            java.lang.String r4 = "intensity"
            double r5 = r8.$intensity
            java.lang.Double r7 = new java.lang.Double
            r7.<init>(r5)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r4, r7)
            java.util.Map r4 = kotlin.collections.E.N(r5)
            r8.label = r3
            java.lang.Object r9 = com.ugreen.iot.mimi.data.d.k(r9, r1, r4, r8)
            if (r9 != r0) goto L6f
            goto L8b
        L6f:
            com.ugreen.iot.mimi.data.d r9 = com.ugreen.iot.mimi.data.d.f28412a
            double r3 = r8.$intensity
            java.lang.Object r9 = com.ugreen.iot.mimi.data.d.f28413b
            monitor-enter(r9)
            com.ugreen.iot.mimi.data.a r1 = com.ugreen.iot.mimi.data.d.f28419i     // Catch: java.lang.Throwable -> L8f
            if (r1 == 0) goto L91
            com.ugreen.iot.mimi.data.a r1 = invokeSuspend$lambda$1(r3, r1)     // Catch: java.lang.Throwable -> L8f
            com.ugreen.iot.mimi.data.d.f28419i = r1     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r9)
            java.lang.String r9 = "intensityApplied"
            r8.label = r2
            java.lang.Object r9 = com.ugreen.iot.mimi.data.d.r(r1, r9, r8)
            if (r9 != r0) goto L8c
        L8b:
            return r0
        L8c:
            kotlin.m r9 = kotlin.m.f33901a
            return r9
        L8f:
            r0 = move-exception
            goto L9e
        L91:
            com.ugreen.rnmodule.ear.mimi.MimiRnException r1 = new com.ugreen.rnmodule.ear.mimi.MimiRnException     // Catch: java.lang.Throwable -> L8f
            java.lang.String r3 = "No active Mimi device session"
            r5 = 4
            r6 = 0
            r2 = 1706(0x6aa, float:2.39E-42)
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L8f
            throw r1     // Catch: java.lang.Throwable -> L8f
        L9e:
            monitor-exit(r9)
            throw r0
        La0:
            java.lang.String r9 = "Mimi intensity must be between 0.0 and 1.0"
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.mimi.data.AppMimiRnProvider$setIntensity$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super m> continuation) {
        return ((AppMimiRnProvider$setIntensity$2$1) create(continuation)).invokeSuspend(m.f33901a);
    }
}
