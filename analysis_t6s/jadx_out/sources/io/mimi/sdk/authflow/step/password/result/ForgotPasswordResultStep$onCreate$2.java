package io.mimi.sdk.authflow.step.password.result;

import Wb.c;
import io.mimi.sdk.ux.util.ActivityIndicator$State;
import io.mimi.sdk.ux.util.d;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.authflow.step.password.result.ForgotPasswordResultStep$onCreate$2", f = "ForgotPasswordResultStep.kt", l = {}, m = "invokeSuspend")
final class ForgotPasswordResultStep$onCreate$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgotPasswordResultStep$onCreate$2(a aVar, Continuation<? super ForgotPasswordResultStep$onCreate$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new ForgotPasswordResultStep$onCreate$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        ForgotPasswordResultContentSection forgotPasswordResultContentSection = this.this$0.f31266i;
        if (forgotPasswordResultContentSection != null) {
            ((d) forgotPasswordResultContentSection.f31264e.getValue()).b(ActivityIndicator$State.SUCCESS, false);
            return m.f33901a;
        }
        h.n("contentSection");
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((ForgotPasswordResultStep$onCreate$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
