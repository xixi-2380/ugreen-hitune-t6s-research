package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.gestures.AbstractC0424e;
import com.jieli.lib.gif.GifError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/s;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/s;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1", f = "SelectionGestures.kt", l = {99}, m = "invokeSuspend")
final class SelectionGesturesKt$selectionGestureInput$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ InterfaceC0513f $mouseSelectionObserver;
    final /* synthetic */ androidx.compose.foundation.text.z $textDragObserver;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/b;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/b;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1", f = "SelectionGestures.kt", l = {100, GifError.ERR_D_NO_COLOR_MAP, GifError.ERR_D_DATA_TOO_BIG}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ C0510c $clicksCounter;
        final /* synthetic */ InterfaceC0513f $mouseSelectionObserver;
        final /* synthetic */ androidx.compose.foundation.text.z $textDragObserver;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC0513f interfaceC0513f, C0510c c0510c, androidx.compose.foundation.text.z zVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mouseSelectionObserver = interfaceC0513f;
            this.$clicksCounter = c0510c;
            this.$textDragObserver = zVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$mouseSelectionObserver, this.$clicksCounter, this.$textDragObserver, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.b bVar, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(bVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
        
            if (androidx.compose.foundation.text.selection.AbstractC0508a.i(r1, r2, r4, r10, r9) == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
        
            if (androidx.compose.foundation.text.selection.AbstractC0508a.j(r1, r3, r10, r9) == r0) goto L32;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L24
                if (r1 == r4) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                goto L18
            L10:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L18:
                kotlin.f.b(r10)
                goto L81
            L1c:
                java.lang.Object r1 = r9.L$0
                androidx.compose.ui.input.pointer.b r1 = (androidx.compose.ui.input.pointer.b) r1
                kotlin.f.b(r10)
                goto L37
            L24:
                kotlin.f.b(r10)
                java.lang.Object r10 = r9.L$0
                r1 = r10
                androidx.compose.ui.input.pointer.b r1 = (androidx.compose.ui.input.pointer.b) r1
                r9.L$0 = r1
                r9.label = r4
                java.lang.Object r10 = androidx.compose.foundation.text.selection.AbstractC0508a.h(r1, r9)
                if (r10 != r0) goto L37
                goto L80
            L37:
                androidx.compose.ui.input.pointer.h r10 = (androidx.compose.ui.input.pointer.h) r10
                boolean r4 = androidx.compose.foundation.text.selection.AbstractC0508a.w(r10)
                r5 = 0
                if (r4 == 0) goto L6e
                int r4 = r10.c
                r4 = r4 & 33
                if (r4 == 0) goto L6e
                java.util.List r4 = r10.f11403a
                int r6 = r4.size()
                r7 = 0
            L4d:
                if (r7 >= r6) goto L5f
                java.lang.Object r8 = r4.get(r7)
                androidx.compose.ui.input.pointer.o r8 = (androidx.compose.ui.input.pointer.o) r8
                boolean r8 = r8.b()
                if (r8 == 0) goto L5c
                goto L6e
            L5c:
                int r7 = r7 + 1
                goto L4d
            L5f:
                androidx.compose.foundation.text.selection.f r2 = r9.$mouseSelectionObserver
                androidx.compose.foundation.text.selection.c r4 = r9.$clicksCounter
                r9.L$0 = r5
                r9.label = r3
                java.lang.Object r10 = androidx.compose.foundation.text.selection.AbstractC0508a.i(r1, r2, r4, r10, r9)
                if (r10 != r0) goto L81
                goto L80
            L6e:
                boolean r3 = androidx.compose.foundation.text.selection.AbstractC0508a.w(r10)
                if (r3 != 0) goto L81
                androidx.compose.foundation.text.z r3 = r9.$textDragObserver
                r9.L$0 = r5
                r9.label = r2
                java.lang.Object r10 = androidx.compose.foundation.text.selection.AbstractC0508a.j(r1, r3, r10, r9)
                if (r10 != r0) goto L81
            L80:
                return r0
            L81:
                kotlin.m r10 = kotlin.m.f33901a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionGesturesKt$selectionGestureInput$1(InterfaceC0513f interfaceC0513f, androidx.compose.foundation.text.z zVar, Continuation<? super SelectionGesturesKt$selectionGestureInput$1> continuation) {
        super(2, continuation);
        this.$mouseSelectionObserver = interfaceC0513f;
        this.$textDragObserver = zVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        SelectionGesturesKt$selectionGestureInput$1 selectionGesturesKt$selectionGestureInput$1 = new SelectionGesturesKt$selectionGestureInput$1(this.$mouseSelectionObserver, this.$textDragObserver, continuation);
        selectionGesturesKt$selectionGestureInput$1.L$0 = obj;
        return selectionGesturesKt$selectionGestureInput$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(androidx.compose.ui.input.pointer.s sVar, Continuation<? super kotlin.m> continuation) {
        return ((SelectionGesturesKt$selectionGestureInput$1) create(sVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) this.L$0;
            androidx.compose.ui.input.pointer.A a2 = (androidx.compose.ui.input.pointer.A) sVar;
            a2.getClass();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$mouseSelectionObserver, new C0510c(androidx.compose.ui.node.E.z(a2).f11574u), this.$textDragObserver, null);
            this.label = 1;
            if (AbstractC0424e.h(sVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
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
