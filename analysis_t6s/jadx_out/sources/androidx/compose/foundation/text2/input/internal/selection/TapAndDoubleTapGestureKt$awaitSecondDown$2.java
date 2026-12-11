package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.ui.input.pointer.o;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/b;", "Landroidx/compose/ui/input/pointer/o;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/b;)Landroidx/compose/ui/input/pointer/o;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$awaitSecondDown$2", f = "TapAndDoubleTapGesture.kt", l = {97}, m = "invokeSuspend")
final class TapAndDoubleTapGestureKt$awaitSecondDown$2 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ o $firstUp;
    long J$0;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapAndDoubleTapGestureKt$awaitSecondDown$2(o oVar, Continuation<? super TapAndDoubleTapGestureKt$awaitSecondDown$2> continuation) {
        super(2, continuation);
        this.$firstUp = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        TapAndDoubleTapGestureKt$awaitSecondDown$2 tapAndDoubleTapGestureKt$awaitSecondDown$2 = new TapAndDoubleTapGestureKt$awaitSecondDown$2(this.$firstUp, continuation);
        tapAndDoubleTapGestureKt$awaitSecondDown$2.L$0 = obj;
        return tapAndDoubleTapGestureKt$awaitSecondDown$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(androidx.compose.ui.input.pointer.b bVar, Continuation<? super o> continuation) {
        return ((TapAndDoubleTapGestureKt$awaitSecondDown$2) create(bVar, continuation)).invokeSuspend(m.f33901a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x004b A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0040 -> B:12:0x0043). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r7.J$0
            java.lang.Object r1 = r7.L$0
            androidx.compose.ui.input.pointer.b r1 = (androidx.compose.ui.input.pointer.b) r1
            kotlin.f.b(r8)
            goto L43
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            kotlin.f.b(r8)
            java.lang.Object r8 = r7.L$0
            androidx.compose.ui.input.pointer.b r8 = (androidx.compose.ui.input.pointer.b) r8
            androidx.compose.ui.input.pointer.o r1 = r7.$firstUp
            long r3 = r1.f11412b
            androidx.compose.ui.input.pointer.y r8 = (androidx.compose.ui.input.pointer.y) r8
            androidx.compose.ui.platform.R0 r1 = r8.i()
            r1.getClass()
            r5 = 40
            long r5 = r5 + r3
            r1 = r8
            r3 = r5
        L34:
            r7.L$0 = r1
            r7.J$0 = r3
            r7.label = r2
            r8 = 0
            r5 = 3
            java.lang.Object r8 = androidx.compose.foundation.gestures.c0.c(r1, r8, r7, r5)
            if (r8 != r0) goto L43
            return r0
        L43:
            androidx.compose.ui.input.pointer.o r8 = (androidx.compose.ui.input.pointer.o) r8
            long r5 = r8.f11412b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L34
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$awaitSecondDown$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
