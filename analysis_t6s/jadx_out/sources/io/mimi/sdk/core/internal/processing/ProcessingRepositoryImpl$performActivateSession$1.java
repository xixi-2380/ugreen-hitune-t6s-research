package io.mimi.sdk.core.internal.processing;

import Wb.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@c(c = "io.mimi.sdk.core.internal.processing.ProcessingRepositoryImpl", f = "ProcessingRepositoryImpl.kt", l = {47}, m = "performActivateSession-gIAlu-s")
final class ProcessingRepositoryImpl$performActivateSession$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessingRepositoryImpl$performActivateSession$1(b bVar, Continuation<? super ProcessingRepositoryImpl$performActivateSession$1> continuation) {
        super(continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objD = this.this$0.d(null, this);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Result.m707boximpl(objD);
    }
}
