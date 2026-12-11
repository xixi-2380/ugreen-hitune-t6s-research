package androidx.compose.ui.input.pointer;

import androidx.compose.ui.node.E;
import androidx.compose.ui.platform.R0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y implements b, T.b, Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2122k f11443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f11444b;
    public C2122k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PointerEventPass f11445d = PointerEventPass.Main;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EmptyCoroutineContext f11446e = EmptyCoroutineContext.INSTANCE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ A f11447f;

    public y(A a2, C2122k c2122k) {
        this.f11447f = a2;
        this.f11443a = c2122k;
        this.f11444b = a2;
    }

    @Override // T.b
    public final int L(float f10) {
        return this.f11444b.L(f10);
    }

    @Override // T.b
    public final float O(long j) {
        return this.f11444b.O(j);
    }

    public final Object a(PointerEventPass pointerEventPass, Continuation continuation) {
        C2122k c2122k = new C2122k(1, J.c.J(continuation));
        c2122k.r();
        this.f11445d = pointerEventPass;
        this.c = c2122k;
        Object objQ = c2122k.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objQ;
    }

    @Override // T.b
    public final float b() {
        return this.f11444b.b();
    }

    @Override // T.b
    public final float b0(int i3) {
        return this.f11444b.b0(i3);
    }

    @Override // T.b
    public final float c0(float f10) {
        return f10 / this.f11444b.b();
    }

    public final long d() {
        A a2 = this.f11447f;
        a2.getClass();
        long jV0 = a2.v0(E.z(a2).f11574u.c());
        long j = a2.f11381t;
        return com.bumptech.glide.d.a(Math.max(CropImageView.DEFAULT_ASPECT_RATIO, F.f.d(jV0) - ((int) (j >> 32))) / 2.0f, Math.max(CropImageView.DEFAULT_ASPECT_RATIO, F.f.b(jV0) - ((int) (j & 4294967295L))) / 2.0f);
    }

    @Override // kotlin.coroutines.Continuation
    public final kotlin.coroutines.h getContext() {
        return this.f11446e;
    }

    public final R0 i() {
        A a2 = this.f11447f;
        a2.getClass();
        return E.z(a2).f11574u;
    }

    @Override // T.b
    public final float i0() {
        return this.f11444b.i0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [long] */
    /* JADX WARN: Type inference failed for: r7v1, types: [kotlinx.coroutines.g0] */
    /* JADX WARN: Type inference failed for: r7v4, types: [kotlinx.coroutines.g0] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.jvm.functions.Function2] */
    public final Object j(long j, Function2 function2, BaseContinuationImpl baseContinuationImpl) {
        SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1;
        C2122k c2122k;
        if (baseContinuationImpl instanceof SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1) {
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 = (SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1) baseContinuationImpl;
            int i3 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.label = i3 - Integer.MIN_VALUE;
            } else {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 = new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1(this, baseContinuationImpl);
            }
        } else {
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 = new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1(this, baseContinuationImpl);
        }
        Object objInvoke = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objInvoke);
                if (j <= 0 && (c2122k = this.c) != null) {
                    c2122k.resumeWith(Result.m708constructorimpl(kotlin.f.a(new PointerEventTimeoutCancellationException(j))));
                }
                x0 x0VarA = D.A(this.f11447f.B0(), null, null, new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1(j, this, null), 3);
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.L$0 = x0VarA;
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.label = 1;
                objInvoke = function2.invoke(this, suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1);
                j = x0VarA;
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.L$0;
                kotlin.f.b(objInvoke);
                j = interfaceC2117g0;
            }
            j.a(CancelTimeoutCancellationException.INSTANCE);
            return objInvoke;
        } catch (Throwable th) {
            j.a(CancelTimeoutCancellationException.INSTANCE);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(long j, Function2 function2, BaseContinuationImpl baseContinuationImpl) {
        SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1;
        if (baseContinuationImpl instanceof SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1) {
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 = (SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1) baseContinuationImpl;
            int i3 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.label = i3 - Integer.MIN_VALUE;
            } else {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 = new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1(this, baseContinuationImpl);
            }
        } else {
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 = new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1(this, baseContinuationImpl);
        }
        Object obj = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.label;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                return obj;
            }
            kotlin.f.b(obj);
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.label = 1;
            Object objJ = j(j, function2, suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1);
            return objJ == obj2 ? obj2 : objJ;
        } catch (PointerEventTimeoutCancellationException unused) {
            return null;
        }
    }

    @Override // T.b
    public final float k0(float f10) {
        return this.f11444b.b() * f10;
    }

    @Override // T.b
    public final long l(float f10) {
        return this.f11444b.l(f10);
    }

    @Override // T.b
    public final long n(long j) {
        return this.f11444b.n(j);
    }

    @Override // T.b
    public final int q0(long j) {
        return this.f11444b.q0(j);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        A a2 = this.f11447f;
        synchronized (a2.f11378q) {
            a2.f11378q.l(this);
        }
        this.f11443a.resumeWith(obj);
    }

    @Override // T.b
    public final float v(long j) {
        return this.f11444b.v(j);
    }

    @Override // T.b
    public final long v0(long j) {
        return this.f11444b.v0(j);
    }

    @Override // T.b
    public final long z(float f10) {
        return this.f11444b.z(f10);
    }
}
