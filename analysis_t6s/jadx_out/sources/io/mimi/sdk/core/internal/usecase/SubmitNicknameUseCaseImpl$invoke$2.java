package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.users.UsersApiClient;
import io.mimi.sdk.core.model.MimiUser;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/mimi/sdk/core/internal/update/a;", "Lio/mimi/sdk/core/model/MimiUser;", "invoke", "()Lio/mimi/sdk/core/internal/update/a;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SubmitNicknameUseCaseImpl$invoke$2 extends Lambda implements p051dc.a {
    final /* synthetic */ String $nickname;
    final /* synthetic */ E this$0;

    /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.SubmitNicknameUseCaseImpl$invoke$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lio/mimi/sdk/core/model/MimiUser;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @Wb.c(c = "io.mimi.sdk.core.internal.usecase.SubmitNicknameUseCaseImpl$invoke$2$1", f = "SubmitNicknameUseCase.kt", l = {24}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $nickname;
        int label;
        final /* synthetic */ E this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(E e10, String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = e10;
            this.$nickname = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$nickname, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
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
            UsersApiClient usersApiClient = this.this$0.f31568a;
            String str = this.$nickname;
            this.label = 1;
            Object objSubmitNickname = usersApiClient.submitNickname(str, this);
            return objSubmitNickname == coroutineSingletons ? coroutineSingletons : objSubmitNickname;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super MimiUser> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubmitNicknameUseCaseImpl$invoke$2(E e10, String str) {
        super(0);
        this.this$0 = e10;
        this.$nickname = str;
    }

    @Override // p051dc.a
    public final io.mimi.sdk.core.internal.update.a invoke() {
        return new io.mimi.sdk.core.internal.update.a(this.this$0.f31569b, new AnonymousClass1(this.this$0, this.$nickname, null), io.mimi.sdk.core.internal.update.b.c());
    }
}
