package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.MimiCoreException;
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
import org.apache.commons.codec.binary.BaseNCodec;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022.\u0010\u0004\u001a*\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00030\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "LOa/a;", "Lio/mimi/sdk/core/model/MimiUser;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)Lio/mimi/sdk/core/model/MimiUser;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2", f = "AuthenticationLoginUseCase.kt", l = {36, 52, 57, 61, BaseNCodec.MIME_CHUNK_SIZE, 82, 88}, m = "invokeSuspend")
final class AuthenticationLoginUseCaseImpl$invoke$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ MimiAuthRoute.Login $loginRoute;
    int I$0;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ C1846h this$0;

    /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2$10, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/sdk/core/securestore/Tokens;", "Lkotlin/m;", "doUpdateTokens", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2$10", f = "AuthenticationLoginUseCase.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass10 extends SuspendLambda implements Function2 {
        final /* synthetic */ Tokens $previousTokens;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(Tokens tokens, Continuation<? super AnonymousClass10> continuation) {
            super(2, continuation);
            this.$previousTokens = tokens;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass10 anonymousClass10 = new AnonymousClass10(this.$previousTokens, continuation);
            anonymousClass10.L$0 = obj;
            return anonymousClass10;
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
            function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl.invoke.2.10.1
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
            return ((AnonymousClass10) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/sdk/core/securestore/Tokens;", "Lkotlin/m;", "doUpdateTokens", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2$3", f = "AuthenticationLoginUseCase.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Tokens $tokens;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Tokens tokens, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$tokens = tokens;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$tokens, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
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
            function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl.invoke.2.3.1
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
            return ((AnonymousClass3) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/sdk/core/securestore/Tokens;", "Lkotlin/m;", "doUpdateTokens", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2$4", f = "AuthenticationLoginUseCase.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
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
            ((Function1) this.L$0).invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl.invoke.2.4.1
                @Override // kotlin.jvm.functions.Function1
                public final Tokens invoke(Tokens tokens) {
                    return null;
                }
            });
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Function1 function1, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass4) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2$8, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/sdk/core/securestore/Tokens;", "Lkotlin/m;", "doUpdateTokens", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2$8", f = "AuthenticationLoginUseCase.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass8 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass8(Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass8 anonymousClass8 = new AnonymousClass8(continuation);
            anonymousClass8.L$0 = obj;
            return anonymousClass8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ((Function1) this.L$0).invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl.invoke.2.8.1
                @Override // kotlin.jvm.functions.Function1
                public final Tokens invoke(Tokens tokens) {
                    return null;
                }
            });
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Function1 function1, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass8) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationLoginUseCaseImpl$invoke$2(C1846h c1846h, MimiAuthRoute.Login login, Continuation<? super AuthenticationLoginUseCaseImpl$invoke$2> continuation) {
        super(2, continuation);
        this.this$0 = c1846h;
        this.$loginRoute = login;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        AuthenticationLoginUseCaseImpl$invoke$2 authenticationLoginUseCaseImpl$invoke$2 = new AuthenticationLoginUseCaseImpl$invoke$2(this.this$0, this.$loginRoute, continuation);
        authenticationLoginUseCaseImpl$invoke$2.L$0 = obj;
        return authenticationLoginUseCaseImpl$invoke$2;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0111  */
    /* JADX WARN: Code duplicated, block: B:45:0x0113 A[Catch: Exception -> 0x0078, PHI: r0 r2 r4 r5 r13
  0x0113: PHI (r0v19 io.mimi.sdk.core.securestore.g) = (r0v16 io.mimi.sdk.core.securestore.g), (r0v25 io.mimi.sdk.core.securestore.g) binds: [B:43:0x010f, B:22:0x0073] A[DONT_GENERATE, DONT_INLINE]
  0x0113: PHI (r2v12 int) = (r2v11 int), (r2v13 int) binds: [B:43:0x010f, B:22:0x0073] A[DONT_GENERATE, DONT_INLINE]
  0x0113: PHI (r4v10 ??) = (r4v23 ??), (r4v24 ??) binds: [B:43:0x010f, B:22:0x0073] A[DONT_GENERATE, DONT_INLINE]
  0x0113: PHI (r5v6 kotlin.jvm.functions.Function1) = (r5v5 kotlin.jvm.functions.Function1), (r5v8 kotlin.jvm.functions.Function1) binds: [B:43:0x010f, B:22:0x0073] A[DONT_GENERATE, DONT_INLINE]
  0x0113: PHI (r13v34 java.lang.Object) = (r13v33 java.lang.Object), (r13v0 java.lang.Object) binds: [B:43:0x010f, B:22:0x0073] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {Exception -> 0x0078, blocks: (B:22:0x0073, B:45:0x0113, B:47:0x011c, B:42:0x00ee), top: B:81:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x013c A[Catch: Exception -> 0x003d, PHI: r2 r4 r5
  0x013c: PHI (r2v14 int) = (r2v12 int), (r2v15 int) binds: [B:48:0x0138, B:18:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x013c: PHI (r4v13 ??) = (r4v22 ??), (r4v16 ??) binds: [B:48:0x0138, B:18:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x013c: PHI (r5v9 kotlin.jvm.functions.Function1) = (r5v6 kotlin.jvm.functions.Function1), (r5v11 kotlin.jvm.functions.Function1) binds: [B:48:0x0138, B:18:0x005c] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {Exception -> 0x003d, blocks: (B:10:0x0038, B:53:0x0151, B:50:0x013c), top: B:81:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x014f  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ea  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [io.mimi.sdk.core.securestore.Tokens] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Function1 function1;
        Function1 function2;
        Function1 function3;
        io.mimi.sdk.common.observable.c cVar;
        String str;
        AnonymousClass4 anonymousClass4;
        Function1 function4;
        Function1 function5;
        Tokens tokens;
        ?? r5;
        io.mimi.sdk.core.securestore.g gVar;
        ?? r8;
        io.mimi.sdk.common.observable.c cVar2;
        String str2;
        AnonymousClass3 anonymousClass3;
        ?? r10;
        ?? r11;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = 1;
        try {
            try {
                try {
                    switch (this.label) {
                        case 0:
                            kotlin.f.b(obj);
                            function5 = (Function1) this.L$0;
                            function5.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.1
                                @Override // kotlin.jvm.functions.Function1
                                public final Oa.a invoke(Oa.a it) {
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return Oa.a.a(it, null, Oa.d.f3920a, 1);
                                }
                            });
                            MimiUser mimiUser = (MimiUser) ((Oa.a) this.this$0.c.a().f31322a.getValue()).f3916a;
                            tokens = (Tokens) this.this$0.c.c.f31322a.getValue();
                            if (mimiUser != null && mimiUser.getAnonymous()) {
                                UsersApiClient usersApiClient = this.this$0.f31596b;
                                String email = this.$loginRoute.getEmail();
                                String password = this.$loginRoute.getPassword();
                                this.L$0 = function5;
                                this.L$1 = tokens;
                                this.label = 1;
                                if (usersApiClient.mergeAnonymousUser(email, password, this) != coroutineSingletons) {
                                }
                                return coroutineSingletons;
                            }
                            i3 = 0;
                            function3 = function5;
                            r5 = tokens;
                            gVar = Tokens.Companion;
                            AuthApiClient authApiClient = this.this$0.f31595a;
                            String email2 = this.$loginRoute.getEmail();
                            String password2 = this.$loginRoute.getPassword();
                            this.L$0 = function3;
                            this.L$1 = r5;
                            this.L$2 = gVar;
                            this.I$0 = i3;
                            this.label = 2;
                            obj = authApiClient.authenticate(email2, password2, this);
                            r8 = r5;
                            if (obj == coroutineSingletons) {
                                AuthToken authToken = (AuthToken) obj;
                                try {
                                    gVar.getClass();
                                    Tokens tokensA = io.mimi.sdk.core.securestore.g.a(authToken);
                                    C1846h c1846h = this.this$0;
                                    cVar2 = c1846h.c.c;
                                    str2 = c1846h.f31597d;
                                    anonymousClass3 = new AnonymousClass3(tokensA, null);
                                    this.L$0 = function3;
                                    this.L$1 = r8;
                                    this.L$2 = null;
                                    this.I$0 = i3;
                                    this.label = 3;
                                    r10 = r8;
                                    if (cVar2.d(str2, anonymousClass3, this) != coroutineSingletons) {
                                        UsersApiClient usersApiClient2 = this.this$0.f31596b;
                                        this.L$0 = function3;
                                        this.L$1 = r10;
                                        this.I$0 = i3;
                                        this.label = 5;
                                        obj = usersApiClient2.getUserProfile(this);
                                        r11 = r10;
                                        if (obj == coroutineSingletons) {
                                        }
                                        final MimiUser mimiUser2 = (MimiUser) obj;
                                        function3.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.7
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Oa.a invoke(Oa.a it) {
                                                kotlin.jvm.internal.h.g(it, "it");
                                                return new Oa.a(mimiUser2, Oa.b.f3918a);
                                            }
                                        });
                                        return mimiUser2;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    if (i3 != 0) {
                                        function3.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.6
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Oa.a invoke(Oa.a it) {
                                                kotlin.jvm.internal.h.g(it, "it");
                                                return Oa.a.a(it, null, new Oa.c(e), 1);
                                            }
                                        });
                                        throw e;
                                    }
                                    C1846h c1846h2 = this.this$0;
                                    cVar = c1846h2.c.c;
                                    str = c1846h2.f31597d;
                                    anonymousClass4 = new AnonymousClass4(null);
                                    this.L$0 = function3;
                                    this.L$1 = e;
                                    this.L$2 = null;
                                    this.label = 4;
                                    if (cVar.d(str, anonymousClass4, this) != coroutineSingletons) {
                                        function4 = function3;
                                        final MimiCoreException.ForciblyLoggedOut forciblyLoggedOut = new MimiCoreException.ForciblyLoggedOut(true, null, e, 2, null);
                                        function4.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.5
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Oa.a invoke(Oa.a it) {
                                                kotlin.jvm.internal.h.g(it, "it");
                                                return new Oa.a(null, new Oa.c(forciblyLoggedOut));
                                            }
                                        });
                                        throw forciblyLoggedOut;
                                    }
                                }
                            }
                            return coroutineSingletons;
                        case 1:
                            tokens = (Tokens) this.L$1;
                            function5 = (Function1) this.L$0;
                            kotlin.f.b(obj);
                            function3 = function5;
                            r5 = tokens;
                            gVar = Tokens.Companion;
                            AuthApiClient authApiClient2 = this.this$0.f31595a;
                            String email3 = this.$loginRoute.getEmail();
                            String password3 = this.$loginRoute.getPassword();
                            this.L$0 = function3;
                            this.L$1 = r5;
                            this.L$2 = gVar;
                            this.I$0 = i3;
                            this.label = 2;
                            obj = authApiClient2.authenticate(email3, password3, this);
                            r8 = r5;
                            if (obj == coroutineSingletons) {
                                AuthToken authToken2 = (AuthToken) obj;
                                gVar.getClass();
                                Tokens tokensA2 = io.mimi.sdk.core.securestore.g.a(authToken2);
                                C1846h c1846h3 = this.this$0;
                                cVar2 = c1846h3.c.c;
                                str2 = c1846h3.f31597d;
                                anonymousClass3 = new AnonymousClass3(tokensA2, null);
                                this.L$0 = function3;
                                this.L$1 = r8;
                                this.L$2 = null;
                                this.I$0 = i3;
                                this.label = 3;
                                r10 = r8;
                                if (cVar2.d(str2, anonymousClass3, this) != coroutineSingletons) {
                                    UsersApiClient usersApiClient3 = this.this$0.f31596b;
                                    this.L$0 = function3;
                                    this.L$1 = r10;
                                    this.I$0 = i3;
                                    this.label = 5;
                                    obj = usersApiClient3.getUserProfile(this);
                                    r11 = r10;
                                    if (obj == coroutineSingletons) {
                                    }
                                    final MimiUser mimiUser3 = (MimiUser) obj;
                                    function3.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.7
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Oa.a invoke(Oa.a it) {
                                            kotlin.jvm.internal.h.g(it, "it");
                                            return new Oa.a(mimiUser3, Oa.b.f3918a);
                                        }
                                    });
                                    return mimiUser3;
                                }
                            }
                            return coroutineSingletons;
                        case 2:
                            i3 = this.I$0;
                            gVar = (io.mimi.sdk.core.securestore.g) this.L$2;
                            Tokens tokens2 = (Tokens) this.L$1;
                            function3 = (Function1) this.L$0;
                            kotlin.f.b(obj);
                            r8 = tokens2;
                            AuthToken authToken3 = (AuthToken) obj;
                            gVar.getClass();
                            Tokens tokensA3 = io.mimi.sdk.core.securestore.g.a(authToken3);
                            C1846h c1846h4 = this.this$0;
                            cVar2 = c1846h4.c.c;
                            str2 = c1846h4.f31597d;
                            anonymousClass3 = new AnonymousClass3(tokensA3, null);
                            this.L$0 = function3;
                            this.L$1 = r8;
                            this.L$2 = null;
                            this.I$0 = i3;
                            this.label = 3;
                            r10 = r8;
                            if (cVar2.d(str2, anonymousClass3, this) != coroutineSingletons) {
                                UsersApiClient usersApiClient4 = this.this$0.f31596b;
                                this.L$0 = function3;
                                this.L$1 = r10;
                                this.I$0 = i3;
                                this.label = 5;
                                obj = usersApiClient4.getUserProfile(this);
                                r11 = r10;
                                if (obj == coroutineSingletons) {
                                }
                                final MimiUser mimiUser4 = (MimiUser) obj;
                                function3.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.7
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Oa.a invoke(Oa.a it) {
                                        kotlin.jvm.internal.h.g(it, "it");
                                        return new Oa.a(mimiUser4, Oa.b.f3918a);
                                    }
                                });
                                return mimiUser4;
                            }
                            return coroutineSingletons;
                        case 3:
                            i3 = this.I$0;
                            Tokens tokens3 = (Tokens) this.L$1;
                            Function1 function6 = (Function1) this.L$0;
                            try {
                                kotlin.f.b(obj);
                                function3 = function6;
                                r10 = tokens3;
                                UsersApiClient usersApiClient5 = this.this$0.f31596b;
                                this.L$0 = function3;
                                this.L$1 = r10;
                                this.I$0 = i3;
                                this.label = 5;
                                obj = usersApiClient5.getUserProfile(this);
                                r11 = r10;
                                if (obj == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                final MimiUser mimiUser5 = (MimiUser) obj;
                                function3.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.7
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Oa.a invoke(Oa.a it) {
                                        kotlin.jvm.internal.h.g(it, "it");
                                        return new Oa.a(mimiUser5, Oa.b.f3918a);
                                    }
                                });
                                return mimiUser5;
                            } catch (Exception e11) {
                                e = e11;
                                function3 = function6;
                                if (i3 != 0) {
                                    function3.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.6
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Oa.a invoke(Oa.a it) {
                                            kotlin.jvm.internal.h.g(it, "it");
                                            return Oa.a.a(it, null, new Oa.c(e), 1);
                                        }
                                    });
                                    throw e;
                                }
                                C1846h c1846h5 = this.this$0;
                                cVar = c1846h5.c.c;
                                str = c1846h5.f31597d;
                                anonymousClass4 = new AnonymousClass4(null);
                                this.L$0 = function3;
                                this.L$1 = e;
                                this.L$2 = null;
                                this.label = 4;
                                if (cVar.d(str, anonymousClass4, this) != coroutineSingletons) {
                                    function4 = function3;
                                    final MimiCoreException.ForciblyLoggedOut forciblyLoggedOut2 = new MimiCoreException.ForciblyLoggedOut(true, null, e, 2, null);
                                    function4.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.5
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Oa.a invoke(Oa.a it) {
                                            kotlin.jvm.internal.h.g(it, "it");
                                            return new Oa.a(null, new Oa.c(forciblyLoggedOut2));
                                        }
                                    });
                                    throw forciblyLoggedOut2;
                                }
                            }
                        case 4:
                            e = (Exception) this.L$1;
                            function4 = (Function1) this.L$0;
                            kotlin.f.b(obj);
                            final MimiCoreException.ForciblyLoggedOut forciblyLoggedOut3 = new MimiCoreException.ForciblyLoggedOut(true, null, e, 2, null);
                            function4.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.5
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Oa.a invoke(Oa.a it) {
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return new Oa.a(null, new Oa.c(forciblyLoggedOut3));
                                }
                            });
                            throw forciblyLoggedOut3;
                        case 5:
                            i3 = this.I$0;
                            Tokens tokens4 = (Tokens) this.L$1;
                            function3 = (Function1) this.L$0;
                            kotlin.f.b(obj);
                            r11 = tokens4;
                            final MimiUser mimiUser6 = (MimiUser) obj;
                            function3.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.7
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Oa.a invoke(Oa.a it) {
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return new Oa.a(mimiUser6, Oa.b.f3918a);
                                }
                            });
                            return mimiUser6;
                        case 6:
                            e = (Exception) this.L$1;
                            function2 = (Function1) this.L$0;
                            kotlin.f.b(obj);
                            final MimiCoreException.ForciblyLoggedOut forciblyLoggedOut4 = new MimiCoreException.ForciblyLoggedOut(true, null, e, 2, null);
                            function2.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.9
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Oa.a invoke(Oa.a it) {
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return new Oa.a(null, new Oa.c(forciblyLoggedOut4));
                                }
                            });
                            throw forciblyLoggedOut4;
                        case 7:
                            e = (Exception) this.L$1;
                            function1 = (Function1) this.L$0;
                            kotlin.f.b(obj);
                            function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.11
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Oa.a invoke(Oa.a it) {
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return Oa.a.a(it, null, new Oa.c(e), 1);
                                }
                            });
                            throw e;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Exception e12) {
                    e = e12;
                    if (i3 != 0) {
                        C1846h c1846h6 = this.this$0;
                        io.mimi.sdk.common.observable.c cVar3 = c1846h6.c.c;
                        String str3 = c1846h6.f31597d;
                        AnonymousClass8 anonymousClass8 = new AnonymousClass8(null);
                        this.L$0 = function3;
                        this.L$1 = e;
                        this.label = 6;
                        if (cVar3.d(str3, anonymousClass8, this) != coroutineSingletons) {
                            function2 = function3;
                            final MimiCoreException.ForciblyLoggedOut forciblyLoggedOut5 = new MimiCoreException.ForciblyLoggedOut(true, null, e, 2, null);
                            function2.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.9
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Oa.a invoke(Oa.a it) {
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return new Oa.a(null, new Oa.c(forciblyLoggedOut5));
                                }
                            });
                            throw forciblyLoggedOut5;
                        }
                    } else {
                        C1846h c1846h7 = this.this$0;
                        io.mimi.sdk.common.observable.c cVar4 = c1846h7.c.c;
                        String str4 = c1846h7.f31597d;
                        AnonymousClass10 anonymousClass10 = new AnonymousClass10(r11, null);
                        this.L$0 = function3;
                        this.L$1 = e;
                        this.label = 7;
                        if (cVar4.d(str4, anonymousClass10, this) != coroutineSingletons) {
                            function1 = function3;
                        }
                    }
                    return coroutineSingletons;
                }
            } catch (Exception e13) {
                r5.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLoginUseCaseImpl$invoke$2.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Oa.a invoke(Oa.a it) {
                        kotlin.jvm.internal.h.g(it, "it");
                        return Oa.a.a(it, null, new Oa.c(e13), 1);
                    }
                });
                throw e13;
            }
        } catch (Exception e14) {
            e = e14;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<? super MimiUser> continuation) {
        return ((AuthenticationLoginUseCaseImpl$invoke$2) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
