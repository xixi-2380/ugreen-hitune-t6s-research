package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35042b;
    public static final com.ugreen.unisdk.h6magic.custom.ota.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final P f35048i = new P(false);
    public static final P j = new P(true);

    static {
        int i3 = 17;
        f35041a = new com.ugreen.unisdk.h6magic.custom.ota.e("RESUME_TOKEN", i3);
        f35042b = new com.ugreen.unisdk.h6magic.custom.ota.e("REMOVED_TASK", i3);
        c = new com.ugreen.unisdk.h6magic.custom.ota.e("CLOSED_EMPTY", i3);
        f35043d = new com.ugreen.unisdk.h6magic.custom.ota.e("COMPLETING_ALREADY", i3);
        f35044e = new com.ugreen.unisdk.h6magic.custom.ota.e("COMPLETING_WAITING_CHILDREN", i3);
        f35045f = new com.ugreen.unisdk.h6magic.custom.ota.e("COMPLETING_RETRY", i3);
        f35046g = new com.ugreen.unisdk.h6magic.custom.ota.e("TOO_LATE_TO_CANCEL", i3);
        f35047h = new com.ugreen.unisdk.h6magic.custom.ota.e("SEALED", i3);
    }

    public static /* synthetic */ x0 A(B b10, kotlin.coroutines.h hVar, CoroutineStart coroutineStart, Function2 function2, int i3) {
        if ((i3 & 1) != 0) {
            hVar = EmptyCoroutineContext.INSTANCE;
        }
        if ((i3 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return z(b10, hVar, coroutineStart, function2);
    }

    public static final kotlin.coroutines.h B(kotlin.coroutines.h hVar, kotlin.coroutines.h hVar2) {
        return !((Boolean) hVar2.fold(Boolean.FALSE, CoroutineContextKt$hasCopyableElements$1.INSTANCE)).booleanValue() ? hVar.plus(hVar2) : p(hVar, hVar2, false);
    }

    public static final kotlin.coroutines.h C(B b10, kotlin.coroutines.h hVar) {
        kotlin.coroutines.h hVarP = p(b10.J(), hVar, true);
        Zc.e eVar = L.f35054a;
        return (hVarP == eVar || hVarP.get(kotlin.coroutines.c.f33864a) != null) ? hVarP : hVarP.plus(eVar);
    }

    public static final Object D(Object obj) {
        return obj instanceof C2130t ? Result.m708constructorimpl(kotlin.f.a(((C2130t) obj).f35411a)) : Result.m708constructorimpl(obj);
    }

    public static final void E(C2122k c2122k, Continuation continuation, boolean z10) {
        Object obj = C2122k.f35321g.get(c2122k);
        Throwable thD = c2122k.d(obj);
        Object objM708constructorimpl = Result.m708constructorimpl(thD != null ? kotlin.f.a(thD) : c2122k.f(obj));
        if (!z10) {
            continuation.resumeWith(objM708constructorimpl);
            return;
        }
        kotlin.jvm.internal.h.e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        kotlinx.coroutines.internal.g gVar = (kotlinx.coroutines.internal.g) continuation;
        ContinuationImpl continuationImpl = gVar.f35284e;
        Object obj2 = gVar.f35286g;
        kotlin.coroutines.h context = continuationImpl.getContext();
        Object objC = kotlinx.coroutines.internal.u.c(context, obj2);
        E0 e0M = objC != kotlinx.coroutines.internal.u.f35308a ? M(continuationImpl, context, objC) : null;
        try {
            continuationImpl.resumeWith(objM708constructorimpl);
        } finally {
            if (e0M == null || e0M.m0()) {
                kotlinx.coroutines.internal.u.a(context, objC);
            }
        }
    }

    public static final Object F(kotlin.coroutines.h hVar, Function2 function2) throws Throwable {
        W wA;
        kotlin.coroutines.h hVarP;
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.coroutines.g gVar = kotlin.coroutines.c.f33864a;
        kotlin.coroutines.d dVar = (kotlin.coroutines.d) hVar.get(gVar);
        if (dVar == null) {
            wA = A0.a();
            hVarP = p(EmptyCoroutineContext.INSTANCE, hVar.plus(wA), true);
            Zc.e eVar = L.f35054a;
            if (hVarP != eVar && hVarP.get(gVar) == null) {
                hVarP = hVarP.plus(eVar);
            }
        } else {
            if (dVar instanceof W) {
            }
            wA = (W) A0.f35036a.get();
            hVarP = p(EmptyCoroutineContext.INSTANCE, hVar, true);
            Zc.e eVar2 = L.f35054a;
            if (hVarP != eVar2 && hVarP.get(gVar) == null) {
                hVarP = hVarP.plus(eVar2);
            }
        }
        C2064f c2064f = new C2064f(hVarP, threadCurrentThread, wA);
        CoroutineStart.DEFAULT.invoke(function2, c2064f, c2064f);
        W w = c2064f.f35151e;
        if (w != null) {
            int i3 = W.f35066f;
            w.j0(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jK0 = w != null ? w.k0() : Long.MAX_VALUE;
                if (c2064f.W()) {
                    if (w != null) {
                        int i10 = W.f35066f;
                        w.g0(false);
                    }
                    Object objL = L(c2064f.R());
                    C2130t c2130t = objL instanceof C2130t ? (C2130t) objL : null;
                    if (c2130t == null) {
                        return objL;
                    }
                    throw c2130t.f35411a;
                }
                LockSupport.parkNanos(c2064f, jK0);
            } catch (Throwable th) {
                if (w != null) {
                    int i11 = W.f35066f;
                    w.g0(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c2064f.D(interruptedException);
        throw interruptedException;
    }

    public static Object H(p051dc.a aVar, ContinuationImpl continuationImpl) {
        return N(EmptyCoroutineContext.INSTANCE, new InterruptibleKt$runInterruptible$2(aVar, null), continuationImpl);
    }

    public static final Object I(C0 c10, Function2 function2) throws Throwable {
        Object c2130t;
        Object objZ;
        v(c10, new O(q(c10.f35304d.getContext()).w(c10.f35040e, c10, c10.c), 0), 3);
        try {
            if (function2 instanceof BaseContinuationImpl) {
                kotlin.jvm.internal.n.e(2, function2);
                c2130t = function2.invoke(c10, c10);
            } else {
                c2130t = J.c.g0(function2, c10, c10);
            }
        } catch (Throwable th) {
            c2130t = new C2130t(th, false);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (c2130t == coroutineSingletons || (objZ = c10.Z(c2130t)) == f35044e) {
            return coroutineSingletons;
        }
        if (objZ instanceof C2130t) {
            Throwable th2 = ((C2130t) objZ).f35411a;
            if (!(th2 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th2).coroutine != c10) {
                throw th2;
            }
            if (c2130t instanceof C2130t) {
                throw ((C2130t) c2130t).f35411a;
            }
        } else {
            c2130t = L(objZ);
        }
        return c2130t;
    }

    public static final String J(Continuation continuation) {
        Object objM708constructorimpl;
        if (continuation instanceof kotlinx.coroutines.internal.g) {
            return continuation.toString();
        }
        try {
            objM708constructorimpl = Result.m708constructorimpl(continuation + '@' + r(continuation));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        if (Result.m711exceptionOrNullimpl(objM708constructorimpl) != null) {
            objM708constructorimpl = continuation.getClass().getName() + '@' + r(continuation);
        }
        return (String) objM708constructorimpl;
    }

    public static final long K(long j2) {
        int i3 = kotlin.time.a.c;
        boolean z10 = j2 > 0;
        if (z10) {
            return kotlin.time.a.c(kotlin.time.a.f(j2, kotlin.time.e.e(999999L, DurationUnit.NANOSECONDS)));
        }
        if (z10) {
            throw new NoWhenBranchMatchedException();
        }
        return 0L;
    }

    public static final Object L(Object obj) {
        InterfaceC2057b0 interfaceC2057b0;
        C2059c0 c2059c0 = obj instanceof C2059c0 ? (C2059c0) obj : null;
        return (c2059c0 == null || (interfaceC2057b0 = c2059c0.f35082a) == null) ? obj : interfaceC2057b0;
    }

    public static final E0 M(Continuation continuation, kotlin.coroutines.h hVar, Object obj) {
        E0 e10 = null;
        if ((continuation instanceof Wb.b) && hVar.get(F0.f35051a) != null) {
            Wb.b callerFrame = (Wb.b) continuation;
            while (!(callerFrame instanceof J) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof E0) {
                    e10 = (E0) callerFrame;
                    break;
                }
            }
            if (e10 != null) {
                e10.n0(hVar, obj);
            }
        }
        return e10;
    }

    public static final Object N(kotlin.coroutines.h hVar, Function2 function2, Continuation continuation) throws Throwable {
        Object objL;
        kotlin.coroutines.h context = continuation.getContext();
        kotlin.coroutines.h hVarPlus = !((Boolean) hVar.fold(Boolean.FALSE, CoroutineContextKt$hasCopyableElements$1.INSTANCE)).booleanValue() ? context.plus(hVar) : p(context, hVar, false);
        o(hVarPlus);
        if (hVarPlus == context) {
            kotlinx.coroutines.internal.q qVar = new kotlinx.coroutines.internal.q(continuation, hVarPlus);
            objL = p195p6.a.C(qVar, qVar, function2);
        } else {
            kotlin.coroutines.c cVar = kotlin.coroutines.c.f33864a;
            if (kotlin.jvm.internal.h.b(hVarPlus.get(cVar), context.get(cVar))) {
                E0 e10 = new E0(continuation, hVarPlus);
                kotlin.coroutines.h hVar2 = e10.c;
                Object objC = kotlinx.coroutines.internal.u.c(hVar2, null);
                try {
                    Object objC2 = p195p6.a.C(e10, e10, function2);
                    kotlinx.coroutines.internal.u.a(hVar2, objC);
                    objL = objC2;
                } catch (Throwable th) {
                    kotlinx.coroutines.internal.u.a(hVar2, objC);
                    throw th;
                }
            } else {
                J j2 = new J(continuation, hVarPlus);
                kotlin.reflect.full.a.W(function2, j2, j2);
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = J.f35053e;
                do {
                    int i3 = atomicIntegerFieldUpdater.get(j2);
                    if (i3 != 0) {
                        if (i3 != 2) {
                            throw new IllegalStateException("Already suspended");
                        }
                        objL = L(j2.R());
                        if (objL instanceof C2130t) {
                            throw ((C2130t) objL).f35411a;
                        }
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(j2, 0, 1));
                objL = CoroutineSingletons.COROUTINE_SUSPENDED;
            }
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objL;
    }

    public static final Object O(long j2, Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        if (j2 <= 0) {
            throw new TimeoutCancellationException("Timed out immediately");
        }
        Object objI = I(new C0(j2, continuationImpl), function2);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlinx.coroutines.C0] */
    public static final Object P(long j2, Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        TimeoutKt$withTimeoutOrNull$1 timeoutKt$withTimeoutOrNull$1;
        Ref$ObjectRef ref$ObjectRef;
        if (continuationImpl instanceof TimeoutKt$withTimeoutOrNull$1) {
            timeoutKt$withTimeoutOrNull$1 = (TimeoutKt$withTimeoutOrNull$1) continuationImpl;
            int i3 = timeoutKt$withTimeoutOrNull$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                timeoutKt$withTimeoutOrNull$1.label = i3 - Integer.MIN_VALUE;
            } else {
                timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(continuationImpl);
            }
        } else {
            timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(continuationImpl);
        }
        Object obj = timeoutKt$withTimeoutOrNull$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = timeoutKt$withTimeoutOrNull$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            if (j2 <= 0) {
                return null;
            }
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            try {
                timeoutKt$withTimeoutOrNull$1.L$0 = function2;
                timeoutKt$withTimeoutOrNull$1.L$1 = ref$ObjectRef2;
                timeoutKt$withTimeoutOrNull$1.J$0 = j2;
                timeoutKt$withTimeoutOrNull$1.label = 1;
                ?? c10 = new C0(j2, timeoutKt$withTimeoutOrNull$1);
                ref$ObjectRef2.element = c10;
                Object objI = I(c10, function2);
                return objI == coroutineSingletons ? coroutineSingletons : objI;
            } catch (TimeoutCancellationException e10) {
                e = e10;
                ref$ObjectRef = ref$ObjectRef2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) timeoutKt$withTimeoutOrNull$1.L$1;
            try {
                kotlin.f.b(obj);
                return obj;
            } catch (TimeoutCancellationException e11) {
                e = e11;
            }
        }
        if (e.coroutine == ref$ObjectRef.element) {
            return null;
        }
        throw e;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object Q(ContinuationImpl continuationImpl) {
        Object obj;
        kotlin.coroutines.h context = continuationImpl.getContext();
        o(context);
        Continuation continuationJ = J.c.J(continuationImpl);
        kotlinx.coroutines.internal.g gVar = continuationJ instanceof kotlinx.coroutines.internal.g ? (kotlinx.coroutines.internal.g) continuationJ : null;
        kotlin.m mVar = kotlin.m.f33901a;
        if (gVar == null) {
            obj = mVar;
        } else {
            AbstractC2133w abstractC2133w = gVar.f35283d;
            if (abstractC2133w.e0(context)) {
                gVar.f35285f = mVar;
                gVar.c = 1;
                abstractC2133w.d0(context, gVar);
            } else {
                H0 h10 = new H0(H0.c);
                kotlin.coroutines.h hVarPlus = context.plus(h10);
                gVar.f35285f = mVar;
                gVar.c = 1;
                abstractC2133w.d0(hVarPlus, gVar);
                if (h10.f35052b) {
                    W wA = A0.a();
                    kotlin.collections.o oVar = wA.f35068e;
                    if (oVar != null ? oVar.isEmpty() : true) {
                        obj = mVar;
                    } else {
                        if (wA.c >= 4294967296L) {
                            gVar.f35285f = mVar;
                            gVar.c = 1;
                            wA.h0(gVar);
                            obj = CoroutineSingletons.COROUTINE_SUSPENDED;
                        } else {
                            wA.j0(true);
                            try {
                                gVar.run();
                                do {
                                } while (wA.l0());
                            } catch (Throwable th) {
                                try {
                                    gVar.g(th, null);
                                } catch (Throwable th2) {
                                    wA.g0(true);
                                    throw th2;
                                }
                            }
                            wA.g0(true);
                            obj = mVar;
                        }
                    }
                }
            }
            obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        }
        return obj == CoroutineSingletons.COROUTINE_SUSPENDED ? obj : mVar;
    }

    public static final CancellationException a(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    public static C2128q b() {
        C2128q c2128q = new C2128q(true);
        c2128q.U(null);
        return c2128q;
    }

    public static final kotlinx.coroutines.internal.e c(kotlin.coroutines.h hVar) {
        if (hVar.get(C2134x.f35418b) == null) {
            hVar = hVar.plus(d());
        }
        return new kotlinx.coroutines.internal.e(hVar);
    }

    public static i0 d() {
        return new i0(null);
    }

    public static y0 e() {
        return new y0(null);
    }

    public static H f(B b10, kotlin.coroutines.h hVar, Function2 function2, int i3) {
        if ((i3 & 1) != 0) {
            hVar = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        kotlin.coroutines.h hVarC = C(b10, hVar);
        H q0Var = coroutineStart.isLazy() ? new q0(hVarC, function2) : new H(hVarC, true);
        coroutineStart.invoke(function2, q0Var, q0Var);
        return q0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final CoroutineSingletons g(ContinuationImpl continuationImpl) {
        DelayKt$awaitCancellation$1 delayKt$awaitCancellation$1;
        if (continuationImpl instanceof DelayKt$awaitCancellation$1) {
            delayKt$awaitCancellation$1 = (DelayKt$awaitCancellation$1) continuationImpl;
            int i3 = delayKt$awaitCancellation$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                delayKt$awaitCancellation$1.label = i3 - Integer.MIN_VALUE;
            } else {
                delayKt$awaitCancellation$1 = new DelayKt$awaitCancellation$1(continuationImpl);
            }
        } else {
            delayKt$awaitCancellation$1 = new DelayKt$awaitCancellation$1(continuationImpl);
        }
        Object obj = delayKt$awaitCancellation$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = delayKt$awaitCancellation$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            delayKt$awaitCancellation$1.label = 1;
            C2122k c2122k = new C2122k(1, J.c.J(delayKt$awaitCancellation$1));
            c2122k.r();
            if (c2122k.q() == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    public static final void h(kotlin.coroutines.h hVar, CancellationException cancellationException) {
        InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) hVar.get(C2134x.f35418b);
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(cancellationException);
        }
    }

    public static final void i(B b10, CancellationException cancellationException) {
        InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) b10.J().get(C2134x.f35418b);
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + b10).toString());
        }
    }

    public static final Object j(InterfaceC2117g0 interfaceC2117g0, ContinuationImpl continuationImpl) {
        interfaceC2117g0.a(null);
        Object objL = interfaceC2117g0.l(continuationImpl);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : kotlin.m.f33901a;
    }

    public static void k(kotlin.coroutines.h hVar) {
        InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) hVar.get(C2134x.f35418b);
        if (interfaceC2117g0 != null) {
            Iterator it = interfaceC2117g0.getChildren().iterator();
            while (it.hasNext()) {
                ((InterfaceC2117g0) it.next()).a(null);
            }
        }
    }

    public static final Object l(Function2 function2, Continuation continuation) {
        kotlinx.coroutines.internal.q qVar = new kotlinx.coroutines.internal.q(continuation, continuation.getContext());
        Object objC = p195p6.a.C(qVar, qVar, function2);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objC;
    }

    public static final Object m(long j2, Continuation continuation) {
        if (j2 > 0) {
            C2122k c2122k = new C2122k(1, J.c.J(continuation));
            c2122k.r();
            if (j2 < Long.MAX_VALUE) {
                q(c2122k.f35324e).J(j2, c2122k);
            }
            Object objQ = c2122k.q();
            if (objQ == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objQ;
            }
        }
        return kotlin.m.f33901a;
    }

    public static final long n(long j2) {
        if (j2 <= 0) {
            return 0L;
        }
        if (j2 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return j2 * 1000000;
    }

    public static final void o(kotlin.coroutines.h hVar) {
        InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) hVar.get(C2134x.f35418b);
        if (interfaceC2117g0 != null && !interfaceC2117g0.isActive()) {
            throw interfaceC2117g0.n();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    public static final kotlin.coroutines.h p(kotlin.coroutines.h hVar, kotlin.coroutines.h hVar2, final boolean z10) {
        Boolean bool = Boolean.FALSE;
        CoroutineContextKt$hasCopyableElements$1 coroutineContextKt$hasCopyableElements$1 = CoroutineContextKt$hasCopyableElements$1.INSTANCE;
        boolean zBooleanValue = ((Boolean) hVar.fold(bool, coroutineContextKt$hasCopyableElements$1)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) hVar2.fold(bool, coroutineContextKt$hasCopyableElements$1)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return hVar.plus(hVar2);
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = hVar2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        kotlin.coroutines.h hVar3 = (kotlin.coroutines.h) hVar.fold(emptyCoroutineContext, new Function2() { // from class: kotlinx.coroutines.CoroutineContextKt$foldCopies$folded$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final kotlin.coroutines.h invoke(kotlin.coroutines.h hVar4, kotlin.coroutines.f fVar) {
                return hVar4.plus(fVar);
            }
        });
        if (zBooleanValue2) {
            ref$ObjectRef.element = ((kotlin.coroutines.h) ref$ObjectRef.element).fold(emptyCoroutineContext, new Function2() { // from class: kotlinx.coroutines.CoroutineContextKt$foldCopies$1
                @Override // kotlin.jvm.functions.Function2
                public final kotlin.coroutines.h invoke(kotlin.coroutines.h hVar4, kotlin.coroutines.f fVar) {
                    return hVar4.plus(fVar);
                }
            });
        }
        return hVar3.plus((kotlin.coroutines.h) ref$ObjectRef.element);
    }

    public static final I q(kotlin.coroutines.h hVar) {
        kotlin.coroutines.f fVar = hVar.get(kotlin.coroutines.c.f33864a);
        I i3 = fVar instanceof I ? (I) fVar : null;
        return i3 == null ? F.f35050a : i3;
    }

    public static final String r(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final InterfaceC2117g0 s(kotlin.coroutines.h hVar) {
        InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) hVar.get(C2134x.f35418b);
        if (interfaceC2117g0 != null) {
            return interfaceC2117g0;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + hVar).toString());
    }

    public static final C2122k t(Continuation continuation) {
        C2122k c2122k;
        C2122k c2122k2;
        if (!(continuation instanceof kotlinx.coroutines.internal.g)) {
            return new C2122k(1, continuation);
        }
        kotlinx.coroutines.internal.g gVar = (kotlinx.coroutines.internal.g) continuation;
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = kotlinx.coroutines.internal.a.f35274d;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.g.f35282h;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            c2122k = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(gVar, eVar);
                c2122k2 = null;
                break;
            }
            if (obj instanceof C2122k) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, eVar)) {
                        c2122k2 = (C2122k) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(gVar) == obj);
            } else if (obj != eVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c2122k2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C2122k.f35321g;
            Object obj2 = atomicReferenceFieldUpdater2.get(c2122k2);
            if (!(obj2 instanceof C2129s) || ((C2129s) obj2).f35368d == null) {
                C2122k.f35320f.set(c2122k2, 536870911);
                atomicReferenceFieldUpdater2.set(c2122k2, C2056b.f35077a);
                c2122k = c2122k2;
            } else {
                c2122k2.m();
            }
            if (c2122k != null) {
                return c2122k;
            }
        }
        return new C2122k(2, continuation);
    }

    public static final void u(Throwable th, kotlin.coroutines.h hVar) {
        try {
            InterfaceC2135y interfaceC2135y = (InterfaceC2135y) hVar.get(C2134x.f35417a);
            if (interfaceC2135y != null) {
                interfaceC2135y.F(th, hVar);
            } else {
                kotlinx.coroutines.internal.a.e(th, hVar);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                kotlin.d.a(runtimeException, th);
                th = runtimeException;
            }
            kotlinx.coroutines.internal.a.e(th, hVar);
        }
    }

    public static N v(InterfaceC2117g0 interfaceC2117g0, j0 j0Var, int i3) {
        boolean z10 = (i3 & 1) == 0;
        boolean z11 = (i3 & 2) != 0;
        return interfaceC2117g0 instanceof p0 ? ((p0) interfaceC2117g0).V(z10, z11, j0Var) : interfaceC2117g0.m(z10, z11, new JobKt__JobKt$invokeOnCompletion$1(j0Var));
    }

    public static final boolean w(kotlin.coroutines.h hVar) {
        InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) hVar.get(C2134x.f35418b);
        if (interfaceC2117g0 != null) {
            return interfaceC2117g0.isActive();
        }
        return true;
    }

    public static final boolean x(B b10) {
        InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) b10.J().get(C2134x.f35418b);
        if (interfaceC2117g0 != null) {
            return interfaceC2117g0.isActive();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object y(ArrayList arrayList, ContinuationImpl continuationImpl) {
        AwaitKt$joinAll$3 awaitKt$joinAll$3;
        Iterator it;
        if (continuationImpl instanceof AwaitKt$joinAll$3) {
            awaitKt$joinAll$3 = (AwaitKt$joinAll$3) continuationImpl;
            int i3 = awaitKt$joinAll$3.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                awaitKt$joinAll$3.label = i3 - Integer.MIN_VALUE;
            } else {
                awaitKt$joinAll$3 = new AwaitKt$joinAll$3(continuationImpl);
            }
        } else {
            awaitKt$joinAll$3 = new AwaitKt$joinAll$3(continuationImpl);
        }
        Object obj = awaitKt$joinAll$3.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = awaitKt$joinAll$3.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            it = arrayList.iterator();
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) awaitKt$joinAll$3.L$0;
            kotlin.f.b(obj);
        }
        while (it.hasNext()) {
            InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) it.next();
            awaitKt$joinAll$3.L$0 = it;
            awaitKt$joinAll$3.label = 1;
            if (interfaceC2117g0.l(awaitKt$joinAll$3) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return kotlin.m.f33901a;
    }

    public static final x0 z(B b10, kotlin.coroutines.h hVar, CoroutineStart coroutineStart, Function2 function2) {
        kotlin.coroutines.h hVarC = C(b10, hVar);
        x0 r0Var = coroutineStart.isLazy() ? new r0(hVarC, function2) : new x0(hVarC, true);
        coroutineStart.invoke(function2, r0Var, r0Var);
        return r0Var;
    }
}
