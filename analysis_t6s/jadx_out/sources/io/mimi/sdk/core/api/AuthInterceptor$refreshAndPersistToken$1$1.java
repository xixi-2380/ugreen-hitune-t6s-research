package io.mimi.sdk.core.api;

import Wb.c;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.model.auth.AuthToken;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import okhttp3.Interceptor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lio/mimi/sdk/core/model/auth/AuthToken;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lio/mimi/sdk/core/model/auth/AuthToken;"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.core.api.AuthInterceptor$refreshAndPersistToken$1$1", f = "AuthInterceptor.kt", l = {}, m = "invokeSuspend")
public final class AuthInterceptor$refreshAndPersistToken$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Interceptor.Chain $chain;
    final /* synthetic */ MimiUser $it;
    int label;
    final /* synthetic */ AuthInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthInterceptor$refreshAndPersistToken$1$1(AuthInterceptor authInterceptor, MimiUser mimiUser, Interceptor.Chain chain, Continuation<? super AuthInterceptor$refreshAndPersistToken$1$1> continuation) {
        super(2, continuation);
        this.this$0 = authInterceptor;
        this.$it = mimiUser;
        this.$chain = chain;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new AuthInterceptor$refreshAndPersistToken$1$1(this.this$0, this.$it, this.$chain, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        return this.this$0.reauthenticateAnonymousUser$libcore_release(this.$it, this.$chain);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super AuthToken> continuation) {
        return ((AuthInterceptor$refreshAndPersistToken$1$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
