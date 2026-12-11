package io.mimi.sdk.testflow.hte;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.testflow.hte.HtApplicatorSequenceExecutor", f = "HtApplicatorSequenceExecutor.kt", l = {65}, m = "performHtEndSequence-gIAlu-s")
final class HtApplicatorSequenceExecutor$performHtEndSequence$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HtApplicatorSequenceExecutor$performHtEndSequence$1(h hVar, Continuation<? super HtApplicatorSequenceExecutor$performHtEndSequence$1> continuation) {
        super(continuation);
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objB = this.this$0.b(null, this);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Result.m707boximpl(objB);
    }
}
