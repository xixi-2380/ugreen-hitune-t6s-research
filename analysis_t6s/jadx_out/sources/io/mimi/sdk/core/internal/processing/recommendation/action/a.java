package io.mimi.sdk.core.internal.processing.recommendation.action;

import io.mimi.sdk.processing.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f31462a;

    public a(o oVar) {
        this.f31462a = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (io.mimi.sdk.core.internal.processing.recommendation.action.e.a(r7, "media", r0) == r1) goto L30;
     */
    @Override // io.mimi.sdk.core.internal.processing.recommendation.action.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof io.mimi.sdk.core.internal.processing.recommendation.action.ApplyDeactivatedProcessingValuesAction$invoke$1
            if (r0 == 0) goto L13
            r0 = r7
            io.mimi.sdk.core.internal.processing.recommendation.action.ApplyDeactivatedProcessingValuesAction$invoke$1 r0 = (io.mimi.sdk.core.internal.processing.recommendation.action.ApplyDeactivatedProcessingValuesAction$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.mimi.sdk.core.internal.processing.recommendation.action.ApplyDeactivatedProcessingValuesAction$invoke$1 r0 = new io.mimi.sdk.core.internal.processing.recommendation.action.ApplyDeactivatedProcessingValuesAction$invoke$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlin.m r3 = kotlin.m.f33901a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L37
            r0 = 3
            if (r2 != r0) goto L2f
            kotlin.f.b(r7)
            return r3
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L37:
            java.lang.Object r0 = r0.L$0
            io.mimi.sdk.core.internal.processing.recommendation.action.a r0 = (io.mimi.sdk.core.internal.processing.recommendation.action.a) r0
            kotlin.f.b(r7)
            goto L7a
        L3f:
            java.lang.Object r2 = r0.L$0
            io.mimi.sdk.core.internal.processing.recommendation.action.a r2 = (io.mimi.sdk.core.internal.processing.recommendation.action.a) r2
            kotlin.f.b(r7)
            goto L62
        L47:
            kotlin.f.b(r7)
            io.mimi.sdk.processing.o r7 = r6.f31462a
            h3.c r7 = r7.f31688a
            java.lang.Object r7 = r7.f30783b
            ib.a r7 = (p118ib.a) r7
            if (r7 == 0) goto L61
            r0.L$0 = r6
            r0.label = r5
            java.lang.String r2 = "media"
            java.lang.Object r7 = io.mimi.sdk.core.internal.processing.recommendation.action.e.a(r7, r2, r0)
            if (r7 != r1) goto L61
            goto L78
        L61:
            r2 = r6
        L62:
            io.mimi.sdk.processing.o r7 = r2.f31462a
            h3.c r7 = r7.f31688a
            java.lang.Object r7 = r7.c
            ib.a r7 = (p118ib.a) r7
            if (r7 == 0) goto L7b
            r0.L$0 = r2
            r0.label = r4
            java.lang.String r4 = "voiceCall"
            java.lang.Object r7 = io.mimi.sdk.core.internal.processing.recommendation.action.e.a(r7, r4, r0)
            if (r7 != r1) goto L79
        L78:
            return r1
        L79:
            r0 = r2
        L7a:
            r2 = r0
        L7b:
            io.mimi.sdk.processing.o r7 = r2.f31462a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.core.internal.processing.recommendation.action.a.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final String toString() {
        return p095h3.d.B(this);
    }
}
