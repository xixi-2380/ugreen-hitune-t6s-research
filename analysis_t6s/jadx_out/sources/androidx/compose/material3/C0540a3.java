package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.C0378f;
import androidx.compose.animation.core.C0380h;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.C0682i0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: renamed from: androidx.compose.material3.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0540a3 implements androidx.compose.foundation.gestures.J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.r f10098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.animation.core.r f10099b;
    public final androidx.compose.animation.core.O c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final T.b f10100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Z2 f10102f = new Z2(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f10103g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f10104h = 400;

    public C0540a3(androidx.compose.foundation.lazy.r rVar, androidx.compose.animation.core.r rVar2, androidx.compose.animation.core.O o3, T.b bVar) {
        this.f10098a = rVar;
        this.f10099b = rVar2;
        this.c = o3;
        this.f10100d = bVar;
        this.f10101e = bVar.k0(this.f10104h);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public static final Object b(C0540a3 c0540a3, androidx.compose.foundation.gestures.Q q3, float f10, ContinuationImpl continuationImpl) {
        SnapFlingBehavior$longSnap$1 snapFlingBehavior$longSnap$1;
        float size;
        c0540a3.getClass();
        androidx.compose.foundation.lazy.r rVar = c0540a3.f10098a;
        if (continuationImpl instanceof SnapFlingBehavior$longSnap$1) {
            snapFlingBehavior$longSnap$1 = (SnapFlingBehavior$longSnap$1) continuationImpl;
            int i3 = snapFlingBehavior$longSnap$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$longSnap$1.label = i3 - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$longSnap$1 = new SnapFlingBehavior$longSnap$1(c0540a3, continuationImpl);
            }
        } else {
            snapFlingBehavior$longSnap$1 = new SnapFlingBehavior$longSnap$1(c0540a3, continuationImpl);
        }
        SnapFlingBehavior$longSnap$1 snapFlingBehavior$longSnap$2 = snapFlingBehavior$longSnap$1;
        Object objH = snapFlingBehavior$longSnap$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = snapFlingBehavior$longSnap$2.label;
        if (i10 == 0) {
            kotlin.f.b(objH);
            float fAbs = Math.abs(AbstractC0374b.l(c0540a3.f10099b, f10));
            if (rVar.h().f8975g.isEmpty()) {
                size = 0.0f;
            } else {
                List list = rVar.h().f8975g;
                int size2 = list.size();
                int i11 = 0;
                for (int i12 = 0; i12 < size2; i12++) {
                    i11 += ((androidx.compose.foundation.lazy.n) list.get(i12)).f8991n;
                }
                size = i11 / rVar.h().f8975g.size();
            }
            float fSignum = fAbs - size;
            if (fSignum < CropImageView.DEFAULT_ASPECT_RATIO) {
                fSignum = 0.0f;
            }
            if (fSignum != CropImageView.DEFAULT_ASPECT_RATIO) {
                fSignum *= Math.signum(f10);
            }
            snapFlingBehavior$longSnap$2.L$0 = c0540a3;
            snapFlingBehavior$longSnap$2.L$1 = q3;
            snapFlingBehavior$longSnap$2.label = 1;
            objH = c0540a3.h(q3, fSignum, f10, snapFlingBehavior$longSnap$2);
            if (objH != coroutineSingletons) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objH);
            return objH;
        }
        q3 = (androidx.compose.foundation.gestures.Q) snapFlingBehavior$longSnap$2.L$1;
        c0540a3 = (C0540a3) snapFlingBehavior$longSnap$2.L$0;
        kotlin.f.b(objH);
        C0540a3 c0540a4 = c0540a3;
        C0616q c0616q = (C0616q) objH;
        float fFloatValue = c0616q.f10407a.floatValue();
        C0380h c0380hN = AbstractC0374b.n(c0616q.f10408b, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 30);
        androidx.compose.animation.core.O o3 = c0540a4.c;
        snapFlingBehavior$longSnap$2.L$0 = null;
        snapFlingBehavior$longSnap$2.L$1 = null;
        snapFlingBehavior$longSnap$2.label = 2;
        Object objD = c0540a4.d(q3, fFloatValue, fFloatValue, c0380hN, o3, snapFlingBehavior$longSnap$2);
        return objD == coroutineSingletons ? coroutineSingletons : objD;
    }

    public static float e(float f10, float f11) {
        if (f11 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        return (f11 <= CropImageView.DEFAULT_ASPECT_RATIO ? f10 >= f11 : f10 <= f11) ? f10 : f11;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    public static float f(float f10, androidx.compose.foundation.lazy.r rVar) {
        androidx.compose.foundation.lazy.m mVarH = rVar.h();
        List list = mVarH.f8975g;
        androidx.compose.ui.layout.I i3 = mVarH.f8980n;
        int size = list.size();
        float f11 = Float.NEGATIVE_INFINITY;
        float f12 = Float.POSITIVE_INFINITY;
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.foundation.lazy.n nVar = (androidx.compose.foundation.lazy.n) list.get(i10);
            float f13 = 2;
            float fA = nVar.f8990m - ((((((int) (mVarH.k == Orientation.Vertical ? F0.a.a(i3.e(), i3.getHeight()) & 4294967295L : F0.a.a(i3.e(), i3.getHeight()) >> 32)) - (-mVarH.f8976h)) - mVarH.f8978l) / f13) - (nVar.f8991n / f13));
            if (fA <= CropImageView.DEFAULT_ASPECT_RATIO && fA > f11) {
                f11 = fA;
            }
            if (fA >= CropImageView.DEFAULT_ASPECT_RATIO && fA < f12) {
                f12 = fA;
            }
        }
        float fSignum = Math.signum(f10);
        if (fSignum == CropImageView.DEFAULT_ASPECT_RATIO) {
            if (Math.abs(f12) <= Math.abs(f11)) {
                f11 = f12;
            }
        } else if (fSignum == 1.0f) {
            f11 = f12;
        } else if (fSignum != -1.0f) {
            f11 = 0.0f;
        }
        return (f11 == Float.POSITIVE_INFINITY || f11 == Float.NEGATIVE_INFINITY) ? CropImageView.DEFAULT_ASPECT_RATIO : f11;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.J
    public final Object a(androidx.compose.foundation.gestures.a0 a0Var, float f10, Continuation continuation) throws Throwable {
        SnapFlingBehavior$performFling$1 snapFlingBehavior$performFling$1;
        if (continuation instanceof SnapFlingBehavior$performFling$1) {
            snapFlingBehavior$performFling$1 = (SnapFlingBehavior$performFling$1) continuation;
            int i3 = snapFlingBehavior$performFling$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$performFling$1.label = i3 - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$performFling$1 = new SnapFlingBehavior$performFling$1(this, continuation);
            }
        } else {
            snapFlingBehavior$performFling$1 = new SnapFlingBehavior$performFling$1(this, continuation);
        }
        Object objG = snapFlingBehavior$performFling$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = snapFlingBehavior$performFling$1.label;
        if (i10 == 0) {
            kotlin.f.b(objG);
            snapFlingBehavior$performFling$1.label = 1;
            objG = g(a0Var, f10, snapFlingBehavior$performFling$1);
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objG);
        }
        C0616q c0616q = (C0616q) objG;
        float fFloatValue = c0616q.f10407a.floatValue();
        C0380h c0380h = c0616q.f10408b;
        float fFloatValue2 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (fFloatValue != CropImageView.DEFAULT_ASPECT_RATIO) {
            fFloatValue2 = ((Number) c0380h.b()).floatValue();
        }
        return new Float(fFloatValue2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(final androidx.compose.foundation.gestures.Q q3, final float f10, C0380h c0380h, androidx.compose.animation.core.r rVar, ContinuationImpl continuationImpl) {
        SnapFlingBehavior$animateDecay$1 snapFlingBehavior$animateDecay$1;
        Ref$FloatRef ref$FloatRef;
        if (continuationImpl instanceof SnapFlingBehavior$animateDecay$1) {
            snapFlingBehavior$animateDecay$1 = (SnapFlingBehavior$animateDecay$1) continuationImpl;
            int i3 = snapFlingBehavior$animateDecay$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$animateDecay$1.label = i3 - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$animateDecay$1 = new SnapFlingBehavior$animateDecay$1(this, continuationImpl);
            }
        } else {
            snapFlingBehavior$animateDecay$1 = new SnapFlingBehavior$animateDecay$1(this, continuationImpl);
        }
        Object obj = snapFlingBehavior$animateDecay$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = snapFlingBehavior$animateDecay$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            final Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            boolean z10 = ((Number) c0380h.b()).floatValue() == CropImageView.DEFAULT_ASPECT_RATIO;
            Function1 function1 = new Function1() { // from class: androidx.compose.material3.SnapFlingBehavior$animateDecay$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(C0378f c0378f) {
                    C0682i0 c0682i0 = c0378f.f8236e;
                    if (Math.abs(((Number) c0682i0.getValue()).floatValue()) < Math.abs(f10)) {
                        float fFloatValue = ((Number) c0682i0.getValue()).floatValue() - ref$FloatRef2.element;
                        if (Math.abs(fFloatValue - q3.a(fFloatValue)) > 0.5f) {
                            c0378f.a();
                        }
                        ref$FloatRef2.element = ((Number) c0682i0.getValue()).floatValue();
                        return;
                    }
                    C0540a3 c0540a3 = this;
                    float fFloatValue2 = ((Number) c0682i0.getValue()).floatValue();
                    float f11 = f10;
                    c0540a3.getClass();
                    float fE = C0540a3.e(fFloatValue2, f11) - ref$FloatRef2.element;
                    if (Math.abs(fE - q3.a(fE)) > 0.5f) {
                        c0378f.a();
                    }
                    c0378f.a();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((C0378f) obj2);
                    return kotlin.m.f33901a;
                }
            };
            snapFlingBehavior$animateDecay$1.L$0 = c0380h;
            snapFlingBehavior$animateDecay$1.L$1 = ref$FloatRef2;
            snapFlingBehavior$animateDecay$1.F$0 = f10;
            snapFlingBehavior$animateDecay$1.label = 1;
            if (AbstractC0374b.g(c0380h, rVar, !z10, function1, snapFlingBehavior$animateDecay$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$FloatRef = ref$FloatRef2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = snapFlingBehavior$animateDecay$1.F$0;
            ref$FloatRef = (Ref$FloatRef) snapFlingBehavior$animateDecay$1.L$1;
            c0380h = (C0380h) snapFlingBehavior$animateDecay$1.L$0;
            kotlin.f.b(obj);
        }
        return new C0616q(new Float(f10 - ref$FloatRef.element), c0380h);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(final androidx.compose.foundation.gestures.Q q3, float f10, final float f11, C0380h c0380h, androidx.compose.animation.core.O o3, ContinuationImpl continuationImpl) {
        SnapFlingBehavior$animateSnap$1 snapFlingBehavior$animateSnap$1;
        C0540a3 c0540a3;
        Ref$FloatRef ref$FloatRef;
        C0380h c0380h2;
        float f12;
        if (continuationImpl instanceof SnapFlingBehavior$animateSnap$1) {
            snapFlingBehavior$animateSnap$1 = (SnapFlingBehavior$animateSnap$1) continuationImpl;
            int i3 = snapFlingBehavior$animateSnap$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$animateSnap$1.label = i3 - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$animateSnap$1 = new SnapFlingBehavior$animateSnap$1(this, continuationImpl);
            }
        } else {
            snapFlingBehavior$animateSnap$1 = new SnapFlingBehavior$animateSnap$1(this, continuationImpl);
        }
        SnapFlingBehavior$animateSnap$1 snapFlingBehavior$animateSnap$2 = snapFlingBehavior$animateSnap$1;
        Object obj = snapFlingBehavior$animateSnap$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = snapFlingBehavior$animateSnap$2.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            final Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            float fFloatValue = ((Number) c0380h.b()).floatValue();
            Float f13 = new Float(f10);
            boolean z10 = ((Number) c0380h.b()).floatValue() == CropImageView.DEFAULT_ASPECT_RATIO;
            Function1 function1 = new Function1() { // from class: androidx.compose.material3.SnapFlingBehavior$animateSnap$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((C0378f) obj2);
                    return kotlin.m.f33901a;
                }

                public final void invoke(C0378f c0378f) {
                    C0540a3 c0540a4 = this.this$0;
                    float fFloatValue2 = ((Number) c0378f.f8236e.getValue()).floatValue();
                    float f14 = f11;
                    c0540a4.getClass();
                    float fE = C0540a3.e(fFloatValue2, f14);
                    float f15 = fE - ref$FloatRef2.element;
                    float fA = q3.a(f15);
                    if (Math.abs(f15 - fA) > 0.5f || fE != ((Number) c0378f.f8236e.getValue()).floatValue()) {
                        c0378f.a();
                    }
                    ref$FloatRef2.element += fA;
                }
            };
            snapFlingBehavior$animateSnap$2.L$0 = this;
            snapFlingBehavior$animateSnap$2.L$1 = c0380h;
            snapFlingBehavior$animateSnap$2.L$2 = ref$FloatRef2;
            snapFlingBehavior$animateSnap$2.F$0 = f10;
            snapFlingBehavior$animateSnap$2.F$1 = fFloatValue;
            snapFlingBehavior$animateSnap$2.label = 1;
            if (AbstractC0374b.i(c0380h, f13, o3, !z10, function1, snapFlingBehavior$animateSnap$2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            c0540a3 = this;
            ref$FloatRef = ref$FloatRef2;
            c0380h2 = c0380h;
            f12 = fFloatValue;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f12 = snapFlingBehavior$animateSnap$2.F$1;
            f10 = snapFlingBehavior$animateSnap$2.F$0;
            ref$FloatRef = (Ref$FloatRef) snapFlingBehavior$animateSnap$2.L$2;
            c0380h2 = (C0380h) snapFlingBehavior$animateSnap$2.L$1;
            c0540a3 = (C0540a3) snapFlingBehavior$animateSnap$2.L$0;
            kotlin.f.b(obj);
        }
        float fFloatValue2 = ((Number) c0380h2.b()).floatValue();
        c0540a3.getClass();
        return new C0616q(new Float(f10 - ref$FloatRef.element), AbstractC0374b.n(c0380h2, CropImageView.DEFAULT_ASPECT_RATIO, e(fFloatValue2, f12), 29));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0540a3)) {
            return false;
        }
        C0540a3 c0540a3 = (C0540a3) obj;
        return c0540a3.c.equals(this.c) && c0540a3.f10099b.equals(this.f10099b) && kotlin.jvm.internal.h.b(c0540a3.f10098a, this.f10098a) && kotlin.jvm.internal.h.b(c0540a3.f10100d, this.f10100d);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(androidx.compose.foundation.gestures.Q q3, float f10, ContinuationImpl continuationImpl) throws Throwable {
        SnapFlingBehavior$fling$1 snapFlingBehavior$fling$1;
        if (continuationImpl instanceof SnapFlingBehavior$fling$1) {
            snapFlingBehavior$fling$1 = (SnapFlingBehavior$fling$1) continuationImpl;
            int i3 = snapFlingBehavior$fling$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$fling$1.label = i3 - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$fling$1 = new SnapFlingBehavior$fling$1(this, continuationImpl);
            }
        } else {
            snapFlingBehavior$fling$1 = new SnapFlingBehavior$fling$1(this, continuationImpl);
        }
        Object objN = snapFlingBehavior$fling$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = snapFlingBehavior$fling$1.label;
        if (i10 == 0) {
            kotlin.f.b(objN);
            SnapFlingBehavior$fling$result$1 snapFlingBehavior$fling$result$1 = new SnapFlingBehavior$fling$result$1(f10, this, q3, null);
            snapFlingBehavior$fling$1.label = 1;
            objN = kotlinx.coroutines.D.N(this.f10102f, snapFlingBehavior$fling$result$1, snapFlingBehavior$fling$1);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objN);
        }
        return (C0616q) objN;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h(androidx.compose.foundation.gestures.Q q3, float f10, float f11, ContinuationImpl continuationImpl) {
        SnapFlingBehavior$runApproach$1 snapFlingBehavior$runApproach$1;
        C0540a3 c0540a3;
        if (continuationImpl instanceof SnapFlingBehavior$runApproach$1) {
            snapFlingBehavior$runApproach$1 = (SnapFlingBehavior$runApproach$1) continuationImpl;
            int i3 = snapFlingBehavior$runApproach$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$runApproach$1.label = i3 - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$runApproach$1 = new SnapFlingBehavior$runApproach$1(this, continuationImpl);
            }
        } else {
            snapFlingBehavior$runApproach$1 = new SnapFlingBehavior$runApproach$1(this, continuationImpl);
        }
        SnapFlingBehavior$runApproach$1 snapFlingBehavior$runApproach$2 = snapFlingBehavior$runApproach$1;
        Object objC = snapFlingBehavior$runApproach$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = snapFlingBehavior$runApproach$2.label;
        if (i10 == 0) {
            kotlin.f.b(objC);
            C0380h c0380hB = AbstractC0374b.b(28, CropImageView.DEFAULT_ASPECT_RATIO, f11);
            snapFlingBehavior$runApproach$2.L$0 = this;
            snapFlingBehavior$runApproach$2.label = 1;
            objC = c(q3, f10, c0380hB, this.f10099b, snapFlingBehavior$runApproach$2);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            c0540a3 = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0540a3 = (C0540a3) snapFlingBehavior$runApproach$2.L$0;
            kotlin.f.b(objC);
        }
        C0380h c0380h = ((C0616q) objC).f10408b;
        return new C0616q(new Float(f(((Number) c0380h.b()).floatValue(), c0540a3.f10098a)), c0380h);
    }

    public final int hashCode() {
        return this.f10100d.hashCode() + ((this.f10098a.hashCode() + ((this.f10099b.hashCode() + (this.c.hashCode() * 31)) * 31)) * 31);
    }
}
