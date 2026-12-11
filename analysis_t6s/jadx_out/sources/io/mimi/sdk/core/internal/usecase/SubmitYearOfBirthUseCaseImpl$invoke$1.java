package io.mimi.sdk.core.internal.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.core.internal.usecase.SubmitYearOfBirthUseCaseImpl", f = "SubmitYearOfBirthUseCase.kt", l = {23}, m = "invoke")
final class SubmitYearOfBirthUseCaseImpl$invoke$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ H this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubmitYearOfBirthUseCaseImpl$invoke$1(H h10, Continuation<? super SubmitYearOfBirthUseCaseImpl$invoke$1> continuation) {
        super(continuation);
        this.this$0 = h10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(0, this);
    }
}
