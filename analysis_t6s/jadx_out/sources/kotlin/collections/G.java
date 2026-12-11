package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class G extends AbstractC1936f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33831a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33832b;

    public G(List delegate) {
        kotlin.jvm.internal.h.g(delegate, "delegate");
        this.f33832b = delegate;
    }

    @Override // kotlin.collections.AbstractC1931a, java.util.Collection, java.util.Set
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f33831a) {
            case 1:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i3) {
        switch (this.f33831a) {
            case 0:
                return ((List) this.f33832b).get(s.q0(i3, this));
            default:
                String strGroup = ((kotlin.text.n) this.f33832b).f35027a.group(i3);
                return strGroup == null ? "" : strGroup;
        }
    }

    @Override // kotlin.collections.AbstractC1931a
    public final int getSize() {
        switch (this.f33831a) {
            case 0:
                return ((List) this.f33832b).size();
            default:
                return ((kotlin.text.n) this.f33832b).f35027a.groupCount() + 1;
        }
    }

    @Override // kotlin.collections.AbstractC1936f, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f33831a) {
            case 1:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // kotlin.collections.AbstractC1936f, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.f33831a) {
            case 0:
                return new androidx.compose.runtime.snapshots.B(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // kotlin.collections.AbstractC1936f, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f33831a) {
            case 1:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // kotlin.collections.AbstractC1936f, java.util.List
    public ListIterator listIterator() {
        switch (this.f33831a) {
            case 0:
                return new androidx.compose.runtime.snapshots.B(this, 0);
            default:
                return super.listIterator();
        }
    }

    @Override // kotlin.collections.AbstractC1936f, java.util.List
    public ListIterator listIterator(int i3) {
        switch (this.f33831a) {
            case 0:
                return new androidx.compose.runtime.snapshots.B(this, i3);
            default:
                return super.listIterator(i3);
        }
    }

    public G(kotlin.text.n nVar) {
        this.f33832b = nVar;
    }
}
