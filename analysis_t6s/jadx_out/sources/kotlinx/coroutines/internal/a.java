package kotlinx.coroutines.internal;

import androidx.appcompat.widget.d1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.A0;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.C2130t;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.D;
import kotlinx.coroutines.E0;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.InterfaceC2135y;
import kotlinx.coroutines.W;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35273b;
    public static final com.ugreen.unisdk.h6magic.custom.ota.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35275e;

    static {
        int i3 = 17;
        f35272a = new com.ugreen.unisdk.h6magic.custom.ota.e("NO_DECISION", i3);
        f35273b = new com.ugreen.unisdk.h6magic.custom.ota.e("CLOSED", i3);
        c = new com.ugreen.unisdk.h6magic.custom.ota.e("UNDEFINED", i3);
        f35274d = new com.ugreen.unisdk.h6magic.custom.ota.e("REUSABLE_CLAIMED", i3);
        f35275e = new com.ugreen.unisdk.h6magic.custom.ota.e("CONDITION_FALSE", i3);
    }

    public static final void a(Function1 function1, Object obj, kotlin.coroutines.h hVar) {
        UndeliveredElementException undeliveredElementException = null;
        try {
            function1.invoke(obj);
        } catch (Throwable th) {
            undeliveredElementException = new UndeliveredElementException(androidx.media3.common.d.f(obj, "Exception in undelivered element handler for "), th);
        }
        if (undeliveredElementException != null) {
            D.u(undeliveredElementException, hVar);
        }
    }

    public static final void b(int i3) {
        if (i3 < 1) {
            throw new IllegalArgumentException(B.b(i3, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final Object c(r rVar, long j, Function2 function2) {
        while (true) {
            if (rVar.c >= j && !rVar.d()) {
                return rVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f35278a;
            Object obj = atomicReferenceFieldUpdater.get(rVar);
            com.ugreen.unisdk.h6magic.custom.ota.e eVar = f35273b;
            if (obj == eVar) {
                return eVar;
            }
            r rVar2 = (r) ((d) obj);
            if (rVar2 == null) {
                rVar2 = (r) function2.invoke(Long.valueOf(rVar.c + 1), rVar);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(rVar, null, rVar2)) {
                        if (rVar.d()) {
                            rVar.e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(rVar) == null);
            }
            rVar = rVar2;
        }
    }

    public static final r d(Object obj) {
        if (obj != f35273b) {
            return (r) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void e(Throwable th, kotlin.coroutines.h hVar) {
        Throwable runtimeException;
        Iterator it = f.f35281a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC2135y) it.next()).F(th, hVar);
            } catch (ExceptionSuccessfullyProcessed unused) {
                return;
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    kotlin.d.a(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            kotlin.d.a(th, new DiagnosticCoroutineContextException(hVar));
        } catch (Throwable unused2) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean f(Object obj) {
        return obj == f35273b;
    }

    public static final Object g(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void h(Object obj, Continuation continuation) {
        if (!(continuation instanceof g)) {
            continuation.resumeWith(obj);
            return;
        }
        g gVar = (g) continuation;
        AbstractC2133w abstractC2133w = gVar.f35283d;
        ContinuationImpl continuationImpl = gVar.f35284e;
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(obj);
        Object c2130t = thM711exceptionOrNullimpl == null ? obj : new C2130t(thM711exceptionOrNullimpl, false);
        if (abstractC2133w.e0(continuationImpl.getContext())) {
            gVar.f35285f = c2130t;
            gVar.c = 1;
            abstractC2133w.c0(continuationImpl.getContext(), gVar);
            return;
        }
        W wA = A0.a();
        if (wA.c >= 4294967296L) {
            gVar.f35285f = c2130t;
            gVar.c = 1;
            wA.h0(gVar);
            return;
        }
        wA.j0(true);
        try {
            InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) continuationImpl.getContext().get(C2134x.f35418b);
            if (interfaceC2117g0 == null || interfaceC2117g0.isActive()) {
                Object obj2 = gVar.f35286g;
                kotlin.coroutines.h context = continuationImpl.getContext();
                Object objC = u.c(context, obj2);
                E0 e0M = objC != u.f35308a ? D.M(continuationImpl, context, objC) : null;
                try {
                    continuationImpl.resumeWith(obj);
                    if (e0M == null || e0M.m0()) {
                        u.a(context, objC);
                    }
                } catch (Throwable th) {
                    if (e0M == null || e0M.m0()) {
                        u.a(context, objC);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionN = interfaceC2117g0.n();
                gVar.a(c2130t, cancellationExceptionN);
                gVar.resumeWith(Result.m708constructorimpl(kotlin.f.a(cancellationExceptionN)));
            }
            while (wA.l0()) {
            }
        } catch (Throwable th2) {
            try {
                gVar.g(th2, null);
            } finally {
                wA.g0(true);
            }
        }
    }

    public static final long j(String str, long j, long j2, long j3) {
        String property;
        int i3 = t.f35307a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lX0 = kotlin.text.x.x0(property);
        if (lX0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lX0.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        StringBuilder sb2 = new StringBuilder("System property '");
        sb2.append(str);
        sb2.append("' should be in range ");
        sb2.append(j2);
        d1.C(sb2, "..", j3, ", but is '");
        sb2.append(jLongValue);
        sb2.append('\'');
        throw new IllegalStateException(sb2.toString().toString());
    }

    public static int k(int i3, int i10, String str) {
        return (int) j(str, i3, 1, (i10 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }
}
