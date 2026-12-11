package io.mimi.sdk.testflow.activity;

import com.jieli.jl_rcsp.constant.Command;
import io.mimi.sdk.core.model.tests.MimiTestConfiguration;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.activity.TestFlowViewModel$startUserSelectedTestFlow$1", f = "TestFlowViewModel.kt", l = {Command.CMD_RECEIVE_SPEECH_CANCEL, 211}, m = "invokeSuspend")
final class TestFlowViewModel$startUserSelectedTestFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MimiTestConfiguration $testConfiguration;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestFlowViewModel$startUserSelectedTestFlow$1(c cVar, MimiTestConfiguration mimiTestConfiguration, Continuation<? super TestFlowViewModel$startUserSelectedTestFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$testConfiguration = mimiTestConfiguration;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new TestFlowViewModel$startUserSelectedTestFlow$1(this.this$0, this.$testConfiguration, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r1.s((Cb.e) r5, r4) == r0) goto L15;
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
            goto L3b
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L18:
            kotlin.f.b(r5)
            goto L2c
        L1c:
            kotlin.f.b(r5)
            io.mimi.sdk.testflow.activity.c r5 = r4.this$0
            io.mimi.sdk.core.model.tests.MimiTestConfiguration r1 = r4.$testConfiguration
            r4.label = r3
            java.lang.Object r5 = io.mimi.sdk.testflow.activity.c.j(r5, r1, r3, r4)
            if (r5 != r0) goto L2c
            goto L3a
        L2c:
            Cb.e r5 = (Cb.e) r5
            io.mimi.sdk.testflow.activity.c r1 = r4.this$0
            kotlinx.coroutines.channels.f r1 = r1.j
            r4.label = r2
            java.lang.Object r5 = r1.s(r5, r4)
            if (r5 != r0) goto L3b
        L3a:
            return r0
        L3b:
            kotlin.m r5 = kotlin.m.f33901a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.testflow.activity.TestFlowViewModel$startUserSelectedTestFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((TestFlowViewModel$startUserSelectedTestFlow$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
