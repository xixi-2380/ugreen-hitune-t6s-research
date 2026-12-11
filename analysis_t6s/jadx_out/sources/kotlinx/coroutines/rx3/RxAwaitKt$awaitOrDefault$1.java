package kotlinx.coroutines.rx3;

import com.jieli.lib.gif.GifError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@Wb.c(c = "kotlinx.coroutines.rx3.RxAwaitKt", f = "RxAwait.kt", l = {GifError.ERR_NO_IMAG_DSCR}, m = "awaitOrDefault")
final class RxAwaitKt$awaitOrDefault$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public RxAwaitKt$awaitOrDefault$1(Continuation<? super RxAwaitKt$awaitOrDefault$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        int i3 = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = this.L$0;
            kotlin.f.b(obj);
            return obj == null ? obj2 : obj;
        }
        kotlin.f.b(obj);
        this.L$0 = null;
        this.label = 1;
        new C2122k(1, J.c.J(this)).r();
        throw null;
    }
}
