package io.mimi.sdk.testflow.steps.testcompleted;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.testflow.steps.testcompleted.CompletedStep", f = "CompletedStep.kt", l = {258}, m = "submitHearingTest")
final class CompletedStep$submitHearingTest$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompletedStep$submitHearingTest$1(c cVar, Continuation<? super CompletedStep$submitHearingTest$1> continuation) {
        super(continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        c cVar = this.this$0;
        y[] yVarArr = c.f32479u;
        return cVar.t(null, this);
    }
}
