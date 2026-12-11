package io.mimi.sdk.core.internal.processing.recommendation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.core.internal.processing.recommendation.RecommendationStateMachineImpl", f = "ProcessingRecommendationStateMachine.kt", l = {56}, m = "processTrigger")
final class RecommendationStateMachineImpl$processTrigger$3 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationStateMachineImpl$processTrigger$3(l lVar, Continuation<? super RecommendationStateMachineImpl$processTrigger$3> continuation) {
        super(continuation);
        this.this$0 = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        l lVar = this.this$0;
        y[] yVarArr = l.f31516d;
        return lVar.a(null, null, this);
    }
}
