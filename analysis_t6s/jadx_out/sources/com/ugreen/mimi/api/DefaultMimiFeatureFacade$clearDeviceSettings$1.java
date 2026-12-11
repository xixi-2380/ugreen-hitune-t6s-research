package com.ugreen.mimi.api;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.mimi.api.DefaultMimiFeatureFacade", f = "MimiFeatureFacade.kt", l = {717, 147}, m = "clearDeviceSettings-IoAF18A")
final class DefaultMimiFeatureFacade$clearDeviceSettings$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultMimiFeatureFacade$clearDeviceSettings$1(d dVar, Continuation<? super DefaultMimiFeatureFacade$clearDeviceSettings$1> continuation) {
        super(continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objF = this.this$0.f(this);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Result.m707boximpl(objF);
    }
}
