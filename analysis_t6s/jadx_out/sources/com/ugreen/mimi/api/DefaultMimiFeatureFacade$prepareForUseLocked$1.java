package com.ugreen.mimi.api;

import com.aliyun.alink.linksdk.tmp.utils.ErrorCode;
import com.jieli.jl_rcsp.constant.Command;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.mimi.api.DefaultMimiFeatureFacade", f = "MimiFeatureFacade.kt", l = {167, 196, Command.CMD_GET_EXTERNAL_FLASH_MSG, 225, 235, 243, 259, 301, ErrorCode.ERROR_CODE_ONLINEFAIL}, m = "prepareForUseLocked-0E7RQCE")
final class DefaultMimiFeatureFacade$prepareForUseLocked$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultMimiFeatureFacade$prepareForUseLocked$1(d dVar, Continuation<? super DefaultMimiFeatureFacade$prepareForUseLocked$1> continuation) {
        super(continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objL = this.this$0.l(null, null, this);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Result.m707boximpl(objL);
    }
}
