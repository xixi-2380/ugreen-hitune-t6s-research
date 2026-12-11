package io.reactivex.rxjava3.internal.operators.observable;

import androidx.appcompat.widget.d1;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1869c extends Nb.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32908b;

    public /* synthetic */ C1869c(Object obj, int i3) {
        this.f32907a = i3;
        this.f32908b = obj;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        int i3 = 0;
        switch (this.f32907a) {
            case 0:
                Nb.r[] rVarArr = new Nb.r[8];
                try {
                    int i10 = 0;
                    for (Nb.r rVar : (List) this.f32908b) {
                        if (rVar == null) {
                            EmptyDisposable.error(new NullPointerException("One of the sources is null"), tVar);
                            return;
                        }
                        if (i10 == rVarArr.length) {
                            Nb.r[] rVarArr2 = new Nb.r[(i10 >> 2) + i10];
                            System.arraycopy(rVarArr, 0, rVarArr2, 0, i10);
                            rVarArr = rVarArr2;
                        }
                        int i11 = i10 + 1;
                        rVarArr[i10] = rVar;
                        i10 = i11;
                    }
                    if (i10 == 0) {
                        EmptyDisposable.complete(tVar);
                        return;
                    }
                    if (i10 == 1) {
                        rVarArr[0].subscribe(tVar);
                        return;
                    }
                    C1868b c1868b = new C1868b(tVar, i10);
                    AtomicInteger atomicInteger = c1868b.c;
                    Nb.t tVar2 = c1868b.f32903a;
                    ObservableAmb$AmbInnerObserver[] observableAmb$AmbInnerObserverArr = c1868b.f32904b;
                    int length = observableAmb$AmbInnerObserverArr.length;
                    int i12 = 0;
                    while (i12 < length) {
                        int i13 = i12 + 1;
                        observableAmb$AmbInnerObserverArr[i12] = new ObservableAmb$AmbInnerObserver(c1868b, i13, tVar2);
                        i12 = i13;
                    }
                    atomicInteger.lazySet(0);
                    tVar2.onSubscribe(c1868b);
                    while (i3 < length && atomicInteger.get() == 0) {
                        rVarArr[i3].subscribe(observableAmb$AmbInnerObserverArr[i3]);
                        i3++;
                    }
                    return;
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    EmptyDisposable.error(th, tVar);
                    return;
                }
            case 1:
                ObservableCreate$CreateEmitter observableCreate$CreateEmitter = new ObservableCreate$CreateEmitter(tVar);
                tVar.onSubscribe(observableCreate$CreateEmitter);
                try {
                    ((Nb.q) this.f32908b).o(observableCreate$CreateEmitter);
                    return;
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.nativecode.b.j0(th2);
                    observableCreate$CreateEmitter.onError(th2);
                    return;
                }
            case 2:
                try {
                    Object obj = ((Ob.j) this.f32908b).get();
                    Objects.requireNonNull(obj, "The supplier returned a null ObservableSource");
                    ((Nb.r) obj).subscribe(tVar);
                    return;
                } catch (Throwable th3) {
                    com.facebook.imagepipeline.nativecode.b.j0(th3);
                    EmptyDisposable.error(th3, tVar);
                    return;
                }
            case 3:
                try {
                    Object obj2 = ((io.reactivex.rxjava3.internal.functions.b) this.f32908b).f32730a;
                    if (obj2 == null) {
                        throw io.reactivex.rxjava3.internal.util.d.b("Supplier returned a null Throwable.");
                    }
                    Throwable th4 = io.reactivex.rxjava3.internal.util.d.f33081a;
                    th = (Throwable) obj2;
                    EmptyDisposable.error(th, tVar);
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                }
                break;
            case 4:
                Object[] objArr = (Object[]) this.f32908b;
                D d10 = new D(tVar, objArr);
                tVar.onSubscribe(d10);
                if (d10.f32855d) {
                    return;
                }
                int length2 = objArr.length;
                while (i3 < length2 && !d10.f32856e) {
                    Object obj3 = objArr[i3];
                    if (obj3 == null) {
                        d10.f32853a.onError(new NullPointerException(d1.m(i3, "The element at index ", " is null")));
                        return;
                    } else {
                        d10.f32853a.onNext(obj3);
                        i3++;
                    }
                }
                if (d10.f32856e) {
                    return;
                }
                d10.f32853a.onComplete();
                return;
            case 5:
                try {
                    Iterator it = ((Iterable) this.f32908b).iterator();
                    try {
                        if (!it.hasNext()) {
                            EmptyDisposable.complete(tVar);
                            return;
                        }
                        F f10 = new F(tVar, it);
                        tVar.onSubscribe(f10);
                        if (f10.f32860d) {
                            return;
                        }
                        while (!f10.c) {
                            try {
                                Object next = f10.f32859b.next();
                                Objects.requireNonNull(next, "The iterator returned a null value");
                                f10.f32858a.onNext(next);
                                if (f10.c) {
                                    return;
                                }
                                try {
                                    if (!f10.f32859b.hasNext()) {
                                        if (f10.c) {
                                            return;
                                        }
                                        f10.f32858a.onComplete();
                                        return;
                                    }
                                } catch (Throwable th6) {
                                    com.facebook.imagepipeline.nativecode.b.j0(th6);
                                    f10.f32858a.onError(th6);
                                    return;
                                }
                            } catch (Throwable th7) {
                                com.facebook.imagepipeline.nativecode.b.j0(th7);
                                f10.f32858a.onError(th7);
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th8) {
                        com.facebook.imagepipeline.nativecode.b.j0(th8);
                        EmptyDisposable.error(th8, tVar);
                        return;
                    }
                } catch (Throwable th9) {
                    com.facebook.imagepipeline.nativecode.b.j0(th9);
                    EmptyDisposable.error(th9, tVar);
                    return;
                }
            default:
                ((Nb.r) this.f32908b).subscribe(tVar);
                return;
        }
    }
}
