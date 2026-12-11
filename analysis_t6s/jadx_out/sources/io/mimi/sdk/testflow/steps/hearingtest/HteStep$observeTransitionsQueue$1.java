package io.mimi.sdk.testflow.steps.hearingtest;

import Wb.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.testflow.steps.hearingtest.HteStep$observeTransitionsQueue$1", f = "HteStep.kt", l = {195, 196}, m = "invokeSuspend")
final class HteStep$observeTransitionsQueue$1 extends SuspendLambda implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HteStep$observeTransitionsQueue$1(b bVar, Continuation<? super HteStep$observeTransitionsQueue$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new HteStep$observeTransitionsQueue$1(this.this$0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033 A[PHI: r1
  0x0033: PHI (r1v3 kotlinx.coroutines.channels.b) = (r1v1 kotlinx.coroutines.channels.b), (r1v2 kotlinx.coroutines.channels.b), (r1v7 kotlinx.coroutines.channels.b) binds: [B:10:0x0024, B:17:0x005e, B:6:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x003e A[PHI: r1 r7
  0x003e: PHI (r1v2 kotlinx.coroutines.channels.b) = (r1v3 kotlinx.coroutines.channels.b), (r1v5 kotlinx.coroutines.channels.b) binds: [B:12:0x003b, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE]
  0x003e: PHI (r7v3 java.lang.Object) = (r7v12 java.lang.Object), (r7v0 java.lang.Object) binds: [B:12:0x003b, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005e -> B:11:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r1 = r6.L$0
            kotlinx.coroutines.channels.b r1 = (kotlinx.coroutines.channels.b) r1
            kotlin.f.b(r7)
            goto L33
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1c:
            java.lang.Object r1 = r6.L$0
            kotlinx.coroutines.channels.b r1 = (kotlinx.coroutines.channels.b) r1
            kotlin.f.b(r7)
            goto L3e
        L24:
            kotlin.f.b(r7)
            io.mimi.sdk.testflow.steps.hearingtest.b r7 = r6.this$0
            kotlinx.coroutines.channels.c r7 = r7.f32283F
            r7.getClass()
            kotlinx.coroutines.channels.b r1 = new kotlinx.coroutines.channels.b
            r1.<init>(r7)
        L33:
            r6.L$0 = r1
            r6.label = r3
            java.lang.Object r7 = r1.a(r6)
            if (r7 != r0) goto L3e
            goto L60
        L3e:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L61
            java.lang.Object r7 = r1.c()
            io.mimi.sdk.testflow.shared.p r7 = (io.mimi.sdk.testflow.shared.p) r7
            io.mimi.sdk.testflow.steps.hearingtest.b r4 = r6.this$0
            java.lang.Object r5 = r7.f32224a
            io.mimi.sdk.testflow.steps.hearingtest.HteStepState r5 = (io.mimi.sdk.testflow.steps.hearingtest.HteStepState) r5
            java.lang.Object r7 = r7.f32225b
            io.mimi.sdk.testflow.steps.hearingtest.HteStepState r7 = (io.mimi.sdk.testflow.steps.hearingtest.HteStepState) r7
            r6.L$0 = r1
            r6.label = r2
            java.lang.Object r7 = io.mimi.sdk.testflow.steps.hearingtest.b.p(r4, r5, r7, r6)
            if (r7 != r0) goto L33
        L60:
            return r0
        L61:
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.testflow.steps.hearingtest.HteStep$observeTransitionsQueue$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((HteStep$observeTransitionsQueue$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
