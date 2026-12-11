package androidx.concurrent.futures;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends p000a.a {
    @Override // p000a.a
    public final void g0(f fVar, f fVar2) {
        fVar.f12560b = fVar2;
    }

    @Override // p000a.a
    public final void h0(f fVar, Thread thread) {
        fVar.f12559a = thread;
    }

    @Override // p000a.a
    public final boolean k(g gVar, c cVar, c cVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f12566b != cVar) {
                    return false;
                }
                gVar.f12566b = cVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000a.a
    public final boolean l(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f12565a != obj) {
                    return false;
                }
                gVar.f12565a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000a.a
    public final boolean m(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.c != fVar) {
                    return false;
                }
                gVar.c = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
