package io.mimi.sdk.authflow.step.login;

import com.ugreen.iot.R;
import io.mimi.sdk.core.internal.analytics.l;
import io.mimi.sdk.core.model.MimiUser;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.authflow.step.login.LoginStep$authenticateUser$1", f = "LoginStep.kt", l = {111}, m = "invokeSuspend")
final class LoginStep$authenticateUser$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $email;
    final /* synthetic */ String $password;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginStep$authenticateUser$1(a aVar, String str, String str2, Continuation<? super LoginStep$authenticateUser$1> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$email = str;
        this.$password = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new LoginStep$authenticateUser$1(this.this$0, this.$email, this.$password, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LoginContentSection loginContentSection;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            try {
                if (i3 == 0) {
                    kotlin.f.b(obj);
                    LoginContentSection loginContentSection2 = this.this$0.f31243s;
                    if (loginContentSection2 == null) {
                        h.n("contentSection");
                        throw null;
                    }
                    loginContentSection2.h();
                    Zc.d dVar = L.f35055b;
                    LoginStep$authenticateUser$1$user$1 loginStep$authenticateUser$1$user$1 = new LoginStep$authenticateUser$1$user$1(this.$email, this.$password, null);
                    this.label = 1;
                    obj = D.N(dVar, loginStep$authenticateUser$1$user$1, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.f.b(obj);
                }
                a aVar = this.this$0;
                y[] yVarArr = a.f31233t;
                aVar.getClass();
                p031c5.e eVar = Qa.b.f4319b;
                p031c5.e.t(p031c5.e.y(aVar, a.f31233t[0]).f4320a, 3, "Authenticated user: " + ((MimiUser) obj), null);
                this.this$0.f31238n.a();
                a aVar2 = this.this$0;
                aVar2.d().j(io.mimi.sdk.ux.flow.h.c);
                aVar2.d().c().f32593d.putBoolean("login_success", true);
                loginContentSection = this.this$0.f31243s;
                if (loginContentSection == null) {
                    h.n("contentSection");
                    throw null;
                }
            } catch (Exception e10) {
                int i10 = e10.getCause() instanceof IOException ? R.string.mimi_login_error_generic : R.string.mimi_login_wrong_email_password_error_banner;
                LoginContentSection loginContentSection3 = this.this$0.f31243s;
                if (loginContentSection3 == null) {
                    h.n("contentSection");
                    throw null;
                }
                loginContentSection3.f(i10);
                a aVar3 = this.this$0;
                aVar3.getClass();
                p031c5.e eVar2 = Qa.b.f4319b;
                p031c5.e.y(aVar3, a.f31233t[0]).b("Failed to authenticate.", e10);
                Na.c cVar = this.this$0.f31241q;
                cVar.getClass();
                ((io.mimi.sdk.core.internal.analytics.d) cVar.f3825a).a(new Ja.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", l.a(E.J(), e10))), null);
                loginContentSection = this.this$0.f31243s;
                if (loginContentSection == null) {
                    h.n("contentSection");
                    throw null;
                }
            }
            loginContentSection.g();
            return m.f33901a;
        } catch (Throwable th) {
            LoginContentSection loginContentSection4 = this.this$0.f31243s;
            if (loginContentSection4 == null) {
                h.n("contentSection");
                throw null;
            }
            loginContentSection4.g();
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((LoginStep$authenticateUser$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
