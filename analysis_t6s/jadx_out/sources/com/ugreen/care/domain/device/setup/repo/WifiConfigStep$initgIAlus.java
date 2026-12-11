package com.ugreen.care.domain.device.setup.repo;

import Wb.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;

/* JADX INFO: renamed from: com.ugreen.care.domain.device.setup.repo.WifiConfigStep$init-gIAlu-s, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@c(c = "com.ugreen.care.domain.device.setup.repo.WifiConfigStep$DefaultImpls", f = "DeviceSetup.kt", l = {22}, m = "init-gIAlu-s")
final class WifiConfigStep$initgIAlus extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    public WifiConfigStep$initgIAlus(Continuation<? super WifiConfigStep$initgIAlus> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        this.result = obj;
        int i3 = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i3 == 0) {
            f.b(obj);
            this.label = 1;
            objA = com.ugreen.care.domain.repo.c.a(null, false, this);
            if (objA == coroutineSingletons) {
                objA = coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            objA = ((Result) obj).getValue();
        }
        return objA == coroutineSingletons ? objA : Result.m707boximpl(objA);
    }
}
