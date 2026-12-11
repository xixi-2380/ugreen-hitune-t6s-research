package Nb;

import io.reactivex.rxjava3.internal.observers.LambdaObserver;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import io.reactivex.rxjava3.internal.operators.observable.C1873g;
import io.reactivex.rxjava3.internal.operators.observable.C1880n;
import io.reactivex.rxjava3.internal.operators.observable.C1889x;
import io.reactivex.rxjava3.internal.operators.observable.K;
import io.reactivex.rxjava3.internal.operators.observable.L;
import io.reactivex.rxjava3.internal.operators.observable.g0;
import io.reactivex.rxjava3.internal.operators.observable.h0;
import io.reactivex.rxjava3.internal.operators.observable.i0;
import io.reactivex.rxjava3.internal.operators.observable.l0;
import io.reactivex.rxjava3.internal.operators.observable.m0;
import io.reactivex.rxjava3.internal.util.ErrorMode;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class o implements r {
    public static o b(r... rVarArr) {
        if (rVarArr.length == 0) {
            return C1889x.f32992a;
        }
        if (rVarArr.length != 1) {
            return new C1873g(h(rVarArr), io.reactivex.rxjava3.internal.functions.c.f32731a, g.f3826a, ErrorMode.BOUNDARY);
        }
        r rVar = rVarArr[0];
        Objects.requireNonNull(rVar, "source is null");
        return rVar instanceof o ? (o) rVar : new C1869c(rVar, 6);
    }

    public static C1869c f(Throwable th) {
        Objects.requireNonNull(th, "throwable is null");
        return new C1869c(new io.reactivex.rxjava3.internal.functions.b(th), 3);
    }

    public static o h(Object... objArr) {
        if (objArr.length == 0) {
            return C1889x.f32992a;
        }
        return objArr.length == 1 ? j(objArr[0]) : new C1869c(objArr, 4);
    }

    public static K i(long j, long j2, TimeUnit timeUnit, x xVar) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(xVar, "scheduler is null");
        return new K(Math.max(0L, j), Math.max(0L, j2), timeUnit, xVar);
    }

    public static L j(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return new L(obj);
    }

    public static o l(r rVar, r rVar2) {
        Objects.requireNonNull(rVar, "source1 is null");
        Objects.requireNonNull(rVar2, "source2 is null");
        return h(rVar, rVar2).g(io.reactivex.rxjava3.internal.functions.c.f32731a, 2);
    }

    public static m0 s(long j, TimeUnit timeUnit, x xVar) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(xVar, "scheduler is null");
        return new m0(Math.max(j, 0L), timeUnit, xVar);
    }

    public final o a(s sVar) {
        Objects.requireNonNull(sVar, "composer is null");
        r rVarL = sVar.l(this);
        Objects.requireNonNull(rVarL, "source is null");
        return rVarL instanceof o ? (o) rVarL : new C1869c(rVarL, 6);
    }

    public final l0 c(long j, TimeUnit timeUnit, x xVar) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(xVar, "scheduler is null");
        return new l0(this, j, timeUnit, xVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final o g(Ob.h hVar, int i3) {
        int i10 = g.f3826a;
        Objects.requireNonNull(hVar, "mapper is null");
        io.reactivex.rxjava3.internal.functions.c.a(i3, "maxConcurrency");
        io.reactivex.rxjava3.internal.functions.c.a(i10, "bufferSize");
        if (!(this instanceof io.reactivex.rxjava3.operators.e)) {
            return new io.reactivex.rxjava3.internal.operators.observable.A(this, hVar, i3, i10);
        }
        Object obj = ((io.reactivex.rxjava3.operators.e) this).get();
        return obj == null ? C1889x.f32992a : new C1880n(1, obj, hVar);
    }

    public final io.reactivex.rxjava3.internal.operators.observable.B k(Ob.h hVar) {
        Objects.requireNonNull(hVar, "mapper is null");
        return new io.reactivex.rxjava3.internal.operators.observable.B(this, hVar, 2);
    }

    public final o m(Object obj) {
        return b(j(obj), this);
    }

    public final LambdaObserver n(Ob.g gVar, Ob.g gVar2, Ob.a aVar) {
        Objects.requireNonNull(gVar2, "onError is null");
        LambdaObserver lambdaObserver = new LambdaObserver(gVar, gVar2, aVar, io.reactivex.rxjava3.internal.functions.c.f32733d);
        subscribe(lambdaObserver);
        return lambdaObserver;
    }

    public abstract void o(t tVar);

    public final g0 p(x xVar) {
        Objects.requireNonNull(xVar, "scheduler is null");
        return new g0(this, xVar, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final o q(Ob.h hVar) {
        int i3 = g.f3826a;
        Objects.requireNonNull(hVar, "mapper is null");
        io.reactivex.rxjava3.internal.functions.c.a(i3, "bufferSize");
        if (!(this instanceof io.reactivex.rxjava3.operators.e)) {
            return new h0(this, hVar, i3, 0);
        }
        Object obj = ((io.reactivex.rxjava3.operators.e) this).get();
        return obj == null ? C1889x.f32992a : new C1880n(1, obj, hVar);
    }

    public final i0 r(r rVar) {
        Objects.requireNonNull(rVar, "other is null");
        return new i0(this, rVar);
    }

    @Override // Nb.r
    public final void subscribe(t tVar) {
        Objects.requireNonNull(tVar, "observer is null");
        try {
            o(tVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final g0 t(x xVar) {
        Objects.requireNonNull(xVar, "scheduler is null");
        return new g0(this, xVar, 1);
    }
}
