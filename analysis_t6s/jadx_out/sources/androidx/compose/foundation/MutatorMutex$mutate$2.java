package androidx.compose.foundation;

import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.InterfaceC2117g0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"R", "Lkotlinx/coroutines/B;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.MutatorMutex$mutate$2", f = "MutatorMutex.kt", l = {220, OptionNumberRegistry.RESERVED_2}, m = "invokeSuspend")
final class MutatorMutex$mutate$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $block;
    final /* synthetic */ MutatePriority $priority;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ Y this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutatorMutex$mutate$2(MutatePriority mutatePriority, Y y6, Function1 function1, Continuation<? super MutatorMutex$mutate$2> continuation) {
        super(2, continuation);
        this.$priority = mutatePriority;
        this.this$0 = y6;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        MutatorMutex$mutate$2 mutatorMutex$mutate$2 = new MutatorMutex$mutate$2(this.$priority, this.this$0, this.$block, continuation);
        mutatorMutex$mutate$2.L$0 = obj;
        return mutatorMutex$mutate$2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Y y6;
        Function1 function1;
        X x;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        Y y10;
        Throwable th;
        X x8;
        AtomicReference atomicReference;
        kotlinx.coroutines.sync.a aVar3;
        AtomicReference atomicReference2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r3 = this.label;
        try {
            try {
                if (r3 == 0) {
                    kotlin.f.b(obj);
                    kotlinx.coroutines.B b10 = (kotlinx.coroutines.B) this.L$0;
                    MutatePriority mutatePriority = this.$priority;
                    kotlin.coroutines.f fVar = b10.J().get(C2134x.f35418b);
                    kotlin.jvm.internal.h.d(fVar);
                    X x10 = new X(mutatePriority, (InterfaceC2117g0) fVar);
                    Y.a(this.this$0, x10);
                    y6 = this.this$0;
                    kotlinx.coroutines.sync.d dVar = y6.f8388b;
                    Function1 function2 = this.$block;
                    this.L$0 = x10;
                    this.L$1 = dVar;
                    this.L$2 = function2;
                    this.L$3 = y6;
                    this.label = 1;
                    if (dVar.c(this) != coroutineSingletons) {
                        function1 = function2;
                        x = x10;
                        aVar = dVar;
                    }
                    return coroutineSingletons;
                }
                if (r3 != 1) {
                    if (r3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y10 = (Y) this.L$2;
                    kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) this.L$1;
                    x8 = (X) this.L$0;
                    try {
                        kotlin.f.b(obj);
                        aVar3 = aVar4;
                        atomicReference2 = y10.f8387a;
                        while (!atomicReference2.compareAndSet(x8, null) && atomicReference2.get() == x8) {
                        }
                        ((kotlinx.coroutines.sync.d) aVar3).e(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        atomicReference = y10.f8387a;
                        while (!atomicReference.compareAndSet(x8, null)) {
                        }
                        throw th;
                    }
                }
                Y y11 = (Y) this.L$3;
                function1 = (Function1) this.L$2;
                kotlinx.coroutines.sync.a aVar5 = (kotlinx.coroutines.sync.a) this.L$1;
                x = (X) this.L$0;
                kotlin.f.b(obj);
                y6 = y11;
                aVar = aVar5;
                this.L$0 = x;
                this.L$1 = aVar2;
                this.L$2 = y6;
                this.L$3 = null;
                this.label = 2;
                Object objInvoke = function1.invoke(this);
                if (objInvoke != coroutineSingletons) {
                    y10 = y6;
                    obj = objInvoke;
                    x8 = x;
                    aVar3 = aVar2;
                    atomicReference2 = y10.f8387a;
                    while (!atomicReference2.compareAndSet(x8, null)) {
                    }
                    ((kotlinx.coroutines.sync.d) aVar3).e(null);
                    return obj;
                }
                return coroutineSingletons;
            } catch (Throwable th3) {
                y10 = y6;
                th = th3;
                x8 = x;
                atomicReference = y10.f8387a;
                while (!atomicReference.compareAndSet(x8, null) && atomicReference.get() == x8) {
                }
                throw th;
            }
            aVar2 = aVar;
        } catch (Throwable th4) {
            ((kotlinx.coroutines.sync.d) r3).e(null);
            throw th4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<Object> continuation) {
        return ((MutatorMutex$mutate$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
