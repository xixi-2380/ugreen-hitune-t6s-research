package io.mimi.sdk.core.internal.processing.recommendation.transition;

import io.mimi.sdk.core.internal.processing.recommendation.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f31526a;

    public a(k kVar) {
        this.f31526a = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (r8.d(r7, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:
    
        if (r8.d(io.mimi.sdk.core.internal.processing.recommendation.g.f31503a, r0) == r1) goto L25;
     */
    @Override // io.mimi.sdk.core.internal.processing.recommendation.transition.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.mimi.sdk.core.internal.processing.recommendation.b r6, io.mimi.sdk.core.internal.processing.recommendation.m r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithActiveGroupChangedTransition$run$1
            if (r0 == 0) goto L13
            r0 = r8
            io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithActiveGroupChangedTransition$run$1 r0 = (io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithActiveGroupChangedTransition$run$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithActiveGroupChangedTransition$run$1 r0 = new io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithActiveGroupChangedTransition$run$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.f.b(r8)
            goto L6f
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$0
            io.mimi.sdk.core.internal.processing.recommendation.a r6 = (io.mimi.sdk.core.internal.processing.recommendation.a) r6
            kotlin.f.b(r8)
            goto L5e
        L3a:
            kotlin.f.b(r8)
            io.mimi.sdk.core.internal.processing.recommendation.a r6 = r6.f31465a
            com.th3rdwave.safeareacontext.g r7 = r7.f31519a
            boolean r7 = r7 instanceof io.mimi.sdk.core.internal.processing.recommendation.detection.C1836d
            r8 = 3
            r2 = 0
            io.mimi.sdk.core.internal.processing.recommendation.a r6 = io.mimi.sdk.core.internal.processing.recommendation.a.b(r6, r2, r7, r8)
            boolean r7 = r6.a()
            io.mimi.sdk.core.internal.processing.recommendation.k r8 = r5.f31526a
            if (r7 == 0) goto L64
            io.mimi.sdk.core.internal.processing.recommendation.f r7 = io.mimi.sdk.core.internal.processing.recommendation.f.c
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r8.d(r7, r0)
            if (r7 != r1) goto L5e
            goto L6e
        L5e:
            io.mimi.sdk.core.internal.processing.recommendation.b r7 = new io.mimi.sdk.core.internal.processing.recommendation.b
            r7.<init>(r6)
            return r7
        L64:
            r0.label = r3
            io.mimi.sdk.core.internal.processing.recommendation.g r6 = io.mimi.sdk.core.internal.processing.recommendation.g.f31503a
            java.lang.Object r6 = r8.d(r6, r0)
            if (r6 != r1) goto L6f
        L6e:
            return r1
        L6f:
            io.mimi.sdk.core.internal.processing.recommendation.d r6 = io.mimi.sdk.core.internal.processing.recommendation.d.f31468a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.core.internal.processing.recommendation.transition.a.a(io.mimi.sdk.core.internal.processing.recommendation.b, io.mimi.sdk.core.internal.processing.recommendation.m, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
