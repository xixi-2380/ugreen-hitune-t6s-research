package androidx.compose.foundation.text2.input.internal.selection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/b;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/b;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.text2.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2", f = "PressDownGesture.kt", l = {32, 38}, m = "invokeSuspend")
final class PressDownGestureKt$detectPressDownGesture$2 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ c $onDown;
    final /* synthetic */ p051dc.a $onUp;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PressDownGestureKt$detectPressDownGesture$2(c cVar, p051dc.a aVar, Continuation<? super PressDownGestureKt$detectPressDownGesture$2> continuation) {
        super(2, continuation);
        this.$onDown = cVar;
        this.$onUp = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        PressDownGestureKt$detectPressDownGesture$2 pressDownGestureKt$detectPressDownGesture$2 = new PressDownGestureKt$detectPressDownGesture$2(this.$onDown, this.$onUp, continuation);
        pressDownGestureKt$detectPressDownGesture$2.L$0 = obj;
        return pressDownGestureKt$detectPressDownGesture$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(androidx.compose.ui.input.pointer.b bVar, Continuation<? super m> continuation) {
        return ((PressDownGestureKt$detectPressDownGesture$2) create(bVar, continuation)).invokeSuspend(m.f33901a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        if (r12 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        if (r12 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0055 -> B:19:0x0058). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r1 = r11.L$1
            androidx.compose.ui.input.pointer.o r1 = (androidx.compose.ui.input.pointer.o) r1
            java.lang.Object r3 = r11.L$0
            androidx.compose.ui.input.pointer.b r3 = (androidx.compose.ui.input.pointer.b) r3
            kotlin.f.b(r12)
            goto L58
        L18:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L20:
            java.lang.Object r1 = r11.L$0
            androidx.compose.ui.input.pointer.b r1 = (androidx.compose.ui.input.pointer.b) r1
            kotlin.f.b(r12)
            goto L3c
        L28:
            kotlin.f.b(r12)
            java.lang.Object r12 = r11.L$0
            r1 = r12
            androidx.compose.ui.input.pointer.b r1 = (androidx.compose.ui.input.pointer.b) r1
            r11.L$0 = r1
            r11.label = r3
            r12 = 0
            java.lang.Object r12 = androidx.compose.foundation.gestures.c0.c(r1, r12, r11, r2)
            if (r12 != r0) goto L3c
            goto L57
        L3c:
            androidx.compose.ui.input.pointer.o r12 = (androidx.compose.ui.input.pointer.o) r12
            androidx.compose.foundation.text2.input.internal.selection.c r3 = r11.$onDown
            long r4 = r12.c
            r3.a(r4)
            dc.a r3 = r11.$onUp
            if (r3 == 0) goto L80
            r3 = r1
            r1 = r12
        L4b:
            r11.L$0 = r3
            r11.L$1 = r1
            r11.label = r2
            java.lang.Object r12 = androidx.compose.ui.input.pointer.b.h0(r3, r11)
            if (r12 != r0) goto L58
        L57:
            return r0
        L58:
            androidx.compose.ui.input.pointer.h r12 = (androidx.compose.ui.input.pointer.h) r12
            java.util.List r12 = r12.f11403a
            int r4 = r12.size()
            r5 = 0
        L61:
            if (r5 >= r4) goto L7b
            java.lang.Object r6 = r12.get(r5)
            androidx.compose.ui.input.pointer.o r6 = (androidx.compose.ui.input.pointer.o) r6
            long r7 = r6.f11411a
            long r9 = r1.f11411a
            boolean r7 = androidx.compose.ui.input.pointer.n.a(r7, r9)
            if (r7 == 0) goto L78
            boolean r6 = r6.f11413d
            if (r6 == 0) goto L78
            goto L4b
        L78:
            int r5 = r5 + 1
            goto L61
        L7b:
            dc.a r12 = r11.$onUp
            r12.invoke()
        L80:
            kotlin.m r12 = kotlin.m.f33901a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
