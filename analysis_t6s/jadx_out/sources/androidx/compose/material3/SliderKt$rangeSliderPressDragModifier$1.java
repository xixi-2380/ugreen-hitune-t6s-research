package androidx.compose.material3;

import androidx.compose.foundation.gestures.AbstractC0424e;
import com.yalantis.ucrop.view.CropImageView;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/s;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/s;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1", f = "Slider.kt", l = {1496}, m = "invokeSuspend")
final class SliderKt$rangeSliderPressDragModifier$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ androidx.compose.foundation.interaction.m $endInteractionSource;
    final /* synthetic */ androidx.compose.foundation.interaction.m $startInteractionSource;
    final /* synthetic */ C0619q2 $state;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1", f = "Slider.kt", l = {1497}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.ui.input.pointer.s $$this$pointerInput;
        final /* synthetic */ C0614p2 $rangeSliderLogic;
        final /* synthetic */ C0619q2 $state;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/b;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/b;)V"}, k = 3, mv = {1, 8, 0})
        @Wb.c(c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1", f = "Slider.kt", l = {1498, 1509, 1528}, m = "invokeSuspend")
        public static final class C00451 extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.B $$this$coroutineScope;
            final /* synthetic */ C0614p2 $rangeSliderLogic;
            final /* synthetic */ C0619q2 $state;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;

            /* JADX INFO: renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
            @Wb.c(c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2", f = "Slider.kt", l = {1545}, m = "invokeSuspend")
            public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ Ref$BooleanRef $draggingStart;
                final /* synthetic */ androidx.compose.foundation.interaction.d $finishInteraction;
                final /* synthetic */ C0614p2 $rangeSliderLogic;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(C0614p2 c0614p2, Ref$BooleanRef ref$BooleanRef, androidx.compose.foundation.interaction.d dVar, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.$rangeSliderLogic = c0614p2;
                    this.$draggingStart = ref$BooleanRef;
                    this.$finishInteraction = dVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.$rangeSliderLogic, this.$draggingStart, this.$finishInteraction, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i3 = this.label;
                    if (i3 == 0) {
                        kotlin.f.b(obj);
                        C0614p2 c0614p2 = this.$rangeSliderLogic;
                        androidx.compose.foundation.interaction.m mVar = this.$draggingStart.element ? c0614p2.f10392b : c0614p2.c;
                        androidx.compose.foundation.interaction.d dVar = this.$finishInteraction;
                        this.label = 1;
                        if (((androidx.compose.foundation.interaction.n) mVar).b(dVar, this) == coroutineSingletons) {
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
            public C00451(C0619q2 c0619q2, C0614p2 c0614p2, kotlinx.coroutines.B b10, Continuation<? super C00451> continuation) {
                super(2, continuation);
                this.$state = c0619q2;
                this.$rangeSliderLogic = c0614p2;
                this.$$this$coroutineScope = b10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                C00451 c00451 = new C00451(this.$state, this.$rangeSliderLogic, this.$$this$coroutineScope, continuation);
                c00451.L$0 = obj;
                return c00451;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.b bVar, Continuation<? super kotlin.m> continuation) {
                return ((C00451) create(bVar, continuation)).invokeSuspend(kotlin.m.f33901a);
            }

            /* JADX WARN: Code duplicated, block: B:36:0x00fd  */
            /* JADX WARN: Code duplicated, block: B:38:0x010c  */
            /* JADX WARN: Code duplicated, block: B:39:0x0114  */
            /* JADX WARN: Code duplicated, block: B:55:0x017f  */
            /* JADX WARN: Code duplicated, block: B:56:0x0186  */
            /* JADX WARN: Code duplicated, block: B:61:0x01b4  */
            /* JADX WARN: Code duplicated, block: B:64:0x01be A[Catch: CancellationException -> 0x01cc, TryCatch #0 {CancellationException -> 0x01cc, blocks: (B:8:0x001b, B:62:0x01b6, B:64:0x01be, B:65:0x01c4), top: B:72:0x001b }] */
            /* JADX WARN: Code duplicated, block: B:65:0x01c4 A[Catch: CancellationException -> 0x01cc, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x01cc, blocks: (B:8:0x001b, B:62:0x01b6, B:64:0x01be, B:65:0x01c4), top: B:72:0x001b }] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                androidx.compose.ui.input.pointer.b bVar;
                Object objC;
                Object objH;
                androidx.compose.foundation.interaction.b bVar2;
                final Ref$BooleanRef ref$BooleanRef;
                androidx.compose.ui.input.pointer.b bVar3;
                androidx.compose.ui.input.pointer.o oVar;
                Ref$FloatRef ref$FloatRef;
                Pair pair;
                boolean z10;
                C0619q2 c0619q2;
                float fK;
                Ref$BooleanRef ref$BooleanRef2;
                androidx.compose.foundation.interaction.b bVar4;
                Object objI;
                C0619q2 c0619q3;
                androidx.compose.ui.platform.R0 r0I;
                int i3;
                float fE;
                androidx.compose.foundation.interaction.d aVar;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.label;
                boolean z11 = true;
                if (i10 == 0) {
                    kotlin.f.b(obj);
                    bVar = (androidx.compose.ui.input.pointer.b) this.L$0;
                    this.L$0 = bVar;
                    this.label = 1;
                    objC = androidx.compose.foundation.gestures.c0.c(bVar, null, this, 2);
                    if (objC != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i10 == 1) {
                    bVar = (androidx.compose.ui.input.pointer.b) this.L$0;
                    kotlin.f.b(obj);
                    objC = obj;
                } else {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ref$BooleanRef2 = (Ref$BooleanRef) this.L$1;
                        bVar4 = (androidx.compose.foundation.interaction.b) this.L$0;
                        try {
                            kotlin.f.b(obj);
                            objI = obj;
                            if (((Boolean) objI).booleanValue()) {
                                aVar = new androidx.compose.foundation.interaction.c(bVar4);
                            } else {
                                aVar = new androidx.compose.foundation.interaction.a(bVar4);
                            }
                        } catch (CancellationException unused) {
                            aVar = new androidx.compose.foundation.interaction.a(bVar4);
                        }
                        this.$state.f10425n.invoke(Boolean.valueOf(ref$BooleanRef2.element));
                        kotlinx.coroutines.D.A(this.$$this$coroutineScope, null, null, new AnonymousClass2(this.$rangeSliderLogic, ref$BooleanRef2, aVar, null), 3);
                        return kotlin.m.f33901a;
                    }
                    ref$BooleanRef = (Ref$BooleanRef) this.L$4;
                    Ref$FloatRef ref$FloatRef2 = (Ref$FloatRef) this.L$3;
                    androidx.compose.foundation.interaction.b bVar5 = (androidx.compose.foundation.interaction.b) this.L$2;
                    androidx.compose.ui.input.pointer.o oVar2 = (androidx.compose.ui.input.pointer.o) this.L$1;
                    androidx.compose.ui.input.pointer.b bVar6 = (androidx.compose.ui.input.pointer.b) this.L$0;
                    kotlin.f.b(obj);
                    bVar3 = bVar6;
                    oVar = oVar2;
                    ref$FloatRef = ref$FloatRef2;
                    bVar2 = bVar5;
                    objH = obj;
                    pair = (Pair) objH;
                    if (pair != null) {
                        c0619q3 = this.$state;
                        r0I = ((androidx.compose.ui.input.pointer.y) bVar3).i();
                        i3 = oVar.f11418i;
                        float f10 = R0.f9997a;
                        if (i3 == 2) {
                            fE = r0I.e() * R0.f9997a;
                        } else {
                            fE = r0I.e();
                        }
                        if (Math.abs(c0619q3.f10423l.k() - ref$FloatRef.element) < fE && Math.abs(c0619q3.k.k() - ref$FloatRef.element) < fE) {
                            float fFloatValue = ((Number) pair.getSecond()).floatValue();
                            if (((Boolean) c0619q3.f10424m.getValue()).booleanValue() ? fFloatValue >= CropImageView.DEFAULT_ASPECT_RATIO : fFloatValue < CropImageView.DEFAULT_ASPECT_RATIO) {
                            }
                            ref$BooleanRef.element = z11;
                            ref$FloatRef.element = F.c.d(androidx.compose.ui.input.pointer.m.g((androidx.compose.ui.input.pointer.o) pair.getFirst(), false)) + ref$FloatRef.element;
                        }
                    }
                    C0614p2 c0614p2 = this.$rangeSliderLogic;
                    z10 = ref$BooleanRef.element;
                    float f11 = ref$FloatRef.element;
                    kotlinx.coroutines.B b10 = this.$$this$coroutineScope;
                    c0619q2 = c0614p2.f10391a;
                    if (z10) {
                        fK = c0619q2.k.k();
                    } else {
                        fK = c0619q2.f10423l.k();
                    }
                    c0619q2.e(f11 - fK, z10);
                    kotlinx.coroutines.D.A(b10, null, null, new RangeSliderLogic$captureThumb$1(c0614p2, z10, bVar2, null), 3);
                    try {
                        long j = oVar.f11411a;
                        final C0619q2 c0619q4 = this.$state;
                        Function1 function1 = new Function1() { // from class: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$finishInteraction$success$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.input.pointer.o oVar3) {
                                float fD = F.c.d(androidx.compose.ui.input.pointer.m.g(oVar3, false));
                                C0619q2 c0619q5 = c0619q4;
                                boolean z12 = ref$BooleanRef.element;
                                if (((Boolean) c0619q5.f10424m.getValue()).booleanValue()) {
                                    fD = -fD;
                                }
                                c0619q5.e(fD, z12);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.input.pointer.o) obj2);
                                return kotlin.m.f33901a;
                            }
                        };
                        this.L$0 = bVar2;
                        this.L$1 = ref$BooleanRef;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 3;
                        objI = androidx.compose.foundation.gestures.B.i(bVar3, j, function1, this);
                        if (objI != coroutineSingletons) {
                            ref$BooleanRef2 = ref$BooleanRef;
                            bVar4 = bVar2;
                            if (((Boolean) objI).booleanValue()) {
                                aVar = new androidx.compose.foundation.interaction.c(bVar4);
                            } else {
                                aVar = new androidx.compose.foundation.interaction.a(bVar4);
                            }
                            this.$state.f10425n.invoke(Boolean.valueOf(ref$BooleanRef2.element));
                            kotlinx.coroutines.D.A(this.$$this$coroutineScope, null, null, new AnonymousClass2(this.$rangeSliderLogic, ref$BooleanRef2, aVar, null), 3);
                            return kotlin.m.f33901a;
                        }
                        return coroutineSingletons;
                    } catch (CancellationException unused2) {
                        ref$BooleanRef2 = ref$BooleanRef;
                        bVar4 = bVar2;
                        aVar = new androidx.compose.foundation.interaction.a(bVar4);
                    }
                }
                androidx.compose.ui.input.pointer.b bVar7 = bVar;
                androidx.compose.ui.input.pointer.o oVar3 = (androidx.compose.ui.input.pointer.o) objC;
                androidx.compose.foundation.interaction.b bVar8 = new androidx.compose.foundation.interaction.b();
                Ref$FloatRef ref$FloatRef3 = new Ref$FloatRef();
                float fK2 = ((Boolean) this.$state.f10424m.getValue()).booleanValue() ? this.$state.j.k() - F.c.d(oVar3.c) : F.c.d(oVar3.c);
                ref$FloatRef3.element = fK2;
                C0619q2 c0619q5 = this.$rangeSliderLogic.f10391a;
                int iCompare = Float.compare(Math.abs(c0619q5.k.k() - fK2), Math.abs(c0619q5.f10423l.k() - fK2));
                Ref$BooleanRef ref$BooleanRef3 = new Ref$BooleanRef();
                ref$BooleanRef3.element = iCompare == 0 ? this.$state.k.k() > ref$FloatRef3.element : iCompare < 0;
                long j2 = oVar3.f11411a;
                int i11 = oVar3.f11418i;
                this.L$0 = bVar7;
                this.L$1 = oVar3;
                this.L$2 = bVar8;
                this.L$3 = ref$FloatRef3;
                this.L$4 = ref$BooleanRef3;
                this.label = 2;
                objH = R2.h(bVar7, j2, i11, this);
                if (objH != coroutineSingletons) {
                    bVar2 = bVar8;
                    ref$BooleanRef = ref$BooleanRef3;
                    bVar3 = bVar7;
                    oVar = oVar3;
                    ref$FloatRef = ref$FloatRef3;
                    pair = (Pair) objH;
                    if (pair != null) {
                        c0619q3 = this.$state;
                        r0I = ((androidx.compose.ui.input.pointer.y) bVar3).i();
                        i3 = oVar.f11418i;
                        float f12 = R0.f9997a;
                        if (i3 == 2) {
                            fE = r0I.e() * R0.f9997a;
                        } else {
                            fE = r0I.e();
                        }
                        if (Math.abs(c0619q3.f10423l.k() - ref$FloatRef.element) < fE) {
                            float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
                            z11 = ((Boolean) c0619q3.f10424m.getValue()).booleanValue() ? false : false;
                            ref$BooleanRef.element = z11;
                            ref$FloatRef.element = F.c.d(androidx.compose.ui.input.pointer.m.g((androidx.compose.ui.input.pointer.o) pair.getFirst(), false)) + ref$FloatRef.element;
                        }
                    }
                    C0614p2 c0614p3 = this.$rangeSliderLogic;
                    z10 = ref$BooleanRef.element;
                    float f13 = ref$FloatRef.element;
                    kotlinx.coroutines.B b11 = this.$$this$coroutineScope;
                    c0619q2 = c0614p3.f10391a;
                    if (z10) {
                        fK = c0619q2.k.k();
                    } else {
                        fK = c0619q2.f10423l.k();
                    }
                    c0619q2.e(f13 - fK, z10);
                    kotlinx.coroutines.D.A(b11, null, null, new RangeSliderLogic$captureThumb$1(c0614p3, z10, bVar2, null), 3);
                    long j3 = oVar.f11411a;
                    final C0619q2 c0619q6 = this.$state;
                    Function1 function2 = new Function1() { // from class: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$finishInteraction$success$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.input.pointer.o oVar4) {
                            float fD = F.c.d(androidx.compose.ui.input.pointer.m.g(oVar4, false));
                            C0619q2 c0619q7 = c0619q6;
                            boolean z12 = ref$BooleanRef.element;
                            if (((Boolean) c0619q7.f10424m.getValue()).booleanValue()) {
                                fD = -fD;
                            }
                            c0619q7.e(fD, z12);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.input.pointer.o) obj2);
                            return kotlin.m.f33901a;
                        }
                    };
                    this.L$0 = bVar2;
                    this.L$1 = ref$BooleanRef;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 3;
                    objI = androidx.compose.foundation.gestures.B.i(bVar3, j3, function2, this);
                    if (objI != coroutineSingletons) {
                        ref$BooleanRef2 = ref$BooleanRef;
                        bVar4 = bVar2;
                        if (((Boolean) objI).booleanValue()) {
                            aVar = new androidx.compose.foundation.interaction.c(bVar4);
                        } else {
                            aVar = new androidx.compose.foundation.interaction.a(bVar4);
                        }
                        this.$state.f10425n.invoke(Boolean.valueOf(ref$BooleanRef2.element));
                        kotlinx.coroutines.D.A(this.$$this$coroutineScope, null, null, new AnonymousClass2(this.$rangeSliderLogic, ref$BooleanRef2, aVar, null), 3);
                        return kotlin.m.f33901a;
                    }
                }
                return coroutineSingletons;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(androidx.compose.ui.input.pointer.s sVar, C0619q2 c0619q2, C0614p2 c0614p2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$$this$pointerInput = sVar;
            this.$state = c0619q2;
            this.$rangeSliderLogic = c0614p2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$pointerInput, this.$state, this.$rangeSliderLogic, continuation);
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
                C00451 c00451 = new C00451(this.$state, this.$rangeSliderLogic, b10, null);
                this.label = 1;
                if (AbstractC0424e.h(sVar, c00451, this) == coroutineSingletons) {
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
    public SliderKt$rangeSliderPressDragModifier$1(C0619q2 c0619q2, androidx.compose.foundation.interaction.m mVar, androidx.compose.foundation.interaction.m mVar2, Continuation<? super SliderKt$rangeSliderPressDragModifier$1> continuation) {
        super(2, continuation);
        this.$state = c0619q2;
        this.$startInteractionSource = mVar;
        this.$endInteractionSource = mVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        SliderKt$rangeSliderPressDragModifier$1 sliderKt$rangeSliderPressDragModifier$1 = new SliderKt$rangeSliderPressDragModifier$1(this.$state, this.$startInteractionSource, this.$endInteractionSource, continuation);
        sliderKt$rangeSliderPressDragModifier$1.L$0 = obj;
        return sliderKt$rangeSliderPressDragModifier$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(androidx.compose.ui.input.pointer.s sVar, Continuation<? super kotlin.m> continuation) {
        return ((SliderKt$rangeSliderPressDragModifier$1) create(sVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) this.L$0;
            C0619q2 c0619q2 = this.$state;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(sVar, c0619q2, new C0614p2(c0619q2, this.$startInteractionSource, this.$endInteractionSource), null);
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
