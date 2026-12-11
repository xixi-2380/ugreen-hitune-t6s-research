package androidx.compose.foundation.gestures;

import androidx.compose.runtime.C0674e0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "androidx.compose.foundation.gestures.AnchoredDraggableState", f = "AnchoredDraggable.kt", l = {520}, m = "anchoredDrag")
final class AnchoredDraggableState$anchoredDrag$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C0427h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchoredDraggableState$anchoredDrag$1(C0427h c0427h, Continuation<? super AnchoredDraggableState$anchoredDrag$1> continuation) {
        super(continuation);
        this.this$0 = c0427h;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AnchoredDraggableState$anchoredDrag$1 anchoredDraggableState$anchoredDrag$1;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        C0427h c0427h = this.this$0;
        c0427h.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            anchoredDraggableState$anchoredDrag$1 = this;
        } else {
            anchoredDraggableState$anchoredDrag$1 = new AnchoredDraggableState$anchoredDrag$1(c0427h, this);
        }
        Object obj2 = anchoredDraggableState$anchoredDrag$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anchoredDraggableState$anchoredDrag$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj2);
                androidx.compose.foundation.Y y6 = c0427h.f8518e;
                AnchoredDraggableState$anchoredDrag$2 anchoredDraggableState$anchoredDrag$2 = new AnchoredDraggableState$anchoredDrag$2(c0427h, null, null);
                anchoredDraggableState$anchoredDrag$1.L$0 = c0427h;
                anchoredDraggableState$anchoredDrag$1.label = 1;
                if (y6.b(null, anchoredDraggableState$anchoredDrag$2, anchoredDraggableState$anchoredDrag$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0427h = (C0427h) anchoredDraggableState$anchoredDrag$1.L$0;
                kotlin.f.b(obj2);
            }
            E eC = c0427h.c();
            C0674e0 c0674e0 = c0427h.f8522i;
            Object objA = ((K) eC).a(c0674e0.k());
            if (objA != null && Math.abs(c0674e0.k() - ((K) c0427h.c()).c(objA)) <= 0.5f && ((Boolean) c0427h.f8517d.invoke(objA)).booleanValue()) {
                c0427h.f8519f.setValue(objA);
            }
            return kotlin.m.f33901a;
        } catch (Throwable th) {
            E eC2 = c0427h.c();
            C0674e0 c0674e1 = c0427h.f8522i;
            Object objA2 = ((K) eC2).a(c0674e1.k());
            if (objA2 != null && Math.abs(c0674e1.k() - ((K) c0427h.c()).c(objA2)) <= 0.5f && ((Boolean) c0427h.f8517d.invoke(objA2)).booleanValue()) {
                c0427h.f8519f.setValue(objA2);
            }
            throw th;
        }
    }
}
