package io.mimi.sdk.testflow.activity;

import io.mimi.sdk.testflow.activity.usecase.n;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.activity.TestFlowViewModel$onInitializationComplete$1", f = "TestFlowViewModel.kt", l = {197, HttpStatusCodesKt.HTTP_NOT_AUTHORITATIVE}, m = "invokeSuspend")
final class TestFlowViewModel$onInitializationComplete$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ n $action;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestFlowViewModel$onInitializationComplete$1(n nVar, c cVar, Continuation<? super TestFlowViewModel$onInitializationComplete$1> continuation) {
        super(2, continuation);
        this.$action = nVar;
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new TestFlowViewModel$onInitializationComplete$1(this.$action, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        if (r5 == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (r1.s(r5, r4) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.f.b(r5)
            goto L53
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L18:
            kotlin.f.b(r5)
            goto L35
        L1c:
            kotlin.f.b(r5)
            io.mimi.sdk.testflow.activity.usecase.n r5 = r4.$action
            boolean r1 = r5 instanceof io.mimi.sdk.testflow.activity.usecase.k
            if (r1 == 0) goto L38
            io.mimi.sdk.testflow.activity.c r1 = r4.this$0
            io.mimi.sdk.testflow.activity.usecase.k r5 = (io.mimi.sdk.testflow.activity.usecase.k) r5
            io.mimi.sdk.core.model.tests.MimiTestConfiguration r5 = r5.f32061a
            r4.label = r3
            r3 = 0
            java.lang.Object r5 = io.mimi.sdk.testflow.activity.c.j(r1, r5, r3, r4)
            if (r5 != r0) goto L35
            goto L52
        L35:
            Cb.g r5 = (Cb.g) r5
            goto L46
        L38:
            boolean r1 = r5 instanceof io.mimi.sdk.testflow.activity.usecase.m
            if (r1 == 0) goto L56
            Cb.f r1 = new Cb.f
            io.mimi.sdk.testflow.activity.usecase.m r5 = (io.mimi.sdk.testflow.activity.usecase.m) r5
            java.util.ArrayList r5 = r5.f32063a
            r1.<init>(r5)
            r5 = r1
        L46:
            io.mimi.sdk.testflow.activity.c r1 = r4.this$0
            kotlinx.coroutines.channels.f r1 = r1.j
            r4.label = r2
            java.lang.Object r5 = r1.s(r5, r4)
            if (r5 != r0) goto L53
        L52:
            return r0
        L53:
            kotlin.m r5 = kotlin.m.f33901a
            return r5
        L56:
            io.mimi.sdk.testflow.activity.usecase.l r0 = io.mimi.sdk.testflow.activity.usecase.l.f32062a
            boolean r5 = kotlin.jvm.internal.h.b(r5, r0)
            if (r5 == 0) goto L66
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "NoSupportedTestTypes is handled by TestFlowInitializationViewModel and should not reach the activity VM"
            r5.<init>(r0)
            throw r5
        L66:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.testflow.activity.TestFlowViewModel$onInitializationComplete$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((TestFlowViewModel$onInitializationComplete$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
