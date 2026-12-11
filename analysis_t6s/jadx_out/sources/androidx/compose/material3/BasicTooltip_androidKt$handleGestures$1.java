package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.AbstractC0424e;
import androidx.compose.ui.input.pointer.PointerEventPass;
import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/s;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/s;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.material3.BasicTooltip_androidKt$handleGestures$1", f = "BasicTooltip.android.kt", l = {156}, m = "invokeSuspend")
final class BasicTooltip_androidKt$handleGestures$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ InterfaceC0643w $state;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.compose.material3.BasicTooltip_androidKt$handleGestures$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.material3.BasicTooltip_androidKt$handleGestures$1$1", f = "BasicTooltip.android.kt", l = {157}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.ui.input.pointer.s $$this$pointerInput;
        final /* synthetic */ InterfaceC0643w $state;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.material3.BasicTooltip_androidKt$handleGestures$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/b;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/b;)V"}, k = 3, mv = {1, 8, 0})
        @Wb.c(c = "androidx.compose.material3.BasicTooltip_androidKt$handleGestures$1$1$1", f = "BasicTooltip.android.kt", l = {162, 168, Opcodes.ARETURN}, m = "invokeSuspend")
        public static final class C00341 extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.B $$this$coroutineScope;
            final /* synthetic */ InterfaceC0643w $state;
            long J$0;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX INFO: renamed from: androidx.compose.material3.BasicTooltip_androidKt$handleGestures$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/b;", "Landroidx/compose/ui/input/pointer/o;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/b;)Landroidx/compose/ui/input/pointer/o;"}, k = 3, mv = {1, 8, 0})
            @Wb.c(c = "androidx.compose.material3.BasicTooltip_androidKt$handleGestures$1$1$1$1", f = "BasicTooltip.android.kt", l = {Opcodes.RET}, m = "invokeSuspend")
            public static final class C00351 extends RestrictedSuspendLambda implements Function2 {
                final /* synthetic */ PointerEventPass $pass;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00351(PointerEventPass pointerEventPass, Continuation<? super C00351> continuation) {
                    super(2, continuation);
                    this.$pass = pointerEventPass;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                    C00351 c00351 = new C00351(this.$pass, continuation);
                    c00351.L$0 = obj;
                    return c00351;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(androidx.compose.ui.input.pointer.b bVar, Continuation<? super androidx.compose.ui.input.pointer.o> continuation) {
                    return ((C00351) create(bVar, continuation)).invokeSuspend(kotlin.m.f33901a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i3 = this.label;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.f.b(obj);
                        return obj;
                    }
                    kotlin.f.b(obj);
                    androidx.compose.ui.input.pointer.b bVar = (androidx.compose.ui.input.pointer.b) this.L$0;
                    PointerEventPass pointerEventPass = this.$pass;
                    this.label = 1;
                    Object objG = androidx.compose.foundation.gestures.c0.g(bVar, pointerEventPass, this);
                    return objG == coroutineSingletons ? coroutineSingletons : objG;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.material3.BasicTooltip_androidKt$handleGestures$1$1$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
            @Wb.c(c = "androidx.compose.material3.BasicTooltip_androidKt$handleGestures$1$1$1$2", f = "BasicTooltip.android.kt", l = {173}, m = "invokeSuspend")
            public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ InterfaceC0643w $state;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(InterfaceC0643w interfaceC0643w, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.$state = interfaceC0643w;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.$state, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i3 = this.label;
                    if (i3 == 0) {
                        kotlin.f.b(obj);
                        InterfaceC0643w interfaceC0643w = this.$state;
                        MutatePriority mutatePriority = MutatePriority.UserInput;
                        this.label = 1;
                        if (interfaceC0643w.b(mutatePriority, this) == coroutineSingletons) {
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
                    return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00341(kotlinx.coroutines.B b10, InterfaceC0643w interfaceC0643w, Continuation<? super C00341> continuation) {
                super(2, continuation);
                this.$$this$coroutineScope = b10;
                this.$state = interfaceC0643w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                C00341 c00341 = new C00341(this.$$this$coroutineScope, this.$state, continuation);
                c00341.L$0 = obj;
                return c00341;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.b bVar, Continuation<? super kotlin.m> continuation) {
                return ((C00341) create(bVar, continuation)).invokeSuspend(kotlin.m.f33901a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
            
                if (((androidx.compose.ui.input.pointer.y) r8).j(r6, r11, r10) == r0) goto L28;
             */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x0094, code lost:
            
                if (r11 == r0) goto L28;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r10.label
                    r2 = 2
                    r3 = 3
                    r4 = 0
                    r5 = 1
                    if (r1 == 0) goto L38
                    if (r1 == r5) goto L2a
                    if (r1 == r2) goto L1d
                    if (r1 != r3) goto L15
                    kotlin.f.b(r11)
                    goto L97
                L15:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L1d:
                    java.lang.Object r1 = r10.L$1
                    androidx.compose.ui.input.pointer.PointerEventPass r1 = (androidx.compose.ui.input.pointer.PointerEventPass) r1
                    java.lang.Object r2 = r10.L$0
                    androidx.compose.ui.input.pointer.b r2 = (androidx.compose.ui.input.pointer.b) r2
                    kotlin.f.b(r11)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L7c
                    goto Lae
                L2a:
                    long r6 = r10.J$0
                    java.lang.Object r1 = r10.L$1
                    androidx.compose.ui.input.pointer.PointerEventPass r1 = (androidx.compose.ui.input.pointer.PointerEventPass) r1
                    java.lang.Object r8 = r10.L$0
                    androidx.compose.ui.input.pointer.b r8 = (androidx.compose.ui.input.pointer.b) r8
                    kotlin.f.b(r11)
                    goto L5d
                L38:
                    kotlin.f.b(r11)
                    java.lang.Object r11 = r10.L$0
                    androidx.compose.ui.input.pointer.b r11 = (androidx.compose.ui.input.pointer.b) r11
                    androidx.compose.ui.input.pointer.y r11 = (androidx.compose.ui.input.pointer.y) r11
                    androidx.compose.ui.platform.R0 r1 = r11.i()
                    long r6 = r1.b()
                    androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                    r10.L$0 = r11
                    r10.L$1 = r1
                    r10.J$0 = r6
                    r10.label = r5
                    java.lang.Object r8 = androidx.compose.foundation.gestures.c0.c(r11, r1, r10, r5)
                    if (r8 != r0) goto L5a
                    goto L96
                L5a:
                    r9 = r8
                    r8 = r11
                    r11 = r9
                L5d:
                    androidx.compose.ui.input.pointer.o r11 = (androidx.compose.ui.input.pointer.o) r11
                    int r11 = r11.f11418i
                    if (r11 != r5) goto L64
                    goto L66
                L64:
                    if (r11 != r3) goto Lae
                L66:
                    androidx.compose.material3.BasicTooltip_androidKt$handleGestures$1$1$1$1 r11 = new androidx.compose.material3.BasicTooltip_androidKt$handleGestures$1$1$1$1     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L7b
                    r11.<init>(r1, r4)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L7b
                    r10.L$0 = r8     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L7b
                    r10.L$1 = r1     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L7b
                    r10.label = r2     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L7b
                    r2 = r8
                    androidx.compose.ui.input.pointer.y r2 = (androidx.compose.ui.input.pointer.y) r2     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L7b
                    java.lang.Object r11 = r2.j(r6, r11, r10)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L7b
                    if (r11 != r0) goto Lae
                    goto L96
                L7b:
                    r2 = r8
                L7c:
                    kotlinx.coroutines.B r11 = r10.$$this$coroutineScope
                    androidx.compose.material3.BasicTooltip_androidKt$handleGestures$1$1$1$2 r5 = new androidx.compose.material3.BasicTooltip_androidKt$handleGestures$1$1$1$2
                    androidx.compose.material3.w r6 = r10.$state
                    r5.<init>(r6, r4)
                    kotlinx.coroutines.D.A(r11, r4, r4, r5, r3)
                    r10.L$0 = r4
                    r10.L$1 = r4
                    r10.label = r3
                    androidx.compose.ui.input.pointer.y r2 = (androidx.compose.ui.input.pointer.y) r2
                    java.lang.Object r11 = r2.a(r1, r10)
                    if (r11 != r0) goto L97
                L96:
                    return r0
                L97:
                    androidx.compose.ui.input.pointer.h r11 = (androidx.compose.ui.input.pointer.h) r11
                    java.util.List r11 = r11.f11403a
                    int r0 = r11.size()
                    r1 = 0
                La0:
                    if (r1 >= r0) goto Lae
                    java.lang.Object r2 = r11.get(r1)
                    androidx.compose.ui.input.pointer.o r2 = (androidx.compose.ui.input.pointer.o) r2
                    r2.a()
                    int r1 = r1 + 1
                    goto La0
                Lae:
                    kotlin.m r11 = kotlin.m.f33901a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.BasicTooltip_androidKt$handleGestures$1.AnonymousClass1.C00341.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(androidx.compose.ui.input.pointer.s sVar, InterfaceC0643w interfaceC0643w, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$$this$pointerInput = sVar;
            this.$state = interfaceC0643w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$pointerInput, this.$state, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                kotlinx.coroutines.B b10 = (kotlinx.coroutines.B) this.L$0;
                androidx.compose.ui.input.pointer.s sVar = this.$$this$pointerInput;
                C00341 c00341 = new C00341(b10, this.$state, null);
                this.label = 1;
                if (AbstractC0424e.h(sVar, c00341, this) == coroutineSingletons) {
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
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTooltip_androidKt$handleGestures$1(InterfaceC0643w interfaceC0643w, Continuation<? super BasicTooltip_androidKt$handleGestures$1> continuation) {
        super(2, continuation);
        this.$state = interfaceC0643w;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        BasicTooltip_androidKt$handleGestures$1 basicTooltip_androidKt$handleGestures$1 = new BasicTooltip_androidKt$handleGestures$1(this.$state, continuation);
        basicTooltip_androidKt$handleGestures$1.L$0 = obj;
        return basicTooltip_androidKt$handleGestures$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(androidx.compose.ui.input.pointer.s sVar, Continuation<? super kotlin.m> continuation) {
        return ((BasicTooltip_androidKt$handleGestures$1) create(sVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1((androidx.compose.ui.input.pointer.s) this.L$0, this.$state, null);
            this.label = 1;
            if (kotlinx.coroutines.D.l(anonymousClass1, this) == coroutineSingletons) {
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
