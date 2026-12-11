package com.ugreen.iot.mimi.data;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.iot.mimi.data.AppMimiRnProvider", f = "AppMimiRnProvider.kt", l = {71, 100, 129}, m = "prepareProcessingLocked-gIAlu-s")
final class AppMimiRnProvider$prepareProcessingLocked$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppMimiRnProvider$prepareProcessingLocked$1(d dVar, Continuation<? super AppMimiRnProvider$prepareProcessingLocked$1> continuation) {
        super(continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        d dVar = this.this$0;
        d dVar2 = d.f28412a;
        Object objX = dVar.x(null, this);
        return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Result.m707boximpl(objX);
    }
}
