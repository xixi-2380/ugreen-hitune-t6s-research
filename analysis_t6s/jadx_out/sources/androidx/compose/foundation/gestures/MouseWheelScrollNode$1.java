package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/s;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/s;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.gestures.MouseWheelScrollNode$1", f = "Scrollable.kt", l = {669}, m = "invokeSuspend")
final class MouseWheelScrollNode$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ M this$0;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/b;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/b;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1", f = "Scrollable.kt", l = {671}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ M this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(M m2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = m2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.b bVar, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(bVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0066 A[LOOP:1: B:19:0x0062->B:21:0x0066, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:27:0x007b A[EDGE_INSN: B:27:0x007b->B:22:0x007b BREAK  A[LOOP:1: B:19:0x0062->B:21:0x0066], SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:12:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x0062
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r12.label
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r1 = r12.L$0
                androidx.compose.ui.input.pointer.b r1 = (androidx.compose.ui.input.pointer.b) r1
                kotlin.f.b(r13)
                goto L2c
            L11:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L19:
                kotlin.f.b(r13)
                java.lang.Object r13 = r12.L$0
                androidx.compose.ui.input.pointer.b r13 = (androidx.compose.ui.input.pointer.b) r13
                r1 = r13
            L21:
                r12.L$0 = r1
                r12.label = r2
                java.lang.Object r13 = androidx.compose.foundation.gestures.W.a(r1, r12)
                if (r13 != r0) goto L2c
                return r0
            L2c:
                androidx.compose.ui.input.pointer.h r13 = (androidx.compose.ui.input.pointer.h) r13
                java.util.List r13 = r13.f11403a
                int r3 = r13.size()
                r4 = 0
                r5 = r4
            L36:
                if (r5 >= r3) goto L48
                java.lang.Object r6 = r13.get(r5)
                androidx.compose.ui.input.pointer.o r6 = (androidx.compose.ui.input.pointer.o) r6
                boolean r6 = r6.b()
                if (r6 == 0) goto L45
                goto L21
            L45:
                int r5 = r5 + 1
                goto L36
            L48:
                androidx.compose.foundation.gestures.M r3 = r12.this$0
                androidx.compose.foundation.gestures.i r3 = r3.f8450q
                kotlin.jvm.internal.h.d(r3)
                androidx.compose.foundation.gestures.M r3 = r12.this$0
                r5 = r1
                androidx.compose.ui.input.pointer.y r5 = (androidx.compose.ui.input.pointer.y) r5
                androidx.compose.ui.input.pointer.A r6 = r5.f11447f
                long r6 = F.c.f1550b
                F.c r8 = new F.c
                r8.<init>(r6)
                int r6 = r13.size()
                r7 = r4
            L62:
                long r8 = r8.f1553a
                if (r7 >= r6) goto L7b
                java.lang.Object r10 = r13.get(r7)
                androidx.compose.ui.input.pointer.o r10 = (androidx.compose.ui.input.pointer.o) r10
                long r10 = r10.j
                long r8 = F.c.g(r8, r10)
                F.c r10 = new F.c
                r10.<init>(r8)
                int r7 = r7 + 1
                r8 = r10
                goto L62
            L7b:
                r6 = 64
                float r6 = (float) r6
                float r5 = r5.k0(r6)
                float r5 = -r5
                long r5 = F.c.h(r5, r8)
                androidx.compose.foundation.gestures.b0 r7 = r3.f8449p
                kotlinx.coroutines.B r3 = r3.B0()
                androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1$2$1$1 r8 = new androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1$2$1$1
                r9 = 0
                r8.<init>(r7, r5, r9)
                r5 = 3
                kotlinx.coroutines.D.A(r3, r9, r9, r8, r5)
                int r3 = r13.size()
            L9b:
                if (r4 >= r3) goto L21
                java.lang.Object r5 = r13.get(r4)
                androidx.compose.ui.input.pointer.o r5 = (androidx.compose.ui.input.pointer.o) r5
                r5.a()
                int r4 = r4 + 1
                goto L9b
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.MouseWheelScrollNode$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MouseWheelScrollNode$1(M m2, Continuation<? super MouseWheelScrollNode$1> continuation) {
        super(2, continuation);
        this.this$0 = m2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        MouseWheelScrollNode$1 mouseWheelScrollNode$1 = new MouseWheelScrollNode$1(this.this$0, continuation);
        mouseWheelScrollNode$1.L$0 = obj;
        return mouseWheelScrollNode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(androidx.compose.ui.input.pointer.s sVar, Continuation<? super kotlin.m> continuation) {
        return ((MouseWheelScrollNode$1) create(sVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) this.L$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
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
}
