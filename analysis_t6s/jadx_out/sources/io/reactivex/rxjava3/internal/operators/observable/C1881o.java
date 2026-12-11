package io.reactivex.rxjava3.internal.operators.observable;

import java.util.Objects;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1881o extends io.reactivex.rxjava3.internal.observers.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f32958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f32959g;

    @Override // Nb.t
    public final void onNext(Object obj) {
        if (this.f32739d) {
            return;
        }
        int i3 = this.f32740e;
        Nb.t tVar = this.f32737a;
        if (i3 != 0) {
            tVar.onNext(obj);
            return;
        }
        try {
            if (this.f32959g) {
                boolean zEquals = Objects.equals(this.f32958f, obj);
                this.f32958f = obj;
                if (zEquals) {
                    return;
                }
            } else {
                this.f32959g = true;
                this.f32958f = obj;
            }
            tVar.onNext(obj);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            this.f32738b.dispose();
            onError(th);
        }
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final Object poll() {
        while (true) {
            Object objPoll = this.c.poll();
            if (objPoll == null) {
                return null;
            }
            if (!this.f32959g) {
                this.f32959g = true;
                this.f32958f = objPoll;
                return objPoll;
            }
            if (!Objects.equals(this.f32958f, objPoll)) {
                this.f32958f = objPoll;
                return objPoll;
            }
            this.f32958f = objPoll;
        }
    }
}
