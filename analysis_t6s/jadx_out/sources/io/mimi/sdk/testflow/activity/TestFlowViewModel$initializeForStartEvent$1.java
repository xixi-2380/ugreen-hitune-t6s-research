package io.mimi.sdk.testflow.activity;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.testflow.activity.TestFlowViewModel", f = "TestFlowViewModel.kt", l = {220}, m = "initializeForStartEvent")
final class TestFlowViewModel$initializeForStartEvent$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestFlowViewModel$initializeForStartEvent$1(c cVar, Continuation<? super TestFlowViewModel$initializeForStartEvent$1> continuation) {
        super(continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return c.j(this.this$0, null, false, this);
    }
}
