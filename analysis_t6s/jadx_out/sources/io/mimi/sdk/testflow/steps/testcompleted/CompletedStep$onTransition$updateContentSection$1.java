package io.mimi.sdk.testflow.steps.testcompleted;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.testflow.steps.testcompleted.CompletedStep", f = "CompletedStep.kt", l = {168}, m = "onTransition$updateContentSection")
final class CompletedStep$onTransition$updateContentSection$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public CompletedStep$onTransition$updateContentSection$1(Continuation<? super CompletedStep$onTransition$updateContentSection$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return c.r(null, 0, 0, null, null, this);
    }
}
