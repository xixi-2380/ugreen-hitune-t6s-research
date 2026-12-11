package com.ugreen.care.domain.repo;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.ugreen.care.domain.repo.DeviceRepository$init-gIAlu-s, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.care.domain.repo.DeviceRepository$DefaultImpls", f = "DeviceRepository.kt", l = {14}, m = "init-gIAlu-s")
final class DeviceRepository$initgIAlus extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    public DeviceRepository$initgIAlus(Continuation<? super DeviceRepository$initgIAlus> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objC = c.c(null, false, this);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Result.m707boximpl(objC);
    }
}
