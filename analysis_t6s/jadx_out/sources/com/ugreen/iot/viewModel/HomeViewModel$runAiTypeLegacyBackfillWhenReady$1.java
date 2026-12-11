package com.ugreen.iot.viewModel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.iot.viewModel.HomeViewModel", f = "HomeViewModel.kt", l = {699, 715, 719}, m = "runAiTypeLegacyBackfillWhenReady")
final class HomeViewModel$runAiTypeLegacyBackfillWhenReady$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ T this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$runAiTypeLegacyBackfillWhenReady$1(T t3, Continuation<? super HomeViewModel$runAiTypeLegacyBackfillWhenReady$1> continuation) {
        super(continuation);
        this.this$0 = t3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return T.l(this.this$0, null, null, this);
    }
}
