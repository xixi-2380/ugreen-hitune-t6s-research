package io.mimi.sdk.testflow.steps.hearingtest.practice;

import Wb.c;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.testflow.steps.hearingtest.practice.PracticeHteStep$updateUiForState$4", f = "PracticeHteStep.kt", l = {189, AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND}, m = "invokeSuspend")
final class PracticeHteStep$updateUiForState$4 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PracticeHteStep$updateUiForState$4(b bVar, Continuation<? super PracticeHteStep$updateUiForState$4> continuation) {
        super(1, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new PracticeHteStep$updateUiForState$4(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (kotlinx.coroutines.D.m(250, r6) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 0
            java.lang.String r3 = "contentSection"
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L1f
            if (r1 == r5) goto L1b
            if (r1 != r4) goto L13
            kotlin.f.b(r7)
            goto L4b
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1b:
            kotlin.f.b(r7)
            goto L31
        L1f:
            kotlin.f.b(r7)
            io.mimi.sdk.testflow.steps.hearingtest.practice.b r7 = r6.this$0
            io.mimi.sdk.testflow.steps.hearingtest.practice.PracticeContentSection r7 = r7.f32313R
            if (r7 == 0) goto L52
            r6.label = r5
            java.lang.Object r7 = r7.f(r6)
            if (r7 != r0) goto L31
            goto L4a
        L31:
            io.mimi.sdk.testflow.steps.hearingtest.practice.b r7 = r6.this$0
            io.mimi.sdk.testflow.steps.hearingtest.practice.PracticeContentSection r1 = r7.f32313R
            if (r1 == 0) goto L4e
            io.mimi.sdk.testflow.hte.c r7 = r7.f32288o
            float r7 = r7.i()
            r1.d(r7)
            r6.label = r4
            r1 = 250(0xfa, double:1.235E-321)
            java.lang.Object r7 = kotlinx.coroutines.D.m(r1, r6)
            if (r7 != r0) goto L4b
        L4a:
            return r0
        L4b:
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        L4e:
            kotlin.jvm.internal.h.n(r3)
            throw r2
        L52:
            kotlin.jvm.internal.h.n(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.testflow.steps.hearingtest.practice.PracticeHteStep$updateUiForState$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super m> continuation) {
        return ((PracticeHteStep$updateUiForState$4) create(continuation)).invokeSuspend(m.f33901a);
    }
}
