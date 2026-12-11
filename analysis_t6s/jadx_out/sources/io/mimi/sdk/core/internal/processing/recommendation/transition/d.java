package io.mimi.sdk.core.internal.processing.recommendation.transition;

import io.mimi.sdk.core.internal.processing.recommendation.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f31529a;

    public d(k kVar) {
        this.f31529a = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (r10.d(r9, r0) == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
    
        if (r10.d(io.mimi.sdk.core.internal.processing.recommendation.g.f31503a, r0) == r1) goto L33;
     */
    @Override // io.mimi.sdk.core.internal.processing.recommendation.transition.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.mimi.sdk.core.internal.processing.recommendation.b r8, io.mimi.sdk.core.internal.processing.recommendation.p r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithUserYearOfBirthChangedTransition$run$1
            if (r0 == 0) goto L13
            r0 = r10
            io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithUserYearOfBirthChangedTransition$run$1 r0 = (io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithUserYearOfBirthChangedTransition$run$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithUserYearOfBirthChangedTransition$run$1 r0 = new io.mimi.sdk.core.internal.processing.recommendation.transition.AvailableWithUserYearOfBirthChangedTransition$run$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.f.b(r10)
            goto L89
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            java.lang.Object r8 = r0.L$0
            io.mimi.sdk.core.internal.processing.recommendation.a r8 = (io.mimi.sdk.core.internal.processing.recommendation.a) r8
            kotlin.f.b(r10)
            goto L78
        L3a:
            kotlin.f.b(r10)
            io.mimi.sdk.core.internal.processing.recommendation.a r8 = r8.f31465a
            fc.b r10 = r9.f31522a
            boolean r2 = r10 instanceof io.mimi.sdk.core.internal.processing.recommendation.detection.E
            io.mimi.sdk.core.internal.processing.recommendation.detection.D r5 = io.mimi.sdk.core.internal.processing.recommendation.detection.D.f31473d
            boolean r10 = r10.equals(r5)
            r6 = 0
            if (r10 == 0) goto L4e
            r10 = r6
            goto L50
        L4e:
            boolean r10 = r8.f31461b
        L50:
            fc.b r9 = r9.f31522a
            boolean r9 = r9.equals(r5)
            if (r9 == 0) goto L59
            goto L5b
        L59:
            boolean r6 = r8.c
        L5b:
            r8.getClass()
            io.mimi.sdk.core.internal.processing.recommendation.a r8 = new io.mimi.sdk.core.internal.processing.recommendation.a
            r8.<init>(r2, r10, r6)
            boolean r9 = r8.a()
            io.mimi.sdk.core.internal.processing.recommendation.k r10 = r7.f31529a
            if (r9 == 0) goto L7e
            io.mimi.sdk.core.internal.processing.recommendation.f r9 = io.mimi.sdk.core.internal.processing.recommendation.f.c
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = r10.d(r9, r0)
            if (r9 != r1) goto L78
            goto L88
        L78:
            io.mimi.sdk.core.internal.processing.recommendation.b r9 = new io.mimi.sdk.core.internal.processing.recommendation.b
            r9.<init>(r8)
            return r9
        L7e:
            r0.label = r3
            io.mimi.sdk.core.internal.processing.recommendation.g r8 = io.mimi.sdk.core.internal.processing.recommendation.g.f31503a
            java.lang.Object r8 = r10.d(r8, r0)
            if (r8 != r1) goto L89
        L88:
            return r1
        L89:
            io.mimi.sdk.core.internal.processing.recommendation.d r8 = io.mimi.sdk.core.internal.processing.recommendation.d.f31468a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.core.internal.processing.recommendation.transition.d.a(io.mimi.sdk.core.internal.processing.recommendation.b, io.mimi.sdk.core.internal.processing.recommendation.p, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
