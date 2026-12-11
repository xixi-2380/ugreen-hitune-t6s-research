package io.mimi.sdk.core.internal.graph;

import io.mimi.sdk.core.securestore.Tokens;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.graph.ApiClientModule$retrofit$2$blockingWriteTokens$1", f = "ApiClientModule.kt", l = {63}, m = "invokeSuspend")
final class ApiClientModule$retrofit$2$blockingWriteTokens$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ k $repositoryModule;
    final /* synthetic */ Tokens $tokens;
    int label;

    /* JADX INFO: renamed from: io.mimi.sdk.core.internal.graph.ApiClientModule$retrofit$2$blockingWriteTokens$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/sdk/core/securestore/Tokens;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.core.internal.graph.ApiClientModule$retrofit$2$blockingWriteTokens$1$1", f = "ApiClientModule.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Tokens $tokens;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Tokens tokens, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$tokens = tokens;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$tokens, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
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
            function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.graph.ApiClientModule.retrofit.2.blockingWriteTokens.1.1.1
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
            return ((AnonymousClass1) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiClientModule$retrofit$2$blockingWriteTokens$1(k kVar, Tokens tokens, Continuation<? super ApiClientModule$retrofit$2$blockingWriteTokens$1> continuation) {
        super(2, continuation);
        this.$repositoryModule = kVar;
        this.$tokens = tokens;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new ApiClientModule$retrofit$2$blockingWriteTokens$1(this.$repositoryModule, this.$tokens, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            io.mimi.sdk.common.observable.c cVar = this.$repositoryModule.b().c;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$tokens, null);
            this.label = 1;
            if (cVar.d("blockingWriteTokens", anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((ApiClientModule$retrofit$2$blockingWriteTokens$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
