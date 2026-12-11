package com.ugreen.rnmodule.ear.ai.isolate;

import com.realsil.sdk.dfu.DfuException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.rnmodule.ear.ai.isolate.UnifiedAiAssistantController", f = "UnifiedAiAssistantController.kt", l = {DfuException.ERROR_REQUEST_MTU_NO_CALLBACK}, m = "cancelSummary-0E7RQCE")
final class UnifiedAiAssistantController$cancelSummary$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifiedAiAssistantController$cancelSummary$1(n nVar, Continuation<? super UnifiedAiAssistantController$cancelSummary$1> continuation) {
        super(continuation);
        this.this$0 = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objA = this.this$0.a(null, null, this);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Result.m707boximpl(objA);
    }
}
