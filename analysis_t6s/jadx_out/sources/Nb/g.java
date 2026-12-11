package Nb;

import io.reactivex.rxjava3.internal.operators.flowable.C1863j;
import io.reactivex.rxjava3.internal.operators.flowable.C1864k;
import io.reactivex.rxjava3.internal.subscribers.StrictSubscriber;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g implements Ae.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f3826a = Math.max(1, Integer.getInteger("rx3.buffer-size", 128).intValue());

    /* JADX WARN: Multi-variable type inference failed */
    public final g a(Ob.h hVar) {
        int i3 = f3826a;
        io.reactivex.rxjava3.internal.functions.c.a(i3, "maxConcurrency");
        io.reactivex.rxjava3.internal.functions.c.a(i3, "bufferSize");
        if (!(this instanceof io.reactivex.rxjava3.operators.e)) {
            return new C1864k(this, hVar, i3, i3);
        }
        Object obj = ((io.reactivex.rxjava3.operators.e) this).get();
        return obj == null ? C1863j.f32808b : new io.reactivex.rxjava3.internal.operators.flowable.z(obj, hVar);
    }

    public final void b(i iVar) {
        Objects.requireNonNull(iVar, "subscriber is null");
        try {
            c(iVar);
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

    public abstract void c(i iVar);

    @Override // Ae.b
    public final void subscribe(Ae.c cVar) {
        if (cVar instanceof i) {
            b((i) cVar);
        } else {
            Objects.requireNonNull(cVar, "subscriber is null");
            b(new StrictSubscriber(cVar));
        }
    }
}
