package io.mimi.sdk.core.internal.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.core.internal.usecase.DeleteTestResultsUseCaseImpl", f = "DeleteTestResultsUseCase.kt", l = {24, 27}, m = "invoke")
final class DeleteTestResultsUseCaseImpl$invoke$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ s this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteTestResultsUseCaseImpl$invoke$1(s sVar, Continuation<? super DeleteTestResultsUseCaseImpl$invoke$1> continuation) {
        super(continuation);
        this.this$0 = sVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
    
        if (io.mimi.sdk.core.internal.update.b.a(r1, r3, r0) == r2) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            r7.result = r8
            int r8 = r7.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r8 | r0
            r7.label = r8
            io.mimi.sdk.core.internal.usecase.s r8 = r7.this$0
            r8.getClass()
            int r1 = r7.label
            r2 = r1 & r0
            if (r2 == 0) goto L19
            int r1 = r1 - r0
            r7.label = r1
            r0 = r7
            goto L1e
        L19:
            io.mimi.sdk.core.internal.usecase.DeleteTestResultsUseCaseImpl$invoke$1 r0 = new io.mimi.sdk.core.internal.usecase.DeleteTestResultsUseCaseImpl$invoke$1
            r0.<init>(r8, r7)
        L1e:
            java.lang.Object r1 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r0.label
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L41
            if (r3 == r6) goto L39
            if (r3 != r5) goto L31
            kotlin.f.b(r1)
            goto L65
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L39:
            java.lang.Object r8 = r0.L$0
            io.mimi.sdk.core.internal.usecase.s r8 = (io.mimi.sdk.core.internal.usecase.s) r8
            kotlin.f.b(r1)
            goto L51
        L41:
            kotlin.f.b(r1)
            io.mimi.sdk.core.api.tests.TestsApiClient r1 = r8.f31609a
            r0.L$0 = r8
            r0.label = r6
            java.lang.Object r1 = r1.delete(r4, r0)
            if (r1 != r2) goto L51
            goto L64
        L51:
            fb.b r1 = r8.f31610b
            io.mimi.sdk.common.observable.c r1 = r1.f30398b
            io.mimi.sdk.core.internal.usecase.DeleteTestResultsUseCaseImpl$invoke$2 r3 = new io.mimi.sdk.core.internal.usecase.DeleteTestResultsUseCaseImpl$invoke$2
            r3.<init>()
            r0.L$0 = r4
            r0.label = r5
            java.lang.Object r8 = io.mimi.sdk.core.internal.update.b.a(r1, r3, r0)
            if (r8 != r2) goto L65
        L64:
            return r2
        L65:
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.core.internal.usecase.DeleteTestResultsUseCaseImpl$invoke$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
