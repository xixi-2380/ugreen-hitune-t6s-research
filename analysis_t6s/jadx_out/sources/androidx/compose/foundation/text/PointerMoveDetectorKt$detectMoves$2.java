package androidx.compose.foundation.text;

import androidx.compose.ui.input.pointer.PointerEventPass;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2", f = "PointerMoveDetector.kt", l = {41}, m = "invokeSuspend")
final class PointerMoveDetectorKt$detectMoves$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $onMove;
    final /* synthetic */ PointerEventPass $pointerEventPass;
    final /* synthetic */ androidx.compose.ui.input.pointer.s $this_detectMoves;
    int label;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/b;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/b;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2$1", f = "PointerMoveDetector.kt", l = {44}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ kotlin.coroutines.h $currentContext;
        final /* synthetic */ Function1 $onMove;
        final /* synthetic */ PointerEventPass $pointerEventPass;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(kotlin.coroutines.h hVar, PointerEventPass pointerEventPass, Function1 function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$currentContext = hVar;
            this.$pointerEventPass = pointerEventPass;
            this.$onMove = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$currentContext, this.$pointerEventPass, this.$onMove, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.b bVar, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(bVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0031  */
        /* JADX WARN: Code duplicated, block: B:13:0x0041 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0042  */
        /* JADX WARN: Code duplicated, block: B:18:0x004d  */
        /* JADX WARN: Code duplicated, block: B:23:0x0054  */
        /* JADX WARN: Code duplicated, block: B:26:0x006a  */
        /* JADX WARN: Code duplicated, block: B:31:0x0076  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v14, types: [F.c, T] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0042 -> B:15:0x0045). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r1 = r9.L$1
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
                java.lang.Object r3 = r9.L$0
                androidx.compose.ui.input.pointer.b r3 = (androidx.compose.ui.input.pointer.b) r3
                kotlin.f.b(r10)
                goto L45
            L15:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1d:
                kotlin.f.b(r10)
                java.lang.Object r10 = r9.L$0
                androidx.compose.ui.input.pointer.b r10 = (androidx.compose.ui.input.pointer.b) r10
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                r1.<init>()
            L29:
                kotlin.coroutines.h r3 = r9.$currentContext
                boolean r3 = kotlinx.coroutines.D.w(r3)
                if (r3 == 0) goto L8b
                androidx.compose.ui.input.pointer.PointerEventPass r3 = r9.$pointerEventPass
                r9.L$0 = r10
                r9.L$1 = r1
                r9.label = r2
                androidx.compose.ui.input.pointer.y r10 = (androidx.compose.ui.input.pointer.y) r10
                java.lang.Object r3 = r10.a(r3, r9)
                if (r3 != r0) goto L42
                return r0
            L42:
                r8 = r3
                r3 = r10
                r10 = r8
            L45:
                androidx.compose.ui.input.pointer.h r10 = (androidx.compose.ui.input.pointer.h) r10
                int r4 = r10.f11405d
                r5 = 3
                if (r4 != r5) goto L4d
                goto L54
            L4d:
                r5 = 4
                if (r4 != r5) goto L51
                goto L54
            L51:
                r5 = 5
                if (r4 != r5) goto L89
            L54:
                java.util.List r10 = r10.f11403a
                java.lang.Object r10 = kotlin.collections.s.C0(r10)
                androidx.compose.ui.input.pointer.o r10 = (androidx.compose.ui.input.pointer.o) r10
                long r4 = r10.c
                F.c r10 = new F.c
                r10.<init>(r4)
                T r6 = r1.element
                boolean r7 = r6 instanceof F.c
                if (r7 != 0) goto L6a
                goto L74
            L6a:
                F.c r6 = (F.c) r6
                long r6 = r6.f1553a
                int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r4 == 0) goto L73
                goto L74
            L73:
                r10 = 0
            L74:
                if (r10 == 0) goto L89
                kotlin.jvm.functions.Function1 r4 = r9.$onMove
                long r5 = r10.f1553a
                F.c r10 = new F.c
                r10.<init>(r5)
                r1.element = r10
                F.c r10 = new F.c
                r10.<init>(r5)
                r4.invoke(r10)
            L89:
                r10 = r3
                goto L29
            L8b:
                kotlin.m r10 = kotlin.m.f33901a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PointerMoveDetectorKt$detectMoves$2(androidx.compose.ui.input.pointer.s sVar, PointerEventPass pointerEventPass, Function1 function1, Continuation<? super PointerMoveDetectorKt$detectMoves$2> continuation) {
        super(2, continuation);
        this.$this_detectMoves = sVar;
        this.$pointerEventPass = pointerEventPass;
        this.$onMove = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new PointerMoveDetectorKt$detectMoves$2(this.$this_detectMoves, this.$pointerEventPass, this.$onMove, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            kotlin.coroutines.h context = getContext();
            androidx.compose.ui.input.pointer.s sVar = this.$this_detectMoves;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(context, this.$pointerEventPass, this.$onMove, null);
            this.label = 1;
            if (((androidx.compose.ui.input.pointer.A) sVar).M0(anonymousClass1, this) == coroutineSingletons) {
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

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((PointerMoveDetectorKt$detectMoves$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
