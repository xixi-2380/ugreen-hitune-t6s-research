package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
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
@Wb.c(c = "androidx.compose.material3.InternalMutatorMutex$mutateWith$2", f = "InternalMutatorMutex.kt", l = {Opcodes.RETURN, 138}, m = "invokeSuspend")
final class InternalMutatorMutex$mutateWith$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $block;
    final /* synthetic */ MutatePriority $priority;
    final /* synthetic */ Object $receiver;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ C0637u1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalMutatorMutex$mutateWith$2(MutatePriority mutatePriority, C0637u1 c0637u1, Function2 function2, Object obj, Continuation<? super InternalMutatorMutex$mutateWith$2> continuation) {
        super(2, continuation);
        this.$priority = mutatePriority;
        this.this$0 = c0637u1;
        this.$block = function2;
        this.$receiver = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        InternalMutatorMutex$mutateWith$2 internalMutatorMutex$mutateWith$2 = new InternalMutatorMutex$mutateWith$2(this.$priority, this.this$0, this.$block, this.$receiver, continuation);
        internalMutatorMutex$mutateWith$2.L$0 = obj;
        return internalMutatorMutex$mutateWith$2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0637u1 c0637u1;
        Object obj2;
        C0632t1 c0632t1;
        kotlinx.coroutines.sync.a aVar;
        Function2 function2;
        C0637u1 c0637u2;
        Throwable th;
        C0632t1 c0632t2;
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
                    C0632t1 c0632t3 = new C0632t1(mutatePriority, (InterfaceC2117g0) fVar);
                    C0637u1.a(this.this$0, c0632t3);
                    c0637u1 = this.this$0;
                    kotlinx.coroutines.sync.d dVar = c0637u1.f10511b;
                    Function2 function3 = this.$block;
                    Object obj3 = this.$receiver;
                    this.L$0 = c0632t3;
                    this.L$1 = dVar;
                    this.L$2 = function3;
                    this.L$3 = obj3;
                    this.L$4 = c0637u1;
                    this.label = 1;
                    if (dVar.c(this) != coroutineSingletons) {
                        obj2 = obj3;
                        c0632t1 = c0632t3;
                        aVar = dVar;
                        function2 = function3;
                    }
                    return coroutineSingletons;
                }
                if (r3 != 1) {
                    if (r3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0637u2 = (C0637u1) this.L$2;
                    aVar = (kotlinx.coroutines.sync.a) this.L$1;
                    c0632t2 = (C0632t1) this.L$0;
                    try {
                        kotlin.f.b(obj);
                        atomicReference2 = c0637u2.f10510a;
                        while (!atomicReference2.compareAndSet(c0632t2, null) && atomicReference2.get() == c0632t2) {
                        }
                        ((kotlinx.coroutines.sync.d) aVar).e(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        atomicReference = c0637u2.f10510a;
                        while (!atomicReference.compareAndSet(c0632t2, null) && atomicReference.get() == c0632t2) {
                        }
                        throw th;
                    }
                }
                C0637u1 c0637u3 = (C0637u1) this.L$4;
                obj2 = this.L$3;
                function2 = (Function2) this.L$2;
                kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) this.L$1;
                c0632t1 = (C0632t1) this.L$0;
                kotlin.f.b(obj);
                c0637u1 = c0637u3;
                aVar = aVar2;
                this.L$0 = c0632t1;
                this.L$1 = aVar;
                this.L$2 = c0637u1;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 2;
                Object objInvoke = function2.invoke(obj2, this);
                if (objInvoke != coroutineSingletons) {
                    c0637u2 = c0637u1;
                    obj = objInvoke;
                    c0632t2 = c0632t1;
                    atomicReference2 = c0637u2.f10510a;
                    while (!atomicReference2.compareAndSet(c0632t2, null)) {
                    }
                    ((kotlinx.coroutines.sync.d) aVar).e(null);
                    return obj;
                }
                return coroutineSingletons;
            } catch (Throwable th3) {
                c0637u2 = c0637u1;
                th = th3;
                c0632t2 = c0632t1;
                atomicReference = c0637u2.f10510a;
                while (!atomicReference.compareAndSet(c0632t2, null)) {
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
        return ((InternalMutatorMutex$mutateWith$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
