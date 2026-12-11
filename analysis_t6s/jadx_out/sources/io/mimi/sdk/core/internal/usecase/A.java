package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.users.UsersApiClient;
import io.mimi.sdk.core.model.MimiUser;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UsersApiClient f31556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.user.b f31557b;
    public final String c;

    public A(UsersApiClient usersApiClient, io.mimi.sdk.core.internal.user.b usersRepository) {
        kotlin.jvm.internal.h.g(usersApiClient, "usersApiClient");
        kotlin.jvm.internal.h.g(usersRepository, "usersRepository");
        this.f31556a = usersApiClient;
        this.f31557b = usersRepository;
        this.c = p095h3.d.B(this);
    }

    public final Object a(Continuation continuation) {
        return ((io.mimi.sdk.core.internal.update.a) new p051dc.a() { // from class: io.mimi.sdk.core.internal.usecase.RefreshUserUseCaseImpl$invoke$2

            /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.RefreshUserUseCaseImpl$invoke$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lio/mimi/sdk/core/model/MimiUser;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @Wb.c(c = "io.mimi.sdk.core.internal.usecase.RefreshUserUseCaseImpl$invoke$2$1", f = "RefreshUserUseCase.kt", l = {23}, m = "invokeSuspend")
            public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
                int label;
                final /* synthetic */ A this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(A a2, Continuation<? super AnonymousClass1> continuation) {
                    super(1, continuation);
                    this.this$0 = a2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<kotlin.m> create(Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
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
                    UsersApiClient usersApiClient = this.this$0.f31556a;
                    this.label = 1;
                    Object userProfile = usersApiClient.getUserProfile(this);
                    return userProfile == coroutineSingletons ? coroutineSingletons : userProfile;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation<? super MimiUser> continuation) {
                    return ((AnonymousClass1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
                }
            }

            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.update.a invoke() {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                final A a2 = this.this$0;
                return new io.mimi.sdk.core.internal.update.a(this.this$0.c, anonymousClass1, new Function2() { // from class: io.mimi.sdk.core.internal.usecase.RefreshUserUseCaseImpl$invoke$2.2
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final MimiUser invoke(MimiUser mimiUser, MimiUser remoteMimiUser) {
                        String anonymousId;
                        kotlin.jvm.internal.h.g(remoteMimiUser, "remoteMimiUser");
                        a2.getClass();
                        if (mimiUser == null || (anonymousId = mimiUser.getAnonymousId()) == null) {
                            return remoteMimiUser;
                        }
                        MimiUser mimiUserCopy$default = MimiUser.copy$default(remoteMimiUser, null, null, null, null, null, null, false, anonymousId, 127, null);
                        return mimiUserCopy$default == null ? remoteMimiUser : mimiUserCopy$default;
                    }
                });
            }
        }.invoke()).a(this.f31557b.a(), (ContinuationImpl) continuation);
    }
}
