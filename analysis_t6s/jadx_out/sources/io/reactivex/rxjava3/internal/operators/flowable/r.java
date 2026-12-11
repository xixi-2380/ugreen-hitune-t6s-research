package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements Nb.i, Ae.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ae.c f32818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ob.i f32819b;
    public Ae.d c;

    public r(Ae.c cVar, p206q2.a aVar) {
        this.f32818a = cVar;
        this.f32819b = aVar;
    }

    @Override // Ae.d
    public final void cancel() {
        this.c.cancel();
    }

    @Override // Ae.c
    public final void onComplete() {
        this.f32818a.onComplete();
    }

    @Override // Ae.c
    public final void onError(Throwable th) {
        Ae.c cVar = this.f32818a;
        try {
            if (this.f32819b.test(th)) {
                cVar.onComplete();
            } else {
                cVar.onError(th);
            }
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            cVar.onError(new CompositeException(th, th2));
        }
    }

    @Override // Ae.c
    public final void onNext(Object obj) {
        this.f32818a.onNext(obj);
    }

    @Override // Ae.c
    public final void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.c, dVar)) {
            this.c = dVar;
            this.f32818a.onSubscribe(this);
        }
    }

    @Override // Ae.d
    public final void request(long j) {
        this.c.request(j);
    }
}
