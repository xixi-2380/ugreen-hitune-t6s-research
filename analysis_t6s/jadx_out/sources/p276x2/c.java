package p276x2;

import p242t2.g;
import p252u2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends b {
    @Override // p276x2.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final b clone() {
        g.e(r());
        return new c(this.f38364b, this.c, this.f38365d != null ? new Throwable() : null);
    }

    public final void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.f38363a) {
                    super.finalize();
                    return;
                }
                Object objA = this.f38364b.a();
                a.v("DefaultCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f38364b)), objA == null ? null : objA.getClass().getName());
                a aVar = this.c;
                if (aVar != null) {
                    aVar.f(this.f38364b, this.f38365d);
                }
                close();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }
}
