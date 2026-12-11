package io.mimi.sdk.core.internal.scenario;

import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.securestore.Tokens;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00032.\u0010\u0004\u001a*\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00030\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "LOa/a;", "Lio/mimi/sdk/core/model/MimiUser;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.scenario.ClearUserOnTokenInvalidationScenario$apply$2$1", f = "ClearUserOnTokenInvalidationScenario.kt", l = {}, m = "invokeSuspend")
final class ClearUserOnTokenInvalidationScenario$apply$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ io.mimi.sdk.common.observable.c $userObservable;
    final /* synthetic */ Tokens $userTokens;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearUserOnTokenInvalidationScenario$apply$2$1(io.mimi.sdk.common.observable.c cVar, Tokens tokens, Continuation<? super ClearUserOnTokenInvalidationScenario$apply$2$1> continuation) {
        super(2, continuation);
        this.$userObservable = cVar;
        this.$userTokens = tokens;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        ClearUserOnTokenInvalidationScenario$apply$2$1 clearUserOnTokenInvalidationScenario$apply$2$1 = new ClearUserOnTokenInvalidationScenario$apply$2$1(this.$userObservable, this.$userTokens, continuation);
        clearUserOnTokenInvalidationScenario$apply$2$1.L$0 = obj;
        return clearUserOnTokenInvalidationScenario$apply$2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        Function1 function1 = (Function1) this.L$0;
        MimiUser mimiUser = (MimiUser) ((Oa.a) this.$userObservable.f31322a.getValue()).f3916a;
        if (this.$userTokens == null && mimiUser != null) {
            final Oa.c cVar = new Oa.c(new MimiCoreException.ForciblyLoggedOut(mimiUser.getAnonymous(), null, null, 6, null));
            function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.scenario.ClearUserOnTokenInvalidationScenario$apply$2$1.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Oa.a invoke(Oa.a it) {
                    kotlin.jvm.internal.h.g(it, "it");
                    return new Oa.a(null, cVar);
                }
            });
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<? super m> continuation) {
        return ((ClearUserOnTokenInvalidationScenario$apply$2$1) create(function1, continuation)).invokeSuspend(m.f33901a);
    }
}
