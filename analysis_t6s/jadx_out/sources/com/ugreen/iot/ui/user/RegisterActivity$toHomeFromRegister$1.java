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
@Wb.c(c = "com.ugreen.iot.ui.user.RegisterActivity$toHomeFromRegister$1", f = "RegisterActivity.kt", l = {511}, m = "invokeSuspend")
final class RegisterActivity$toHomeFromRegister$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ RegisterActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisterActivity$toHomeFromRegister$1(RegisterActivity registerActivity, Continuation<? super RegisterActivity$toHomeFromRegister$1> continuation) {
        super(2, continuation);
        this.this$0 = registerActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new RegisterActivity$toHomeFromRegister$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            RegisterActivity registerActivity = this.this$0;
            int i10 = RegisterActivity.f28943v;
            C1617f0 c1617f0K = registerActivity.K();
            this.label = 1;
            obj = c1617f0K.w(true, this);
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
            RegisterActivity registerActivity2 = this.this$0;
            registerActivity2.f28951u.a(com.ugreen.unisdk.h6magic.custom.ota.a.L(registerActivity2, mergeExpiryQueryResult.getForceMerge()));
            return mVar;
        }
        RegisterActivity registerActivity3 = this.this$0;
        int i11 = RegisterActivity.f28943v;
        V.a(registerActivity3, ((Boolean) registerActivity3.f28947q.getValue()).booleanValue(), ((Boolean) registerActivity3.f28948r.getValue()).booleanValue());
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((RegisterActivity$toHomeFromRegister$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
