package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.AbstractC0424e;
import com.realsil.sdk.dfu.DfuException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/s;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/s;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1", f = "LazyLayoutPager.kt", l = {DfuException.ERROR_USER_NOT_ACTIVE_IMAGE_ERROR}, m = "invokeSuspend")
final class LazyLayoutPagerKt$dragDirectionDetector$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ o $state;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1", f = "LazyLayoutPager.kt", l = {DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.ui.input.pointer.s $$this$pointerInput;
        final /* synthetic */ o $state;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/b;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/b;)V"}, k = 3, mv = {1, 8, 0})
        @Wb.c(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1$1", f = "LazyLayoutPager.kt", l = {DfuException.ERROR_READ_REMOTE_MAC_ADDR, DfuException.ERROR_DFU_SPP_OTA_NOT_SUPPORTED}, m = "invokeSuspend")
        public static final class C00161 extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ o $state;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00161(o oVar, Continuation<? super C00161> continuation) {
                super(2, continuation);
                this.$state = oVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                C00161 c00161 = new C00161(this.$state, continuation);
                c00161.L$0 = obj;
                return c00161;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.b bVar, Continuation<? super kotlin.m> continuation) {
                return ((C00161) create(bVar, continuation)).invokeSuspend(kotlin.m.f33901a);
            }

            /* JADX WARN: Code duplicated, block: B:21:0x007a  */
            /* JADX WARN: Code duplicated, block: B:24:0x0088 A[LOOP:0: B:20:0x0078->B:24:0x0088, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:28:0x008b A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:29:0x0086 A[EDGE_INSN: B:29:0x0086->B:23:0x0086 BREAK  A[LOOP:0: B:20:0x0078->B:24:0x0088], SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x006c -> B:19:0x006f). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r11.label
                    r2 = 2
                    r3 = 0
                    r4 = 1
                    if (r1 == 0) goto L2d
                    if (r1 == r4) goto L25
                    if (r1 != r2) goto L1d
                    java.lang.Object r1 = r11.L$2
                    androidx.compose.ui.input.pointer.o r1 = (androidx.compose.ui.input.pointer.o) r1
                    java.lang.Object r4 = r11.L$1
                    androidx.compose.ui.input.pointer.o r4 = (androidx.compose.ui.input.pointer.o) r4
                    java.lang.Object r5 = r11.L$0
                    androidx.compose.ui.input.pointer.b r5 = (androidx.compose.ui.input.pointer.b) r5
                    kotlin.f.b(r12)
                    goto L6f
                L1d:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r0)
                    throw r12
                L25:
                    java.lang.Object r1 = r11.L$0
                    androidx.compose.ui.input.pointer.b r1 = (androidx.compose.ui.input.pointer.b) r1
                    kotlin.f.b(r12)
                    goto L42
                L2d:
                    kotlin.f.b(r12)
                    java.lang.Object r12 = r11.L$0
                    r1 = r12
                    androidx.compose.ui.input.pointer.b r1 = (androidx.compose.ui.input.pointer.b) r1
                    androidx.compose.ui.input.pointer.PointerEventPass r12 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                    r11.L$0 = r1
                    r11.label = r4
                    java.lang.Object r12 = androidx.compose.foundation.gestures.c0.b(r1, r3, r12, r11)
                    if (r12 != r0) goto L42
                    goto L6b
                L42:
                    androidx.compose.ui.input.pointer.o r12 = (androidx.compose.ui.input.pointer.o) r12
                    androidx.compose.foundation.pager.o r4 = r11.$state
                    long r5 = F.c.f1550b
                    androidx.compose.runtime.i0 r4 = r4.f9126a
                    F.c r7 = new F.c
                    r7.<init>(r5)
                    r4.setValue(r7)
                    r4 = 0
                    r10 = r4
                    r4 = r12
                    r12 = r1
                    r1 = r10
                L57:
                    if (r1 != 0) goto L95
                    androidx.compose.ui.input.pointer.PointerEventPass r5 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                    r11.L$0 = r12
                    r11.L$1 = r4
                    r11.L$2 = r1
                    r11.label = r2
                    androidx.compose.ui.input.pointer.y r12 = (androidx.compose.ui.input.pointer.y) r12
                    java.lang.Object r5 = r12.a(r5, r11)
                    if (r5 != r0) goto L6c
                L6b:
                    return r0
                L6c:
                    r10 = r5
                    r5 = r12
                    r12 = r10
                L6f:
                    androidx.compose.ui.input.pointer.h r12 = (androidx.compose.ui.input.pointer.h) r12
                    java.util.List r6 = r12.f11403a
                    int r7 = r6.size()
                    r8 = r3
                L78:
                    if (r8 >= r7) goto L8b
                    java.lang.Object r9 = r6.get(r8)
                    androidx.compose.ui.input.pointer.o r9 = (androidx.compose.ui.input.pointer.o) r9
                    boolean r9 = androidx.compose.ui.input.pointer.m.b(r9)
                    if (r9 != 0) goto L88
                L86:
                    r12 = r5
                    goto L57
                L88:
                    int r8 = r8 + 1
                    goto L78
                L8b:
                    java.util.List r12 = r12.f11403a
                    java.lang.Object r12 = r12.get(r3)
                    r1 = r12
                    androidx.compose.ui.input.pointer.o r1 = (androidx.compose.ui.input.pointer.o) r1
                    goto L86
                L95:
                    androidx.compose.foundation.pager.o r12 = r11.$state
                    long r0 = r1.c
                    long r2 = r4.c
                    long r0 = F.c.f(r0, r2)
                    androidx.compose.runtime.i0 r12 = r12.f9126a
                    F.c r2 = new F.c
                    r2.<init>(r0)
                    r12.setValue(r2)
                    kotlin.m r12 = kotlin.m.f33901a
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1.AnonymousClass1.C00161.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(androidx.compose.ui.input.pointer.s sVar, o oVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$$this$pointerInput = sVar;
            this.$state = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$$this$pointerInput, this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                androidx.compose.ui.input.pointer.s sVar = this.$$this$pointerInput;
                C00161 c00161 = new C00161(this.$state, null);
                this.label = 1;
                if (AbstractC0424e.h(sVar, c00161, this) == coroutineSingletons) {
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
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutPagerKt$dragDirectionDetector$1(o oVar, Continuation<? super LazyLayoutPagerKt$dragDirectionDetector$1> continuation) {
        super(2, continuation);
        this.$state = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        LazyLayoutPagerKt$dragDirectionDetector$1 lazyLayoutPagerKt$dragDirectionDetector$1 = new LazyLayoutPagerKt$dragDirectionDetector$1(this.$state, continuation);
        lazyLayoutPagerKt$dragDirectionDetector$1.L$0 = obj;
        return lazyLayoutPagerKt$dragDirectionDetector$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(androidx.compose.ui.input.pointer.s sVar, Continuation<? super kotlin.m> continuation) {
        return ((LazyLayoutPagerKt$dragDirectionDetector$1) create(sVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1((androidx.compose.ui.input.pointer.s) this.L$0, this.$state, null);
            this.label = 1;
            if (D.l(anonymousClass1, this) == coroutineSingletons) {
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
