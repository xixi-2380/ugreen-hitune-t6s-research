package p189p;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f36944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36945b = true;
    public final /* synthetic */ f c;

    public d(f fVar) {
        this.c = fVar;
    }

    @Override // p189p.e
    public final void a(c cVar) {
        c cVar2 = this.f36944a;
        if (cVar == cVar2) {
            c cVar3 = cVar2.f36943d;
            this.f36944a = cVar3;
            this.f36945b = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f36945b) {
            return this.c.f36946a != null;
        }
        c cVar = this.f36944a;
        return (cVar == null || cVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f36945b) {
            this.f36945b = false;
            this.f36944a = this.c.f36946a;
        } else {
            c cVar = this.f36944a;
            this.f36944a = cVar != null ? cVar.c : null;
        }
        return this.f36944a;
    }
}
