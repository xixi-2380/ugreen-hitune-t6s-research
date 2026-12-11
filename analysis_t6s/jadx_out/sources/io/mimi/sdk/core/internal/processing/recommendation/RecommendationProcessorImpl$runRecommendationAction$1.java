package io.mimi.sdk.core.internal.processing.recommendation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.core.internal.processing.recommendation.RecommendationProcessorImpl", f = "RecommendationProcessor.kt", l = {97}, m = "runRecommendationAction")
final class RecommendationProcessorImpl$runRecommendationAction$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationProcessorImpl$runRecommendationAction$1(k kVar, Continuation<? super RecommendationProcessorImpl$runRecommendationAction$1> continuation) {
        super(continuation);
        this.this$0 = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        k kVar = this.this$0;
        y[] yVarArr = k.f31510g;
        return kVar.e(null, null, this);
    }
}
