package io.mimi.sdk.profile.onboarding;

import Db.h0;
import Db.i0;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.onboarding.EstimateHearingCardViewModel$submitYearOfBirth$1", f = "EstimateHearingCardViewModel.kt", l = {55}, m = "invokeSuspend")
final class EstimateHearingCardViewModel$submitYearOfBirth$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $year;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EstimateHearingCardViewModel$submitYearOfBirth$1(c cVar, int i3, Continuation<? super EstimateHearingCardViewModel$submitYearOfBirth$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$year = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new EstimateHearingCardViewModel$submitYearOfBirth$1(this.this$0, this.$year, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                U0 u3 = this.this$0.f31805g;
                u3.getClass();
                u3.l(null, Oa.d.f3920a);
                io.mimi.sdk.profile.usecase.s sVar = this.this$0.f31801b;
                int i10 = this.$year;
                this.label = 1;
                if (sVar.a(i10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            h0 h0Var = this.this$0.c;
            h0Var.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) h0Var.f1012a).a(new p176nb.p(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J())), null);
            Na.c cVar = this.this$0.f31803e;
            cVar.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) cVar.f3825a).a(new p176nb.g(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J())), null);
            U0 u5 = this.this$0.f31805g;
            Oa.b bVar = Oa.b.f3918a;
            u5.getClass();
            u5.l(null, bVar);
        } catch (Exception e10) {
            i0 i0Var = this.this$0.f31802d;
            i0Var.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) i0Var.f1015a).a(new p176nb.h(io.mimi.sdk.core.internal.analytics.l.a(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J()), e10)), null);
            U0 u9 = this.this$0.f31805g;
            Oa.c cVar2 = new Oa.c(e10);
            u9.getClass();
            u9.l(null, cVar2);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((EstimateHearingCardViewModel$submitYearOfBirth$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
