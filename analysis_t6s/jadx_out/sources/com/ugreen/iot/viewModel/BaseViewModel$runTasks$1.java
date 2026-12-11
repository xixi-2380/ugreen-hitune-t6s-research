package com.ugreen.iot.viewModel;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.iot.viewModel.BaseViewModel", f = "BaseViewModel.kt", l = {44}, m = "runTasks-gIAlu-s")
final class BaseViewModel$runTasks$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C1620h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewModel$runTasks$1(C1620h c1620h, Continuation<? super BaseViewModel$runTasks$1> continuation) {
        super(continuation);
        this.this$0 = c1620h;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objK = this.this$0.k(null, this);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Result.m707boximpl(objK);
    }
}
