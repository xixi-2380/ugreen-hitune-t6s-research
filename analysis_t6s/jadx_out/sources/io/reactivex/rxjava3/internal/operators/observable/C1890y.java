package io.reactivex.rxjava3.internal.operators.observable;

import java.util.Objects;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1890y extends io.reactivex.rxjava3.internal.observers.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f32993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f32994g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1890y(Nb.t tVar, Object obj, int i3) {
        super(tVar);
        this.f32993f = i3;
        this.f32994g = obj;
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        switch (this.f32993f) {
            case 0:
                int i3 = this.f32740e;
                Nb.t tVar = this.f32737a;
                if (i3 != 0) {
                    tVar.onNext(null);
                } else {
                    try {
                        if (((Ob.i) this.f32994g).test(obj)) {
                            tVar.onNext(obj);
                        }
                    } catch (Throwable th) {
                        com.facebook.imagepipeline.nativecode.b.j0(th);
                        this.f32738b.dispose();
                        onError(th);
                        return;
                    }
                }
                break;
            default:
                if (!this.f32739d) {
                    int i10 = this.f32740e;
                    Nb.t tVar2 = this.f32737a;
                    if (i10 != 0) {
                        tVar2.onNext(null);
                    } else {
                        try {
                            Object objApply = ((Ob.h) this.f32994g).apply(obj);
                            Objects.requireNonNull(objApply, "The mapper function returned a null value.");
                            tVar2.onNext(objApply);
                        } catch (Throwable th2) {
                            com.facebook.imagepipeline.nativecode.b.j0(th2);
                            this.f32738b.dispose();
                            onError(th2);
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final Object poll() {
        Object objPoll;
        switch (this.f32993f) {
            case 0:
                break;
            default:
                Object objPoll2 = this.c.poll();
                if (objPoll2 == null) {
                    return null;
                }
                Object objApply = ((Ob.h) this.f32994g).apply(objPoll2);
                Objects.requireNonNull(objApply, "The mapper function returned a null value.");
                return objApply;
        }
        do {
            objPoll = this.c.poll();
            if (objPoll != null) {
            }
            return objPoll;
        } while (!((Ob.i) this.f32994g).test(objPoll));
        return objPoll;
    }
}
