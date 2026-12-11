package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import io.reactivex.rxjava3.internal.subscriptions.ScalarSubscription;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends Nb.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32824b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f32825d;

    public z(io.reactivex.rxjava3.processors.c cVar) {
        this.f32824b = 1;
        this.c = cVar;
        this.f32825d = new AtomicBoolean();
    }

    @Override // Nb.g
    public final void c(Nb.i iVar) {
        switch (this.f32824b) {
            case 0:
                try {
                    Object objApply = ((Ob.h) this.f32825d).apply(this.c);
                    Objects.requireNonNull(objApply, "The mapper returned a null Publisher");
                    Ae.b bVar = (Ae.b) objApply;
                    if (!(bVar instanceof Ob.j)) {
                        bVar.subscribe(iVar);
                    } else {
                        try {
                            Object obj = ((Ob.j) bVar).get();
                            if (obj != null) {
                                iVar.onSubscribe(new ScalarSubscription(iVar, obj));
                            } else {
                                EmptySubscription.complete(iVar);
                            }
                        } catch (Throwable th) {
                            com.facebook.imagepipeline.nativecode.b.j0(th);
                            EmptySubscription.error(th, iVar);
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.nativecode.b.j0(th2);
                    EmptySubscription.error(th2, iVar);
                    return;
                }
                break;
            default:
                ((io.reactivex.rxjava3.processors.c) this.c).subscribe(iVar);
                ((AtomicBoolean) this.f32825d).set(true);
                break;
        }
    }

    public boolean f() {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f32825d;
        return !atomicBoolean.get() && atomicBoolean.compareAndSet(false, true);
    }

    public z(Object obj, Ob.h hVar) {
        this.f32824b = 0;
        this.c = obj;
        this.f32825d = hVar;
    }
}
