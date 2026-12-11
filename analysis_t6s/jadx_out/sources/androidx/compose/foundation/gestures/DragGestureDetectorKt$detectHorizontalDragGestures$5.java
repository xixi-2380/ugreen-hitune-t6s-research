package androidx.compose.foundation.gestures;

import com.baidu.platform.comapi.UIMsg;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/b;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/b;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5", f = "DragGestureDetector.kt", l = {538, UIMsg.MsgDefine.MSG_NETWORK_CHANNEL, UIMsg.MsgDefine.MSG_LOG_GESTURE}, m = "invokeSuspend")
final class DragGestureDetectorKt$detectHorizontalDragGestures$5 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ p051dc.a $onDragCancel;
    final /* synthetic */ p051dc.a $onDragEnd;
    final /* synthetic */ Function1 $onDragStart;
    final /* synthetic */ Function2 $onHorizontalDrag;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$detectHorizontalDragGestures$5(Function1 function1, Function2 function2, p051dc.a aVar, p051dc.a aVar2, Continuation<? super DragGestureDetectorKt$detectHorizontalDragGestures$5> continuation) {
        super(2, continuation);
        this.$onDragStart = function1;
        this.$onHorizontalDrag = function2;
        this.$onDragEnd = aVar;
        this.$onDragCancel = aVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        DragGestureDetectorKt$detectHorizontalDragGestures$5 dragGestureDetectorKt$detectHorizontalDragGestures$5 = new DragGestureDetectorKt$detectHorizontalDragGestures$5(this.$onDragStart, this.$onHorizontalDrag, this.$onDragEnd, this.$onDragCancel, continuation);
        dragGestureDetectorKt$detectHorizontalDragGestures$5.L$0 = obj;
        return dragGestureDetectorKt$detectHorizontalDragGestures$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(androidx.compose.ui.input.pointer.b bVar, Continuation<? super kotlin.m> continuation) {
        return ((DragGestureDetectorKt$detectHorizontalDragGestures$5) create(bVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0096, code lost:
    
        if (r12 == r0) goto L24;
     */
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
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L34
            if (r1 == r5) goto L2b
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            kotlin.f.b(r12)
            r10 = r11
            goto L99
        L16:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1e:
            java.lang.Object r1 = r11.L$1
            kotlin.jvm.internal.Ref$FloatRef r1 = (kotlin.jvm.internal.Ref$FloatRef) r1
            java.lang.Object r4 = r11.L$0
            androidx.compose.ui.input.pointer.b r4 = (androidx.compose.ui.input.pointer.b) r4
            kotlin.f.b(r12)
            r10 = r11
            goto L67
        L2b:
            java.lang.Object r1 = r11.L$0
            androidx.compose.ui.input.pointer.b r1 = (androidx.compose.ui.input.pointer.b) r1
            kotlin.f.b(r12)
        L32:
            r5 = r1
            goto L48
        L34:
            kotlin.f.b(r12)
            java.lang.Object r12 = r11.L$0
            r1 = r12
            androidx.compose.ui.input.pointer.b r1 = (androidx.compose.ui.input.pointer.b) r1
            r11.L$0 = r1
            r11.label = r5
            java.lang.Object r12 = androidx.compose.foundation.gestures.c0.c(r1, r2, r11, r4)
            if (r12 != r0) goto L32
            r10 = r11
            goto L98
        L48:
            androidx.compose.ui.input.pointer.o r12 = (androidx.compose.ui.input.pointer.o) r12
            kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
            r1.<init>()
            long r6 = r12.f11411a
            int r8 = r12.f11418i
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5$drag$1 r9 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5$drag$1
            r9.<init>()
            r11.L$0 = r5
            r11.L$1 = r1
            r11.label = r4
            r10 = r11
            java.lang.Object r12 = androidx.compose.foundation.gestures.B.b(r5, r6, r8, r9, r10)
            if (r12 != r0) goto L66
            goto L98
        L66:
            r4 = r5
        L67:
            androidx.compose.ui.input.pointer.o r12 = (androidx.compose.ui.input.pointer.o) r12
            if (r12 == 0) goto Lac
            kotlin.jvm.functions.Function1 r5 = r10.$onDragStart
            long r6 = r12.c
            F.c r8 = new F.c
            r8.<init>(r6)
            r5.invoke(r8)
            kotlin.jvm.functions.Function2 r5 = r10.$onHorizontalDrag
            float r1 = r1.element
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r1)
            r5.invoke(r12, r6)
            long r5 = r12.f11411a
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5$1 r12 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5$1
            kotlin.jvm.functions.Function2 r1 = r10.$onHorizontalDrag
            r12.<init>()
            r10.L$0 = r2
            r10.L$1 = r2
            r10.label = r3
            java.lang.Object r12 = androidx.compose.foundation.gestures.B.i(r4, r5, r12, r11)
            if (r12 != r0) goto L99
        L98:
            return r0
        L99:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto La7
            dc.a r12 = r10.$onDragEnd
            r12.invoke()
            goto Lac
        La7:
            dc.a r12 = r10.$onDragCancel
            r12.invoke()
        Lac:
            kotlin.m r12 = kotlin.m.f33901a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
