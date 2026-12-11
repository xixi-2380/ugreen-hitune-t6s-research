package io.mimi.sdk.profile.usecase;

import com.quick.qt.analytics.pro.ak;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/mimi/sdk/core/model/MimiUser;", ak.f23986n, "Lio/mimi/sdk/core/model/tests/MimiTestResults;", "testResults", "Lio/mimi/sdk/profile/usecase/q;", "<anonymous>", "(Lio/mimi/sdk/core/model/MimiUser;Lio/mimi/sdk/core/model/tests/MimiTestResults;)Lio/mimi/sdk/profile/usecase/q;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.usecase.OnboardingDetectionUseCaseImpl$invoke$1", f = "OnboardingDetectionUseCase.kt", l = {}, m = "invokeSuspend")
final class OnboardingDetectionUseCaseImpl$invoke$1 extends SuspendLambda implements p051dc.o {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ r this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingDetectionUseCaseImpl$invoke$1(r rVar, Continuation<? super OnboardingDetectionUseCaseImpl$invoke$1> continuation) {
        super(3, continuation);
        this.this$0 = rVar;
    }

    @Override // p051dc.o
    public final Object invoke(MimiUser mimiUser, MimiTestResults mimiTestResults, Continuation<? super q> continuation) {
        OnboardingDetectionUseCaseImpl$invoke$1 onboardingDetectionUseCaseImpl$invoke$1 = new OnboardingDetectionUseCaseImpl$invoke$1(this.this$0, continuation);
        onboardingDetectionUseCaseImpl$invoke$1.L$0 = mimiUser;
        onboardingDetectionUseCaseImpl$invoke$1.L$1 = mimiTestResults;
        return onboardingDetectionUseCaseImpl$invoke$1.invokeSuspend(kotlin.m.f33901a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        MimiUser mimiUser = (MimiUser) this.L$0;
        MimiTestResults mimiTestResults = (MimiTestResults) this.L$1;
        this.this$0.getClass();
        Boolean boolValueOf = null;
        if (mimiUser == null || mimiUser.getAnonymous()) {
            this.this$0.getClass();
            if ((mimiUser != null ? mimiUser.getYearOfBirth() : null) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        this.this$0.getClass();
        if (mimiTestResults != null) {
            boolValueOf = Boolean.valueOf((mimiTestResults.getMt() == null && mimiTestResults.getPtt() == null) ? false : true);
        }
        if (mimiUser == null) {
            return new n(true);
        }
        if (z10 || kotlin.jvm.internal.h.b(boolValueOf, Boolean.TRUE)) {
            return o.f32025a;
        }
        return boolValueOf == null ? p.f32026a : new n(false);
    }
}
