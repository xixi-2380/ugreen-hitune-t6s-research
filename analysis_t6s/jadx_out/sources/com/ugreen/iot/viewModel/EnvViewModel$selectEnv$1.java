package com.ugreen.iot.viewModel;

import com.ugreen.data.EnvData;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.iot.viewModel.EnvViewModel$selectEnv$1", f = "EnvViewModel.kt", l = {68}, m = "invokeSuspend")
final class EnvViewModel$selectEnv$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ EnvData $env;
    int label;
    final /* synthetic */ C1640y this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnvViewModel$selectEnv$1(C1640y c1640y, EnvData envData, Continuation<? super EnvViewModel$selectEnv$1> continuation) {
        super(1, continuation);
        this.this$0 = c1640y;
        this.$env = envData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC1637v invokeSuspend$lambda$2$lambda$1(EnvData envData) {
        return new C1636u(envData);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new EnvViewModel$selectEnv$1(this.this$0, this.$env, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            com.ugreen.care.domain.repo.e eVar = this.this$0.j;
            EnvData envData = this.$env;
            this.label = 1;
            objA = eVar.a(envData);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objA = ((Result) obj).getValue();
        }
        C1640y c1640y = this.this$0;
        EnvData env = this.$env;
        if (Result.m715isSuccessimpl(objA)) {
            Lazy lazy = com.ugreen.common.session.c.f27675e;
            com.ugreen.common.session.c cVarM = p000a.a.M();
            if (cVarM.b() && cVarM.c()) {
                kotlin.jvm.internal.h.g(env, "env");
                cVarM.d(env, "", "", null);
            }
            c1640y.m(new C1639x(env, 0));
        }
        return Result.m707boximpl(objA);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Result<? extends Object>> continuation) {
        return ((EnvViewModel$selectEnv$1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
