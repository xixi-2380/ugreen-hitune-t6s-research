package com.ugreen.iot.ui.user;

import com.ugreen.data.MergeExpiryQueryResult;
import com.ugreen.iot.viewModel.C1617f0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.user.LoginActivity$toHomeFromLogin$1", f = "LoginActivity.kt", l = {447}, m = "invokeSuspend")
final class LoginActivity$toHomeFromLogin$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ LoginActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginActivity$toHomeFromLogin$1(LoginActivity loginActivity, Continuation<? super LoginActivity$toHomeFromLogin$1> continuation) {
        super(2, continuation);
        this.this$0 = loginActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LoginActivity$toHomeFromLogin$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            LoginActivity loginActivity = this.this$0;
            int i10 = LoginActivity.f28905u;
            C1617f0 c1617f0B = loginActivity.B();
            this.label = 1;
            obj = c1617f0B.w(false, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        MergeExpiryQueryResult mergeExpiryQueryResult = (MergeExpiryQueryResult) obj;
        kotlin.m mVar = kotlin.m.f33901a;
        if (mergeExpiryQueryResult != null && mergeExpiryQueryResult.needMerge() && com.ugreen.unisdk.h6magic.custom.ota.a.K()) {
            LoginActivity loginActivity2 = this.this$0;
            loginActivity2.f28915t.a(com.ugreen.unisdk.h6magic.custom.ota.a.L(loginActivity2, mergeExpiryQueryResult.getForceMerge()));
            return mVar;
        }
        LoginActivity loginActivity3 = this.this$0;
        int i11 = LoginActivity.f28905u;
        V.a(loginActivity3, ((Boolean) loginActivity3.f28908m.getValue()).booleanValue(), ((Boolean) loginActivity3.f28909n.getValue()).booleanValue());
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((LoginActivity$toHomeFromLogin$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
