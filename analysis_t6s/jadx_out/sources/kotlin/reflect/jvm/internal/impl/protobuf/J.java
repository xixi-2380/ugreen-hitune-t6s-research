package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class J implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34500a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34501b;
    public Iterator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E f34502d;

    public J(E e10) {
        this.f34502d = e10;
    }

    public final Iterator a() {
        if (this.c == null) {
            this.c = this.f34502d.c.entrySet().iterator();
        }
        return this.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f34500a + 1 < this.f34502d.f34493b.size() || a().hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.f34501b = true;
        int i3 = this.f34500a + 1;
        this.f34500a = i3;
        E e10 = this.f34502d;
        return i3 < e10.f34493b.size() ? (Map.Entry) e10.f34493b.get(this.f34500a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f34501b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f34501b = false;
        int i3 = E.f34491f;
        E e10 = this.f34502d;
        e10.b();
        if (this.f34500a >= e10.f34493b.size()) {
            a().remove();
            return;
        }
        int i10 = this.f34500a;
        this.f34500a = i10 - 1;
        e10.f(i10);
    }
}
