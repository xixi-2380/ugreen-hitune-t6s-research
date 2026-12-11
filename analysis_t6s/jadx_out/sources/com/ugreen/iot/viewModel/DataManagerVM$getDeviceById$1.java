package com.ugreen.iot.viewModel;

import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.iot.viewModel.DataManagerVM", f = "DataManagerVM.kt", l = {OptionNumberRegistry.RESERVED_3}, m = "getDeviceById")
final class DataManagerVM$getDeviceById$1 extends ContinuationImpl {
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C1630n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataManagerVM$getDeviceById$1(C1630n c1630n, Continuation<? super DataManagerVM$getDeviceById$1> continuation) {
        super(continuation);
        this.this$0 = c1630n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.o(0L, this);
    }
}
