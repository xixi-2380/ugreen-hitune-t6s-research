package com.ugreen.rnmodule.ear.controller;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNAIAssistantController", f = "UGRNAIAssistantController.kt", l = {152}, m = "cancelTranscribe-IoAF18A")
final class UGRNAIAssistantController$cancelTranscribe$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ r this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAIAssistantController$cancelTranscribe$1(r rVar, Continuation<? super UGRNAIAssistantController$cancelTranscribe$1> continuation) {
        super(continuation);
        this.this$0 = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UGRNAIAssistantController$cancelTranscribe$1 uGRNAIAssistantController$cancelTranscribe$1;
        Object objB;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        r rVar = this.this$0;
        rVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            uGRNAIAssistantController$cancelTranscribe$1 = this;
        } else {
            uGRNAIAssistantController$cancelTranscribe$1 = new UGRNAIAssistantController$cancelTranscribe$1(rVar, this);
        }
        Object obj2 = uGRNAIAssistantController$cancelTranscribe$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = uGRNAIAssistantController$cancelTranscribe$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            com.ugreen.rnmodule.ear.ai.isolate.n nVar = rVar.f29565a;
            uGRNAIAssistantController$cancelTranscribe$1.label = 1;
            objB = nVar.b(uGRNAIAssistantController$cancelTranscribe$1);
            if (objB == coroutineSingletons) {
                objB = coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj2);
            objB = ((Result) obj2).getValue();
        }
        return objB == coroutineSingletons ? objB : Result.m707boximpl(objB);
    }
}
