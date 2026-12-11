package com.ugreen.care.domain.repo;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.ugreen.care.domain.repo.ProductRepository$init-gIAlu-s, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.care.domain.repo.ProductRepository$DefaultImpls", f = "ProductRepository.kt", l = {11}, m = "init-gIAlu-s")
final class ProductRepository$initgIAlus extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    public ProductRepository$initgIAlus(Continuation<? super ProductRepository$initgIAlus> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objD = c.d(null, false, this);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Result.m707boximpl(objD);
    }
}
