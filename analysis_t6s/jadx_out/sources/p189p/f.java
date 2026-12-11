package p189p;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f36946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f36947b;
    public final WeakHashMap c = new WeakHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36948d = 0;

    public c a(Object obj) {
        c cVar = this.f36946a;
        while (cVar != null && !cVar.f36941a.equals(obj)) {
            cVar = cVar.c;
        }
        return cVar;
    }

    public Object b(Object obj, Object obj2) {
        c cVarA = a(obj);
        if (cVarA != null) {
            return cVarA.f36942b;
        }
        c cVar = new c(obj, obj2);
        this.f36948d++;
        c cVar2 = this.f36947b;
        if (cVar2 == null) {
            this.f36946a = cVar;
            this.f36947b = cVar;
            return null;
        }
        cVar2.c = cVar;
        cVar.f36943d = cVar2;
        this.f36947b = cVar;
        return null;
    }

    public Object d(Object obj) {
        c cVarA = a(obj);
        if (cVarA == null) {
            return null;
        }
        this.f36948d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(cVarA);
            }
        }
        c cVar = cVarA.f36943d;
        if (cVar != null) {
            cVar.c = cVarA.c;
        } else {
            this.f36946a = cVarA.c;
        }
        c cVar2 = cVarA.c;
        if (cVar2 != null) {
            cVar2.f36943d = cVar;
        } else {
            this.f36947b = cVar;
        }
        cVarA.c = null;
        cVarA.f36943d = null;
        return cVarA.f36942b;
    }

    public final boolean equals(Object obj) {
        b bVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f36948d != fVar.f36948d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = fVar.iterator();
        while (true) {
            bVar = (b) it;
            if (!bVar.hasNext()) {
                break;
            }
            b bVar2 = (b) it2;
            if (!bVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) bVar.next();
            Object next = bVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (bVar.hasNext() || ((b) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) bVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        b bVar = new b(this.f36946a, this.f36947b, 0);
        this.c.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                sb2.append("]");
                return sb2.toString();
            }
            sb2.append(((Map.Entry) bVar.next()).toString());
            if (bVar.hasNext()) {
                sb2.append(", ");
            }
        }
    }
}
