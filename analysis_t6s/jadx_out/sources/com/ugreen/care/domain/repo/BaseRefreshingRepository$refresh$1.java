package com.ugreen.care.domain.repo;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.care.domain.repo.BaseRefreshingRepository", f = "BaseRefreshingRepository.kt", l = {44}, m = "refresh-gIAlu-s$suspendImpl")
final class BaseRefreshingRepository$refresh$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRefreshingRepository$refresh$1(b bVar, Continuation<? super BaseRefreshingRepository$refresh$1> continuation) {
        super(continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objJ = b.j(this.this$0, false, this);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Result.m707boximpl(objJ);
    }
}
