package com.ugreen.device.device.ipc;

import com.jieli.lib.gif.GifError;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.device.device.ipc.ID500ProBleServerImpl", f = "ID500ProBleServer.kt", l = {GifError.ERR_D_DATA_TOO_BIG}, m = "request-JXpvp54")
final class ID500ProBleServerImpl$request$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ID500ProBleServerImpl$request$1(f fVar, Continuation<? super ID500ProBleServerImpl$request$1> continuation) {
        super(continuation);
        this.this$0 = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objD = this.this$0.d(null, 0L, null, this);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Result.m707boximpl(objD);
    }
}
