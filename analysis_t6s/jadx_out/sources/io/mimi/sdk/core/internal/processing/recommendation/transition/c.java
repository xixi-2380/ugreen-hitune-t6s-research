package io.mimi.sdk.core.internal.processing.recommendation.transition;

import io.mimi.sdk.core.internal.processing.recommendation.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f31528a;

    public c(k kVar) {
        this.f31528a = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
        if (r2.d(r8, r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if (r2.d(io.mimi.sdk.core.internal.processing.recommendation.g.f31503a, r0) == r1) goto L27;
     */
    @Override // io.mimi.sdk.core.internal.processing.recommendation.transition.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.mimi.sdk.core.internal.processing.recommendation.b r7, io.mimi.sdk.core.internal.processing.recommendation.o r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithUserTestResultsChangedTransition$run$1
            if (r0 == 0) goto L13
            r0 = r9
            io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithUserTestResultsChangedTransition$run$1 r0 = (io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithUserTestResultsChangedTransition$run$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithUserTestResultsChangedTransition$run$1 r0 = new io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithUserTestResultsChangedTransition$run$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.f.b(r9)
            goto L75
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            java.lang.Object r7 = r0.L$0
            io.mimi.sdk.core.internal.processing.recommendation.a r7 = (io.mimi.sdk.core.internal.processing.recommendation.a) r7
            kotlin.f.b(r9)
            goto L64
        L3a:
            kotlin.f.b(r9)
            io.mimi.sdk.core.internal.processing.recommendation.a r7 = r7.f31465a
            e3.a r9 = r8.f31521a
            boolean r9 = r9 instanceof io.mimi.sdk.core.internal.processing.recommendation.detection.u
            r2 = 0
            r5 = 5
            io.mimi.sdk.core.internal.processing.recommendation.a r7 = io.mimi.sdk.core.internal.processing.recommendation.a.b(r7, r9, r2, r5)
            boolean r9 = r7.a()
            io.mimi.sdk.core.internal.processing.recommendation.k r2 = r6.f31528a
            if (r9 == 0) goto L6a
            e3.a r8 = r8.f31521a
            boolean r8 = r8 instanceof io.mimi.sdk.core.internal.processing.recommendation.detection.v
            if (r8 != 0) goto L6a
            io.mimi.sdk.core.internal.processing.recommendation.f r8 = io.mimi.sdk.core.internal.processing.recommendation.f.c
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r2.d(r8, r0)
            if (r8 != r1) goto L64
            goto L74
        L64:
            io.mimi.sdk.core.internal.processing.recommendation.b r8 = new io.mimi.sdk.core.internal.processing.recommendation.b
            r8.<init>(r7)
            return r8
        L6a:
            r0.label = r3
            io.mimi.sdk.core.internal.processing.recommendation.g r7 = io.mimi.sdk.core.internal.processing.recommendation.g.f31503a
            java.lang.Object r7 = r2.d(r7, r0)
            if (r7 != r1) goto L75
        L74:
            return r1
        L75:
            io.mimi.sdk.core.internal.processing.recommendation.d r7 = io.mimi.sdk.core.internal.processing.recommendation.d.f31468a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.core.internal.processing.recommendation.transition.c.a(io.mimi.sdk.core.internal.processing.recommendation.b, io.mimi.sdk.core.internal.processing.recommendation.o, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
