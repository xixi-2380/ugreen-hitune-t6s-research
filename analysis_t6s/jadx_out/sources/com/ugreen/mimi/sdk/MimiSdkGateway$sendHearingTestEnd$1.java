package com.ugreen.mimi.sdk;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.mimi.sdk.MimiSdkGateway", f = "MimiSdkGateway.kt", l = {HttpStatusCodesKt.HTTP_PRECONDITION_FAILED, 311}, m = "sendHearingTestEnd-BWLJW6A")
final class MimiSdkGateway$sendHearingTestEnd$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiSdkGateway$sendHearingTestEnd$1(d dVar, Continuation<? super MimiSdkGateway$sendHearingTestEnd$1> continuation) {
        super(continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objB = d.b(this.this$0, null, 0L, null, this);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Result.m707boximpl(objB);
    }
}
