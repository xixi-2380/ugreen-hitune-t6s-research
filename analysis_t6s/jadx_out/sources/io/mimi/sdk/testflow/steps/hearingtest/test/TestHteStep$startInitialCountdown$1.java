package io.mimi.sdk.testflow.steps.hearingtest.test;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.steps.hearingtest.test.TestHteStep$startInitialCountdown$1", f = "TestHteStep.kt", l = {305}, m = "invokeSuspend")
final class TestHteStep$startInitialCountdown$1 extends SuspendLambda implements Function2 {
    int I$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestHteStep$startInitialCountdown$1(c cVar, Continuation<? super TestHteStep$startInitialCountdown$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new TestHteStep$startInitialCountdown$1(this.this$0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0048  */
    /* JADX WARN: Code duplicated, block: B:20:0x005b A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0059 -> B:21:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            java.lang.String r2 = "practiceTestBinding"
            r3 = 1
            java.lang.String r4 = "contentSection"
            r5 = 0
            if (r1 == 0) goto L1c
            if (r1 != r3) goto L14
            int r1 = r8.I$0
            kotlin.f.b(r9)
            goto L5c
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1c:
            kotlin.f.b(r9)
            io.mimi.sdk.testflow.steps.hearingtest.test.c r9 = r8.this$0
            io.mimi.sdk.testflow.steps.hearingtest.test.TestContentSection r9 = r9.V
            if (r9 == 0) goto Lb9
            Eb.c r9 = r9.f32316d
            if (r9 == 0) goto Lb5
            android.view.View r9 = r9.c
            android.widget.Button r9 = (android.widget.Button) r9
            r1 = 0
            r9.setEnabled(r1)
            r9 = 3
            r1 = r9
        L33:
            if (r1 <= 0) goto L67
            io.mimi.sdk.testflow.steps.hearingtest.test.c r9 = r8.this$0
            io.mimi.sdk.testflow.steps.hearingtest.test.TestContentSection r9 = r9.V
            if (r9 == 0) goto L63
            java.lang.String r6 = java.lang.String.valueOf(r1)
            java.lang.String r7 = "text"
            kotlin.jvm.internal.h.g(r6, r7)
            Eb.c r9 = r9.f32316d
            if (r9 == 0) goto L5f
            android.view.View r9 = r9.c
            android.widget.Button r9 = (android.widget.Button) r9
            r9.setText(r6)
            r8.I$0 = r1
            r8.label = r3
            r6 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r9 = kotlinx.coroutines.D.m(r6, r8)
            if (r9 != r0) goto L5c
            return r0
        L5c:
            int r1 = r1 + (-1)
            goto L33
        L5f:
            kotlin.jvm.internal.h.n(r2)
            throw r5
        L63:
            kotlin.jvm.internal.h.n(r4)
            throw r5
        L67:
            io.mimi.sdk.testflow.steps.hearingtest.test.c r9 = r8.this$0
            io.mimi.sdk.testflow.steps.hearingtest.test.TestContentSection r0 = r9.V
            if (r0 == 0) goto Lb1
            android.app.Activity r9 = r9.c()
            r1 = 2131952437(0x7f130335, float:1.9541317E38)
            java.lang.String r9 = r9.getString(r1)
            java.lang.String r1 = "getContext().getString(R…_flow_test_button_normal)"
            kotlin.jvm.internal.h.f(r9, r1)
            Eb.c r0 = r0.f32316d
            if (r0 == 0) goto Lad
            android.view.View r0 = r0.c
            android.widget.Button r0 = (android.widget.Button) r0
            r0.setText(r9)
            io.mimi.sdk.testflow.steps.hearingtest.test.c r9 = r8.this$0
            io.mimi.sdk.testflow.steps.hearingtest.test.TestContentSection r9 = r9.V
            if (r9 == 0) goto La9
            Eb.c r9 = r9.f32316d
            if (r9 == 0) goto La5
            android.view.View r9 = r9.c
            android.widget.Button r9 = (android.widget.Button) r9
            r9.setEnabled(r3)
            io.mimi.sdk.testflow.steps.hearingtest.test.c r9 = r8.this$0
            r9.f32334Y = r5
            io.mimi.sdk.testflow.steps.hearingtest.HteStepState r0 = io.mimi.sdk.testflow.steps.hearingtest.HteStepState.BUTTON_RELEASED
            r9.C(r0)
            kotlin.m r9 = kotlin.m.f33901a
            return r9
        La5:
            kotlin.jvm.internal.h.n(r2)
            throw r5
        La9:
            kotlin.jvm.internal.h.n(r4)
            throw r5
        Lad:
            kotlin.jvm.internal.h.n(r2)
            throw r5
        Lb1:
            kotlin.jvm.internal.h.n(r4)
            throw r5
        Lb5:
            kotlin.jvm.internal.h.n(r2)
            throw r5
        Lb9:
            kotlin.jvm.internal.h.n(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.testflow.steps.hearingtest.test.TestHteStep$startInitialCountdown$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((TestHteStep$startInitialCountdown$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
