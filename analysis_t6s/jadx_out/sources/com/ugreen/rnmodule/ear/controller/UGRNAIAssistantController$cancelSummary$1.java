package com.ugreen.rnmodule.ear.controller;

import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNAIAssistantController", f = "UGRNAIAssistantController.kt", l = {OptionNumberRegistry.RESERVED_4}, m = "cancelSummary-0E7RQCE")
final class UGRNAIAssistantController$cancelSummary$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ r this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAIAssistantController$cancelSummary$1(r rVar, Continuation<? super UGRNAIAssistantController$cancelSummary$1> continuation) {
        super(continuation);
        this.this$0 = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objA = this.this$0.a(null, null, this);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Result.m707boximpl(objA);
    }
}
