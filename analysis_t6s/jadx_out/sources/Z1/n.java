package Z1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f6467a;

    public n(p pVar) {
        this.f6467a = pVar;
    }

    @Override // Z1.a
    public final void a(boolean z10) {
        ArrayList arrayList;
        p071f2.n.a();
        synchronized (this.f6467a) {
            arrayList = new ArrayList((HashSet) this.f6467a.f6473d);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(z10);
        }
    }
}
