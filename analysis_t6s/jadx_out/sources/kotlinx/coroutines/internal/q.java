package kotlinx.coroutines.internal;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.AbstractC2054a;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class q extends AbstractC2054a implements Wb.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Continuation f35304d;

    public q(Continuation continuation, kotlin.coroutines.h hVar) {
        super(hVar, true);
        this.f35304d = continuation;
    }

    @Override // kotlinx.coroutines.p0
    public final boolean X() {
        return true;
    }

    @Override // Wb.b
    public final Wb.b getCallerFrame() {
        Continuation continuation = this.f35304d;
        if (continuation instanceof Wb.b) {
            return (Wb.b) continuation;
        }
        return null;
    }

    @Override // kotlinx.coroutines.p0
    public void y(Object obj) {
        a.h(D.D(obj), J.c.J(this.f35304d));
    }

    @Override // kotlinx.coroutines.p0
    public void z(Object obj) {
        this.f35304d.resumeWith(D.D(obj));
    }
}
