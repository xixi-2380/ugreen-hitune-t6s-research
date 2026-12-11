package kotlinx.coroutines.rx3;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.channels.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = Opcodes.ARETURN)
@Wb.c(c = "kotlinx.coroutines.rx3.RxChannelKt", f = "RxChannel.kt", l = {95}, m = "collect")
final class RxChannelKt$collect$2<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public RxChannelKt$collect$2(Continuation<? super RxChannelKt$collect$2> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        int i3 = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i3 == 0) {
            kotlin.f.b(obj);
            new k();
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlinx.coroutines.channels.b bVar = (kotlinx.coroutines.channels.b) this.L$2;
        r rVar = (r) this.L$1;
        Function1 function1 = (Function1) this.L$0;
        try {
            kotlin.f.b(obj);
            while (((Boolean) obj).booleanValue()) {
                function1.invoke(bVar.c());
                this.L$0 = function1;
                this.L$1 = rVar;
                this.L$2 = bVar;
                this.label = 1;
                obj = bVar.a(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            rVar.a(null);
            return m.f33901a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l.e(rVar, th);
                throw th2;
            }
        }
    }
}
