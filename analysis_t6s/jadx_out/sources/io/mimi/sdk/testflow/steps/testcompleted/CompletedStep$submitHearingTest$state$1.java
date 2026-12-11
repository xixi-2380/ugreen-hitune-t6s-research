package io.mimi.sdk.testflow.steps.testcompleted;

import com.realsil.sdk.dfu.DfuException;
import io.mimi.sdk.core.model.tests.HearingTest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lio/mimi/sdk/testflow/steps/testcompleted/CompletedStep$TestCompletedState;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lio/mimi/sdk/testflow/steps/testcompleted/CompletedStep$TestCompletedState;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.steps.testcompleted.CompletedStep$submitHearingTest$state$1", f = "CompletedStep.kt", l = {DfuException.ERROR_REQUEST_MTU_NO_CALLBACK, 282}, m = "invokeSuspend")
final class CompletedStep$submitHearingTest$state$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ HearingTest $hearingTest;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompletedStep$submitHearingTest$state$1(c cVar, HearingTest hearingTest, Continuation<? super CompletedStep$submitHearingTest$state$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$hearingTest = hearingTest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new CompletedStep$submitHearingTest$state$1(this.this$0, this.$hearingTest, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        if (r7 == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.testflow.steps.testcompleted.CompletedStep$submitHearingTest$state$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super CompletedStep$TestCompletedState> continuation) {
        return ((CompletedStep$submitHearingTest$state$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
