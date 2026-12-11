package io.mimi.sdk.core.internal.update;

import Oa.d;
import Wb.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0005\u001a&\u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0002H\u008a@"}, d2 = {"T", "R", "Lkotlin/Function1;", "LOa/a;", "Lkotlin/m;", "doUpdate", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.core.internal.update.AsyncUpdate$applyTo$2", f = "Updates.kt", l = {25}, m = "invokeSuspend")
final class AsyncUpdate$applyTo$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncUpdate$applyTo$2(a aVar, Continuation<? super AsyncUpdate$applyTo$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        AsyncUpdate$applyTo$2 asyncUpdate$applyTo$2 = new AsyncUpdate$applyTo$2(this.this$0, continuation);
        asyncUpdate$applyTo$2.L$0 = obj;
        return asyncUpdate$applyTo$2;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(final Object obj) throws Exception {
        Function1 function1;
        Exception e10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            Function1 function2 = (Function1) this.L$0;
            try {
                function2.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.update.AsyncUpdate$applyTo$2.1
                    @Override // kotlin.jvm.functions.Function1
                    public final Oa.a invoke(Oa.a it) {
                        h.g(it, "it");
                        return Oa.a.a(it, null, d.f3920a, 1);
                    }
                });
                ?? r3 = this.this$0.f31553a;
                this.L$0 = function2;
                this.label = 1;
                Object objInvoke = r3.invoke(this);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                function1 = function2;
                obj = objInvoke;
            } catch (Exception e11) {
                function1 = function2;
                e10 = e11;
                final Exception exc = (Exception) this.this$0.c.invoke(e10);
                function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.update.AsyncUpdate$applyTo$2.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Oa.a invoke(Oa.a it) {
                        h.g(it, "it");
                        return Oa.a.a(it, null, new Oa.c(exc), 1);
                    }
                });
                throw exc;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) this.L$0;
            try {
                f.b(obj);
            } catch (Exception e12) {
                e10 = e12;
                final Exception exc2 = (Exception) this.this$0.c.invoke(e10);
                function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.update.AsyncUpdate$applyTo$2.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Oa.a invoke(Oa.a it) {
                        h.g(it, "it");
                        return Oa.a.a(it, null, new Oa.c(exc2), 1);
                    }
                });
                throw exc2;
            }
        }
        final a aVar = this.this$0;
        function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.update.AsyncUpdate$applyTo$2.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Oa.a invoke(Oa.a it) {
                h.g(it, "it");
                return new Oa.a(aVar.f31554b.invoke(it.f3916a, obj), Oa.b.f3918a);
            }
        });
        return obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<Object> continuation) {
        return ((AsyncUpdate$applyTo$2) create(function1, continuation)).invokeSuspend(m.f33901a);
    }
}
