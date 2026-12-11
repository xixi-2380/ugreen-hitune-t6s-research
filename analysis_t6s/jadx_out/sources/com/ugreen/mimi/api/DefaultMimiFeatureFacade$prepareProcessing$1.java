package com.ugreen.mimi.api;

import com.jieli.lib.gif.GifError;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.mimi.api.DefaultMimiFeatureFacade", f = "MimiFeatureFacade.kt", l = {717, 104, GifError.ERR_D_NOT_ENOUGH_MEM, UMErrorCode.E_UM_BE_FILE_OVERSIZE}, m = "prepareProcessing-BWLJW6A")
final class DefaultMimiFeatureFacade$prepareProcessing$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultMimiFeatureFacade$prepareProcessing$1(d dVar, Continuation<? super DefaultMimiFeatureFacade$prepareProcessing$1> continuation) {
        super(continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM = this.this$0.m(null, null, null, this);
        return objM == CoroutineSingletons.COROUTINE_SUSPENDED ? objM : Result.m707boximpl(objM);
    }
}
