package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/s;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/s;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1", f = "TimePicker.kt", l = {1292}, m = "invokeSuspend")
final class ClockDialNode$pointerInputDragNode$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ C0557e0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClockDialNode$pointerInputDragNode$1(C0557e0 c0557e0, Continuation<? super ClockDialNode$pointerInputDragNode$1> continuation) {
        super(2, continuation);
        this.this$0 = c0557e0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ClockDialNode$pointerInputDragNode$1 clockDialNode$pointerInputDragNode$1 = new ClockDialNode$pointerInputDragNode$1(this.this$0, continuation);
        clockDialNode$pointerInputDragNode$1.L$0 = obj;
        return clockDialNode$pointerInputDragNode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(androidx.compose.ui.input.pointer.s sVar, Continuation<? super kotlin.m> continuation) {
        return ((ClockDialNode$pointerInputDragNode$1) create(sVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) this.L$0;
            final C0557e0 c0557e0 = this.this$0;
            p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1.1

                /* JADX INFO: renamed from: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                @Wb.c(c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$1$1", f = "TimePicker.kt", l = {1296, 1298}, m = "invokeSuspend")
                public static final class C00381 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ C0557e0 this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C00381(C0557e0 c0557e0, Continuation<? super C00381> continuation) {
                        super(2, continuation);
                        this.this$0 = c0557e0;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                        return new C00381(this.this$0, continuation);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
                    
                        if (r5.a(r4) == r0) goto L21;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
                    
                        if (r5.i(r4) == r0) goto L21;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
                    
                        return r0;
                     */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                        /*
                            r4 = this;
                            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                            int r1 = r4.label
                            r2 = 2
                            r3 = 1
                            if (r1 == 0) goto L19
                            if (r1 == r3) goto L15
                            if (r1 != r2) goto Ld
                            goto L15
                        Ld:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r0)
                            throw r5
                        L15:
                            kotlin.f.b(r5)
                            goto L55
                        L19:
                            kotlin.f.b(r5)
                            androidx.compose.material3.e0 r5 = r4.this$0
                            androidx.compose.material3.D3 r5 = r5.f10142p
                            int r5 = r5.e()
                            if (r5 != 0) goto L3e
                            androidx.compose.material3.e0 r5 = r4.this$0
                            boolean r1 = r5.f10143q
                            if (r1 == 0) goto L3e
                            androidx.compose.material3.D3 r5 = r5.f10142p
                            r5.h(r3)
                            androidx.compose.material3.e0 r5 = r4.this$0
                            androidx.compose.material3.D3 r5 = r5.f10142p
                            r4.label = r3
                            java.lang.Object r5 = r5.a(r4)
                            if (r5 != r0) goto L55
                            goto L54
                        L3e:
                            androidx.compose.material3.e0 r5 = r4.this$0
                            androidx.compose.material3.D3 r5 = r5.f10142p
                            int r5 = r5.e()
                            if (r5 != r3) goto L55
                            androidx.compose.material3.e0 r5 = r4.this$0
                            androidx.compose.material3.D3 r5 = r5.f10142p
                            r4.label = r2
                            java.lang.Object r5 = r5.i(r4)
                            if (r5 != r0) goto L55
                        L54:
                            return r0
                        L55:
                            kotlin.m r5 = kotlin.m.f33901a
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1.AnonymousClass1.C00381.invokeSuspend(java.lang.Object):java.lang.Object");
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                        return ((C00381) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                    }
                }

                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m203invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m203invoke() {
                    kotlinx.coroutines.D.A(c0557e0.B0(), null, null, new C00381(c0557e0, null), 3);
                }
            };
            final C0557e0 c0557e1 = this.this$0;
            Function2 function2 = new Function2() { // from class: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1.2

                /* JADX INFO: renamed from: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                @Wb.c(c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$2$1", f = "TimePicker.kt", l = {1305}, m = "invokeSuspend")
                public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                    final /* synthetic */ long $dragAmount;
                    int label;
                    final /* synthetic */ C0557e0 this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(C0557e0 c0557e0, long j, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = c0557e0;
                        this.$dragAmount = j;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, this.$dragAmount, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i3 = this.label;
                        kotlin.m mVar = kotlin.m.f33901a;
                        if (i3 == 0) {
                            kotlin.f.b(obj);
                            C0557e0 c0557e0 = this.this$0;
                            c0557e0.f10144r = F.c.d(this.$dragAmount) + c0557e0.f10144r;
                            C0557e0 c0557e1 = this.this$0;
                            c0557e1.f10145s = F.c.e(this.$dragAmount) + c0557e1.f10145s;
                            C0557e0 c0557e2 = this.this$0;
                            D3 d10 = c0557e2.f10142p;
                            float fB = c0557e2.f10145s - ((int) (d10.b() & 4294967295L));
                            C0557e0 c0557e3 = this.this$0;
                            float fB2 = c0557e3.f10144r - ((int) (c0557e3.f10142p.b() >> 32));
                            float f10 = C3.f9824a;
                            float fAtan2 = ((float) Math.atan2(fB, fB2)) - 1.5707964f;
                            if (fAtan2 < CropImageView.DEFAULT_ASPECT_RATIO) {
                                fAtan2 += 6.2831855f;
                            }
                            this.label = 1;
                            Object objB = d10.f9848i.b(MutatePriority.UserInput, new TimePickerState$update$2(d10, fAtan2, false, null), this);
                            if (objB != coroutineSingletons) {
                                objB = mVar;
                            }
                            if (objB == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i3 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.f.b(obj);
                        }
                        return mVar;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                        return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                    }
                }

                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m204invokeUv8p0NA((androidx.compose.ui.input.pointer.o) obj2, ((F.c) obj3).f1553a);
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                public final void m204invokeUv8p0NA(androidx.compose.ui.input.pointer.o oVar, long j) {
                    kotlinx.coroutines.D.A(c0557e1.B0(), null, null, new AnonymousClass1(c0557e1, j, null), 3);
                    C0557e0 c0557e2 = c0557e1;
                    c0557e2.f10142p.f(c0557e2.f10144r, c0557e2.f10145s, androidx.compose.ui.node.E.z(c0557e2).f11572s.k0(C3.f9830h));
                }
            };
            this.label = 1;
            if (androidx.compose.foundation.gestures.B.e(sVar, new Function1() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$2
                @Override // kotlin.jvm.functions.Function1
                public /* synthetic */ Object invoke(Object obj2) {
                    m66invokek4lQ0M(((F.c) obj2).f1553a);
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m66invokek4lQ0M(long j) {
                }
            }, aVar, new p051dc.a() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$4
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m68invoke() {
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m68invoke();
                    return kotlin.m.f33901a;
                }
            }, function2, this) == coroutineSingletons) {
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
