package com.ugreen.iot.viewModel;

import com.ugreen.data.HttpResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.LoginViewModel$loginByMobileOrEmail$1", f = "LoginViewModel.kt", l = {118}, m = "invokeSuspend")
final class LoginViewModel$loginByMobileOrEmail$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $countryCode;
    final /* synthetic */ int $destroyFlag;
    final /* synthetic */ String $passwordCode;
    final /* synthetic */ int $passwordVerify;
    final /* synthetic */ String $username;
    final /* synthetic */ String $verificationCode;
    int label;
    final /* synthetic */ C1617f0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$loginByMobileOrEmail$1(C1617f0 c1617f0, String str, int i3, String str2, String str3, int i10, String str4, Continuation<? super LoginViewModel$loginByMobileOrEmail$1> continuation) {
        super(2, continuation);
        this.this$0 = c1617f0;
        this.$countryCode = str;
        this.$passwordVerify = i3;
        this.$username = str2;
        this.$passwordCode = str3;
        this.$destroyFlag = i10;
        this.$verificationCode = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$loginByMobileOrEmail$1(this.this$0, this.$countryCode, this.$passwordVerify, this.$username, this.$passwordCode, this.$destroyFlag, this.$verificationCode, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            this.this$0.j.h(Boolean.TRUE);
            Zc.d dVar = kotlinx.coroutines.L.f35055b;
            LoginViewModel$loginByMobileOrEmail$1$result$1 loginViewModel$loginByMobileOrEmail$1$result$1 = new LoginViewModel$loginByMobileOrEmail$1$result$1(this.$countryCode, this.$passwordVerify, this.$username, this.$passwordCode, this.$destroyFlag, this.this$0, this.$verificationCode, null);
            this.label = 1;
            obj = kotlinx.coroutines.D.N(dVar, loginViewModel$loginByMobileOrEmail$1$result$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        this.this$0.j.h(Boolean.FALSE);
        this.this$0.f29216h.h((HttpResult) obj);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((LoginViewModel$loginByMobileOrEmail$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
