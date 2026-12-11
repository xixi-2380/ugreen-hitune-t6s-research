package androidx.compose.foundation;

import com.realsil.sdk.dfu.DfuException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/N;", "LF/c;", "offset", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/foundation/gestures/N;LF/c;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.CombinedClickablePointerInputNode$pointerInput$4", f = "Clickable.kt", l = {DfuException.ERROR_GATT_INVALID_PDU}, m = "invokeSuspend")
final class CombinedClickablePointerInputNode$pointerInput$4 extends SuspendLambda implements p051dc.o {
    /* synthetic */ long J$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ C0534y this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinedClickablePointerInputNode$pointerInput$4(C0534y c0534y, Continuation<? super CombinedClickablePointerInputNode$pointerInput$4> continuation) {
        super(3, continuation);
        this.this$0 = c0534y;
    }

    @Override // p051dc.o
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m60invoked4ec7I((androidx.compose.foundation.gestures.N) obj, ((F.c) obj2).f1553a, (Continuation) obj3);
    }

    /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
    public final Object m60invoked4ec7I(androidx.compose.foundation.gestures.N n6, long j, Continuation<? super kotlin.m> continuation) {
        CombinedClickablePointerInputNode$pointerInput$4 combinedClickablePointerInputNode$pointerInput$4 = new CombinedClickablePointerInputNode$pointerInput$4(this.this$0, continuation);
        combinedClickablePointerInputNode$pointerInput$4.L$0 = n6;
        combinedClickablePointerInputNode$pointerInput$4.J$0 = j;
        return combinedClickablePointerInputNode$pointerInput$4.invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            androidx.compose.foundation.gestures.N n6 = (androidx.compose.foundation.gestures.N) this.L$0;
            long j = this.J$0;
            C0534y c0534y = this.this$0;
            if (c0534y.f8399p) {
                this.label = 1;
                if (c0534y.O0(n6, j, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return kotlin.m.f33901a;
    }
}
