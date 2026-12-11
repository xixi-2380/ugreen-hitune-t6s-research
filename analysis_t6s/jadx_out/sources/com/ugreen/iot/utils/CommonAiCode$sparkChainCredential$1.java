package com.ugreen.iot.utils;

import com.realsil.sdk.dfu.DfuException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.iot.utils.CommonAiCode", f = "CommonAiCode.kt", l = {DfuException.ERROR_DFU_ALREADY_BE_LATEST_VERSION, 300}, m = "sparkChainCredential")
final class CommonAiCode$sparkChainCredential$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAiCode$sparkChainCredential$1(o oVar, Continuation<? super CommonAiCode$sparkChainCredential$1> continuation) {
        super(continuation);
        this.this$0 = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        o oVar = this.this$0;
        o oVar2 = o.f29090a;
        return oVar.h(null, this);
    }
}
