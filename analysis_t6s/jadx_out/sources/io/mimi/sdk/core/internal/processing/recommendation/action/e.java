package io.mimi.sdk.core.internal.processing.recommendation.action;

import io.mimi.sdk.core.internal.processing.recommendation.r;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007f, code lost:
    
        if (io.mimi.sdk.core.internal.processing.recommendation.r.a(r7, r8, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(p118ib.a r6, java.lang.String r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendDeactivated$1
            if (r0 == 0) goto L13
            r0 = r8
            io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendDeactivated$1 r0 = (io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendDeactivated$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendDeactivated$1 r0 = new io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendDeactivated$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L40
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            kotlin.f.b(r8)
            goto L82
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.L$0
            ib.a r6 = (p118ib.a) r6
            kotlin.f.b(r8)
            goto L68
        L40:
            kotlin.f.b(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "Unable to disable "
            r8.<init>(r2)
            r8.append(r7)
            java.lang.String r2 = " processing"
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendDeactivated$2 r2 = new io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendDeactivated$2
            r2.<init>(r6, r5)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = io.mimi.sdk.core.internal.processing.recommendation.r.a(r8, r2, r0)
            if (r8 != r1) goto L68
            goto L81
        L68:
            java.lang.String r8 = "Unable to reset "
            java.lang.String r2 = " preset"
            java.lang.String r7 = androidx.compose.foundation.text.o.C(r8, r7, r2)
            io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendDeactivated$3 r8 = new io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendDeactivated$3
            r8.<init>(r6, r5)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = io.mimi.sdk.core.internal.processing.recommendation.r.a(r7, r8, r0)
            if (r6 != r1) goto L82
        L81:
            return r1
        L82:
            kotlin.m r6 = kotlin.m.f33901a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.core.internal.processing.recommendation.action.e.a(ib.a, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Object b(p118ib.a aVar, String str, Continuation continuation) {
        Object objA = r.a("Unable to load and apply user preset for ".concat(str), new RecommendationsKt$recommendReload$2(aVar, null), (ContinuationImpl) continuation);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a3, code lost:
    
        if (io.mimi.sdk.core.internal.processing.recommendation.r.a(r8, r10, r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(p118ib.a r8, java.lang.String r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            boolean r0 = r10 instanceof io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendUserDefaults$1
            if (r0 == 0) goto L13
            r0 = r10
            io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendUserDefaults$1 r0 = (io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendUserDefaults$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendUserDefaults$1 r0 = new io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendUserDefaults$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L50
            if (r2 == r5) goto L43
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.f.b(r10)
            goto La6
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            java.lang.Object r8 = r0.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r0.L$0
            ib.a r9 = (p118ib.a) r9
            kotlin.f.b(r10)
            goto L8e
        L43:
            java.lang.Object r8 = r0.L$1
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r0.L$0
            ib.a r8 = (p118ib.a) r8
            kotlin.f.b(r10)
            goto L73
        L50:
            kotlin.f.b(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r2 = "Unable to load and apply user preset for "
            r10.<init>(r2)
            r10.append(r9)
            java.lang.String r10 = r10.toString()
            io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendUserDefaults$2 r2 = new io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendUserDefaults$2
            r2.<init>(r8, r6)
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r5
            java.lang.Object r10 = io.mimi.sdk.core.internal.processing.recommendation.r.a(r10, r2, r0)
            if (r10 != r1) goto L73
            goto La5
        L73:
            java.lang.String r10 = "Unable to enable processing for "
            java.lang.String r10 = D0.c.k(r10, r9)
            io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendUserDefaults$3 r2 = new io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendUserDefaults$3
            r2.<init>(r8, r6)
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r4
            java.lang.Object r10 = io.mimi.sdk.core.internal.processing.recommendation.r.a(r10, r2, r0)
            if (r10 != r1) goto L8b
            goto La5
        L8b:
            r7 = r9
            r9 = r8
            r8 = r7
        L8e:
            java.lang.String r10 = "Unable to set default intensity for "
            java.lang.String r8 = D0.c.k(r10, r8)
            io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendUserDefaults$4 r10 = new io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendUserDefaults$4
            r10.<init>(r9, r6)
            r0.L$0 = r6
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r8 = io.mimi.sdk.core.internal.processing.recommendation.r.a(r8, r10, r0)
            if (r8 != r1) goto La6
        La5:
            return r1
        La6:
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.core.internal.processing.recommendation.action.e.c(ib.a, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
