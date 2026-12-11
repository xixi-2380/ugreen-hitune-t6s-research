package A;

import androidx.core.view.C0896t;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f25b;

    public h(Object[] array) {
        kotlin.jvm.internal.h.g(array, "array");
        this.f25b = kotlin.jvm.internal.h.k(array);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f24a) {
            case 0:
                return ((f) this.f25b).c;
            default:
                return ((C0896t) this.f25b).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f24a) {
            case 0:
                return (Map.Entry) ((f) this.f25b).next();
            default:
                return ((C0896t) this.f25b).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f24a) {
            case 0:
                ((f) this.f25b).remove();
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public h(e eVar) {
        p[] pVarArr = new p[8];
        for (int i3 = 0; i3 < 8; i3++) {
            pVarArr[i3] = new r(this);
        }
        this.f25b = new f(eVar, pVarArr);
    }
}
