package kotlinx.coroutines.sync;

import kotlinx.coroutines.N;
import kotlinx.coroutines.internal.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements kotlinx.coroutines.selects.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.selects.g f35393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f35394b;
    public final /* synthetic */ d c;

    public c(d dVar, kotlinx.coroutines.selects.g gVar, Object obj) {
        this.c = dVar;
        this.f35393a = gVar;
        this.f35394b = obj;
    }

    @Override // kotlinx.coroutines.G0
    public final void b(r rVar, int i3) {
        this.f35393a.b(rVar, i3);
    }

    @Override // kotlinx.coroutines.selects.f
    public final void c(Object obj) {
        d.f35395h.set(this.c, this.f35394b);
        this.f35393a.c(obj);
    }

    @Override // kotlinx.coroutines.selects.f
    public final void d(N n6) {
        this.f35393a.d(n6);
    }

    @Override // kotlinx.coroutines.selects.f
    public final boolean e(Object obj, Object obj2) {
        boolean zE = this.f35393a.e(obj, obj2);
        if (zE) {
            d.f35395h.set(this.c, this.f35394b);
        }
        return zE;
    }

    @Override // kotlinx.coroutines.selects.f
    public final kotlin.coroutines.h getContext() {
        return this.f35393a.getContext();
    }
}
