package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.A0;
import kotlinx.coroutines.AbstractC2131u;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.C2130t;
import kotlinx.coroutines.D;
import kotlinx.coroutines.K;
import kotlinx.coroutines.W;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends K implements Wb.b, Continuation {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35282h = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC2133w f35283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ContinuationImpl f35284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f35285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f35286g;

    public g(AbstractC2133w abstractC2133w, ContinuationImpl continuationImpl) {
        super(-1);
        this.f35283d = abstractC2133w;
        this.f35284e = continuationImpl;
        this.f35285f = a.c;
        this.f35286g = u.b(continuationImpl.getContext());
    }

    @Override // kotlinx.coroutines.K
    public final void a(Object obj, CancellationException cancellationException) {
        if (obj instanceof AbstractC2131u) {
            throw null;
        }
    }

    @Override // Wb.b
    public final Wb.b getCallerFrame() {
        ContinuationImpl continuationImpl = this.f35284e;
        if (continuationImpl != null) {
            return continuationImpl;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final kotlin.coroutines.h getContext() {
        return this.f35284e.getContext();
    }

    @Override // kotlinx.coroutines.K
    public final Object i() {
        Object obj = this.f35285f;
        this.f35285f = a.c;
        return obj;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        ContinuationImpl continuationImpl = this.f35284e;
        kotlin.coroutines.h context = continuationImpl.getContext();
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(obj);
        Object c2130t = thM711exceptionOrNullimpl == null ? obj : new C2130t(thM711exceptionOrNullimpl, false);
        AbstractC2133w abstractC2133w = this.f35283d;
        if (abstractC2133w.e0(context)) {
            this.f35285f = c2130t;
            this.c = 0;
            abstractC2133w.c0(context, this);
            return;
        }
        W wA = A0.a();
        if (wA.c >= 4294967296L) {
            this.f35285f = c2130t;
            this.c = 0;
            wA.h0(this);
            return;
        }
        wA.j0(true);
        try {
            kotlin.coroutines.h context2 = continuationImpl.getContext();
            Object objC = u.c(context2, this.f35286g);
            try {
                continuationImpl.resumeWith(obj);
                u.a(context2, objC);
                while (wA.l0()) {
                }
            } catch (Throwable th) {
                u.a(context2, objC);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                g(th2, null);
            } finally {
                wA.g0(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f35283d + ", " + D.J(this.f35284e) + ']';
    }

    @Override // kotlinx.coroutines.K
    public final Continuation c() {
        return this;
    }
}
