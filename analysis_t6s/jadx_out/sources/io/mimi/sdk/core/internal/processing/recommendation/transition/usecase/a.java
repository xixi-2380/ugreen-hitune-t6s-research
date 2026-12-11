package io.mimi.sdk.core.internal.processing.recommendation.transition.usecase;

import io.mimi.sdk.core.internal.processing.recommendation.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f31535a;

    public a(k kVar) {
        this.f31535a = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        if (r2.d(r10, r0) == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0098, code lost:
    
        if (r2.d(io.mimi.sdk.core.internal.processing.recommendation.g.f31503a, r0) == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.mimi.sdk.core.internal.processing.recommendation.c r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof io.mimi.sdk.core.internal.processing.recommendation.transition.usecase.StartTransitionUseCaseImpl$invoke$1
            if (r0 == 0) goto L13
            r0 = r10
            io.mimi.sdk.core.internal.processing.recommendation.transition.usecase.StartTransitionUseCaseImpl$invoke$1 r0 = (io.mimi.sdk.core.internal.processing.recommendation.transition.usecase.StartTransitionUseCaseImpl$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.mimi.sdk.core.internal.processing.recommendation.transition.usecase.StartTransitionUseCaseImpl$invoke$1 r0 = new io.mimi.sdk.core.internal.processing.recommendation.transition.usecase.StartTransitionUseCaseImpl$invoke$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            kotlin.f.b(r10)
            goto L9b
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            java.lang.Object r9 = r0.L$0
            io.mimi.sdk.core.internal.processing.recommendation.a r9 = (io.mimi.sdk.core.internal.processing.recommendation.a) r9
            kotlin.f.b(r10)
            goto L8a
        L3b:
            kotlin.f.b(r10)
            fc.b r10 = r9.f31466a
            com.th3rdwave.safeareacontext.g r2 = r9.c
            e3.a r5 = r9.f31467b
            io.mimi.sdk.core.internal.processing.recommendation.detection.D r6 = io.mimi.sdk.core.internal.processing.recommendation.detection.D.f31473d
            boolean r6 = kotlin.jvm.internal.h.b(r10, r6)
            if (r6 == 0) goto L4d
            goto L5b
        L4d:
            if (r10 == 0) goto L9d
            if (r5 == 0) goto L9d
            io.mimi.sdk.core.internal.processing.recommendation.detection.v r6 = io.mimi.sdk.core.internal.processing.recommendation.detection.v.f31497b
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L9d
            if (r2 == 0) goto L9d
        L5b:
            io.mimi.sdk.core.internal.processing.recommendation.a r9 = new io.mimi.sdk.core.internal.processing.recommendation.a
            boolean r6 = r10 instanceof io.mimi.sdk.core.internal.processing.recommendation.detection.E
            boolean r10 = r10 instanceof io.mimi.sdk.core.internal.processing.recommendation.detection.D
            r7 = 0
            if (r10 != 0) goto L6a
            boolean r5 = r5 instanceof io.mimi.sdk.core.internal.processing.recommendation.detection.u
            if (r5 == 0) goto L6a
            r5 = r4
            goto L6b
        L6a:
            r5 = r7
        L6b:
            if (r10 != 0) goto L72
            boolean r10 = r2 instanceof io.mimi.sdk.core.internal.processing.recommendation.detection.C1836d
            if (r10 == 0) goto L72
            r7 = r4
        L72:
            r9.<init>(r6, r5, r7)
            boolean r10 = r9.a()
            io.mimi.sdk.core.internal.processing.recommendation.k r2 = r8.f31535a
            if (r10 == 0) goto L90
            io.mimi.sdk.core.internal.processing.recommendation.f r10 = io.mimi.sdk.core.internal.processing.recommendation.f.c
            r0.L$0 = r9
            r0.label = r4
            java.lang.Object r10 = r2.d(r10, r0)
            if (r10 != r1) goto L8a
            goto L9a
        L8a:
            io.mimi.sdk.core.internal.processing.recommendation.b r10 = new io.mimi.sdk.core.internal.processing.recommendation.b
            r10.<init>(r9)
            return r10
        L90:
            r0.label = r3
            io.mimi.sdk.core.internal.processing.recommendation.g r9 = io.mimi.sdk.core.internal.processing.recommendation.g.f31503a
            java.lang.Object r9 = r2.d(r9, r0)
            if (r9 != r1) goto L9b
        L9a:
            return r1
        L9b:
            io.mimi.sdk.core.internal.processing.recommendation.d r9 = io.mimi.sdk.core.internal.processing.recommendation.d.f31468a
        L9d:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.core.internal.processing.recommendation.transition.usecase.a.a(io.mimi.sdk.core.internal.processing.recommendation.c, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
