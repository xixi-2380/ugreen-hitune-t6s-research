package androidx.compose.material3;

import androidx.compose.animation.core.InterfaceC0379g;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0674e0;
import androidx.compose.runtime.C0682i0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Collection;
import java.util.Iterator;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.material3.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0601n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f10352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f10353b;
    public final InterfaceC0379g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f10354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0637u1 f10355e = new C0637u1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0596m f10356f = new C0596m(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0682i0 f10357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.D f10358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.runtime.D f10359i;
    public final C0674e0 j;
    public final C0674e0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0682i0 f10360l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0682i0 f10361m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0586k f10362n;

    public C0601n(Object obj, Function1 function1, p051dc.a aVar, InterfaceC0379g interfaceC0379g, Function1 function2) {
        this.f10352a = function1;
        this.f10353b = aVar;
        this.c = interfaceC0379g;
        this.f10354d = function2;
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.f10357g = C0663c.J(obj, t3);
        this.f10358h = C0663c.A(new p051dc.a() { // from class: androidx.compose.material3.AnchoredDraggableState$targetValue$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Object invoke() {
                Object value = this.this$0.f10360l.getValue();
                if (value != null) {
                    return value;
                }
                C0601n c0601n = this.this$0;
                float fK = c0601n.j.k();
                C0682i0 c0682i0 = c0601n.f10357g;
                return !Float.isNaN(fK) ? c0601n.c(fK, CropImageView.DEFAULT_ASPECT_RATIO, c0682i0.getValue()) : c0682i0.getValue();
            }
        });
        this.f10359i = C0663c.A(new p051dc.a() { // from class: androidx.compose.material3.AnchoredDraggableState$closestValue$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Object invoke() {
                Object value = this.this$0.f10360l.getValue();
                if (value != null) {
                    return value;
                }
                C0601n c0601n = this.this$0;
                float fK = c0601n.j.k();
                C0682i0 c0682i0 = c0601n.f10357g;
                if (Float.isNaN(fK)) {
                    return c0682i0.getValue();
                }
                Object value2 = c0682i0.getValue();
                D1 d10 = (D1) c0601n.d();
                float fC = d10.c(value2);
                if (fC != fK && !Float.isNaN(fC)) {
                    if (fC < fK) {
                        Object objB = d10.b(fK, true);
                        if (objB != null) {
                            return objB;
                        }
                    } else {
                        Object objB2 = d10.b(fK, false);
                        if (objB2 != null) {
                            return objB2;
                        }
                    }
                }
                return value2;
            }
        });
        this.j = C0663c.H(Float.NaN);
        C0663c.z(t3, new p051dc.a() { // from class: androidx.compose.material3.AnchoredDraggableState$progress$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Float invoke() {
                float fC = ((D1) this.this$0.d()).c(this.this$0.f10357g.getValue());
                float fC2 = ((D1) this.this$0.d()).c(this.this$0.f10359i.getValue()) - fC;
                float fAbs = Math.abs(fC2);
                float f10 = 1.0f;
                if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                    float f11 = (this.this$0.f() - fC) / fC2;
                    if (f11 < 1.0E-6f) {
                        f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                    } else if (f11 <= 0.999999f) {
                        f10 = f11;
                    }
                }
                return Float.valueOf(f10);
            }
        });
        this.k = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
        this.f10360l = C0663c.J(null, t3);
        this.f10361m = C0663c.J(new D1(kotlin.collections.E.J()), t3);
        this.f10362n = new C0586k(this);
    }

    public static void k(C0601n c0601n, D1 d10) {
        Object value;
        C0674e0 c0674e0 = c0601n.j;
        androidx.compose.runtime.D d11 = c0601n.f10358h;
        if (Float.isNaN(c0674e0.k()) || (value = d10.a(c0601n.j.k())) == null) {
            value = d11.getValue();
        }
        c0601n.j(d10, value);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(MutatePriority mutatePriority, p051dc.o oVar, ContinuationImpl continuationImpl) throws Throwable {
        AnchoredDraggableState$anchoredDrag$1 anchoredDraggableState$anchoredDrag$1;
        C0601n c0601n;
        Object objA;
        Object objA2;
        if (continuationImpl instanceof AnchoredDraggableState$anchoredDrag$1) {
            anchoredDraggableState$anchoredDrag$1 = (AnchoredDraggableState$anchoredDrag$1) continuationImpl;
            int i3 = anchoredDraggableState$anchoredDrag$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableState$anchoredDrag$1.label = i3 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableState$anchoredDrag$1 = new AnchoredDraggableState$anchoredDrag$1(this, continuationImpl);
            }
        } else {
            anchoredDraggableState$anchoredDrag$1 = new AnchoredDraggableState$anchoredDrag$1(this, continuationImpl);
        }
        Object obj = anchoredDraggableState$anchoredDrag$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anchoredDraggableState$anchoredDrag$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0601n = (C0601n) anchoredDraggableState$anchoredDrag$1.L$0;
            try {
                kotlin.f.b(obj);
                S0 s0D = c0601n.d();
                C0674e0 c0674e0 = c0601n.j;
                objA2 = ((D1) s0D).a(c0674e0.k());
                if (objA2 != null && Math.abs(c0674e0.k() - ((D1) c0601n.d()).c(objA2)) <= 0.5f && ((Boolean) c0601n.f10354d.invoke(objA2)).booleanValue()) {
                    c0601n.g(objA2);
                }
                return kotlin.m.f33901a;
            } catch (Throwable th) {
                th = th;
                S0 s0D2 = c0601n.d();
                C0674e0 c0674e1 = c0601n.j;
                objA = ((D1) s0D2).a(c0674e1.k());
                if (objA != null) {
                    c0601n.g(objA);
                }
                throw th;
            }
        }
        kotlin.f.b(obj);
        try {
            C0637u1 c0637u1 = this.f10355e;
            AnchoredDraggableState$anchoredDrag$2 anchoredDraggableState$anchoredDrag$2 = new AnchoredDraggableState$anchoredDrag$2(this, oVar, null);
            anchoredDraggableState$anchoredDrag$1.L$0 = this;
            anchoredDraggableState$anchoredDrag$1.label = 1;
            try {
                c0637u1.getClass();
                if (kotlinx.coroutines.D.l(new InternalMutatorMutex$mutate$2(mutatePriority, c0637u1, anchoredDraggableState$anchoredDrag$2, null), anchoredDraggableState$anchoredDrag$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                c0601n = this;
                S0 s0D3 = c0601n.d();
                C0674e0 c0674e2 = c0601n.j;
                objA2 = ((D1) s0D3).a(c0674e2.k());
                if (objA2 != null) {
                    c0601n.g(objA2);
                }
                return kotlin.m.f33901a;
            } catch (Throwable th2) {
                th = th2;
                c0601n = this;
                S0 s0D4 = c0601n.d();
                C0674e0 c0674e3 = c0601n.j;
                objA = ((D1) s0D4).a(c0674e3.k());
                if (objA != null && Math.abs(c0674e3.k() - ((D1) c0601n.d()).c(objA)) <= 0.5f && ((Boolean) c0601n.f10354d.invoke(objA)).booleanValue()) {
                    c0601n.g(objA);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Object obj, MutatePriority mutatePriority, p051dc.p pVar, ContinuationImpl continuationImpl) {
        AnchoredDraggableState$anchoredDrag$3 anchoredDraggableState$anchoredDrag$3;
        C0601n c0601n;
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
            if (((D1) d()).f9840a.containsKey(obj)) {
                try {
                    C0637u1 c0637u1 = this.f10355e;
                    AnchoredDraggableState$anchoredDrag$4 anchoredDraggableState$anchoredDrag$4 = new AnchoredDraggableState$anchoredDrag$4(this, obj, pVar, null);
                    anchoredDraggableState$anchoredDrag$3.L$0 = this;
                    anchoredDraggableState$anchoredDrag$3.label = 1;
                    try {
                        c0637u1.getClass();
                        if (kotlinx.coroutines.D.l(new InternalMutatorMutex$mutate$2(mutatePriority, c0637u1, anchoredDraggableState$anchoredDrag$4, null), anchoredDraggableState$anchoredDrag$3) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        c0601n = this;
                        c0601n.h(null);
                        C0674e0 c0674e0 = c0601n.j;
                        objA2 = ((D1) c0601n.d()).a(c0674e0.k());
                        if (objA2 != null) {
                            c0601n.g(objA2);
                        }
                    } catch (Throwable th) {
                        th = th;
                        c0601n = this;
                        c0601n.h(null);
                        C0674e0 c0674e1 = c0601n.j;
                        objA = ((D1) c0601n.d()).a(c0674e1.k());
                        if (objA != null && Math.abs(c0674e1.k() - ((D1) c0601n.d()).c(objA)) <= 0.5f && ((Boolean) c0601n.f10354d.invoke(objA)).booleanValue()) {
                            c0601n.g(objA);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                g(obj);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0601n = (C0601n) anchoredDraggableState$anchoredDrag$3.L$0;
            try {
                kotlin.f.b(obj2);
                c0601n.h(null);
                C0674e0 c0674e2 = c0601n.j;
                objA2 = ((D1) c0601n.d()).a(c0674e2.k());
                if (objA2 != null && Math.abs(c0674e2.k() - ((D1) c0601n.d()).c(objA2)) <= 0.5f && ((Boolean) c0601n.f10354d.invoke(objA2)).booleanValue()) {
                    c0601n.g(objA2);
                }
            } catch (Throwable th3) {
                th = th3;
                c0601n.h(null);
                C0674e0 c0674e3 = c0601n.j;
                objA = ((D1) c0601n.d()).a(c0674e3.k());
                if (objA != null) {
                    c0601n.g(objA);
                }
                throw th;
            }
        }
        return kotlin.m.f33901a;
    }

    public final Object c(float f10, float f11, Object obj) {
        D1 d10 = (D1) d();
        float fC = d10.c(obj);
        float fFloatValue = ((Number) this.f10353b.invoke()).floatValue();
        if (fC != f10 && !Float.isNaN(fC)) {
            Function1 function1 = this.f10352a;
            if (fC < f10) {
                if (f11 >= fFloatValue) {
                    Object objB = d10.b(f10, true);
                    kotlin.jvm.internal.h.d(objB);
                    return objB;
                }
                Object objB2 = d10.b(f10, true);
                kotlin.jvm.internal.h.d(objB2);
                if (f10 >= Math.abs(Math.abs(((Number) function1.invoke(Float.valueOf(Math.abs(d10.c(objB2) - fC)))).floatValue()) + fC)) {
                    return objB2;
                }
            } else {
                if (f11 <= (-fFloatValue)) {
                    Object objB3 = d10.b(f10, false);
                    kotlin.jvm.internal.h.d(objB3);
                    return objB3;
                }
                Object objB4 = d10.b(f10, false);
                kotlin.jvm.internal.h.d(objB4);
                float fAbs = Math.abs(fC - Math.abs(((Number) function1.invoke(Float.valueOf(Math.abs(fC - d10.c(objB4))))).floatValue()));
                if (f10 >= CropImageView.DEFAULT_ASPECT_RATIO ? f10 <= fAbs : Math.abs(f10) >= fAbs) {
                    return objB4;
                }
            }
        }
        return obj;
    }

    public final S0 d() {
        return (S0) this.f10361m.getValue();
    }

    public final float e(float f10) {
        Float fValueOf;
        C0674e0 c0674e0 = this.j;
        float fK = (Float.isNaN(c0674e0.k()) ? CropImageView.DEFAULT_ASPECT_RATIO : c0674e0.k()) + f10;
        Collection collectionValues = ((D1) d()).f9840a.values();
        kotlin.jvm.internal.h.g(collectionValues, "<this>");
        Iterator it = collectionValues.iterator();
        Float fValueOf2 = null;
        if (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.min(fFloatValue, ((Number) it.next()).floatValue());
            }
            fValueOf = Float.valueOf(fFloatValue);
        } else {
            fValueOf = null;
        }
        float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : Float.NaN;
        Collection collectionValues2 = ((D1) d()).f9840a.values();
        kotlin.jvm.internal.h.g(collectionValues2, "<this>");
        Iterator it2 = collectionValues2.iterator();
        if (it2.hasNext()) {
            float fFloatValue3 = ((Number) it2.next()).floatValue();
            while (it2.hasNext()) {
                fFloatValue3 = Math.max(fFloatValue3, ((Number) it2.next()).floatValue());
            }
            fValueOf2 = Float.valueOf(fFloatValue3);
        }
        return p000a.a.o(fK, fFloatValue2, fValueOf2 != null ? fValueOf2.floatValue() : Float.NaN);
    }

    public final float f() {
        C0674e0 c0674e0 = this.j;
        if (Float.isNaN(c0674e0.k())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return c0674e0.k();
    }

    public final void g(Object obj) {
        this.f10357g.setValue(obj);
    }

    public final void h(Object obj) {
        this.f10360l.setValue(obj);
    }

    public final Object i(float f10, SuspendLambda suspendLambda) {
        Object value = this.f10357g.getValue();
        Object objC = c(f(), f10, value);
        if (((Boolean) this.f10354d.invoke(objC)).booleanValue()) {
            Object objY = AbstractC0581j.y(this, objC, f10, suspendLambda);
            if (objY == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objY;
            }
        } else {
            Object objY2 = AbstractC0581j.y(this, value, f10, suspendLambda);
            if (objY2 == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objY2;
            }
        }
        return kotlin.m.f33901a;
    }

    public final void j(S0 s10, final Object obj) {
        if (kotlin.jvm.internal.h.b(d(), s10)) {
            return;
        }
        this.f10361m.setValue(s10);
        p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.material3.AnchoredDraggableState$trySnapTo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m193invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m193invoke() {
                C0601n c0601n = this.this$0;
                C0586k c0586k = c0601n.f10362n;
                Object obj2 = obj;
                float fC = ((D1) c0601n.d()).c(obj2);
                if (!Float.isNaN(fC)) {
                    InterfaceC0566g.a(c0586k, fC);
                    c0601n.h(null);
                }
                c0601n.g(obj2);
            }
        };
        kotlinx.coroutines.sync.d dVar = this.f10355e.f10511b;
        boolean zD = dVar.d();
        if (zD) {
            try {
                aVar.invoke();
                dVar.e(null);
            } catch (Throwable th) {
                dVar.e(null);
                throw th;
            }
        }
        if (zD) {
            return;
        }
        h(obj);
    }
}
