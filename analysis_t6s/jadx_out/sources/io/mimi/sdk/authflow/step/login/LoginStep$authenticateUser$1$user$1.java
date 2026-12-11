package io.mimi.sdk.authflow.step.login;

import io.mimi.sdk.core.model.MimiAuthRoute;
import io.mimi.sdk.core.model.MimiUser;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lio/mimi/sdk/core/model/MimiUser;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lio/mimi/sdk/core/model/MimiUser;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.authflow.step.login.LoginStep$authenticateUser$1$user$1", f = "LoginStep.kt", l = {112}, m = "invokeSuspend")
public final class LoginStep$authenticateUser$1$user$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $email;
    final /* synthetic */ String $password;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginStep$authenticateUser$1$user$1(String str, String str2, Continuation<? super LoginStep$authenticateUser$1$user$1> continuation) {
        super(2, continuation);
        this.$email = str;
        this.$password = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new LoginStep$authenticateUser$1$user$1(this.$email, this.$password, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj;
        }
        kotlin.f.b(obj);
        Sa.f fVarE = io.mimi.sdk.core.d.f31337b.e();
        MimiAuthRoute.Login login = new MimiAuthRoute.Login(this.$email, this.$password);
        this.label = 1;
        Object objA = ((io.mimi.sdk.core.internal.user.a) fVarE).f31626e.a(login, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super MimiUser> continuation) {
        return ((LoginStep$authenticateUser$1$user$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
