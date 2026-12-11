package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LT/o;", "velocity", "<anonymous>", "(LT/o;)LT/o;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1", f = "Scrollable.kt", l = {804, 807, 810}, m = "invokeSuspend")
final class ScrollingLogic$onDragStopped$performFling$1 extends SuspendLambda implements Function2 {
    /* synthetic */ long J$0;
    long J$1;
    int label;
    final /* synthetic */ b0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$onDragStopped$performFling$1(b0 b0Var, Continuation<? super ScrollingLogic$onDragStopped$performFling$1> continuation) {
        super(2, continuation);
        this.this$0 = b0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1 = new ScrollingLogic$onDragStopped$performFling$1(this.this$0, continuation);
        scrollingLogic$onDragStopped$performFling$1.J$0 = ((T.o) obj).f4802a;
        return scrollingLogic$onDragStopped$performFling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m89invokesFctU(((T.o) obj).f4802a, (Continuation) obj2);
    }

    /* JADX INFO: renamed from: invoke-sF-c-tU, reason: not valid java name */
    public final Object m89invokesFctU(long j, Continuation<? super T.o> continuation) {
        return ((ScrollingLogic$onDragStopped$performFling$1) create(new T.o(j), continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
    
        if (r0 == r6) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r13.label
            r1 = 3
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L33
            if (r0 == r3) goto L2c
            if (r0 == r2) goto L23
            if (r0 != r1) goto L1b
            long r0 = r13.J$1
            long r2 = r13.J$0
            kotlin.f.b(r14)
            r7 = r2
            r3 = r0
            r0 = r14
            goto L7e
        L1b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L23:
            long r2 = r13.J$1
            long r7 = r13.J$0
            kotlin.f.b(r14)
            r0 = r14
            goto L62
        L2c:
            long r3 = r13.J$0
            kotlin.f.b(r14)
            r0 = r14
            goto L48
        L33:
            kotlin.f.b(r14)
            long r7 = r13.J$0
            androidx.compose.foundation.gestures.b0 r0 = r13.this$0
            androidx.compose.ui.input.nestedscroll.b r0 = r0.f8506f
            r13.J$0 = r7
            r13.label = r3
            java.lang.Object r0 = r0.b(r7, r13)
            if (r0 != r6) goto L47
            goto L7d
        L47:
            r3 = r7
        L48:
            T.o r0 = (T.o) r0
            long r7 = r0.f4802a
            long r7 = T.o.d(r3, r7)
            androidx.compose.foundation.gestures.b0 r0 = r13.this$0
            r13.J$0 = r3
            r13.J$1 = r7
            r13.label = r2
            java.lang.Object r0 = r0.b(r7, r13)
            if (r0 != r6) goto L5f
            goto L7d
        L5f:
            r11 = r7
            r7 = r3
            r2 = r11
        L62:
            T.o r0 = (T.o) r0
            long r9 = r0.f4802a
            androidx.compose.foundation.gestures.b0 r0 = r13.this$0
            androidx.compose.ui.input.nestedscroll.b r0 = r0.f8506f
            long r2 = T.o.d(r2, r9)
            r13.J$0 = r7
            r13.J$1 = r9
            r13.label = r1
            r5 = r13
            r1 = r2
            r3 = r9
            java.lang.Object r0 = r0.a(r1, r3, r5)
            if (r0 != r6) goto L7e
        L7d:
            return r6
        L7e:
            T.o r0 = (T.o) r0
            long r0 = r0.f4802a
            long r0 = T.o.d(r3, r0)
            long r0 = T.o.d(r7, r0)
            T.o r2 = new T.o
            r2.<init>(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
