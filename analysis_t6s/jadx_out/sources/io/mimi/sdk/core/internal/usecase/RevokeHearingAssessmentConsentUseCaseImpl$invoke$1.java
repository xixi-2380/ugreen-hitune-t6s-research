package io.mimi.sdk.core.internal.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.core.internal.usecase.RevokeHearingAssessmentConsentUseCaseImpl", f = "RevokeHearingAssessmentConsentUseCase.kt", l = {17, 18}, m = "invoke")
final class RevokeHearingAssessmentConsentUseCaseImpl$invoke$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ B this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevokeHearingAssessmentConsentUseCaseImpl$invoke$1(B b10, Continuation<? super RevokeHearingAssessmentConsentUseCaseImpl$invoke$1> continuation) {
        super(continuation);
        this.this$0 = b10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        if (r7.a(r0) == r2) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            r6.result = r7
            int r7 = r6.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 | r0
            r6.label = r7
            io.mimi.sdk.core.internal.usecase.B r7 = r6.this$0
            r7.getClass()
            int r1 = r6.label
            r2 = r1 & r0
            if (r2 == 0) goto L19
            int r1 = r1 - r0
            r6.label = r1
            r0 = r6
            goto L1e
        L19:
            io.mimi.sdk.core.internal.usecase.RevokeHearingAssessmentConsentUseCaseImpl$invoke$1 r0 = new io.mimi.sdk.core.internal.usecase.RevokeHearingAssessmentConsentUseCaseImpl$invoke$1
            r0.<init>(r7, r6)
        L1e:
            java.lang.Object r1 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r0.label
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L40
            if (r3 == r5) goto L38
            if (r3 != r4) goto L30
            kotlin.f.b(r1)
            goto L5e
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L38:
            java.lang.Object r7 = r0.L$0
            io.mimi.sdk.core.internal.usecase.B r7 = (io.mimi.sdk.core.internal.usecase.B) r7
            kotlin.f.b(r1)
            goto L50
        L40:
            kotlin.f.b(r1)
            io.mimi.sdk.core.api.users.UsersApiClient r1 = r7.f31558a
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r1 = r1.revokeHearingAssessmentConsent(r0)
            if (r1 != r2) goto L50
            goto L5d
        L50:
            io.mimi.sdk.core.internal.usecase.w r7 = r7.f31559b
            r1 = 0
            r0.L$0 = r1
            r0.label = r4
            java.lang.Object r7 = r7.a(r0)
            if (r7 != r2) goto L5e
        L5d:
            return r2
        L5e:
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.core.internal.usecase.RevokeHearingAssessmentConsentUseCaseImpl$invoke$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
