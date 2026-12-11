package kotlin.reflect.jvm.internal.impl.protobuf;

import androidx.collection.C0365a;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class E extends AbstractMap {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f34491f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f34493b = Collections.EMPTY_LIST;
    public Map c = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile C0365a f34495e;

    public E(int i3) {
        this.f34492a = i3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    public final int a(Comparable comparable) {
        int i3;
        int i10;
        int i11;
        int iCompareTo;
        int size = this.f34493b.size();
        int i12 = size - 1;
        if (i12 < 0) {
            i3 = 0;
            while (i3 <= i12) {
                i11 = (i3 + i12) / 2;
                iCompareTo = comparable.compareTo(((I) this.f34493b.get(i11)).f34498a);
                if (iCompareTo < 0) {
                    i12 = i11 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i11;
                    }
                    i3 = i11 + 1;
                }
            }
            i10 = i3 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((I) this.f34493b.get(i12)).f34498a);
            if (iCompareTo2 > 0) {
                i10 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i12;
                }
                i3 = 0;
                while (i3 <= i12) {
                    i11 = (i3 + i12) / 2;
                    iCompareTo = comparable.compareTo(((I) this.f34493b.get(i11)).f34498a);
                    if (iCompareTo < 0) {
                        i12 = i11 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i11;
                        }
                        i3 = i11 + 1;
                    }
                }
                i10 = i3 + 1;
            }
        }
        return -i10;
    }

    public final void b() {
        if (this.f34494d) {
            throw new UnsupportedOperationException();
        }
    }

    public final Iterable c() {
        return this.c.isEmpty() ? H.f34497b : this.c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f34493b.isEmpty()) {
            this.f34493b.clear();
        }
        if (this.c.isEmpty()) {
            return;
        }
        this.c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.c.containsKey(comparable);
    }

    public final SortedMap d() {
        b();
        if (this.c.isEmpty() && !(this.c instanceof TreeMap)) {
            this.c = new TreeMap();
        }
        return (SortedMap) this.c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((I) this.f34493b.get(iA)).setValue(obj);
        }
        b();
        boolean zIsEmpty = this.f34493b.isEmpty();
        int i3 = this.f34492a;
        if (zIsEmpty && !(this.f34493b instanceof ArrayList)) {
            this.f34493b = new ArrayList(i3);
        }
        int i10 = -(iA + 1);
        if (i10 >= i3) {
            return d().put(comparable, obj);
        }
        if (this.f34493b.size() == i3) {
            I i11 = (I) this.f34493b.remove(i3 - 1);
            d().put(i11.f34498a, i11.f34499b);
        }
        this.f34493b.add(i10, new I(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f34495e == null) {
            this.f34495e = new C0365a(this, 1);
        }
        return this.f34495e;
    }

    public final Object f(int i3) {
        b();
        Object obj = ((I) this.f34493b.remove(i3)).f34499b;
        if (!this.c.isEmpty()) {
            Iterator it = d().entrySet().iterator();
            List list = this.f34493b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new I(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((I) this.f34493b.get(iA)).f34499b : this.c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return f(iA);
        }
        if (this.c.isEmpty()) {
            return null;
        }
        return this.c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.c.size() + this.f34493b.size();
    }
}
