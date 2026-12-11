package androidx.core.view;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class L implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f12712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f12713b = new ArrayList();
    public Iterator c;

    public L(C0896t c0896t, Function1 function1) {
        this.f12712a = function1;
        this.c = c0896t;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next = this.c.next();
        Iterator it = (Iterator) this.f12712a.invoke(next);
        ArrayList arrayList = this.f12713b;
        if (it != null && it.hasNext()) {
            arrayList.add(this.c);
            this.c = it;
            return next;
        }
        while (!this.c.hasNext() && !arrayList.isEmpty()) {
            this.c = (Iterator) kotlin.collections.s.K0(arrayList);
            kotlin.collections.y.p0(arrayList);
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
