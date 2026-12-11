package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.C0378f;
import androidx.compose.animation.core.C0380h;
import androidx.compose.animation.core.InterfaceC0379g;
import androidx.compose.animation.core.r;
import androidx.compose.foundation.gestures.Q;
import androidx.compose.runtime.C0682i0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f8557a = 400;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(final Q q3, final float f10, C0380h c0380h, r rVar, final Function1 function1, ContinuationImpl continuationImpl) {
        SnapFlingBehaviorKt$animateDecay$1 snapFlingBehaviorKt$animateDecay$1;
        Ref$FloatRef ref$FloatRef;
        if (continuationImpl instanceof SnapFlingBehaviorKt$animateDecay$1) {
            snapFlingBehaviorKt$animateDecay$1 = (SnapFlingBehaviorKt$animateDecay$1) continuationImpl;
            int i3 = snapFlingBehaviorKt$animateDecay$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snapFlingBehaviorKt$animateDecay$1.label = i3 - Integer.MIN_VALUE;
            } else {
                snapFlingBehaviorKt$animateDecay$1 = new SnapFlingBehaviorKt$animateDecay$1(continuationImpl);
            }
        } else {
            snapFlingBehaviorKt$animateDecay$1 = new SnapFlingBehaviorKt$animateDecay$1(continuationImpl);
        }
        Object obj = snapFlingBehaviorKt$animateDecay$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = snapFlingBehaviorKt$animateDecay$1.label;
        if (i10 == 0) {
            f.b(obj);
            final Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            boolean z10 = ((Number) c0380h.b()).floatValue() == CropImageView.DEFAULT_ASPECT_RATIO;
            Function1 function2 = new Function1() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(C0378f c0378f) {
                    C0682i0 c0682i0 = c0378f.f8236e;
                    if (Math.abs(((Number) c0682i0.getValue()).floatValue()) >= Math.abs(f10)) {
                        float fC = d.c(((Number) c0682i0.getValue()).floatValue(), f10);
                        float f11 = fC - ref$FloatRef2.element;
                        Q q6 = q3;
                        Function1 function3 = function1;
                        float fA = q6.a(f11);
                        function3.invoke(Float.valueOf(fA));
                        if (Math.abs(f11 - fA) > 0.5f) {
                            c0378f.a();
                        }
                        c0378f.a();
                        ref$FloatRef2.element = fC;
                        return;
                    }
                    float fFloatValue = ((Number) c0682i0.getValue()).floatValue() - ref$FloatRef2.element;
                    Q q10 = q3;
                    Function1 function4 = function1;
                    float f12 = d.f8557a;
                    float fA2 = q10.a(fFloatValue);
                    function4.invoke(Float.valueOf(fA2));
                    if (Math.abs(fFloatValue - fA2) > 0.5f) {
                        c0378f.a();
                    }
                    ref$FloatRef2.element = ((Number) c0682i0.getValue()).floatValue();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((C0378f) obj2);
                    return m.f33901a;
                }
            };
            snapFlingBehaviorKt$animateDecay$1.L$0 = c0380h;
            snapFlingBehaviorKt$animateDecay$1.L$1 = ref$FloatRef2;
            snapFlingBehaviorKt$animateDecay$1.F$0 = f10;
            snapFlingBehaviorKt$animateDecay$1.label = 1;
            if (AbstractC0374b.g(c0380h, rVar, !z10, function2, snapFlingBehaviorKt$animateDecay$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$FloatRef = ref$FloatRef2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = snapFlingBehaviorKt$animateDecay$1.F$0;
            ref$FloatRef = (Ref$FloatRef) snapFlingBehaviorKt$animateDecay$1.L$1;
            c0380h = (C0380h) snapFlingBehaviorKt$animateDecay$1.L$0;
            f.b(obj);
        }
        return new a(new Float(f10 - ref$FloatRef.element), c0380h);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object b(final Q q3, float f10, final float f11, C0380h c0380h, InterfaceC0379g interfaceC0379g, final Function1 function1, ContinuationImpl continuationImpl) {
        SnapFlingBehaviorKt$animateWithTarget$1 snapFlingBehaviorKt$animateWithTarget$1;
        Ref$FloatRef ref$FloatRef;
        C0380h c0380h2;
        float f12;
        if (continuationImpl instanceof SnapFlingBehaviorKt$animateWithTarget$1) {
            snapFlingBehaviorKt$animateWithTarget$1 = (SnapFlingBehaviorKt$animateWithTarget$1) continuationImpl;
            int i3 = snapFlingBehaviorKt$animateWithTarget$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snapFlingBehaviorKt$animateWithTarget$1.label = i3 - Integer.MIN_VALUE;
            } else {
                snapFlingBehaviorKt$animateWithTarget$1 = new SnapFlingBehaviorKt$animateWithTarget$1(continuationImpl);
            }
        } else {
            snapFlingBehaviorKt$animateWithTarget$1 = new SnapFlingBehaviorKt$animateWithTarget$1(continuationImpl);
        }
        SnapFlingBehaviorKt$animateWithTarget$1 snapFlingBehaviorKt$animateWithTarget$2 = snapFlingBehaviorKt$animateWithTarget$1;
        Object obj = snapFlingBehaviorKt$animateWithTarget$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = snapFlingBehaviorKt$animateWithTarget$2.label;
        if (i10 == 0) {
            f.b(obj);
            final Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            float fFloatValue = ((Number) c0380h.b()).floatValue();
            Float f13 = new Float(f10);
            boolean z10 = ((Number) c0380h.b()).floatValue() == CropImageView.DEFAULT_ASPECT_RATIO;
            Function1 function2 = new Function1() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateWithTarget$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(C0378f c0378f) {
                    float fC = d.c(((Number) c0378f.f8236e.getValue()).floatValue(), f11);
                    float f14 = fC - ref$FloatRef2.element;
                    float fA = q3.a(f14);
                    function1.invoke(Float.valueOf(fA));
                    if (Math.abs(f14 - fA) > 0.5f || fC != ((Number) c0378f.f8236e.getValue()).floatValue()) {
                        c0378f.a();
                    }
                    ref$FloatRef2.element += fA;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((C0378f) obj2);
                    return m.f33901a;
                }
            };
            snapFlingBehaviorKt$animateWithTarget$2.L$0 = c0380h;
            snapFlingBehaviorKt$animateWithTarget$2.L$1 = ref$FloatRef2;
            snapFlingBehaviorKt$animateWithTarget$2.F$0 = f10;
            snapFlingBehaviorKt$animateWithTarget$2.F$1 = fFloatValue;
            snapFlingBehaviorKt$animateWithTarget$2.label = 1;
            if (AbstractC0374b.i(c0380h, f13, interfaceC0379g, !z10, function2, snapFlingBehaviorKt$animateWithTarget$2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$FloatRef = ref$FloatRef2;
            c0380h2 = c0380h;
            f12 = fFloatValue;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f12 = snapFlingBehaviorKt$animateWithTarget$2.F$1;
            f10 = snapFlingBehaviorKt$animateWithTarget$2.F$0;
            ref$FloatRef = (Ref$FloatRef) snapFlingBehaviorKt$animateWithTarget$2.L$1;
            c0380h2 = (C0380h) snapFlingBehaviorKt$animateWithTarget$2.L$0;
            f.b(obj);
        }
        return new a(new Float(f10 - ref$FloatRef.element), AbstractC0374b.n(c0380h2, CropImageView.DEFAULT_ASPECT_RATIO, c(((Number) c0380h2.b()).floatValue(), f12), 29));
    }

    public static final float c(float f10, float f11) {
        if (f11 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        return (f11 <= CropImageView.DEFAULT_ASPECT_RATIO ? f10 >= f11 : f10 <= f11) ? f10 : f11;
    }
}
