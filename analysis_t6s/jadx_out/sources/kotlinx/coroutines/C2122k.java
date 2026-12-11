package kotlinx.coroutines;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kotlinx.coroutines.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class C2122k extends K implements InterfaceC2121j, Wb.b, G0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35320f = AtomicIntegerFieldUpdater.newUpdater(C2122k.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35321g = AtomicReferenceFieldUpdater.newUpdater(C2122k.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35322h = AtomicReferenceFieldUpdater.newUpdater(C2122k.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Continuation f35323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.coroutines.h f35324e;

    public C2122k(int i3, Continuation continuation) {
        super(i3);
        this.f35323d = continuation;
        this.f35324e = continuation.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C2056b.f35077a;
    }

    public static Object D(v0 v0Var, Object obj, int i3, Function1 function1) {
        if (obj instanceof C2130t) {
            return obj;
        }
        if (i3 != 1 && i3 != 2) {
            return obj;
        }
        if (function1 != null || (v0Var instanceof InterfaceC2120i)) {
            return new C2129s(obj, v0Var instanceof InterfaceC2120i ? (InterfaceC2120i) v0Var : null, function1, (Throwable) null, 16);
        }
        return obj;
    }

    public static void y(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public final void A() {
        Continuation continuation = this.f35323d;
        Throwable th = null;
        kotlinx.coroutines.internal.g gVar = continuation instanceof kotlinx.coroutines.internal.g ? (kotlinx.coroutines.internal.g) continuation : null;
        if (gVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.g.f35282h;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(gVar);
                com.ugreen.unisdk.h6magic.custom.ota.e eVar = kotlinx.coroutines.internal.a.f35274d;
                if (obj != eVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(gVar, eVar, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(gVar) == eVar);
            }
            if (th == null) {
                return;
            }
            m();
            h(th);
        }
    }

    public final void B(int i3, Object obj, Function1 function1) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35321g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof v0)) {
                if (obj2 instanceof C2123l) {
                    C2123l c2123l = (C2123l) obj2;
                    if (C2123l.c.compareAndSet(c2123l, 0, 1)) {
                        if (function1 != null) {
                            k(function1, c2123l.f35411a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objD = D((v0) obj2, obj, i3, function1);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objD)) {
                    if (!x()) {
                        m();
                    }
                    n(i3);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public final void C(AbstractC2133w abstractC2133w) {
        Continuation continuation = this.f35323d;
        kotlinx.coroutines.internal.g gVar = continuation instanceof kotlinx.coroutines.internal.g ? (kotlinx.coroutines.internal.g) continuation : null;
        B((gVar != null ? gVar.f35283d : null) == abstractC2133w ? 4 : this.c, kotlin.m.f33901a, null);
    }

    public final com.ugreen.unisdk.h6magic.custom.ota.e E(Function1 function1, Object obj) {
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = D.f35041a;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35321g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof v0)) {
                return null;
            }
            Object objD = D((v0) obj2, obj, this.c, function1);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objD)) {
                    if (!x()) {
                        m();
                    }
                    return eVar;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // kotlinx.coroutines.K
    public final void a(Object obj, CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35321g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof v0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C2130t) {
                return;
            }
            if (!(obj2 instanceof C2129s)) {
                cancellationException2 = cancellationException;
                C2129s c2129s = new C2129s(obj2, (InterfaceC2120i) null, (Function1) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c2129s)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            C2129s c2129s2 = (C2129s) obj2;
            if (c2129s2.f35369e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C2129s c2129sA = C2129s.a(c2129s2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c2129sA)) {
                    InterfaceC2120i interfaceC2120i = c2129s2.f35367b;
                    if (interfaceC2120i != null) {
                        j(interfaceC2120i, cancellationException);
                    }
                    Function1 function1 = c2129s2.c;
                    if (function1 != null) {
                        k(function1, cancellationException);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
            cancellationException2 = cancellationException;
            cancellationException = cancellationException2;
        }
    }

    @Override // kotlinx.coroutines.G0
    public final void b(kotlinx.coroutines.internal.r rVar, int i3) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        do {
            atomicIntegerFieldUpdater = f35320f;
            i10 = atomicIntegerFieldUpdater.get(this);
            if ((i10 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, ((i10 >> 29) << 29) + i3));
        v(rVar);
    }

    @Override // kotlinx.coroutines.K
    public final Continuation c() {
        return this.f35323d;
    }

    @Override // kotlinx.coroutines.K
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // kotlinx.coroutines.InterfaceC2121j
    public final com.ugreen.unisdk.h6magic.custom.ota.e e(Function1 function1, Object obj) {
        return E(function1, obj);
    }

    @Override // kotlinx.coroutines.K
    public final Object f(Object obj) {
        return obj instanceof C2129s ? ((C2129s) obj).f35366a : obj;
    }

    @Override // Wb.b
    public final Wb.b getCallerFrame() {
        Continuation continuation = this.f35323d;
        if (continuation instanceof Wb.b) {
            return (Wb.b) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final kotlin.coroutines.h getContext() {
        return this.f35324e;
    }

    @Override // kotlinx.coroutines.InterfaceC2121j
    public final boolean h(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35321g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof v0)) {
                return false;
            }
            C2123l c2123l = new C2123l(this, th, (obj instanceof InterfaceC2120i) || (obj instanceof kotlinx.coroutines.internal.r));
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c2123l)) {
                    v0 v0Var = (v0) obj;
                    if (v0Var instanceof InterfaceC2120i) {
                        j((InterfaceC2120i) obj, th);
                    } else if (v0Var instanceof kotlinx.coroutines.internal.r) {
                        l((kotlinx.coroutines.internal.r) obj, th);
                    }
                    if (!x()) {
                        m();
                    }
                    n(this.c);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // kotlinx.coroutines.K
    public final Object i() {
        return f35321g.get(this);
    }

    public final void j(InterfaceC2120i interfaceC2120i, Throwable th) {
        try {
            interfaceC2120i.a(th);
        } catch (Throwable th2) {
            D.u(new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2), this.f35324e);
        }
    }

    public final void k(Function1 function1, Throwable th) {
        try {
            function1.invoke(th);
        } catch (Throwable th2) {
            D.u(new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2), this.f35324e);
        }
    }

    public final void l(kotlinx.coroutines.internal.r rVar, Throwable th) {
        kotlin.coroutines.h hVar = this.f35324e;
        int i3 = f35320f.get(this) & 536870911;
        if (i3 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            rVar.h(i3, hVar);
        } catch (Throwable th2) {
            D.u(new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2), hVar);
        }
    }

    public final void m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35322h;
        N n6 = (N) atomicReferenceFieldUpdater.get(this);
        if (n6 == null) {
            return;
        }
        n6.dispose();
        atomicReferenceFieldUpdater.set(this, u0.f35413a);
    }

    public final void n(int i3) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        do {
            atomicIntegerFieldUpdater = f35320f;
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z10 = i3 == 4;
                Continuation continuation = this.f35323d;
                if (!z10 && (continuation instanceof kotlinx.coroutines.internal.g)) {
                    boolean z11 = i3 == 1 || i3 == 2;
                    int i12 = this.c;
                    if (z11 == (i12 == 1 || i12 == 2)) {
                        kotlinx.coroutines.internal.g gVar = (kotlinx.coroutines.internal.g) continuation;
                        AbstractC2133w abstractC2133w = gVar.f35283d;
                        kotlin.coroutines.h context = gVar.f35284e.getContext();
                        if (abstractC2133w.e0(context)) {
                            abstractC2133w.c0(context, this);
                            return;
                        }
                        W wA = A0.a();
                        if (wA.c >= 4294967296L) {
                            wA.h0(this);
                            return;
                        }
                        wA.j0(true);
                        try {
                            D.E(this, continuation, true);
                            do {
                            } while (wA.l0());
                        } catch (Throwable th) {
                            try {
                                g(th, null);
                            } finally {
                                wA.g0(true);
                            }
                        }
                        return;
                    }
                }
                D.E(this, continuation, z10);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, Pow2.MAX_POW2 + (536870911 & i10)));
    }

    public Throwable o(p0 p0Var) {
        return p0Var.n();
    }

    @Override // kotlinx.coroutines.InterfaceC2121j
    public final void p(Function1 function1, Object obj) {
        B(this.c, obj, function1);
    }

    public final Object q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        InterfaceC2117g0 interfaceC2117g0;
        boolean zX = x();
        do {
            atomicIntegerFieldUpdater = f35320f;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i10 = i3 >> 29;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zX) {
                    A();
                }
                Object obj = f35321g.get(this);
                if (obj instanceof C2130t) {
                    throw ((C2130t) obj).f35411a;
                }
                int i11 = this.c;
                if ((i11 != 1 && i11 != 2) || (interfaceC2117g0 = (InterfaceC2117g0) this.f35324e.get(C2134x.f35418b)) == null || interfaceC2117g0.isActive()) {
                    return f(obj);
                }
                CancellationException cancellationExceptionN = interfaceC2117g0.n();
                a(obj, cancellationExceptionN);
                throw cancellationExceptionN;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 536870912 + (536870911 & i3)));
        if (((N) f35322h.get(this)) == null) {
            s();
        }
        if (zX) {
            A();
        }
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    public final void r() {
        N nS = s();
        if (nS == null || (f35321g.get(this) instanceof v0)) {
            return;
        }
        nS.dispose();
        f35322h.set(this, u0.f35413a);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(obj);
        if (thM711exceptionOrNullimpl != null) {
            obj = new C2130t(thM711exceptionOrNullimpl, false);
        }
        B(this.c, obj, null);
    }

    public final N s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) this.f35324e.get(C2134x.f35418b);
        if (interfaceC2117g0 == null) {
            return null;
        }
        N nV = D.v(interfaceC2117g0, new C2124m(this), 2);
        do {
            atomicReferenceFieldUpdater = f35322h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, nV)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return nV;
    }

    public final void t(Function1 function1) {
        v(new C2118h(function1, 1));
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z());
        sb2.append('(');
        sb2.append(D.J(this.f35323d));
        sb2.append("){");
        Object obj = f35321g.get(this);
        if (obj instanceof v0) {
            str = "Active";
        } else {
            str = obj instanceof C2123l ? "Cancelled" : "Completed";
        }
        sb2.append(str);
        sb2.append("}@");
        sb2.append(D.r(this));
        return sb2.toString();
    }

    @Override // kotlinx.coroutines.InterfaceC2121j
    public final void u(Object obj) {
        n(this.c);
    }

    public final void v(v0 v0Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35321g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C2056b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, v0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            boolean z10 = true;
            if (obj instanceof InterfaceC2120i ? true : obj instanceof kotlinx.coroutines.internal.r) {
                y(v0Var, obj);
                throw null;
            }
            if (obj instanceof C2130t) {
                C2130t c2130t = (C2130t) obj;
                if (!C2130t.f35410b.compareAndSet(c2130t, 0, 1)) {
                    y(v0Var, obj);
                    throw null;
                }
                if (obj instanceof C2123l) {
                    Throwable th = c2130t.f35411a;
                    if (v0Var instanceof InterfaceC2120i) {
                        j((InterfaceC2120i) v0Var, th);
                        return;
                    } else {
                        kotlin.jvm.internal.h.e(v0Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        l((kotlinx.coroutines.internal.r) v0Var, th);
                        return;
                    }
                }
                return;
            }
            if (obj instanceof C2129s) {
                C2129s c2129s = (C2129s) obj;
                if (c2129s.f35367b != null) {
                    y(v0Var, obj);
                    throw null;
                }
                if (v0Var instanceof kotlinx.coroutines.internal.r) {
                    return;
                }
                kotlin.jvm.internal.h.e(v0Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                InterfaceC2120i interfaceC2120i = (InterfaceC2120i) v0Var;
                Throwable th2 = c2129s.f35369e;
                if (th2 != null) {
                    j(interfaceC2120i, th2);
                    return;
                }
                C2129s c2129sA = C2129s.a(c2129s, interfaceC2120i, null, 29);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c2129sA)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    return;
                }
            } else {
                if (v0Var instanceof kotlinx.coroutines.internal.r) {
                    return;
                }
                kotlin.jvm.internal.h.e(v0Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                C2129s c2129s2 = new C2129s(obj, (InterfaceC2120i) v0Var, (Function1) null, (Throwable) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c2129s2)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    return;
                }
            }
        }
    }

    public final boolean w() {
        return f35321g.get(this) instanceof v0;
    }

    public final boolean x() {
        if (this.c != 2) {
            return false;
        }
        Continuation continuation = this.f35323d;
        kotlin.jvm.internal.h.e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return kotlinx.coroutines.internal.g.f35282h.get((kotlinx.coroutines.internal.g) continuation) != null;
    }

    public String z() {
        return "CancellableContinuation";
    }
}
