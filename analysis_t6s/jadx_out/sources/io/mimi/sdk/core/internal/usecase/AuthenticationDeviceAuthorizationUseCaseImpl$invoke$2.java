package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.auth.AuthApiClient;
import io.mimi.sdk.core.api.users.UsersApiClient;
import io.mimi.sdk.core.model.MimiAuthRoute;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.model.auth.AuthToken;
import io.mimi.sdk.core.model.auth.DeviceAuthorizationRequest;
import io.mimi.sdk.core.securestore.Tokens;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022.\u0010\u0004\u001a*\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00030\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "LOa/a;", "Lio/mimi/sdk/core/model/MimiUser;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)Lio/mimi/sdk/core/model/MimiUser;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2", f = "AuthenticationDeviceAuthorizationUseCase.kt", l = {39, 40, 42, 47}, m = "invokeSuspend")
final class AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ MimiAuthRoute.DeviceAuthorization $route;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ C1844f this$0;

    /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/sdk/core/securestore/Tokens;", "Lkotlin/m;", "doUpdateToken", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2$2", f = "AuthenticationDeviceAuthorizationUseCase.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ AuthToken $authToken;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AuthToken authToken, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$authToken = authToken;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$authToken, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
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
            function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl.invoke.2.2.1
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
            return ((AnonymousClass2) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/sdk/core/securestore/Tokens;", "Lkotlin/m;", "doUpdateToken", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2$4", f = "AuthenticationDeviceAuthorizationUseCase.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ Tokens $previousTokens;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Tokens tokens, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$previousTokens = tokens;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$previousTokens, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            Function1 function1 = (Function1) this.L$0;
            final Tokens tokens = this.$previousTokens;
            function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl.invoke.2.4.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Tokens invoke(Tokens tokens2) {
                    return tokens;
                }
            });
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Function1 function1, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass4) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2(C1844f c1844f, MimiAuthRoute.DeviceAuthorization deviceAuthorization, Continuation<? super AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2> continuation) {
        super(2, continuation);
        this.this$0 = c1844f;
        this.$route = deviceAuthorization;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2 authenticationDeviceAuthorizationUseCaseImpl$invoke$2 = new AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2(this.this$0, this.$route, continuation);
        authenticationDeviceAuthorizationUseCaseImpl$invoke$2.L$0 = obj;
        return authenticationDeviceAuthorizationUseCaseImpl$invoke$2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0107  */
    /* JADX WARN: Code duplicated, block: B:43:0x011e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0161  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Function1 function1;
        MimiUser mimiUser;
        Tokens tokens;
        int iIntValue;
        Object objAuthenticate;
        Tokens tokens2;
        AuthToken authToken;
        io.mimi.sdk.common.observable.c cVar;
        String str;
        AnonymousClass2 anonymousClass2;
        Tokens tokens3;
        MimiUser mimiUser2;
        Function1 function2;
        Object userProfile;
        io.mimi.sdk.common.observable.c cVar2;
        String str2;
        AnonymousClass4 anonymousClass4;
        final MimiUser mimiUser3;
        Function1 function3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            function1 = (Function1) this.L$0;
            function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2.1
                @Override // kotlin.jvm.functions.Function1
                public final Oa.a invoke(Oa.a it) {
                    kotlin.jvm.internal.h.g(it, "it");
                    return Oa.a.a(it, null, Oa.d.f3920a, 1);
                }
            });
            mimiUser = (MimiUser) ((Oa.a) this.this$0.c.a().f31322a.getValue()).f3916a;
            Tokens tokens4 = (Tokens) this.this$0.c.c.f31322a.getValue();
            try {
                DeviceAuthorizationRequest deviceAuthRequest = this.$route.getDeviceAuthRequest();
                Integer interval = deviceAuthRequest.getInterval();
                if (interval != null) {
                    iIntValue = interval.intValue();
                } else {
                    this.this$0.getClass();
                    iIntValue = 5;
                }
                int expiresIn = deviceAuthRequest.getExpiresIn() / iIntValue;
                AuthApiClient authApiClient = this.this$0.f31589a;
                this.L$0 = function1;
                this.L$1 = mimiUser;
                this.L$2 = tokens4;
                this.label = 1;
                objAuthenticate = authApiClient.authenticate(deviceAuthRequest, iIntValue, expiresIn, this);
                if (objAuthenticate != coroutineSingletons) {
                    tokens2 = tokens4;
                    authToken = (AuthToken) objAuthenticate;
                    C1844f c1844f = this.this$0;
                    cVar = c1844f.c.c;
                    str = c1844f.f31591d;
                    anonymousClass2 = new AnonymousClass2(authToken, null);
                    this.L$0 = function1;
                    this.L$1 = mimiUser;
                    this.L$2 = tokens2;
                    this.L$3 = authToken;
                    this.label = 2;
                    if (cVar.d(str, anonymousClass2, this) != coroutineSingletons) {
                        tokens3 = tokens2;
                        mimiUser2 = mimiUser;
                        function2 = function1;
                        UsersApiClient usersApiClient = this.this$0.f31590b;
                        this.L$0 = function2;
                        this.L$1 = mimiUser2;
                        this.L$2 = tokens3;
                        this.L$3 = authToken;
                        this.label = 3;
                        userProfile = usersApiClient.getUserProfile(this);
                        if (userProfile == coroutineSingletons) {
                        }
                        final MimiUser mimiUserCopy$default = MimiUser.copy$default((MimiUser) userProfile, null, null, null, null, null, null, false, authToken.getUser$libcore_release().getAnonymousId$libcore_release(), 127, null);
                        function2.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2.3
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Oa.a invoke(Oa.a it) {
                                kotlin.jvm.internal.h.g(it, "it");
                                return new Oa.a(mimiUserCopy$default, Oa.b.f3918a);
                            }
                        });
                        return mimiUserCopy$default;
                    }
                }
            } catch (Exception e10) {
                e = e10;
                tokens = tokens4;
                C1844f c1844f2 = this.this$0;
                cVar2 = c1844f2.c.c;
                str2 = c1844f2.f31591d;
                anonymousClass4 = new AnonymousClass4(tokens, null);
                this.L$0 = function1;
                this.L$1 = mimiUser;
                this.L$2 = e;
                this.L$3 = null;
                this.label = 4;
                if (cVar2.d(str2, anonymousClass4, this) != coroutineSingletons) {
                    mimiUser3 = mimiUser;
                    function3 = function1;
                    function3.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2.5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Oa.a invoke(Oa.a it) {
                            kotlin.jvm.internal.h.g(it, "it");
                            return new Oa.a(mimiUser3, new Oa.c(e));
                        }
                    });
                    throw e;
                }
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            tokens2 = (Tokens) this.L$2;
            mimiUser = (MimiUser) this.L$1;
            function1 = (Function1) this.L$0;
            try {
                kotlin.f.b(obj);
                objAuthenticate = obj;
                authToken = (AuthToken) objAuthenticate;
                C1844f c1844f3 = this.this$0;
                cVar = c1844f3.c.c;
                str = c1844f3.f31591d;
                anonymousClass2 = new AnonymousClass2(authToken, null);
                this.L$0 = function1;
                this.L$1 = mimiUser;
                this.L$2 = tokens2;
                this.L$3 = authToken;
                this.label = 2;
                if (cVar.d(str, anonymousClass2, this) != coroutineSingletons) {
                    tokens3 = tokens2;
                    mimiUser2 = mimiUser;
                    function2 = function1;
                    UsersApiClient usersApiClient2 = this.this$0.f31590b;
                    this.L$0 = function2;
                    this.L$1 = mimiUser2;
                    this.L$2 = tokens3;
                    this.L$3 = authToken;
                    this.label = 3;
                    userProfile = usersApiClient2.getUserProfile(this);
                    if (userProfile == coroutineSingletons) {
                    }
                    final MimiUser mimiUserCopy$default2 = MimiUser.copy$default((MimiUser) userProfile, null, null, null, null, null, null, false, authToken.getUser$libcore_release().getAnonymousId$libcore_release(), 127, null);
                    function2.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2.3
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Oa.a invoke(Oa.a it) {
                            kotlin.jvm.internal.h.g(it, "it");
                            return new Oa.a(mimiUserCopy$default2, Oa.b.f3918a);
                        }
                    });
                    return mimiUserCopy$default2;
                }
            } catch (Exception e11) {
                e = e11;
                tokens = tokens2;
                C1844f c1844f4 = this.this$0;
                cVar2 = c1844f4.c.c;
                str2 = c1844f4.f31591d;
                anonymousClass4 = new AnonymousClass4(tokens, null);
                this.L$0 = function1;
                this.L$1 = mimiUser;
                this.L$2 = e;
                this.L$3 = null;
                this.label = 4;
                if (cVar2.d(str2, anonymousClass4, this) != coroutineSingletons) {
                    mimiUser3 = mimiUser;
                    function3 = function1;
                    function3.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2.5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Oa.a invoke(Oa.a it) {
                            kotlin.jvm.internal.h.g(it, "it");
                            return new Oa.a(mimiUser3, new Oa.c(e));
                        }
                    });
                    throw e;
                }
            }
            return coroutineSingletons;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e = (Exception) this.L$2;
                mimiUser3 = (MimiUser) this.L$1;
                function3 = (Function1) this.L$0;
                kotlin.f.b(obj);
                function3.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2.5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Oa.a invoke(Oa.a it) {
                        kotlin.jvm.internal.h.g(it, "it");
                        return new Oa.a(mimiUser3, new Oa.c(e));
                    }
                });
                throw e;
            }
            authToken = (AuthToken) this.L$3;
            tokens = (Tokens) this.L$2;
            MimiUser mimiUser4 = (MimiUser) this.L$1;
            Function1 function4 = (Function1) this.L$0;
            try {
                kotlin.f.b(obj);
                function2 = function4;
                mimiUser2 = mimiUser4;
                tokens3 = tokens;
                userProfile = obj;
                final MimiUser mimiUserCopy$default3 = MimiUser.copy$default((MimiUser) userProfile, null, null, null, null, null, null, false, authToken.getUser$libcore_release().getAnonymousId$libcore_release(), 127, null);
                function2.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2.3
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Oa.a invoke(Oa.a it) {
                        kotlin.jvm.internal.h.g(it, "it");
                        return new Oa.a(mimiUserCopy$default3, Oa.b.f3918a);
                    }
                });
                return mimiUserCopy$default3;
            } catch (Exception e12) {
                e = e12;
                mimiUser = mimiUser4;
                function1 = function4;
                C1844f c1844f5 = this.this$0;
                cVar2 = c1844f5.c.c;
                str2 = c1844f5.f31591d;
                anonymousClass4 = new AnonymousClass4(tokens, null);
                this.L$0 = function1;
                this.L$1 = mimiUser;
                this.L$2 = e;
                this.L$3 = null;
                this.label = 4;
                if (cVar2.d(str2, anonymousClass4, this) != coroutineSingletons) {
                    mimiUser3 = mimiUser;
                    function3 = function1;
                    function3.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2.5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Oa.a invoke(Oa.a it) {
                            kotlin.jvm.internal.h.g(it, "it");
                            return new Oa.a(mimiUser3, new Oa.c(e));
                        }
                    });
                    throw e;
                }
                return coroutineSingletons;
            }
        }
        authToken = (AuthToken) this.L$3;
        tokens3 = (Tokens) this.L$2;
        mimiUser2 = (MimiUser) this.L$1;
        function2 = (Function1) this.L$0;
        try {
            kotlin.f.b(obj);
            UsersApiClient usersApiClient3 = this.this$0.f31590b;
            this.L$0 = function2;
            this.L$1 = mimiUser2;
            this.L$2 = tokens3;
            this.L$3 = authToken;
            this.label = 3;
            userProfile = usersApiClient3.getUserProfile(this);
            if (userProfile == coroutineSingletons) {
                return coroutineSingletons;
            }
            final MimiUser mimiUserCopy$default4 = MimiUser.copy$default((MimiUser) userProfile, null, null, null, null, null, null, false, authToken.getUser$libcore_release().getAnonymousId$libcore_release(), 127, null);
            function2.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2.3
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Oa.a invoke(Oa.a it) {
                    kotlin.jvm.internal.h.g(it, "it");
                    return new Oa.a(mimiUserCopy$default4, Oa.b.f3918a);
                }
            });
            return mimiUserCopy$default4;
        } catch (Exception e13) {
            e = e13;
            tokens = tokens3;
            function1 = function2;
            mimiUser = mimiUser2;
            C1844f c1844f6 = this.this$0;
            cVar2 = c1844f6.c.c;
            str2 = c1844f6.f31591d;
            anonymousClass4 = new AnonymousClass4(tokens, null);
            this.L$0 = function1;
            this.L$1 = mimiUser;
            this.L$2 = e;
            this.L$3 = null;
            this.label = 4;
            if (cVar2.d(str2, anonymousClass4, this) != coroutineSingletons) {
                mimiUser3 = mimiUser;
                function3 = function1;
                function3.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2.5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Oa.a invoke(Oa.a it) {
                        kotlin.jvm.internal.h.g(it, "it");
                        return new Oa.a(mimiUser3, new Oa.c(e));
                    }
                });
                throw e;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<? super MimiUser> continuation) {
        return ((AuthenticationDeviceAuthorizationUseCaseImpl$invoke$2) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
