package Nb;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y implements C {
    public static io.reactivex.rxjava3.internal.operators.single.b b(RuntimeException runtimeException) {
        return new io.reactivex.rxjava3.internal.operators.single.b(new io.reactivex.rxjava3.internal.functions.b(runtimeException), 3);
    }

    public static io.reactivex.rxjava3.internal.operators.single.b c(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return new io.reactivex.rxjava3.internal.operators.single.b(obj, 5);
    }

    public final io.reactivex.rxjava3.internal.operators.single.d d(Ob.h hVar) {
        Objects.requireNonNull(hVar, "mapper is null");
        return new io.reactivex.rxjava3.internal.operators.single.d(this, hVar, 1);
    }

    public final void e(A a2) {
        Objects.requireNonNull(a2, "observer is null");
        try {
            f(a2);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void f(A a2);

    public final io.reactivex.rxjava3.internal.operators.single.h g(long j, TimeUnit timeUnit) {
        return h(j, timeUnit, io.reactivex.rxjava3.schedulers.e.f33111b, null);
    }

    public final io.reactivex.rxjava3.internal.operators.single.h h(long j, TimeUnit timeUnit, x xVar, C c) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(xVar, "scheduler is null");
        return new io.reactivex.rxjava3.internal.operators.single.h(this, j, timeUnit, xVar, c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final o i() {
        return this instanceof Qb.a ? ((Qb.a) this).a() : new io.reactivex.rxjava3.internal.operators.single.j(this);
    }
}
