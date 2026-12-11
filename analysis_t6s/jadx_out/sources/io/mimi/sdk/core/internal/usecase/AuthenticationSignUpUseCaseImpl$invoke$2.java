package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.auth.AuthApiClient;
import io.mimi.sdk.core.api.users.UsersApiClient;
import io.mimi.sdk.core.model.MimiAuthRoute;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.model.auth.AuthToken;
import io.mimi.sdk.core.securestore.Tokens;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022.\u0010\u0004\u001a*\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00030\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "LOa/a;", "Lio/mimi/sdk/core/model/MimiUser;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)Lio/mimi/sdk/core/model/MimiUser;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl$invoke$2", f = "AuthenticationSignUpUseCase.kt", l = {35, 38, 40, 46, 52}, m = "invokeSuspend")
final class AuthenticationSignUpUseCaseImpl$invoke$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ MimiAuthRoute.SignUp $route;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ C1848j this$0;

    /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl$invoke$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/sdk/core/securestore/Tokens;", "Lkotlin/m;", "doUpdateTokens", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl$invoke$2$2", f = "AuthenticationSignUpUseCase.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Tokens $tokens;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Tokens tokens, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$tokens = tokens;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$tokens, continuation);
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
            final Tokens tokens = this.$tokens;
            function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl.invoke.2.2.1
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
            return ((AnonymousClass2) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl$invoke$2$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/sdk/core/securestore/Tokens;", "Lkotlin/m;", "doUpdateTokens", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl$invoke$2$4", f = "AuthenticationSignUpUseCase.kt", l = {}, m = "invokeSuspend")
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
            function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl.invoke.2.4.1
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
    public AuthenticationSignUpUseCaseImpl$invoke$2(C1848j c1848j, MimiAuthRoute.SignUp signUp, Continuation<? super AuthenticationSignUpUseCaseImpl$invoke$2> continuation) {
        super(2, continuation);
        this.this$0 = c1848j;
        this.$route = signUp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        AuthenticationSignUpUseCaseImpl$invoke$2 authenticationSignUpUseCaseImpl$invoke$2 = new AuthenticationSignUpUseCaseImpl$invoke$2(this.this$0, this.$route, continuation);
        authenticationSignUpUseCaseImpl$invoke$2.L$0 = obj;
        return authenticationSignUpUseCaseImpl$invoke$2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x012f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0163  */
    /* JADX WARN: Code duplicated, block: B:52:0x0181 A[Catch: Exception -> 0x0074, TryCatch #3 {Exception -> 0x0074, blocks: (B:18:0x006f, B:44:0x0168, B:50:0x0179, B:52:0x0181, B:55:0x0188, B:57:0x0190), top: B:79:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:56:0x018f  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ed  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x009e: MOVE (r7 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:159), block:B:26:0x009d */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x009f: MOVE (r4 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:160), block:B:26:0x009d */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v40, types: [T] */
    /* JADX WARN: Type inference failed for: r0v42, types: [T] */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v3, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        ?? r5;
        MimiUser mimiUser;
        final MimiUser mimiUser2;
        Function1 function1;
        Function1 function2;
        Tokens tokens;
        Object obj2;
        io.mimi.sdk.common.observable.c cVar;
        String str;
        AnonymousClass4 anonymousClass4;
        ?? r3;
        MimiUser mimiUser3;
        final ?? r8;
        Function1 function3;
        MimiUser mimiUser4;
        Object objCreateAnonymousUser;
        Ref$ObjectRef ref$ObjectRef;
        Tokens tokens2;
        Function1 function4;
        Ref$ObjectRef ref$ObjectRef2;
        MimiUser mimiUser5;
        io.mimi.sdk.core.securestore.g gVar;
        Object objAuthenticate;
        MimiUser mimiUser6;
        io.mimi.sdk.core.securestore.g gVar2;
        Function1 function5;
        MimiUser mimiUser7;
        Ref$ObjectRef ref$ObjectRef3;
        io.mimi.sdk.common.observable.c cVar2;
        String str2;
        AnonymousClass2 anonymousClass2;
        ?? r10;
        Ref$ObjectRef ref$ObjectRef4;
        String name;
        String name2;
        Object objRegisterAnonymousUser;
        final Ref$ObjectRef ref$ObjectRef5;
        Ref$ObjectRef ref$ObjectRef6;
        ?? r11;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                function3 = (Function1) this.L$0;
                function3.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl$invoke$2.1
                    @Override // kotlin.jvm.functions.Function1
                    public final Oa.a invoke(Oa.a it) {
                        kotlin.jvm.internal.h.g(it, "it");
                        return Oa.a.a(it, null, Oa.d.f3920a, 1);
                    }
                });
                mimiUser4 = (MimiUser) ((Oa.a) this.this$0.c.a().f31322a.getValue()).f3916a;
                tokens = (Tokens) this.this$0.c.c.f31322a.getValue();
                Ref$ObjectRef ref$ObjectRef7 = new Ref$ObjectRef();
                if (mimiUser4 == null) {
                    try {
                        UsersApiClient usersApiClient = this.this$0.f31601b;
                        this.L$0 = function3;
                        this.L$1 = mimiUser4;
                        this.L$2 = tokens;
                        this.L$3 = ref$ObjectRef7;
                        this.label = 1;
                        objCreateAnonymousUser = usersApiClient.createAnonymousUser(this);
                        if (objCreateAnonymousUser != coroutineSingletons) {
                            ref$ObjectRef = ref$ObjectRef7;
                            mimiUser5 = (MimiUser) objCreateAnonymousUser;
                            gVar = Tokens.Companion;
                            AuthApiClient authApiClient = this.this$0.f31600a;
                            String anonymousId = mimiUser5.getAnonymousId();
                            this.L$0 = function3;
                            this.L$1 = mimiUser4;
                            this.L$2 = tokens;
                            this.L$3 = ref$ObjectRef;
                            this.L$4 = mimiUser5;
                            this.L$5 = gVar;
                            this.label = 2;
                            objAuthenticate = authApiClient.authenticate(anonymousId, "anonymous", this);
                            if (objAuthenticate != coroutineSingletons) {
                                Ref$ObjectRef ref$ObjectRef8 = ref$ObjectRef;
                                mimiUser6 = mimiUser5;
                                gVar2 = gVar;
                                function5 = function3;
                                mimiUser7 = mimiUser4;
                                ref$ObjectRef3 = ref$ObjectRef8;
                                gVar2.getClass();
                                Tokens tokensA = io.mimi.sdk.core.securestore.g.a((AuthToken) objAuthenticate);
                                C1848j c1848j = this.this$0;
                                cVar2 = c1848j.c.c;
                                str2 = c1848j.f31602d;
                                anonymousClass2 = new AnonymousClass2(tokensA, null);
                                this.L$0 = function5;
                                this.L$1 = mimiUser7;
                                this.L$2 = tokens;
                                this.L$3 = ref$ObjectRef3;
                                this.L$4 = mimiUser6;
                                this.L$5 = null;
                                this.label = 3;
                                if (cVar2.d(str2, anonymousClass2, this) != coroutineSingletons) {
                                    r10 = mimiUser6;
                                    tokens2 = tokens;
                                    ref$ObjectRef4 = ref$ObjectRef3;
                                    mimiUser2 = mimiUser7;
                                    function4 = function5;
                                    ref$ObjectRef4.element = r10;
                                    ref$ObjectRef2 = ref$ObjectRef4;
                                    name = this.$route.getName();
                                    if (name != null) {
                                        name2 = null;
                                    } else {
                                        name2 = null;
                                    }
                                    UsersApiClient usersApiClient2 = this.this$0.f31601b;
                                    String email = this.$route.getEmail();
                                    String password = this.$route.getPassword();
                                    this.L$0 = function4;
                                    this.L$1 = mimiUser2;
                                    this.L$2 = tokens2;
                                    this.L$3 = ref$ObjectRef2;
                                    this.L$4 = ref$ObjectRef2;
                                    this.label = 4;
                                    objRegisterAnonymousUser = usersApiClient2.registerAnonymousUser(name2, email, password, this);
                                    if (objRegisterAnonymousUser != coroutineSingletons) {
                                        ref$ObjectRef5 = ref$ObjectRef2;
                                        r11 = objRegisterAnonymousUser;
                                        ref$ObjectRef6 = ref$ObjectRef2;
                                        ref$ObjectRef6.element = r11;
                                        function4.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl$invoke$2.3
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Oa.a invoke(Oa.a it) {
                                                kotlin.jvm.internal.h.g(it, "it");
                                                return new Oa.a(ref$ObjectRef5.element, Oa.b.f3918a);
                                            }
                                        });
                                        return (MimiUser) ref$ObjectRef5.element;
                                    }
                                }
                            }
                        }
                    } catch (Exception e10) {
                        e = e10;
                        mimiUser2 = mimiUser4;
                        function2 = function3;
                        r5 = ref$ObjectRef7;
                    }
                } else {
                    tokens2 = tokens;
                    mimiUser2 = mimiUser4;
                    function4 = function3;
                    ref$ObjectRef2 = ref$ObjectRef7;
                    name = this.$route.getName();
                    if (name != null) {
                        name2 = null;
                    } else {
                        name2 = null;
                    }
                    UsersApiClient usersApiClient3 = this.this$0.f31601b;
                    String email2 = this.$route.getEmail();
                    String password2 = this.$route.getPassword();
                    this.L$0 = function4;
                    this.L$1 = mimiUser2;
                    this.L$2 = tokens2;
                    this.L$3 = ref$ObjectRef2;
                    this.L$4 = ref$ObjectRef2;
                    this.label = 4;
                    objRegisterAnonymousUser = usersApiClient3.registerAnonymousUser(name2, email2, password2, this);
                    if (objRegisterAnonymousUser != coroutineSingletons) {
                        ref$ObjectRef5 = ref$ObjectRef2;
                        r11 = objRegisterAnonymousUser;
                        ref$ObjectRef6 = ref$ObjectRef2;
                        ref$ObjectRef6.element = r11;
                        function4.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl$invoke$2.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Oa.a invoke(Oa.a it) {
                                kotlin.jvm.internal.h.g(it, "it");
                                return new Oa.a(ref$ObjectRef5.element, Oa.b.f3918a);
                            }
                        });
                        return (MimiUser) ref$ObjectRef5.element;
                    }
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                ref$ObjectRef = (Ref$ObjectRef) this.L$3;
                tokens = (Tokens) this.L$2;
                mimiUser4 = (MimiUser) this.L$1;
                function3 = (Function1) this.L$0;
                kotlin.f.b(obj);
                objCreateAnonymousUser = obj;
                mimiUser5 = (MimiUser) objCreateAnonymousUser;
                gVar = Tokens.Companion;
                AuthApiClient authApiClient2 = this.this$0.f31600a;
                String anonymousId2 = mimiUser5.getAnonymousId();
                this.L$0 = function3;
                this.L$1 = mimiUser4;
                this.L$2 = tokens;
                this.L$3 = ref$ObjectRef;
                this.L$4 = mimiUser5;
                this.L$5 = gVar;
                this.label = 2;
                objAuthenticate = authApiClient2.authenticate(anonymousId2, "anonymous", this);
                if (objAuthenticate != coroutineSingletons) {
                    Ref$ObjectRef ref$ObjectRef9 = ref$ObjectRef;
                    mimiUser6 = mimiUser5;
                    gVar2 = gVar;
                    function5 = function3;
                    mimiUser7 = mimiUser4;
                    ref$ObjectRef3 = ref$ObjectRef9;
                    gVar2.getClass();
                    Tokens tokensA2 = io.mimi.sdk.core.securestore.g.a((AuthToken) objAuthenticate);
                    C1848j c1848j2 = this.this$0;
                    cVar2 = c1848j2.c.c;
                    str2 = c1848j2.f31602d;
                    anonymousClass2 = new AnonymousClass2(tokensA2, null);
                    this.L$0 = function5;
                    this.L$1 = mimiUser7;
                    this.L$2 = tokens;
                    this.L$3 = ref$ObjectRef3;
                    this.L$4 = mimiUser6;
                    this.L$5 = null;
                    this.label = 3;
                    if (cVar2.d(str2, anonymousClass2, this) != coroutineSingletons) {
                        r10 = mimiUser6;
                        tokens2 = tokens;
                        ref$ObjectRef4 = ref$ObjectRef3;
                        mimiUser2 = mimiUser7;
                        function4 = function5;
                        ref$ObjectRef4.element = r10;
                        ref$ObjectRef2 = ref$ObjectRef4;
                        name = this.$route.getName();
                        if (name != null) {
                            name2 = null;
                        } else {
                            name2 = null;
                        }
                        UsersApiClient usersApiClient4 = this.this$0.f31601b;
                        String email3 = this.$route.getEmail();
                        String password3 = this.$route.getPassword();
                        this.L$0 = function4;
                        this.L$1 = mimiUser2;
                        this.L$2 = tokens2;
                        this.L$3 = ref$ObjectRef2;
                        this.L$4 = ref$ObjectRef2;
                        this.label = 4;
                        objRegisterAnonymousUser = usersApiClient4.registerAnonymousUser(name2, email3, password3, this);
                        if (objRegisterAnonymousUser != coroutineSingletons) {
                            ref$ObjectRef5 = ref$ObjectRef2;
                            r11 = objRegisterAnonymousUser;
                            ref$ObjectRef6 = ref$ObjectRef2;
                            ref$ObjectRef6.element = r11;
                            function4.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl$invoke$2.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Oa.a invoke(Oa.a it) {
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return new Oa.a(ref$ObjectRef5.element, Oa.b.f3918a);
                                }
                            });
                            return (MimiUser) ref$ObjectRef5.element;
                        }
                    }
                }
                return coroutineSingletons;
            }
            if (i3 == 2) {
                gVar2 = (io.mimi.sdk.core.securestore.g) this.L$5;
                MimiUser mimiUser8 = (MimiUser) this.L$4;
                Ref$ObjectRef ref$ObjectRef10 = (Ref$ObjectRef) this.L$3;
                tokens = (Tokens) this.L$2;
                MimiUser mimiUser9 = (MimiUser) this.L$1;
                Function1 function6 = (Function1) this.L$0;
                kotlin.f.b(obj);
                function5 = function6;
                mimiUser7 = mimiUser9;
                ref$ObjectRef3 = ref$ObjectRef10;
                mimiUser6 = mimiUser8;
                objAuthenticate = obj;
                try {
                    gVar2.getClass();
                    Tokens tokensA3 = io.mimi.sdk.core.securestore.g.a((AuthToken) objAuthenticate);
                    C1848j c1848j3 = this.this$0;
                    cVar2 = c1848j3.c.c;
                    str2 = c1848j3.f31602d;
                    anonymousClass2 = new AnonymousClass2(tokensA3, null);
                    this.L$0 = function5;
                    this.L$1 = mimiUser7;
                    this.L$2 = tokens;
                    this.L$3 = ref$ObjectRef3;
                    this.L$4 = mimiUser6;
                    this.L$5 = null;
                    this.label = 3;
                    if (cVar2.d(str2, anonymousClass2, this) != coroutineSingletons) {
                        r10 = mimiUser6;
                        tokens2 = tokens;
                        ref$ObjectRef4 = ref$ObjectRef3;
                        mimiUser2 = mimiUser7;
                        function4 = function5;
                        ref$ObjectRef4.element = r10;
                        ref$ObjectRef2 = ref$ObjectRef4;
                        name = this.$route.getName();
                        if (name != null) {
                            name2 = null;
                        } else {
                            name2 = null;
                        }
                        UsersApiClient usersApiClient5 = this.this$0.f31601b;
                        String email4 = this.$route.getEmail();
                        String password4 = this.$route.getPassword();
                        this.L$0 = function4;
                        this.L$1 = mimiUser2;
                        this.L$2 = tokens2;
                        this.L$3 = ref$ObjectRef2;
                        this.L$4 = ref$ObjectRef2;
                        this.label = 4;
                        objRegisterAnonymousUser = usersApiClient5.registerAnonymousUser(name2, email4, password4, this);
                        if (objRegisterAnonymousUser != coroutineSingletons) {
                            ref$ObjectRef5 = ref$ObjectRef2;
                            r11 = objRegisterAnonymousUser;
                            ref$ObjectRef6 = ref$ObjectRef2;
                            ref$ObjectRef6.element = r11;
                            function4.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl$invoke$2.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Oa.a invoke(Oa.a it) {
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return new Oa.a(ref$ObjectRef5.element, Oa.b.f3918a);
                                }
                            });
                            return (MimiUser) ref$ObjectRef5.element;
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                    r5 = ref$ObjectRef3;
                    mimiUser2 = mimiUser7;
                    function2 = function5;
                    obj2 = r5.element;
                    r8 = r5;
                    if (obj2 == null) {
                        C1848j c1848j4 = this.this$0;
                        cVar = c1848j4.c.c;
                        str = c1848j4.f31602d;
                        anonymousClass4 = new AnonymousClass4(tokens, null);
                        this.L$0 = function2;
                        this.L$1 = mimiUser2;
                        this.L$2 = r5;
                        this.L$3 = e;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 5;
                        if (cVar.d(str, anonymousClass4, this) != coroutineSingletons) {
                            r3 = r5;
                            mimiUser3 = mimiUser2;
                            r8 = r3;
                            mimiUser2 = mimiUser3;
                        }
                    }
                    function2.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl$invoke$2.5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Oa.a invoke(Oa.a it) {
                            kotlin.jvm.internal.h.g(it, "it");
                            MimiUser mimiUser10 = r8.element;
                            if (mimiUser10 == null) {
                                mimiUser10 = mimiUser2;
                            }
                            return new Oa.a(mimiUser10, new Oa.c(e));
                        }
                    });
                    throw e;
                }
                return coroutineSingletons;
            }
            if (i3 == 3) {
                MimiUser mimiUser10 = (MimiUser) this.L$4;
                ref$ObjectRef2 = (Ref$ObjectRef) this.L$3;
                tokens2 = (Tokens) this.L$2;
                mimiUser2 = (MimiUser) this.L$1;
                function4 = (Function1) this.L$0;
                try {
                    kotlin.f.b(obj);
                    r10 = mimiUser10;
                    ref$ObjectRef4 = ref$ObjectRef2;
                    ref$ObjectRef4.element = r10;
                    ref$ObjectRef2 = ref$ObjectRef4;
                    name = this.$route.getName();
                    if (name != null || name.length() == 0) {
                        name2 = null;
                    } else {
                        name2 = this.$route.getName();
                    }
                    UsersApiClient usersApiClient6 = this.this$0.f31601b;
                    String email5 = this.$route.getEmail();
                    String password5 = this.$route.getPassword();
                    this.L$0 = function4;
                    this.L$1 = mimiUser2;
                    this.L$2 = tokens2;
                    this.L$3 = ref$ObjectRef2;
                    this.L$4 = ref$ObjectRef2;
                    this.label = 4;
                    objRegisterAnonymousUser = usersApiClient6.registerAnonymousUser(name2, email5, password5, this);
                    if (objRegisterAnonymousUser != coroutineSingletons) {
                        ref$ObjectRef5 = ref$ObjectRef2;
                        r11 = objRegisterAnonymousUser;
                        ref$ObjectRef6 = ref$ObjectRef2;
                    }
                } catch (Exception e12) {
                    e = e12;
                }
                return coroutineSingletons;
            }
            if (i3 != 4) {
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e = (Exception) this.L$3;
                Ref$ObjectRef ref$ObjectRef11 = (Ref$ObjectRef) this.L$2;
                mimiUser3 = (MimiUser) this.L$1;
                function2 = (Function1) this.L$0;
                kotlin.f.b(obj);
                r3 = ref$ObjectRef11;
                r8 = r3;
                mimiUser2 = mimiUser3;
                function2.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl$invoke$2.5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Oa.a invoke(Oa.a it) {
                        kotlin.jvm.internal.h.g(it, "it");
                        MimiUser mimiUser11 = r8.element;
                        if (mimiUser11 == null) {
                            mimiUser11 = mimiUser2;
                        }
                        return new Oa.a(mimiUser11, new Oa.c(e));
                    }
                });
                throw e;
            }
            Ref$ObjectRef ref$ObjectRef12 = (Ref$ObjectRef) this.L$4;
            Ref$ObjectRef ref$ObjectRef13 = (Ref$ObjectRef) this.L$3;
            Tokens tokens3 = (Tokens) this.L$2;
            MimiUser mimiUser11 = (MimiUser) this.L$1;
            Function1 function7 = (Function1) this.L$0;
            try {
                kotlin.f.b(obj);
                function4 = function7;
                mimiUser2 = mimiUser11;
                tokens2 = tokens3;
                ref$ObjectRef6 = ref$ObjectRef12;
                r11 = obj;
                ref$ObjectRef5 = ref$ObjectRef13;
            } catch (Exception e13) {
                e = e13;
                tokens = tokens3;
                r5 = ref$ObjectRef13;
                function2 = function7;
                mimiUser2 = mimiUser11;
            }
            try {
                ref$ObjectRef6.element = r11;
                function4.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl$invoke$2.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Oa.a invoke(Oa.a it) {
                        kotlin.jvm.internal.h.g(it, "it");
                        return new Oa.a(ref$ObjectRef5.element, Oa.b.f3918a);
                    }
                });
                return (MimiUser) ref$ObjectRef5.element;
            } catch (Exception e14) {
                e = e14;
                ref$ObjectRef2 = ref$ObjectRef5;
            }
            function2 = function4;
            tokens = tokens2;
            r5 = ref$ObjectRef2;
        } catch (Exception e15) {
            e = e15;
            r5 = 1;
            mimiUser2 = mimiUser;
            function2 = function1;
        }
        obj2 = r5.element;
        r8 = r5;
        if (obj2 == null) {
            C1848j c1848j5 = this.this$0;
            cVar = c1848j5.c.c;
            str = c1848j5.f31602d;
            anonymousClass4 = new AnonymousClass4(tokens, null);
            this.L$0 = function2;
            this.L$1 = mimiUser2;
            this.L$2 = r5;
            this.L$3 = e;
            this.L$4 = null;
            this.L$5 = null;
            this.label = 5;
            if (cVar.d(str, anonymousClass4, this) != coroutineSingletons) {
                r3 = r5;
                mimiUser3 = mimiUser2;
                r8 = r3;
                mimiUser2 = mimiUser3;
            }
            return coroutineSingletons;
        }
        function2.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationSignUpUseCaseImpl$invoke$2.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Oa.a invoke(Oa.a it) {
                kotlin.jvm.internal.h.g(it, "it");
                MimiUser mimiUser12 = r8.element;
                if (mimiUser12 == null) {
                    mimiUser12 = mimiUser2;
                }
                return new Oa.a(mimiUser12, new Oa.c(e));
            }
        });
        throw e;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<? super MimiUser> continuation) {
        return ((AuthenticationSignUpUseCaseImpl$invoke$2) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
