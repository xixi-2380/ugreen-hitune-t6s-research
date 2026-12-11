package com.ugreen.mimi.api;

import com.baidu.platform.comapi.UIMsg;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.mimi.api.DefaultMimiFeatureFacade", f = "MimiFeatureFacade.kt", l = {UIMsg.MsgDefine.MSG_USERINFO_SECURE}, m = "handleConfirmedProfileReset")
final class DefaultMimiFeatureFacade$handleConfirmedProfileReset$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultMimiFeatureFacade$handleConfirmedProfileReset$1(d dVar, Continuation<? super DefaultMimiFeatureFacade$handleConfirmedProfileReset$1> continuation) {
        super(continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return d.b(this.this$0, null, this);
    }
}
