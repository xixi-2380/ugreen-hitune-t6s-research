package p189p;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f36939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f36940b;
    public final /* synthetic */ int c;

    public b(c cVar, c cVar2, int i3) {
        this.c = i3;
        this.f36939a = cVar2;
        this.f36940b = cVar;
    }

    @Override // p189p.e
    public final void a(c cVar) {
        c cVar2;
        c cVarB = null;
        if (this.f36939a == cVar && cVar == this.f36940b) {
            this.f36940b = null;
            this.f36939a = null;
        }
        c cVar3 = this.f36939a;
        if (cVar3 == cVar) {
            switch (this.c) {
                case 0:
                    cVar2 = cVar3.f36943d;
                    break;
                default:
                    cVar2 = cVar3.c;
                    break;
            }
            this.f36939a = cVar2;
        }
        c cVar4 = this.f36940b;
        if (cVar4 == cVar) {
            c cVar5 = this.f36939a;
            if (cVar4 != cVar5 && cVar5 != null) {
                cVarB = b(cVar4);
            }
            this.f36940b = cVarB;
        }
    }

    public final c b(c cVar) {
        switch (this.c) {
            case 0:
                return cVar.c;
            default:
                return cVar.f36943d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f36940b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar = this.f36940b;
        c cVar2 = this.f36939a;
        this.f36940b = (cVar == cVar2 || cVar2 == null) ? null : b(cVar);
        return cVar;
    }
}
