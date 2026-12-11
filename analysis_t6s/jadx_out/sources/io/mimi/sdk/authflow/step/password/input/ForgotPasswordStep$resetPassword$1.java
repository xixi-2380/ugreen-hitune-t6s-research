package io.mimi.sdk.authflow.step.password.input;

import Wb.c;
import com.facebook.imagepipeline.nativecode.b;
import com.ugreen.iot.R;
import io.mimi.sdk.core.api.auth.AuthApiClient;
import io.mimi.sdk.core.d;
import io.mimi.sdk.core.internal.analytics.l;
import io.mimi.sdk.ux.flow.i;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.authflow.step.password.input.ForgotPasswordStep$resetPassword$1", f = "ForgotPasswordStep.kt", l = {60}, m = "invokeSuspend")
final class ForgotPasswordStep$resetPassword$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $email;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: renamed from: io.mimi.sdk.authflow.step.password.input.ForgotPasswordStep$resetPassword$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @c(c = "io.mimi.sdk.authflow.step.password.input.ForgotPasswordStep$resetPassword$1$1", f = "ForgotPasswordStep.kt", l = {61}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $email;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$email = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$email, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            m mVar = m.f33901a;
            if (i3 == 0) {
                f.b(obj);
                Sa.f fVarE = d.f31337b.e();
                String str = this.$email;
                this.label = 1;
                Object objResetPassword = ((AuthApiClient) ((io.mimi.sdk.core.internal.user.a) fVarE).f31625d.f29946b).resetPassword(str, this);
                if (objResetPassword != coroutineSingletons) {
                    objResetPassword = mVar;
                }
                if (objResetPassword != coroutineSingletons) {
                    objResetPassword = mVar;
                }
                if (objResetPassword == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(obj);
            }
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgotPasswordStep$resetPassword$1(a aVar, String str, Continuation<? super ForgotPasswordStep$resetPassword$1> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$email = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new ForgotPasswordStep$resetPassword$1(this.this$0, this.$email, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                f.b(obj);
                Zc.d dVar = L.f35055b;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$email, null);
                this.label = 1;
                if (D.N(dVar, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(obj);
            }
            Na.c cVar = this.this$0.k;
            cVar.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) cVar.f3825a).a(new Ma.d(b.q0("io.mimi.sdk.authflow", E.J())), null);
            this.this$0.d().j(i.f32578a);
        } catch (Exception e10) {
            ForgotPasswordContentSection forgotPasswordContentSection = this.this$0.f31262o;
            if (forgotPasswordContentSection == null) {
                h.n("contentSection");
                throw null;
            }
            forgotPasswordContentSection.f(R.string.mimi_reset_error_generic);
            Na.a aVar = this.this$0.f31259l;
            aVar.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) aVar.f3822a).a(new Ma.c(b.q0("io.mimi.sdk.authflow", l.a(E.J(), e10))), null);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((ForgotPasswordStep$resetPassword$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
