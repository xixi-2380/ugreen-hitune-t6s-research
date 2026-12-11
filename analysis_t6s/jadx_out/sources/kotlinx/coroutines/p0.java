package kotlinx.coroutines;

import androidx.core.view.C0878i0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class p0 implements InterfaceC2117g0, w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35341a = AtomicReferenceFieldUpdater.newUpdater(p0.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35342b = AtomicReferenceFieldUpdater.newUpdater(p0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public p0(boolean z10) {
        this._state$volatile = z10 ? D.j : D.f35048i;
    }

    public static C2126o c0(kotlinx.coroutines.internal.i iVar) {
        while (iVar.h()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.i.f35293b;
            kotlinx.coroutines.internal.i iVarD = iVar.d();
            if (iVarD == null) {
                Object obj = atomicReferenceFieldUpdater.get(iVar);
                while (true) {
                    iVar = (kotlinx.coroutines.internal.i) obj;
                    if (!iVar.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(iVar);
                }
            } else {
                iVar = iVarD;
            }
        }
        while (true) {
            iVar = iVar.g();
            if (!iVar.h()) {
                if (iVar instanceof C2126o) {
                    return (C2126o) iVar;
                }
                if (iVar instanceof s0) {
                    return null;
                }
            }
        }
    }

    public static String i0(Object obj) {
        if (!(obj instanceof m0)) {
            if (obj instanceof InterfaceC2057b0) {
                return ((InterfaceC2057b0) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof C2130t ? "Cancelled" : "Completed";
        }
        m0 m0Var = (m0) obj;
        if (m0Var.d()) {
            return "Cancelling";
        }
        return m0Var.e() ? "Completing" : "Active";
    }

    public final Object A(ContinuationImpl continuationImpl) throws Throwable {
        Object objR;
        do {
            objR = R();
            if (!(objR instanceof InterfaceC2057b0)) {
                if (objR instanceof C2130t) {
                    throw ((C2130t) objR).f35411a;
                }
                return D.L(objR);
            }
        } while (h0(objR) < 0);
        k0 k0Var = new k0(this, J.c.J(continuationImpl));
        k0Var.r();
        int i3 = 2;
        k0Var.v(new C2118h(D.v(this, new O(k0Var, i3), 3), i3));
        Object objQ = k0Var.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objQ;
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final N C(Function1 function1) {
        return V(false, true, new C2061d0(function1));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:? A[LOOP:2: B:59:0x00b4->B:101:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x003a A[PHI: r0
  0x003a: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v12 java.lang.Object) binds: [B:3:0x0008, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x0049, B:29:0x005b, B:34:0x0063, B:40:0x007a, B:38:0x0070, B:39:0x0074), top: B:84:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0063 A[Catch: all -> 0x0061, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x0049, B:29:0x005b, B:34:0x0063, B:40:0x007a, B:38:0x0070, B:39:0x0074), top: B:84:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0070 A[Catch: all -> 0x0061, TryCatch #0 {, blocks: (B:24:0x0049, B:29:0x005b, B:34:0x0063, B:40:0x007a, B:38:0x0070, B:39:0x0074), top: B:84:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0106  */
    /* JADX WARN: Code duplicated, block: B:84:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x003e, please report this as an issue */
    public final boolean D(Object obj) {
        Throwable thL;
        Object objR;
        boolean z10;
        Throwable thB;
        com.ugreen.unisdk.h6magic.custom.ota.e eVar;
        InterfaceC2057b0 interfaceC2057b0;
        s0 s0VarQ;
        m0 m0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objJ0;
        Object objJ1 = D.f35043d;
        if (P()) {
            do {
                Object objR2 = R();
                if (!(objR2 instanceof InterfaceC2057b0) || ((objR2 instanceof m0) && ((m0) objR2).e())) {
                    objJ1 = D.f35043d;
                    break;
                }
                objJ1 = j0(objR2, new C2130t(L(obj), false));
            } while (objJ1 == D.f35045f);
            if (objJ1 != D.f35044e) {
                if (objJ1 == D.f35043d) {
                    thL = null;
                    loop1: while (true) {
                        objR = R();
                        if (objR instanceof m0) {
                            synchronized (objR) {
                                if (m0.f35332d.get((m0) objR) == D.f35047h) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10) {
                                    eVar = D.f35046g;
                                } else {
                                    boolean zD = ((m0) objR).d();
                                    if (obj == null || !zD) {
                                        if (thL == null) {
                                            thL = L(obj);
                                        }
                                        ((m0) objR).a(thL);
                                    }
                                    thB = zD ? null : ((m0) objR).b();
                                    if (thB != null) {
                                        d0(((m0) objR).f35333a, thB);
                                    }
                                    eVar = D.f35043d;
                                }
                            }
                        } else if (objR instanceof InterfaceC2057b0) {
                            if (thL == null) {
                                thL = L(obj);
                            }
                            interfaceC2057b0 = (InterfaceC2057b0) objR;
                            if (interfaceC2057b0.isActive()) {
                                s0VarQ = Q(interfaceC2057b0);
                                if (s0VarQ == null) {
                                    continue;
                                } else {
                                    m0Var = new m0(s0VarQ, thL);
                                    atomicReferenceFieldUpdater = f35341a;
                                    while (true) {
                                        if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC2057b0, m0Var)) {
                                            d0(s0VarQ, thL);
                                            eVar = D.f35043d;
                                        } else if (atomicReferenceFieldUpdater.get(this) != interfaceC2057b0) {
                                        }
                                    }
                                }
                            } else {
                                objJ0 = j0(objR, new C2130t(thL, false));
                                if (objJ0 != D.f35043d) {
                                    throw new IllegalStateException(("Cannot happen in " + objR).toString());
                                }
                                if (objJ0 != D.f35045f) {
                                    objJ1 = objJ0;
                                    break;
                                }
                            }
                        } else {
                            eVar = D.f35046g;
                        }
                        objJ1 = eVar;
                        break;
                    }
                }
                if (objJ1 != D.f35043d && objJ1 != D.f35044e) {
                    if (objJ1 == D.f35046g) {
                        return false;
                    }
                    y(objJ1);
                    return true;
                }
            }
        } else {
            if (objJ1 == D.f35043d) {
                thL = null;
                loop1: while (true) {
                    objR = R();
                    if (objR instanceof m0) {
                        synchronized (objR) {
                            if (m0.f35332d.get((m0) objR) == D.f35047h) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                eVar = D.f35046g;
                            } else {
                                boolean zD2 = ((m0) objR).d();
                                if (obj == null) {
                                    if (thL == null) {
                                        thL = L(obj);
                                    }
                                    ((m0) objR).a(thL);
                                } else {
                                    if (thL == null) {
                                        thL = L(obj);
                                    }
                                    ((m0) objR).a(thL);
                                }
                                if (zD2) {
                                }
                                if (thB != null) {
                                    d0(((m0) objR).f35333a, thB);
                                }
                                eVar = D.f35043d;
                            }
                        }
                    } else if (objR instanceof InterfaceC2057b0) {
                        if (thL == null) {
                            thL = L(obj);
                        }
                        interfaceC2057b0 = (InterfaceC2057b0) objR;
                        if (interfaceC2057b0.isActive()) {
                            s0VarQ = Q(interfaceC2057b0);
                            if (s0VarQ == null) {
                                continue;
                            } else {
                                m0Var = new m0(s0VarQ, thL);
                                atomicReferenceFieldUpdater = f35341a;
                                while (true) {
                                    if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC2057b0, m0Var)) {
                                        d0(s0VarQ, thL);
                                        eVar = D.f35043d;
                                    } else if (atomicReferenceFieldUpdater.get(this) != interfaceC2057b0) {
                                    }
                                }
                            }
                        } else {
                            objJ0 = j0(objR, new C2130t(thL, false));
                            if (objJ0 != D.f35043d) {
                                throw new IllegalStateException(("Cannot happen in " + objR).toString());
                            }
                            if (objJ0 != D.f35045f) {
                                objJ1 = objJ0;
                                break;
                            }
                        }
                    } else {
                        eVar = D.f35046g;
                    }
                    objJ1 = eVar;
                    break;
                }
            }
            if (objJ1 != D.f35043d) {
                if (objJ1 == D.f35046g) {
                    return false;
                }
                y(objJ1);
                return true;
            }
        }
        return true;
    }

    public void E(CancellationException cancellationException) {
        D(cancellationException);
    }

    public final boolean G(Throwable th) {
        if (X()) {
            return true;
        }
        boolean z10 = th instanceof CancellationException;
        InterfaceC2125n interfaceC2125n = (InterfaceC2125n) f35342b.get(this);
        if (interfaceC2125n == null || interfaceC2125n == u0.f35413a) {
            return z10;
        }
        return interfaceC2125n.b(th) || z10;
    }

    public String H() {
        return "Job was cancelled";
    }

    public boolean I(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return D(th) && O();
    }

    public final void K(InterfaceC2057b0 interfaceC2057b0, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35342b;
        InterfaceC2125n interfaceC2125n = (InterfaceC2125n) atomicReferenceFieldUpdater.get(this);
        if (interfaceC2125n != null) {
            interfaceC2125n.dispose();
            atomicReferenceFieldUpdater.set(this, u0.f35413a);
        }
        CompletionHandlerException completionHandlerException = null;
        C2130t c2130t = obj instanceof C2130t ? (C2130t) obj : null;
        Throwable th = c2130t != null ? c2130t.f35411a : null;
        if (interfaceC2057b0 instanceof j0) {
            try {
                ((j0) interfaceC2057b0).a(th);
                return;
            } catch (Throwable th2) {
                T(new CompletionHandlerException("Exception in completion handler " + interfaceC2057b0 + " for " + this, th2));
                return;
            }
        }
        s0 s0VarC = interfaceC2057b0.c();
        if (s0VarC != null) {
            Object objF = s0VarC.f();
            kotlin.jvm.internal.h.e(objF, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (kotlinx.coroutines.internal.i iVarG = (kotlinx.coroutines.internal.i) objF; !iVarG.equals(s0VarC); iVarG = iVarG.g()) {
                if (iVarG instanceof j0) {
                    j0 j0Var = (j0) iVarG;
                    try {
                        j0Var.a(th);
                    } catch (Throwable th3) {
                        if (completionHandlerException != null) {
                            kotlin.d.a(completionHandlerException, th3);
                        } else {
                            completionHandlerException = new CompletionHandlerException("Exception in completion handler " + j0Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (completionHandlerException != null) {
                T(completionHandlerException);
            }
        }
    }

    public final Throwable L(Object obj) {
        Throwable thB;
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(H(), null, this) : th;
        }
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        p0 p0Var = (p0) ((w0) obj);
        Object objR = p0Var.R();
        if (objR instanceof m0) {
            thB = ((m0) objR).b();
        } else if (objR instanceof C2130t) {
            thB = ((C2130t) objR).f35411a;
        } else {
            if (objR instanceof InterfaceC2057b0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objR).toString());
            }
            thB = null;
        }
        CancellationException cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
        return cancellationException == null ? new JobCancellationException("Parent job is ".concat(i0(objR)), thB, p0Var) : cancellationException;
    }

    public final Object M(m0 m0Var, Object obj) {
        Throwable thN;
        C2130t c2130t = obj instanceof C2130t ? (C2130t) obj : null;
        Throwable th = c2130t != null ? c2130t.f35411a : null;
        synchronized (m0Var) {
            m0Var.d();
            ArrayList<Throwable> arrayListF = m0Var.f(th);
            thN = N(m0Var, arrayListF);
            if (thN != null && arrayListF.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                for (Throwable th2 : arrayListF) {
                    if (th2 != thN && th2 != thN && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        kotlin.d.a(thN, th2);
                    }
                }
            }
        }
        if (thN != null && thN != th) {
            obj = new C2130t(thN, false);
        }
        if (thN != null && (G(thN) || S(thN))) {
            kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C2130t.f35410b.compareAndSet((C2130t) obj, 0, 1);
        }
        e0(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35341a;
        Object c2059c0 = obj instanceof InterfaceC2057b0 ? new C2059c0((InterfaceC2057b0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, m0Var, c2059c0) && atomicReferenceFieldUpdater.get(this) == m0Var) {
        }
        K(m0Var, obj);
        return obj;
    }

    public final Throwable N(m0 m0Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (m0Var.d()) {
                return new JobCancellationException(H(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean O() {
        return true;
    }

    public boolean P() {
        return this instanceof C2128q;
    }

    public final s0 Q(InterfaceC2057b0 interfaceC2057b0) {
        s0 s0VarC = interfaceC2057b0.c();
        if (s0VarC != null) {
            return s0VarC;
        }
        if (interfaceC2057b0 instanceof P) {
            return new s0();
        }
        if (interfaceC2057b0 instanceof j0) {
            g0((j0) interfaceC2057b0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC2057b0).toString());
    }

    public final Object R() {
        while (true) {
            Object obj = f35341a.get(this);
            if (!(obj instanceof kotlinx.coroutines.internal.n)) {
                return obj;
            }
            ((kotlinx.coroutines.internal.n) obj).a(this);
        }
    }

    public boolean S(Throwable th) {
        return false;
    }

    public final void U(InterfaceC2117g0 interfaceC2117g0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35342b;
        u0 u0Var = u0.f35413a;
        if (interfaceC2117g0 == null) {
            atomicReferenceFieldUpdater.set(this, u0Var);
            return;
        }
        interfaceC2117g0.start();
        InterfaceC2125n interfaceC2125nR = interfaceC2117g0.r(this);
        atomicReferenceFieldUpdater.set(this, interfaceC2125nR);
        if (W()) {
            interfaceC2125nR.dispose();
            atomicReferenceFieldUpdater.set(this, u0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:98:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00c0 A[EDGE_INSN: B:99:0x00c0->B:78:0x00c0 BREAK  A[LOOP:0: B:18:0x0028->B:108:0x0028], SYNTHETIC] */
    public final N V(boolean z10, boolean z11, InterfaceC2063e0 interfaceC2063e0) {
        j0 o3;
        Throwable thB;
        if (z10) {
            o3 = interfaceC2063e0 instanceof AbstractC2119h0 ? (AbstractC2119h0) interfaceC2063e0 : null;
            if (o3 == null) {
                o3 = new C2065f0(interfaceC2063e0);
            }
        } else {
            o3 = interfaceC2063e0 instanceof j0 ? (j0) interfaceC2063e0 : null;
            if (o3 == null) {
                o3 = new O(interfaceC2063e0, 1);
            }
        }
        o3.f35319d = this;
        loop0: while (true) {
            Object objR = R();
            if (objR instanceof P) {
                P p3 = (P) objR;
                if (p3.f35059a) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35341a;
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, objR, o3)) {
                        if (atomicReferenceFieldUpdater.get(this) != objR) {
                        }
                    }
                    break loop0;
                }
                s0 s0Var = new s0();
                InterfaceC2057b0 c2055a0 = p3.f35059a ? s0Var : new C2055a0(s0Var);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f35341a;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, p3, c2055a0) && atomicReferenceFieldUpdater2.get(this) == p3) {
                }
            } else {
                if (!(objR instanceof InterfaceC2057b0)) {
                    if (z11) {
                        C2130t c2130t = objR instanceof C2130t ? (C2130t) objR : null;
                        interfaceC2063e0.a(c2130t != null ? c2130t.f35411a : null);
                    }
                    return u0.f35413a;
                }
                InterfaceC2057b0 interfaceC2057b0 = (InterfaceC2057b0) objR;
                s0 s0VarC = interfaceC2057b0.c();
                if (s0VarC == null) {
                    g0((j0) objR);
                } else {
                    N n6 = u0.f35413a;
                    if (z10 && (objR instanceof m0)) {
                        synchronized (objR) {
                            try {
                                thB = ((m0) objR).b();
                                if (thB == null || ((interfaceC2063e0 instanceof C2126o) && !((m0) objR).e())) {
                                    if (x((InterfaceC2057b0) objR, s0VarC, o3)) {
                                        if (thB == null) {
                                            return o3;
                                        }
                                        n6 = o3;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thB != null) {
                            if (z11) {
                                interfaceC2063e0.a(thB);
                            }
                            return n6;
                        }
                        if (x(interfaceC2057b0, s0VarC, o3)) {
                            break;
                            break;
                        }
                    } else {
                        thB = null;
                        if (thB != null) {
                            if (z11) {
                                interfaceC2063e0.a(thB);
                            }
                            return n6;
                        }
                        if (x(interfaceC2057b0, s0VarC, o3)) {
                            break;
                        }
                    }
                }
            }
        }
        return o3;
    }

    public final boolean W() {
        return !(R() instanceof InterfaceC2057b0);
    }

    public boolean X() {
        return this instanceof C2064f;
    }

    public final boolean Y(Object obj) {
        Object objJ0;
        do {
            objJ0 = j0(R(), obj);
            if (objJ0 == D.f35043d) {
                return false;
            }
            if (objJ0 == D.f35044e) {
                return true;
            }
        } while (objJ0 == D.f35045f);
        y(objJ0);
        return true;
    }

    public final Object Z(Object obj) {
        Object objJ0;
        do {
            objJ0 = j0(R(), obj);
            if (objJ0 == D.f35043d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C2130t c2130t = obj instanceof C2130t ? (C2130t) obj : null;
                throw new IllegalStateException(str, c2130t != null ? c2130t.f35411a : null);
            }
        } while (objJ0 == D.f35045f);
        return objJ0;
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0, kotlinx.coroutines.channels.r
    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(H(), null, this);
        }
        E(cancellationException);
    }

    public String a0() {
        return getClass().getSimpleName();
    }

    public final void d0(s0 s0Var, Throwable th) {
        Object objF = s0Var.f();
        kotlin.jvm.internal.h.e(objF, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        CompletionHandlerException completionHandlerException = null;
        for (kotlinx.coroutines.internal.i iVarG = (kotlinx.coroutines.internal.i) objF; !iVarG.equals(s0Var); iVarG = iVarG.g()) {
            if (iVarG instanceof AbstractC2119h0) {
                j0 j0Var = (j0) iVarG;
                try {
                    j0Var.a(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        kotlin.d.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + j0Var + " for " + this, th2);
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            T(completionHandlerException);
        }
        G(th);
    }

    @Override // kotlin.coroutines.h
    public final Object fold(Object obj, Function2 function2) {
        return G2.a.m(this, obj, function2);
    }

    public final void g0(j0 j0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        s0 s0Var = new s0();
        j0Var.getClass();
        kotlinx.coroutines.internal.i.f35293b.set(s0Var, j0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = kotlinx.coroutines.internal.i.f35292a;
        atomicReferenceFieldUpdater2.set(s0Var, j0Var);
        loop0: while (j0Var.f() == j0Var) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(j0Var, j0Var, s0Var)) {
                    s0Var.e(j0Var);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(j0Var) == j0Var);
        }
        kotlinx.coroutines.internal.i iVarG = j0Var.g();
        do {
            atomicReferenceFieldUpdater = f35341a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, j0Var, iVarG)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == j0Var);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.f get(kotlin.coroutines.g gVar) {
        return G2.a.o(this, gVar);
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final kotlin.sequences.j getChildren() {
        return new C0878i0(new JobSupport$children$1(this, null));
    }

    @Override // kotlin.coroutines.f
    public final kotlin.coroutines.g getKey() {
        return C2134x.f35418b;
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final InterfaceC2117g0 getParent() {
        InterfaceC2125n interfaceC2125n = (InterfaceC2125n) f35342b.get(this);
        if (interfaceC2125n != null) {
            return interfaceC2125n.getParent();
        }
        return null;
    }

    public final int h0(Object obj) {
        boolean z10 = obj instanceof P;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35341a;
        if (z10) {
            if (((P) obj).f35059a) {
                return 0;
            }
            P p3 = D.j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, p3)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            f0();
            return 1;
        }
        if (!(obj instanceof C2055a0)) {
            return 0;
        }
        s0 s0Var = ((C2055a0) obj).f35070a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, s0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        f0();
        return 1;
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public boolean isActive() {
        Object objR = R();
        return (objR instanceof InterfaceC2057b0) && ((InterfaceC2057b0) objR).isActive();
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final boolean isCancelled() {
        Object objR = R();
        if (objR instanceof C2130t) {
            return true;
        }
        return (objR instanceof m0) && ((m0) objR).d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [T, java.lang.Throwable] */
    public final Object j0(Object obj, Object obj2) {
        if (!(obj instanceof InterfaceC2057b0)) {
            return D.f35043d;
        }
        if (((obj instanceof P) || (obj instanceof j0)) && !(obj instanceof C2126o) && !(obj2 instanceof C2130t)) {
            InterfaceC2057b0 interfaceC2057b0 = (InterfaceC2057b0) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35341a;
            Object c2059c0 = obj2 instanceof InterfaceC2057b0 ? new C2059c0((InterfaceC2057b0) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, interfaceC2057b0, c2059c0)) {
                if (atomicReferenceFieldUpdater.get(this) != interfaceC2057b0) {
                    return D.f35045f;
                }
            }
            e0(obj2);
            K(interfaceC2057b0, obj2);
            return obj2;
        }
        InterfaceC2057b0 interfaceC2057b1 = (InterfaceC2057b0) obj;
        s0 s0VarQ = Q(interfaceC2057b1);
        if (s0VarQ == null) {
            return D.f35045f;
        }
        C2126o c2126oC0 = null;
        m0 m0Var = interfaceC2057b1 instanceof m0 ? (m0) interfaceC2057b1 : null;
        if (m0Var == null) {
            m0Var = new m0(s0VarQ, null);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        synchronized (m0Var) {
            if (m0Var.e()) {
                return D.f35043d;
            }
            m0.f35331b.set(m0Var, 1);
            if (m0Var != interfaceC2057b1) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f35341a;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC2057b1, m0Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != interfaceC2057b1) {
                        return D.f35045f;
                    }
                }
            }
            boolean zD = m0Var.d();
            C2130t c2130t = obj2 instanceof C2130t ? (C2130t) obj2 : null;
            if (c2130t != null) {
                m0Var.a(c2130t.f35411a);
            }
            ?? B3 = !zD ? m0Var.b() : 0;
            ref$ObjectRef.element = B3;
            if (B3 != 0) {
                d0(s0VarQ, B3);
            }
            C2126o c2126o = interfaceC2057b1 instanceof C2126o ? (C2126o) interfaceC2057b1 : null;
            if (c2126o == null) {
                s0 s0VarC = interfaceC2057b1.c();
                if (s0VarC != null) {
                    c2126oC0 = c0(s0VarC);
                }
            } else {
                c2126oC0 = c2126o;
            }
            if (c2126oC0 != null) {
                while (D.v(c2126oC0.f35337e, new l0(this, m0Var, c2126oC0, obj2), 1) == u0.f35413a) {
                    c2126oC0 = c0(c2126oC0);
                    if (c2126oC0 == null) {
                    }
                }
                return D.f35044e;
            }
            return M(m0Var, obj2);
        }
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final Object l(ContinuationImpl continuationImpl) {
        Object objR;
        kotlin.m mVar;
        do {
            objR = R();
            boolean z10 = objR instanceof InterfaceC2057b0;
            mVar = kotlin.m.f33901a;
            if (!z10) {
                D.o(continuationImpl.getContext());
                return mVar;
            }
        } while (h0(objR) < 0);
        C2122k c2122k = new C2122k(1, J.c.J(continuationImpl));
        c2122k.r();
        c2122k.v(new C2118h(D.v(this, new O(c2122k, 3), 3), 2));
        Object objQ = c2122k.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objQ != coroutineSingletons) {
            objQ = mVar;
        }
        return objQ == coroutineSingletons ? objQ : mVar;
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final N m(boolean z10, boolean z11, Function1 function1) {
        return V(z10, z11, new C2061d0(function1));
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.h minusKey(kotlin.coroutines.g gVar) {
        return G2.a.D(this, gVar);
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final CancellationException n() {
        CancellationException cancellationException;
        Object objR = R();
        if (!(objR instanceof m0)) {
            if (objR instanceof InterfaceC2057b0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objR instanceof C2130t)) {
                return new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C2130t) objR).f35411a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new JobCancellationException(H(), th, this) : cancellationException;
        }
        Throwable thB = ((m0) objR).b();
        if (thB == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = H();
        }
        return new JobCancellationException(strConcat, thB, this);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.h plus(kotlin.coroutines.h hVar) {
        return G2.a.H(hVar, this);
    }

    public boolean q(Throwable th) {
        return D(th);
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final InterfaceC2125n r(p0 p0Var) {
        N nV = D.v(this, new C2126o(p0Var), 2);
        kotlin.jvm.internal.h.e(nV, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (InterfaceC2125n) nV;
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final boolean start() {
        int iH0;
        do {
            iH0 = h0(R());
            if (iH0 == 0) {
                return false;
            }
        } while (iH0 != 1);
        return true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a0() + '{' + i0(R()) + '}');
        sb2.append('@');
        sb2.append(D.r(this));
        return sb2.toString();
    }

    public final boolean x(InterfaceC2057b0 interfaceC2057b0, s0 s0Var, j0 j0Var) {
        kotlinx.coroutines.internal.i iVarD;
        o0 o0Var = new o0(j0Var, this, interfaceC2057b0);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.i.f35293b;
            iVarD = s0Var.d();
            if (iVarD == null) {
                Object obj = atomicReferenceFieldUpdater.get(s0Var);
                while (true) {
                    iVarD = (kotlinx.coroutines.internal.i) obj;
                    if (!iVarD.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(iVarD);
                }
            }
            kotlinx.coroutines.internal.i.f35293b.set(j0Var, iVarD);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = kotlinx.coroutines.internal.i.f35292a;
            atomicReferenceFieldUpdater2.set(j0Var, s0Var);
            o0Var.c = s0Var;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(iVarD, s0Var, o0Var)) {
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(iVarD) == s0Var);
        }
        return o0Var.a(iVarD) == null;
    }

    public void z(Object obj) {
        y(obj);
    }

    public void f0() {
    }

    public void T(CompletionHandlerException completionHandlerException) {
        throw completionHandlerException;
    }

    public void e0(Object obj) {
    }

    public void y(Object obj) {
    }
}
