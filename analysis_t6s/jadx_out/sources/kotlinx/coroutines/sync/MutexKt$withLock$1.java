package kotlinx.coroutines.sync;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = Opcodes.ARETURN)
@Wb.c(c = "kotlinx.coroutines.sync.MutexKt", f = "Mutex.kt", l = {120}, m = "withLock")
final class MutexKt$withLock$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public MutexKt$withLock$1(Continuation<? super MutexKt$withLock$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutexKt$withLock$1<T> mutexKt$withLock$1;
        this.result = obj;
        int i3 = this.label | Integer.MIN_VALUE;
        this.label = i3;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            mutexKt$withLock$1 = this;
        } else {
            mutexKt$withLock$1 = new MutexKt$withLock$1<>(this);
        }
        Object obj2 = mutexKt$withLock$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mutexKt$withLock$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            mutexKt$withLock$1.L$0 = null;
            mutexKt$withLock$1.L$1 = null;
            mutexKt$withLock$1.L$2 = null;
            mutexKt$withLock$1.label = 1;
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p051dc.a aVar = (p051dc.a) mutexKt$withLock$1.L$2;
        Object obj3 = mutexKt$withLock$1.L$1;
        a aVar2 = (a) mutexKt$withLock$1.L$0;
        kotlin.f.b(obj2);
        try {
            return aVar.invoke();
        } finally {
            ((d) aVar2).e(obj3);
        }
    }
}
