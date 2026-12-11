package io.mimi.sdk.core.internal.update;

import Wb.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@c(c = "io.mimi.sdk.core.internal.update.UpdatesKt", f = "Updates.kt", l = {66}, m = "applyToForResult")
final class UpdatesKt$applyToForResult$1<R, T> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    public UpdatesKt$applyToForResult$1(Continuation<? super UpdatesKt$applyToForResult$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objB = b.b(null, null, this);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Result.m707boximpl(objB);
    }
}
