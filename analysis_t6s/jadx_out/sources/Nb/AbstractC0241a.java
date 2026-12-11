package Nb;

import io.reactivex.rxjava3.internal.observers.EmptyCompletableObserver;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Nb.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC0241a implements e {
    public final io.reactivex.rxjava3.internal.operators.completable.a b(AbstractC0241a abstractC0241a) {
        Objects.requireNonNull(abstractC0241a, "next is null");
        return new io.reactivex.rxjava3.internal.operators.completable.a(this, abstractC0241a, 0);
    }

    public final io.reactivex.rxjava3.internal.operators.completable.h c(Ob.a aVar) {
        p183o6.a aVar2 = io.reactivex.rxjava3.internal.functions.c.f32733d;
        return new io.reactivex.rxjava3.internal.operators.completable.h(this, aVar2, aVar2, aVar, io.reactivex.rxjava3.internal.functions.c.c);
    }

    public final io.reactivex.rxjava3.internal.operators.completable.h d(Ob.g gVar) {
        p183o6.a aVar = io.reactivex.rxjava3.internal.functions.c.f32733d;
        io.reactivex.rxjava3.internal.functions.a aVar2 = io.reactivex.rxjava3.internal.functions.c.c;
        return new io.reactivex.rxjava3.internal.operators.completable.h(this, aVar, gVar, aVar2, aVar2);
    }

    public final io.reactivex.rxjava3.internal.operators.completable.c e(Ob.h hVar) {
        return new io.reactivex.rxjava3.internal.operators.completable.c(new io.reactivex.rxjava3.internal.operators.flowable.x(new io.reactivex.rxjava3.internal.operators.completable.k(this), hVar), 4);
    }

    public final EmptyCompletableObserver f() {
        EmptyCompletableObserver emptyCompletableObserver = new EmptyCompletableObserver();
        g(emptyCompletableObserver);
        return emptyCompletableObserver;
    }

    public final void g(InterfaceC0243c interfaceC0243c) {
        Objects.requireNonNull(interfaceC0243c, "observer is null");
        try {
            h(interfaceC0243c);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void h(InterfaceC0243c interfaceC0243c);

    public final io.reactivex.rxjava3.internal.operators.completable.i i(long j, TimeUnit timeUnit) {
        io.reactivex.rxjava3.internal.schedulers.d dVar = io.reactivex.rxjava3.schedulers.e.f33111b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(dVar, "scheduler is null");
        return new io.reactivex.rxjava3.internal.operators.completable.i(this, j, timeUnit, dVar);
    }
}
