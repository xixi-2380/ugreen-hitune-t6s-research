package com.ugreen.iot.viewModel;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.LoginViewModel$getUploadUrl$1", f = "LoginViewModel.kt", l = {513}, m = "invokeSuspend")
final class LoginViewModel$getUploadUrl$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ C1617f0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$getUploadUrl$1(C1617f0 c1617f0, Continuation<? super LoginViewModel$getUploadUrl$1> continuation) {
        super(2, continuation);
        this.this$0 = c1617f0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        LoginViewModel$getUploadUrl$1 loginViewModel$getUploadUrl$1 = new LoginViewModel$getUploadUrl$1(this.this$0, continuation);
        loginViewModel$getUploadUrl$1.L$0 = obj;
        return loginViewModel$getUploadUrl$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM708constructorimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                this.this$0.j.h(Boolean.TRUE);
                C1617f0 c1617f0 = this.this$0;
                String str = c1617f0.f29212G;
                this.label = 1;
                if (c1617f0.C(str, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            objM708constructorimpl = Result.m708constructorimpl(mVar);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        C1617f0 c1617f1 = this.this$0;
        if (Result.m711exceptionOrNullimpl(objM708constructorimpl) != null) {
            c1617f1.j.h(Boolean.FALSE);
        }
        C1617f0 c1617f2 = this.this$0;
        if (Result.m715isSuccessimpl(objM708constructorimpl)) {
            c1617f2.j.h(Boolean.FALSE);
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((LoginViewModel$getUploadUrl$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
