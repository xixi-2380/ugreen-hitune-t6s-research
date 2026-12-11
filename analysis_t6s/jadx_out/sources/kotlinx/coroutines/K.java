package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class K extends Zc.i {
    public int c;

    public K(int i3) {
        super(0L, Zc.k.f6830g);
        this.c = i3;
    }

    public abstract void a(Object obj, CancellationException cancellationException);

    public abstract Continuation c();

    public Throwable d(Object obj) {
        C2130t c2130t = obj instanceof C2130t ? (C2130t) obj : null;
        if (c2130t != null) {
            return c2130t.f35411a;
        }
        return null;
    }

    public final void g(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            kotlin.d.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        kotlin.jvm.internal.h.d(th);
        D.u(new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), c().getContext());
    }

    public abstract Object i();

    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    @Override // java.lang.Runnable
    public final void run() {
        Object objM708constructorimpl;
        InterfaceC2117g0 interfaceC2117g0;
        Object objM708constructorimpl2;
        kotlin.m mVar = kotlin.m.f33901a;
        A3.e eVar = this.f6824b;
        try {
            Continuation continuationC = c();
            kotlin.jvm.internal.h.e(continuationC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            kotlinx.coroutines.internal.g gVar = (kotlinx.coroutines.internal.g) continuationC;
            ContinuationImpl continuationImpl = gVar.f35284e;
            Object obj = gVar.f35286g;
            kotlin.coroutines.h context = continuationImpl.getContext();
            Object objC = kotlinx.coroutines.internal.u.c(context, obj);
            E0 e0M = objC != kotlinx.coroutines.internal.u.f35308a ? D.M(continuationImpl, context, objC) : null;
            try {
                kotlin.coroutines.h context2 = continuationImpl.getContext();
                Object objI = i();
                Throwable thD = d(objI);
                if (thD == null) {
                    int i3 = this.c;
                    boolean z10 = true;
                    if (i3 != 1 && i3 != 2) {
                        z10 = false;
                    }
                    if (z10) {
                        interfaceC2117g0 = (InterfaceC2117g0) context2.get(C2134x.f35418b);
                    } else {
                        interfaceC2117g0 = null;
                    }
                } else {
                    interfaceC2117g0 = null;
                }
                if (interfaceC2117g0 != null && !interfaceC2117g0.isActive()) {
                    CancellationException cancellationExceptionN = interfaceC2117g0.n();
                    a(objI, cancellationExceptionN);
                    continuationImpl.resumeWith(Result.m708constructorimpl(kotlin.f.a(cancellationExceptionN)));
                } else if (thD != null) {
                    continuationImpl.resumeWith(Result.m708constructorimpl(kotlin.f.a(thD)));
                } else {
                    continuationImpl.resumeWith(Result.m708constructorimpl(f(objI)));
                }
                if (e0M == null || e0M.m0()) {
                    kotlinx.coroutines.internal.u.a(context, objC);
                }
                try {
                    eVar.getClass();
                    objM708constructorimpl2 = Result.m708constructorimpl(mVar);
                } catch (Throwable th) {
                    objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(th));
                }
                g(null, Result.m711exceptionOrNullimpl(objM708constructorimpl2));
            } catch (Throwable th2) {
                if (e0M == null || e0M.m0()) {
                    kotlinx.coroutines.internal.u.a(context, objC);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                eVar.getClass();
                objM708constructorimpl = Result.m708constructorimpl(mVar);
            } catch (Throwable th4) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th4));
            }
            g(th3, Result.m711exceptionOrNullimpl(objM708constructorimpl));
        }
    }

    public Object f(Object obj) {
        return obj;
    }
}
