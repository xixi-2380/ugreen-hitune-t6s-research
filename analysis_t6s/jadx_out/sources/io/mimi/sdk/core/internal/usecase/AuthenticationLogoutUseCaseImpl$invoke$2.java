package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.securestore.Tokens;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00032.\u0010\u0004\u001a*\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00030\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "LOa/a;", "Lio/mimi/sdk/core/model/MimiUser;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationLogoutUseCaseImpl$invoke$2", f = "AuthenticationLogoutUseCase.kt", l = {21}, m = "invokeSuspend")
final class AuthenticationLogoutUseCaseImpl$invoke$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ C1847i this$0;

    /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.AuthenticationLogoutUseCaseImpl$invoke$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/sdk/core/securestore/Tokens;", "Lkotlin/m;", "doUpdateTokens", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.core.internal.usecase.AuthenticationLogoutUseCaseImpl$invoke$2$2", f = "AuthenticationLogoutUseCase.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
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
            ((Function1) this.L$0).invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLogoutUseCaseImpl.invoke.2.2.1
                @Override // kotlin.jvm.functions.Function1
                public final Tokens invoke(Tokens tokens) {
                    return null;
                }
            });
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Function1 function1, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationLogoutUseCaseImpl$invoke$2(C1847i c1847i, Continuation<? super AuthenticationLogoutUseCaseImpl$invoke$2> continuation) {
        super(2, continuation);
        this.this$0 = c1847i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        AuthenticationLogoutUseCaseImpl$invoke$2 authenticationLogoutUseCaseImpl$invoke$2 = new AuthenticationLogoutUseCaseImpl$invoke$2(this.this$0, continuation);
        authenticationLogoutUseCaseImpl$invoke$2.L$0 = obj;
        return authenticationLogoutUseCaseImpl$invoke$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            Function1 function2 = (Function1) this.L$0;
            function2.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLogoutUseCaseImpl$invoke$2.1
                @Override // kotlin.jvm.functions.Function1
                public final Oa.a invoke(Oa.a it) {
                    kotlin.jvm.internal.h.g(it, "it");
                    return Oa.a.a(it, null, Oa.d.f3920a, 1);
                }
            });
            C1847i c1847i = this.this$0;
            io.mimi.sdk.common.observable.c cVar = c1847i.f31598a.c;
            String str = c1847i.f31599b;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
            this.L$0 = function2;
            this.label = 1;
            if (cVar.d(str, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            function1 = function2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) this.L$0;
            kotlin.f.b(obj);
        }
        function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.AuthenticationLogoutUseCaseImpl$invoke$2.3
            @Override // kotlin.jvm.functions.Function1
            public final Oa.a invoke(Oa.a it) {
                kotlin.jvm.internal.h.g(it, "it");
                return new Oa.a(null, Oa.b.f3918a);
            }
        });
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<? super kotlin.m> continuation) {
        return ((AuthenticationLogoutUseCaseImpl$invoke$2) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
