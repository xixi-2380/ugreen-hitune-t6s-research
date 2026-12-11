package androidx.compose.animation.core;

import com.alibaba.fastjson.asm.Opcodes;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.InterfaceC2117g0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008a@"}, d2 = {"T", "R", "Lkotlinx/coroutines/B;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.animation.core.MutatorMutex$mutateWith$2", f = "InternalMutatorMutex.kt", l = {Opcodes.INVOKESTATIC, 171}, m = "invokeSuspend")
final class MutatorMutex$mutateWith$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $block;
    final /* synthetic */ MutatePriority $priority;
    final /* synthetic */ Object $receiver;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ K this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutatorMutex$mutateWith$2(MutatePriority mutatePriority, K k, Function2 function2, Object obj, Continuation<? super MutatorMutex$mutateWith$2> continuation) {
        super(2, continuation);
        this.$priority = mutatePriority;
        this.this$0 = k;
        this.$block = function2;
        this.$receiver = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        MutatorMutex$mutateWith$2 mutatorMutex$mutateWith$2 = new MutatorMutex$mutateWith$2(this.$priority, this.this$0, this.$block, this.$receiver, continuation);
        mutatorMutex$mutateWith$2.L$0 = obj;
        return mutatorMutex$mutateWith$2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        K k;
        Object obj2;
        J j;
        kotlinx.coroutines.sync.a aVar;
        Function2 function2;
        K k2;
        Throwable th;
        J j2;
        AtomicReference atomicReference;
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
                    J j3 = new J(mutatePriority, (InterfaceC2117g0) fVar);
                    K.a(this.this$0, j3);
                    k = this.this$0;
                    kotlinx.coroutines.sync.d dVar = k.f8156b;
                    Function2 function3 = this.$block;
                    Object obj3 = this.$receiver;
                    this.L$0 = j3;
                    this.L$1 = dVar;
                    this.L$2 = function3;
                    this.L$3 = obj3;
                    this.L$4 = k;
                    this.label = 1;
                    if (dVar.c(this) != coroutineSingletons) {
                        obj2 = obj3;
                        j = j3;
                        aVar = dVar;
                        function2 = function3;
                    }
                    return coroutineSingletons;
                }
                if (r3 != 1) {
                    if (r3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    k2 = (K) this.L$2;
                    aVar = (kotlinx.coroutines.sync.a) this.L$1;
                    j2 = (J) this.L$0;
                    try {
                        kotlin.f.b(obj);
                        atomicReference2 = k2.f8155a;
                        while (!atomicReference2.compareAndSet(j2, null) && atomicReference2.get() == j2) {
                        }
                        ((kotlinx.coroutines.sync.d) aVar).e(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        atomicReference = k2.f8155a;
                        while (!atomicReference.compareAndSet(j2, null) && atomicReference.get() == j2) {
                        }
                        throw th;
                    }
                }
                K k10 = (K) this.L$4;
                obj2 = this.L$3;
                function2 = (Function2) this.L$2;
                kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) this.L$1;
                j = (J) this.L$0;
                kotlin.f.b(obj);
                k = k10;
                aVar = aVar2;
                this.L$0 = j;
                this.L$1 = aVar;
                this.L$2 = k;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 2;
                Object objInvoke = function2.invoke(obj2, this);
                if (objInvoke != coroutineSingletons) {
                    k2 = k;
                    obj = objInvoke;
                    j2 = j;
                    atomicReference2 = k2.f8155a;
                    while (!atomicReference2.compareAndSet(j2, null)) {
                    }
                    ((kotlinx.coroutines.sync.d) aVar).e(null);
                    return obj;
                }
                return coroutineSingletons;
            } catch (Throwable th3) {
                k2 = k;
                th = th3;
                j2 = j;
                atomicReference = k2.f8155a;
                while (!atomicReference.compareAndSet(j2, null)) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((kotlinx.coroutines.sync.d) r3).e(null);
            throw th4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<Object> continuation) {
        return ((MutatorMutex$mutateWith$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
