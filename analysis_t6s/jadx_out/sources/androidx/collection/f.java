package androidx.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f extends D implements Map {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0365a f8046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0367c f8047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0369e f8048f;

    public f(f fVar) {
        super(0);
        g(fVar);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C0365a c0365a = this.f8046d;
        if (c0365a != null) {
            return c0365a;
        }
        C0365a c0365a2 = new C0365a(this, 0);
        this.f8046d = c0365a2;
        return c0365a2;
    }

    public final boolean k(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C0367c c0367c = this.f8047e;
        if (c0367c != null) {
            return c0367c;
        }
        C0367c c0367c2 = new C0367c(this);
        this.f8047e = c0367c2;
        return c0367c2;
    }

    public final boolean l(Collection collection) {
        int i3 = this.c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i3 != this.c;
    }

    public final boolean m(Collection collection) {
        int i3 = this.c;
        for (int i10 = i3 - 1; i10 >= 0; i10--) {
            if (!collection.contains(f(i10))) {
                h(i10);
            }
        }
        return i3 != this.c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C0369e c0369e = this.f8048f;
        if (c0369e != null) {
            return c0369e;
        }
        C0369e c0369e2 = new C0369e(this);
        this.f8048f = c0369e2;
        return c0369e2;
    }
}
