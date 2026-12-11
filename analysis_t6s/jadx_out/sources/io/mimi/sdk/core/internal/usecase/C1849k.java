package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.auth.AuthApiClient;
import io.mimi.sdk.core.api.users.UsersApiClient;
import io.mimi.sdk.core.model.MimiAuthRoute;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.model.auth.AuthToken;
import io.mimi.sdk.core.securestore.Tokens;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1849k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1843e f31603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1845g f31604b;
    public final C1846h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1848j f31605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1844f f31606e;

    public C1849k(AuthApiClient authApiClient, UsersApiClient usersApiClient, io.mimi.sdk.core.internal.user.b userRepository) {
        kotlin.jvm.internal.h.g(usersApiClient, "usersApiClient");
        kotlin.jvm.internal.h.g(authApiClient, "authApiClient");
        kotlin.jvm.internal.h.g(userRepository, "userRepository");
        C1843e c1843e = new C1843e(authApiClient, usersApiClient, userRepository);
        C1845g c1845g = new C1845g(authApiClient, usersApiClient, userRepository);
        C1848j c1848j = new C1848j(authApiClient, usersApiClient, userRepository);
        C1846h c1846h = new C1846h(authApiClient, usersApiClient, userRepository);
        C1844f c1844f = new C1844f(authApiClient, usersApiClient, userRepository);
        this.f31603a = c1843e;
        this.f31604b = c1845g;
        this.c = c1846h;
        this.f31605d = c1848j;
        this.f31606e = c1844f;
    }

    public final Object a(MimiAuthRoute mimiAuthRoute, ContinuationImpl continuationImpl) {
        if (mimiAuthRoute instanceof MimiAuthRoute.Anonymously) {
            final C1843e c1843e = this.f31603a;
            return ((io.mimi.sdk.core.internal.update.a) new p051dc.a() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationAnonymousUseCaseImpl$invoke$2

                /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.AuthenticationAnonymousUseCaseImpl$invoke$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lio/mimi/sdk/core/model/MimiUser;"}, k = 3, mv = {1, 8, 0}, xi = 48)
                @Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationAnonymousUseCaseImpl$invoke$2$1", f = "AuthenticationAnonymousUseCase.kt", l = {28, 29, 30}, m = "invokeSuspend")
                public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
                    Object L$0;
                    int label;
                    final /* synthetic */ C1843e this$0;

                    /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.AuthenticationAnonymousUseCaseImpl$invoke$2$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/sdk/core/securestore/Tokens;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationAnonymousUseCaseImpl$invoke$2$1$1", f = "AuthenticationAnonymousUseCase.kt", l = {}, m = "invokeSuspend")
                    public static final class C01511 extends SuspendLambda implements Function2 {
                        final /* synthetic */ AuthToken $authToken;
                        /* synthetic */ Object L$0;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C01511(AuthToken authToken, Continuation<? super C01511> continuation) {
                            super(2, continuation);
                            this.$authToken = authToken;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            C01511 c01511 = new C01511(this.$authToken, continuation);
                            c01511.L$0 = obj;
                            return c01511;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.f.b(obj);
                            Function1 function1 = (Function1) this.L$0;
                            final AuthToken authToken = this.$authToken;
                            function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationAnonymousUseCaseImpl.invoke.2.1.1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Tokens invoke(Tokens tokens) {
                                    io.mimi.sdk.core.securestore.g gVar = Tokens.Companion;
                                    AuthToken authToken2 = authToken;
                                    gVar.getClass();
                                    return io.mimi.sdk.core.securestore.g.a(authToken2);
                                }
                            });
                            return kotlin.m.f33901a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Function1 function1, Continuation<? super kotlin.m> continuation) {
                            return ((C01511) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(C1843e c1843e, Continuation<? super AnonymousClass1> continuation) {
                        super(1, continuation);
                        this.this$0 = c1843e;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, continuation);
                    }

                    /* JADX WARN: Code duplicated, block: B:22:0x006e A[RETURN] */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Exception {
                        MimiUser mimiUser;
                        io.mimi.sdk.common.observable.c cVar;
                        String str;
                        C01511 c01511;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i3 = this.label;
                        if (i3 == 0) {
                            kotlin.f.b(obj);
                            UsersApiClient usersApiClient = this.this$0.f31587b;
                            this.label = 1;
                            obj = usersApiClient.createAnonymousUser(this);
                            if (obj != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        }
                        if (i3 == 1) {
                            kotlin.f.b(obj);
                        } else {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                MimiUser mimiUser2 = (MimiUser) this.L$0;
                                kotlin.f.b(obj);
                                return mimiUser2;
                            }
                            mimiUser = (MimiUser) this.L$0;
                            kotlin.f.b(obj);
                        }
                        C1843e c1843e = this.this$0;
                        cVar = c1843e.c.c;
                        str = c1843e.f31588d;
                        c01511 = new C01511((AuthToken) obj, null);
                        this.L$0 = mimiUser;
                        this.label = 3;
                        if (cVar.d(str, c01511, this) != coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return mimiUser;
                        mimiUser = (MimiUser) obj;
                        AuthApiClient authApiClient = this.this$0.f31586a;
                        String anonymousId = mimiUser.getAnonymousId();
                        this.L$0 = mimiUser;
                        this.label = 2;
                        obj = authApiClient.authenticate(anonymousId, "anonymous", this);
                        if (obj != coroutineSingletons) {
                            C1843e c1843e2 = this.this$0;
                            cVar = c1843e2.c.c;
                            str = c1843e2.f31588d;
                            c01511 = new C01511((AuthToken) obj, null);
                            this.L$0 = mimiUser;
                            this.label = 3;
                            if (cVar.d(str, c01511, this) != coroutineSingletons) {
                                return mimiUser;
                            }
                        }
                        return coroutineSingletons;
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
                    return new io.mimi.sdk.core.internal.update.a(c1843e.f31588d, new AnonymousClass1(c1843e, null), io.mimi.sdk.core.internal.update.b.c());
                }
            }.invoke()).a(c1843e.c.a(), continuationImpl);
        }
        if (mimiAuthRoute instanceof MimiAuthRoute.LoginAnonymously) {
            final String anonymousId = ((MimiAuthRoute.LoginAnonymously) mimiAuthRoute).getAnonymousId();
            final C1845g c1845g = this.f31604b;
            return ((io.mimi.sdk.core.internal.update.a) new p051dc.a() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginAnonymouslyUseCaseImpl$invoke$2

                /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.AuthenticationLoginAnonymouslyUseCaseImpl$invoke$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lio/mimi/sdk/core/model/MimiUser;"}, k = 3, mv = {1, 8, 0}, xi = 48)
                @Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationLoginAnonymouslyUseCaseImpl$invoke$2$1", f = "AuthenticationLoginAnonymouslyUseCase.kt", l = {28, 29, 31}, m = "invokeSuspend")
                public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
                    final /* synthetic */ String $anonymousId;
                    int label;
                    final /* synthetic */ C1845g this$0;

                    /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.AuthenticationLoginAnonymouslyUseCaseImpl$invoke$2$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/sdk/core/securestore/Tokens;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationLoginAnonymouslyUseCaseImpl$invoke$2$1$1", f = "AuthenticationLoginAnonymouslyUseCase.kt", l = {}, m = "invokeSuspend")
                    public static final class C01531 extends SuspendLambda implements Function2 {
                        final /* synthetic */ AuthToken $authToken;
                        /* synthetic */ Object L$0;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C01531(AuthToken authToken, Continuation<? super C01531> continuation) {
                            super(2, continuation);
                            this.$authToken = authToken;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            C01531 c01531 = new C01531(this.$authToken, continuation);
                            c01531.L$0 = obj;
                            return c01531;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.f.b(obj);
                            Function1 function1 = (Function1) this.L$0;
                            final AuthToken authToken = this.$authToken;
                            function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginAnonymouslyUseCaseImpl.invoke.2.1.1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Tokens invoke(Tokens tokens) {
                                    io.mimi.sdk.core.securestore.g gVar = Tokens.Companion;
                                    AuthToken authToken2 = authToken;
                                    gVar.getClass();
                                    return io.mimi.sdk.core.securestore.g.a(authToken2);
                                }
                            });
                            return kotlin.m.f33901a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Function1 function1, Continuation<? super kotlin.m> continuation) {
                            return ((C01531) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(C1845g c1845g, String str, Continuation<? super AnonymousClass1> continuation) {
                        super(1, continuation);
                        this.this$0 = c1845g;
                        this.$anonymousId = str;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, this.$anonymousId, continuation);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
                    
                        if (r8 == r0) goto L20;
                     */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Exception {
                        /*
                            r7 = this;
                            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                            int r1 = r7.label
                            r2 = 3
                            r3 = 2
                            r4 = 1
                            if (r1 == 0) goto L23
                            if (r1 == r4) goto L1f
                            if (r1 == r3) goto L1b
                            if (r1 != r2) goto L13
                            kotlin.f.b(r8)
                            goto L5d
                        L13:
                            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r8.<init>(r0)
                            throw r8
                        L1b:
                            kotlin.f.b(r8)
                            goto L50
                        L1f:
                            kotlin.f.b(r8)
                            goto L37
                        L23:
                            kotlin.f.b(r8)
                            io.mimi.sdk.core.internal.usecase.g r8 = r7.this$0
                            io.mimi.sdk.core.api.auth.AuthApiClient r8 = r8.f31592a
                            java.lang.String r1 = r7.$anonymousId
                            r7.label = r4
                            java.lang.String r4 = "anonymous"
                            java.lang.Object r8 = r8.authenticate(r1, r4, r7)
                            if (r8 != r0) goto L37
                            goto L5c
                        L37:
                            io.mimi.sdk.core.model.auth.AuthToken r8 = (io.mimi.sdk.core.model.auth.AuthToken) r8
                            io.mimi.sdk.core.internal.usecase.g r1 = r7.this$0
                            io.mimi.sdk.core.internal.user.b r4 = r1.c
                            io.mimi.sdk.common.observable.c r4 = r4.c
                            java.lang.String r1 = r1.f31594d
                            io.mimi.sdk.core.internal.usecase.AuthenticationLoginAnonymouslyUseCaseImpl$invoke$2$1$1 r5 = new io.mimi.sdk.core.internal.usecase.AuthenticationLoginAnonymouslyUseCaseImpl$invoke$2$1$1
                            r6 = 0
                            r5.<init>(r8, r6)
                            r7.label = r3
                            java.lang.Object r8 = r4.d(r1, r5, r7)
                            if (r8 != r0) goto L50
                            goto L5c
                        L50:
                            io.mimi.sdk.core.internal.usecase.g r8 = r7.this$0
                            io.mimi.sdk.core.api.users.UsersApiClient r8 = r8.f31593b
                            r7.label = r2
                            java.lang.Object r8 = r8.getUserProfile(r7)
                            if (r8 != r0) goto L5d
                        L5c:
                            return r0
                        L5d:
                            io.mimi.sdk.core.model.MimiUser r8 = (io.mimi.sdk.core.model.MimiUser) r8
                            return r8
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.core.internal.usecase.AuthenticationLoginAnonymouslyUseCaseImpl$invoke$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Continuation<? super MimiUser> continuation) {
                        return ((AnonymousClass1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public final io.mimi.sdk.core.internal.update.a invoke() {
                    return new io.mimi.sdk.core.internal.update.a(c1845g.f31594d, new AnonymousClass1(c1845g, anonymousId, null), io.mimi.sdk.core.internal.update.b.c());
                }
            }.invoke()).a(c1845g.c.a(), continuationImpl);
        }
        if (mimiAuthRoute instanceof MimiAuthRoute.Login) {
            C1846h c1846h = this.c;
            return c1846h.c.a().d(c1846h.f31597d, new AuthenticationLoginUseCaseImpl$invoke$2(c1846h, (MimiAuthRoute.Login) mimiAuthRoute, null), continuationImpl);
        }
        if (mimiAuthRoute instanceof MimiAuthRoute.SignUp) {
            C1848j c1848j = this.f31605d;
            return c1848j.c.a().d(c1848j.f31602d, new AuthenticationSignUpUseCaseImpl$invoke$2(c1848j, (MimiAuthRoute.SignUp) mimiAuthRoute, null), continuationImpl);
        }
        if (!(mimiAuthRoute instanceof MimiAuthRoute.DeviceAuthorization)) {
            throw new NoWhenBranchMatchedException();
        }
        C1844f c1844f = this.f31606e;
        return c1844f.c.a().d(c1844f.f31591d, new AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2(c1844f, (MimiAuthRoute.DeviceAuthorization) mimiAuthRoute, null), continuationImpl);
    }
}
