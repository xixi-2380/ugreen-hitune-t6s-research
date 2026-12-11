package io.mimi.sdk.authflow.step.signup.result;

import Db.h0;
import Db.i0;
import Ja.q;
import Qa.b;
import Wb.c;
import android.widget.TextView;
import com.ugreen.iot.R;
import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.ServerError;
import io.mimi.sdk.core.internal.analytics.l;
import io.mimi.sdk.core.model.MimiAuthRoute;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.ux.util.ActivityIndicator$State;
import io.mimi.sdk.ux.util.d;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.B;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.authflow.step.signup.result.SignUpResultStep$registerUser$1", f = "SignUpResultStep.kt", l = {60}, m = "invokeSuspend")
final class SignUpResultStep$registerUser$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignUpResultStep$registerUser$1(a aVar, Continuation<? super SignUpResultStep$registerUser$1> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new SignUpResultStep$registerUser$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ServerError errorDetails;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                f.b(obj);
                SignUpResultContentSection signUpResultContentSection = this.this$0.f31294m;
                if (signUpResultContentSection == null) {
                    h.n("contentSection");
                    throw null;
                }
                signUpResultContentSection.e(true, false);
                ((d) signUpResultContentSection.f31289g.getValue()).b(ActivityIndicator$State.RUNNING, false);
                Sa.f fVarE = io.mimi.sdk.core.d.f31337b.e();
                a aVar = this.this$0;
                String str = aVar.f31295n;
                if (str == null) {
                    h.n("name");
                    throw null;
                }
                String str2 = aVar.f31296o;
                if (str2 == null) {
                    h.n("email");
                    throw null;
                }
                String str3 = aVar.f31297p;
                if (str3 == null) {
                    h.n("pass");
                    throw null;
                }
                MimiAuthRoute.SignUp signUp = new MimiAuthRoute.SignUp(str, str2, str3);
                this.label = 1;
                obj = ((io.mimi.sdk.core.internal.user.a) fVarE).f31626e.a(signUp, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(obj);
            }
            a aVar2 = this.this$0;
            y[] yVarArr = a.f31290q;
            aVar2.getClass();
            e eVar = b.f4319b;
            e.t(e.y(aVar2, a.f31290q[0]).f4320a, 3, "Registered user: " + ((MimiUser) obj), null);
            SignUpResultContentSection signUpResultContentSection2 = this.this$0.f31294m;
            if (signUpResultContentSection2 == null) {
                h.n("contentSection");
                throw null;
            }
            signUpResultContentSection2.d();
            i0 i0Var = this.this$0.j;
            i0Var.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) i0Var.f1015a).a(new q(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
            return m.f33901a;
        } catch (Exception e10) {
            MimiCoreException.MimiErrorResponse mimiErrorResponse = e10 instanceof MimiCoreException.MimiErrorResponse ? (MimiCoreException.MimiErrorResponse) e10 : null;
            if (mimiErrorResponse == null || (errorDetails = mimiErrorResponse.getErrorDetails()) == null || errorDetails.getStatusCode() != 422) {
                SignUpResultContentSection signUpResultContentSection3 = this.this$0.f31294m;
                if (signUpResultContentSection3 == null) {
                    h.n("contentSection");
                    throw null;
                }
                signUpResultContentSection3.e(false, false);
                Eb.a aVar3 = signUpResultContentSection3.f31288f;
                if (aVar3 == null) {
                    h.n("resultBinding");
                    throw null;
                }
                ((TextView) aVar3.f1356e).setVisibility(4);
                ((TextView) aVar3.f1355d).setText(signUpResultContentSection3.f32602a.getContext().getString(R.string.mimi_signup_complete_prompt_failure));
                ((d) signUpResultContentSection3.f31289g.getValue()).b(ActivityIndicator$State.FAILURE, false);
            } else {
                a.p(this.this$0, new Integer(R.string.mimi_signup_error_accountexists));
            }
            a aVar4 = this.this$0;
            y[] yVarArr2 = a.f31290q;
            aVar4.getClass();
            e eVar2 = b.f4319b;
            e.y(aVar4, a.f31290q[0]).b("Failed to register.", e10);
            h0 h0Var = this.this$0.k;
            h0Var.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) h0Var.f1012a).a(new Ja.m(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", l.a(E.J(), e10))), null);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((SignUpResultStep$registerUser$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
