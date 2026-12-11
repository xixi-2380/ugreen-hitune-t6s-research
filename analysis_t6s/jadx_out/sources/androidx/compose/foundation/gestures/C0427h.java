package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.InterfaceC0379g;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0674e0;
import androidx.compose.runtime.C0682i0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0427h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f8515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f8516b;
    public final InterfaceC0379g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f8517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.foundation.Y f8518e = new androidx.compose.foundation.Y();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0682i0 f8519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.runtime.D f8520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.D f8521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0674e0 f8522i;
    public final C0674e0 j;
    public final C0682i0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0682i0 f8523l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0425f f8524m;

    public C0427h(Object obj, Function1 function1, p051dc.a aVar, InterfaceC0379g interfaceC0379g, Function1 function2) {
        this.f8515a = function1;
        this.f8516b = aVar;
        this.c = interfaceC0379g;
        this.f8517d = function2;
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.f8519f = C0663c.J(obj, t3);
        this.f8520g = C0663c.A(new p051dc.a() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableState$targetValue$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Object invoke() {
                Object value = this.this$0.k.getValue();
                if (value != null) {
                    return value;
                }
                C0427h c0427h = this.this$0;
                float fK = c0427h.f8522i.k();
                C0682i0 c0682i0 = c0427h.f8519f;
                return !Float.isNaN(fK) ? c0427h.b(fK, CropImageView.DEFAULT_ASPECT_RATIO, c0682i0.getValue()) : c0682i0.getValue();
            }
        });
        this.f8521h = C0663c.A(new p051dc.a() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableState$closestValue$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Object invoke() {
                Object value = this.this$0.k.getValue();
                if (value != null) {
                    return value;
                }
                C0427h c0427h = this.this$0;
                float fK = c0427h.f8522i.k();
                C0682i0 c0682i0 = c0427h.f8519f;
                if (Float.isNaN(fK)) {
                    return c0682i0.getValue();
                }
                Object value2 = c0682i0.getValue();
                K k = (K) c0427h.c();
                float fC = k.c(value2);
                if (fC != fK && !Float.isNaN(fC)) {
                    Object objB = k.b(fK, fK - fC > CropImageView.DEFAULT_ASPECT_RATIO);
                    if (objB != null) {
                        return objB;
                    }
                }
                return value2;
            }
        });
        this.f8522i = C0663c.H(Float.NaN);
        C0663c.z(t3, new p051dc.a() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableState$progress$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Float invoke() {
                float fC = ((K) this.this$0.c()).c(this.this$0.f8519f.getValue());
                float fC2 = ((K) this.this$0.c()).c(this.this$0.f8521h.getValue()) - fC;
                float fAbs = Math.abs(fC2);
                float f10 = 1.0f;
                if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                    C0674e0 c0674e0 = this.this$0.f8522i;
                    if (Float.isNaN(c0674e0.k())) {
                        throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
                    }
                    float fK = (c0674e0.k() - fC) / fC2;
                    if (fK < 1.0E-6f) {
                        f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                    } else if (fK <= 0.999999f) {
                        f10 = fK;
                    }
                }
                return Float.valueOf(f10);
            }
        });
        this.j = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
        this.k = C0663c.J(null, t3);
        this.f8523l = C0663c.J(new K(kotlin.collections.E.J()), t3);
        this.f8524m = new C0425f(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Object obj, MutatePriority mutatePriority, p051dc.p pVar, ContinuationImpl continuationImpl) throws Throwable {
        AnchoredDraggableState$anchoredDrag$3 anchoredDraggableState$anchoredDrag$3;
        C0427h c0427h;
        Object objA;
        Object objA2;
        if (continuationImpl instanceof AnchoredDraggableState$anchoredDrag$3) {
            anchoredDraggableState$anchoredDrag$3 = (AnchoredDraggableState$anchoredDrag$3) continuationImpl;
            int i3 = anchoredDraggableState$anchoredDrag$3.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableState$anchoredDrag$3.label = i3 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableState$anchoredDrag$3 = new AnchoredDraggableState$anchoredDrag$3(this, continuationImpl);
            }
        } else {
            anchoredDraggableState$anchoredDrag$3 = new AnchoredDraggableState$anchoredDrag$3(this, continuationImpl);
        }
        Object obj2 = anchoredDraggableState$anchoredDrag$3.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anchoredDraggableState$anchoredDrag$3.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            if (((K) c()).f8446a.containsKey(obj)) {
                try {
                    androidx.compose.foundation.Y y6 = this.f8518e;
                    AnchoredDraggableState$anchoredDrag$4 anchoredDraggableState$anchoredDrag$4 = new AnchoredDraggableState$anchoredDrag$4(this, obj, pVar, null);
                    anchoredDraggableState$anchoredDrag$3.L$0 = this;
                    anchoredDraggableState$anchoredDrag$3.label = 1;
                    if (y6.b(mutatePriority, anchoredDraggableState$anchoredDrag$4, anchoredDraggableState$anchoredDrag$3) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    c0427h = this;
                    C0682i0 c0682i0 = c0427h.k;
                    C0674e0 c0674e0 = c0427h.f8522i;
                    c0682i0.setValue(null);
                    objA2 = ((K) c0427h.c()).a(c0674e0.k());
                    if (objA2 != null) {
                        c0427h.f8519f.setValue(objA2);
                    }
                } catch (Throwable th) {
                    th = th;
                    c0427h = this;
                    C0682i0 c0682i1 = c0427h.k;
                    C0674e0 c0674e1 = c0427h.f8522i;
                    c0682i1.setValue(null);
                    objA = ((K) c0427h.c()).a(c0674e1.k());
                    if (objA != null && Math.abs(c0674e1.k() - ((K) c0427h.c()).c(objA)) <= 0.5f && ((Boolean) c0427h.f8517d.invoke(objA)).booleanValue()) {
                        c0427h.f8519f.setValue(objA);
                    }
                    throw th;
                }
            } else {
                this.f8519f.setValue(obj);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0427h = (C0427h) anchoredDraggableState$anchoredDrag$3.L$0;
            try {
                kotlin.f.b(obj2);
                C0682i0 c0682i2 = c0427h.k;
                C0674e0 c0674e2 = c0427h.f8522i;
                c0682i2.setValue(null);
                objA2 = ((K) c0427h.c()).a(c0674e2.k());
                if (objA2 != null && Math.abs(c0674e2.k() - ((K) c0427h.c()).c(objA2)) <= 0.5f && ((Boolean) c0427h.f8517d.invoke(objA2)).booleanValue()) {
                    c0427h.f8519f.setValue(objA2);
                }
            } catch (Throwable th2) {
                th = th2;
                C0682i0 c0682i3 = c0427h.k;
                C0674e0 c0674e3 = c0427h.f8522i;
                c0682i3.setValue(null);
                objA = ((K) c0427h.c()).a(c0674e3.k());
                if (objA != null) {
                    c0427h.f8519f.setValue(objA);
                }
                throw th;
            }
        }
        return kotlin.m.f33901a;
    }

    public final Object b(float f10, float f11, Object obj) {
        K k = (K) c();
        float fC = k.c(obj);
        float fFloatValue = ((Number) this.f8516b.invoke()).floatValue();
        if (fC != f10 && !Float.isNaN(fC)) {
            if (Math.abs(f11) >= Math.abs(fFloatValue)) {
                Object objB = k.b(f10, f10 - fC > CropImageView.DEFAULT_ASPECT_RATIO);
                kotlin.jvm.internal.h.d(objB);
                return objB;
            }
            Object objB2 = k.b(f10, f10 - fC > CropImageView.DEFAULT_ASPECT_RATIO);
            kotlin.jvm.internal.h.d(objB2);
            if (Math.abs(fC - f10) > Math.abs(((Number) this.f8515a.invoke(Float.valueOf(Math.abs(fC - k.c(objB2))))).floatValue())) {
                return objB2;
            }
        }
        return obj;
    }

    public final E c() {
        return (E) this.f8523l.getValue();
    }
}
