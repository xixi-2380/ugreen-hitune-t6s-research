package io.mimi.sdk.core.internal.processing.recommendation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.processing.recommendation.RecommendationProcessorImpl$initializeRecommendationProcessor$1", f = "RecommendationProcessor.kt", l = {47, 115, 50}, m = "invokeSuspend")
final class RecommendationProcessorImpl$initializeRecommendationProcessor$1 extends SuspendLambda implements Function2 {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationProcessorImpl$initializeRecommendationProcessor$1(k kVar, Continuation<? super RecommendationProcessorImpl$initializeRecommendationProcessor$1> continuation) {
        super(2, continuation);
        this.this$0 = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new RecommendationProcessorImpl$initializeRecommendationProcessor$1(this.this$0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0060 A[PHI: r1 r10
  0x0060: PHI (r1v7 kotlinx.coroutines.channels.b) = (r1v9 kotlinx.coroutines.channels.b), (r1v14 kotlinx.coroutines.channels.b) binds: [B:18:0x005d, B:15:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0060: PHI (r10v6 java.lang.Object) = (r10v12 java.lang.Object), (r10v0 java.lang.Object) binds: [B:18:0x005d, B:15:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0097 -> B:30:0x0099). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L44
            if (r1 == r4) goto L3c
            if (r1 == r3) goto L28
            if (r1 != r2) goto L20
            java.lang.Object r1 = r9.L$1
            kotlinx.coroutines.sync.a r1 = (kotlinx.coroutines.sync.a) r1
            java.lang.Object r6 = r9.L$0
            kotlinx.coroutines.channels.b r6 = (kotlinx.coroutines.channels.b) r6
            kotlin.f.b(r10)     // Catch: java.lang.Throwable -> L1d
            goto L99
        L1d:
            r10 = move-exception
            goto La2
        L20:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L28:
            java.lang.Object r1 = r9.L$3
            io.mimi.sdk.core.internal.processing.recommendation.k r1 = (io.mimi.sdk.core.internal.processing.recommendation.k) r1
            java.lang.Object r6 = r9.L$2
            kotlinx.coroutines.sync.a r6 = (kotlinx.coroutines.sync.a) r6
            java.lang.Object r7 = r9.L$1
            io.mimi.sdk.core.internal.processing.recommendation.h r7 = (io.mimi.sdk.core.internal.processing.recommendation.h) r7
            java.lang.Object r8 = r9.L$0
            kotlinx.coroutines.channels.b r8 = (kotlinx.coroutines.channels.b) r8
            kotlin.f.b(r10)
            goto L86
        L3c:
            java.lang.Object r1 = r9.L$0
            kotlinx.coroutines.channels.b r1 = (kotlinx.coroutines.channels.b) r1
            kotlin.f.b(r10)
            goto L60
        L44:
            kotlin.f.b(r10)
            io.mimi.sdk.core.internal.processing.recommendation.k r10 = r9.this$0
            kotlinx.coroutines.channels.c r10 = r10.f31514e
            r10.getClass()
            kotlinx.coroutines.channels.b r1 = new kotlinx.coroutines.channels.b
            r1.<init>(r10)
        L53:
            r9.L$0 = r1
            r9.L$1 = r5
            r9.label = r4
            java.lang.Object r10 = r1.a(r9)
            if (r10 != r0) goto L60
            goto L96
        L60:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto La8
            java.lang.Object r10 = r1.c()
            r7 = r10
            io.mimi.sdk.core.internal.processing.recommendation.h r7 = (io.mimi.sdk.core.internal.processing.recommendation.h) r7
            io.mimi.sdk.core.internal.processing.recommendation.k r10 = r9.this$0
            kotlinx.coroutines.sync.d r6 = r10.f31513d
            r9.L$0 = r1
            r9.L$1 = r7
            r9.L$2 = r6
            r9.L$3 = r10
            r9.label = r3
            java.lang.Object r8 = r6.c(r9)
            if (r8 != r0) goto L84
            goto L96
        L84:
            r8 = r1
            r1 = r10
        L86:
            r9.L$0 = r8     // Catch: java.lang.Throwable -> La0
            r9.L$1 = r6     // Catch: java.lang.Throwable -> La0
            r9.L$2 = r5     // Catch: java.lang.Throwable -> La0
            r9.L$3 = r5     // Catch: java.lang.Throwable -> La0
            r9.label = r2     // Catch: java.lang.Throwable -> La0
            java.lang.Object r10 = io.mimi.sdk.core.internal.processing.recommendation.k.a(r1, r7, r9)     // Catch: java.lang.Throwable -> La0
            if (r10 != r0) goto L97
        L96:
            return r0
        L97:
            r1 = r6
            r6 = r8
        L99:
            kotlinx.coroutines.sync.d r1 = (kotlinx.coroutines.sync.d) r1
            r1.e(r5)
            r1 = r6
            goto L53
        La0:
            r10 = move-exception
            r1 = r6
        La2:
            kotlinx.coroutines.sync.d r1 = (kotlinx.coroutines.sync.d) r1
            r1.e(r5)
            throw r10
        La8:
            kotlin.m r10 = kotlin.m.f33901a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.core.internal.processing.recommendation.RecommendationProcessorImpl$initializeRecommendationProcessor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((RecommendationProcessorImpl$initializeRecommendationProcessor$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
