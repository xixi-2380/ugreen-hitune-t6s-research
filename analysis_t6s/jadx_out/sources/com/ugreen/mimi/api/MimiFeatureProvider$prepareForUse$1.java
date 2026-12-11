package com.ugreen.mimi.api;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.mimi.api.MimiFeatureProvider", f = "MimiFeatureProvider.kt", l = {33}, m = "prepareForUse-IoAF18A")
final class MimiFeatureProvider$prepareForUse$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiFeatureProvider$prepareForUse$1(h hVar, Continuation<? super MimiFeatureProvider$prepareForUse$1> continuation) {
        super(continuation);
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objE = this.this$0.e(this);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Result.m707boximpl(objE);
    }
}
