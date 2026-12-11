package androidx.compose.ui.graphics.vector;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f11346b;

    public /* synthetic */ t(Iterator it, int i3) {
        this.f11345a = i3;
        this.f11346b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f11345a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f11346b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f11345a) {
            case 0:
                return (w) this.f11346b.next();
            case 1:
                return ((Map.Entry) this.f11346b.next()).getKey();
            default:
                return ((Map.Entry) this.f11346b.next()).getValue();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f11345a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public t(u uVar) {
        this.f11345a = 0;
        this.f11346b = uVar.f11348b.iterator();
    }
}
