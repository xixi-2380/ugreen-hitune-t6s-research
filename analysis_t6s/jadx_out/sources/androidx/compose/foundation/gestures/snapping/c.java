package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.C0380h;
import androidx.compose.animation.core.InterfaceC0379g;
import androidx.compose.animation.core.O;
import androidx.compose.animation.core.Y;
import androidx.compose.animation.core.r;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.gestures.Q;
import androidx.compose.foundation.gestures.T;
import androidx.compose.foundation.gestures.W;
import androidx.compose.foundation.gestures.a0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X1.b f8553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0379g f8554b;
    public final r c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O f8555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T f8556e = W.f8472e;

    public c(X1.b bVar, Y y6, r rVar, O o3) {
        this.f8553a = bVar;
        this.f8554b = y6;
        this.c = rVar;
        this.f8555d = o3;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public static final Object b(c cVar, Q q3, float f10, float f11, Function1 function1, ContinuationImpl continuationImpl) {
        SnapFlingBehavior$tryApproach$1 snapFlingBehavior$tryApproach$1;
        cVar.getClass();
        if (continuationImpl instanceof SnapFlingBehavior$tryApproach$1) {
            snapFlingBehavior$tryApproach$1 = (SnapFlingBehavior$tryApproach$1) continuationImpl;
            int i3 = snapFlingBehavior$tryApproach$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$tryApproach$1.label = i3 - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$tryApproach$1 = new SnapFlingBehavior$tryApproach$1(cVar, continuationImpl);
            }
        } else {
            snapFlingBehavior$tryApproach$1 = new SnapFlingBehavior$tryApproach$1(cVar, continuationImpl);
        }
        SnapFlingBehavior$tryApproach$1 snapFlingBehavior$tryApproach$2 = snapFlingBehavior$tryApproach$1;
        Object objE = snapFlingBehavior$tryApproach$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = snapFlingBehavior$tryApproach$2.label;
        if (i10 == 0) {
            f.b(objE);
            if (Math.abs(f10) == CropImageView.DEFAULT_ASPECT_RATIO || Math.abs(f11) == CropImageView.DEFAULT_ASPECT_RATIO) {
                return AbstractC0374b.b(28, f10, f11);
            }
            snapFlingBehavior$tryApproach$2.label = 1;
            r rVar = cVar.c;
            b bVar = Math.abs(AbstractC0374b.l(rVar, f11)) >= Math.abs(f10) ? new G1.b(rVar, 17) : new G1.d(cVar.f8554b, 22);
            float f12 = d.f8557a;
            objE = bVar.e(q3, new Float(f10), new Float(f11), function1, snapFlingBehavior$tryApproach$2);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(objE);
        }
        return ((a) objE).f8552b;
    }

    @Override // androidx.compose.foundation.gestures.J
    public final Object a(a0 a0Var, float f10, Continuation continuation) {
        return d(a0Var, f10, new Function1() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$performFling$2
            public final void invoke(float f11) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).floatValue());
                return m.f33901a;
            }
        }, (ContinuationImpl) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Q q3, float f10, Function1 function1, ContinuationImpl continuationImpl) throws Throwable {
        SnapFlingBehavior$fling$1 snapFlingBehavior$fling$1;
        Function1 function2;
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
            f.b(objN);
            SnapFlingBehavior$fling$result$1 snapFlingBehavior$fling$result$1 = new SnapFlingBehavior$fling$result$1(this, f10, function1, q3, null);
            snapFlingBehavior$fling$1.L$0 = function1;
            snapFlingBehavior$fling$1.label = 1;
            objN = D.N(this.f8556e, snapFlingBehavior$fling$result$1, snapFlingBehavior$fling$1);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
            function2 = function1;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function2 = (Function1) snapFlingBehavior$fling$1.L$0;
            f.b(objN);
        }
        a aVar = (a) objN;
        function2.invoke(new Float(CropImageView.DEFAULT_ASPECT_RATIO));
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Q q3, float f10, Function1 function1, ContinuationImpl continuationImpl) throws Throwable {
        SnapFlingBehavior$performFling$3 snapFlingBehavior$performFling$3;
        if (continuationImpl instanceof SnapFlingBehavior$performFling$3) {
            snapFlingBehavior$performFling$3 = (SnapFlingBehavior$performFling$3) continuationImpl;
            int i3 = snapFlingBehavior$performFling$3.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$performFling$3.label = i3 - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$performFling$3 = new SnapFlingBehavior$performFling$3(this, continuationImpl);
            }
        } else {
            snapFlingBehavior$performFling$3 = new SnapFlingBehavior$performFling$3(this, continuationImpl);
        }
        Object objC = snapFlingBehavior$performFling$3.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = snapFlingBehavior$performFling$3.label;
        if (i10 == 0) {
            f.b(objC);
            snapFlingBehavior$performFling$3.label = 1;
            objC = c(q3, f10, function1, snapFlingBehavior$performFling$3);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(objC);
        }
        a aVar = (a) objC;
        float fFloatValue = aVar.f8551a.floatValue();
        C0380h c0380h = aVar.f8552b;
        float fFloatValue2 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (fFloatValue != CropImageView.DEFAULT_ASPECT_RATIO) {
            fFloatValue2 = ((Number) c0380h.b()).floatValue();
        }
        return new Float(fFloatValue2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return cVar.f8555d.equals(this.f8555d) && h.b(cVar.c, this.c) && h.b(cVar.f8554b, this.f8554b) && cVar.f8553a.equals(this.f8553a);
    }

    public final int hashCode() {
        return this.f8553a.hashCode() + ((this.f8554b.hashCode() + ((this.c.hashCode() + (this.f8555d.hashCode() * 31)) * 31)) * 31);
    }
}
