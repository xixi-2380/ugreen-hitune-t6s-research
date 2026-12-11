package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1", f = "Draggable.kt", l = {HttpStatusCodesKt.HTTP_REQUEST_HEADER_FIELDS_TOO_LARGE, 433, 435, 442, 444, 447}, m = "invokeSuspend")
final class AbstractDraggableNode$startListeningForEvents$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AbstractC0421b this$0;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/a;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/foundation/gestures/a;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1$1", f = "Draggable.kt", l = {437, 438}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$ObjectRef<AbstractC0424e> $event;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ AbstractC0421b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$ObjectRef<AbstractC0424e> ref$ObjectRef, AbstractC0421b abstractC0421b, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$event = ref$ObjectRef;
            this.this$0 = abstractC0421b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$event, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0420a interfaceC0420a, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(interfaceC0420a, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x007d A[PHI: r1
  0x007d: PHI (r1v2 androidx.compose.foundation.gestures.a) = 
  (r1v4 androidx.compose.foundation.gestures.a)
  (r1v4 androidx.compose.foundation.gestures.a)
  (r1v8 androidx.compose.foundation.gestures.a)
 binds: [B:19:0x0049, B:25:0x007a, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x008e, code lost:
        
            if (r10 == r0) goto L29;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008e -> B:30:0x0091). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L29
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                java.lang.Object r1 = r9.L$1
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
                java.lang.Object r4 = r9.L$0
                androidx.compose.foundation.gestures.a r4 = (androidx.compose.foundation.gestures.InterfaceC0420a) r4
                kotlin.f.b(r10)
                goto L91
            L19:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L21:
                java.lang.Object r1 = r9.L$0
                androidx.compose.foundation.gestures.a r1 = (androidx.compose.foundation.gestures.InterfaceC0420a) r1
                kotlin.f.b(r10)
                goto L7d
            L29:
                kotlin.f.b(r10)
                java.lang.Object r10 = r9.L$0
                androidx.compose.foundation.gestures.a r10 = (androidx.compose.foundation.gestures.InterfaceC0420a) r10
                r1 = r10
            L31:
                kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.e> r10 = r9.$event
                T r10 = r10.element
                boolean r4 = r10 instanceof androidx.compose.foundation.gestures.C0444z
                kotlin.m r5 = kotlin.m.f33901a
                if (r4 != 0) goto L95
                boolean r4 = r10 instanceof androidx.compose.foundation.gestures.C0441w
                if (r4 != 0) goto L95
                boolean r4 = r10 instanceof androidx.compose.foundation.gestures.C0442x
                r6 = 0
                if (r4 == 0) goto L48
                r4 = r10
                androidx.compose.foundation.gestures.x r4 = (androidx.compose.foundation.gestures.C0442x) r4
                goto L49
            L48:
                r4 = r6
            L49:
                if (r4 == 0) goto L7d
                androidx.compose.foundation.gestures.b r4 = r9.this$0
                java.lang.String r7 = "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragDelta"
                kotlin.jvm.internal.h.e(r10, r7)
                androidx.compose.foundation.gestures.x r10 = (androidx.compose.foundation.gestures.C0442x) r10
                r9.L$0 = r1
                r9.L$1 = r6
                r9.label = r3
                androidx.compose.foundation.gestures.H r4 = (androidx.compose.foundation.gestures.H) r4
                r4.getClass()
                long r6 = r10.f8562b
                r10 = r1
                androidx.compose.foundation.gestures.G r10 = (androidx.compose.foundation.gestures.G) r10
                androidx.compose.foundation.gestures.H r10 = r10.f8440a
                androidx.compose.foundation.gestures.C r4 = r10.f8443F
                androidx.compose.foundation.gestures.Orientation r10 = r10.f8442E
                androidx.compose.foundation.gestures.Orientation r8 = androidx.compose.foundation.gestures.Orientation.Vertical
                if (r10 != r8) goto L73
                float r10 = F.c.e(r6)
                goto L77
            L73:
                float r10 = F.c.d(r6)
            L77:
                r4.a(r10)
                if (r5 != r0) goto L7d
                goto L90
            L7d:
                r4 = r1
                kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.e> r1 = r9.$event
                androidx.compose.foundation.gestures.b r10 = r9.this$0
                kotlinx.coroutines.channels.c r10 = r10.f8491B
                r9.L$0 = r4
                r9.L$1 = r1
                r9.label = r2
                java.lang.Object r10 = r10.o(r9)
                if (r10 != r0) goto L91
            L90:
                return r0
            L91:
                r1.element = r10
                r1 = r4
                goto L31
            L95:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractDraggableNode$startListeningForEvents$1(AbstractC0421b abstractC0421b, Continuation<? super AbstractDraggableNode$startListeningForEvents$1> continuation) {
        super(2, continuation);
        this.this$0 = abstractC0421b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        AbstractDraggableNode$startListeningForEvents$1 abstractDraggableNode$startListeningForEvents$1 = new AbstractDraggableNode$startListeningForEvents$1(this.this$0, continuation);
        abstractDraggableNode$startListeningForEvents$1.L$0 = obj;
        return abstractDraggableNode$startListeningForEvents$1;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034 A[PHI: r1 r4
  0x0034: PHI (r1v14 kotlin.jvm.internal.Ref$ObjectRef) = (r1v6 kotlin.jvm.internal.Ref$ObjectRef), (r1v22 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:13:0x0031, B:35:0x00c2] A[DONT_GENERATE, DONT_INLINE]
  0x0034: PHI (r4v8 kotlinx.coroutines.B) = (r4v5 kotlinx.coroutines.B), (r4v12 kotlinx.coroutines.B) binds: [B:13:0x0031, B:35:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x005d A[PHI: r10
  0x005d: PHI (r10v16 kotlinx.coroutines.B) = 
  (r10v2 kotlinx.coroutines.B)
  (r10v5 kotlinx.coroutines.B)
  (r10v5 kotlinx.coroutines.B)
  (r10v5 kotlinx.coroutines.B)
  (r10v13 kotlinx.coroutines.B)
  (r10v18 kotlinx.coroutines.B)
 binds: [B:18:0x0056, B:44:0x00e1, B:46:0x00f0, B:40:0x00da, B:51:0x0103, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df A[Catch: CancellationException -> 0x00dd, TryCatch #0 {CancellationException -> 0x00dd, blocks: (B:37:0x00c5, B:39:0x00cb, B:43:0x00df, B:45:0x00e3), top: B:54:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3 A[Catch: CancellationException -> 0x00dd, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x00dd, blocks: (B:37:0x00c5, B:39:0x00cb, B:43:0x00df, B:45:0x00e3), top: B:54:0x00c5 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00da -> B:19:0x005d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00e1 -> B:19:0x005d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00f0 -> B:19:0x005d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0100 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0103 -> B:19:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((AbstractDraggableNode$startListeningForEvents$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
