package com.ugreen.aiaudio.vendor.joygem;

import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.aiaudio.vendor.joygem.JoyGemSdkRuntime", f = "JoyGemSdkRuntime.kt", l = {590, AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND, 194, 221, 232}, m = "authenticate")
final class JoyGemSdkRuntime$authenticate$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ w this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoyGemSdkRuntime$authenticate$1(w wVar, Continuation<? super JoyGemSdkRuntime$authenticate$1> continuation) {
        super(continuation);
        this.this$0 = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
