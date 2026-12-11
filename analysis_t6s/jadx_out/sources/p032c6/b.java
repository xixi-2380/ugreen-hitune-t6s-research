package p032c6;

import Z5.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import w2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Map {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f14142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f14143b;

    public b() {
        c cVar = new c(12);
        this.f14142a = new HashMap();
        this.f14143b = cVar;
    }

    public final void a() {
        Iterator it = this.f14142a.entrySet().iterator();
        while (it.hasNext()) {
            if (((d) ((Map.Entry) it.next()).getValue()).get() == 0) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final j get(Object obj) {
        d dVar = (d) this.f14142a.get(obj);
        if (dVar != null) {
            return (j) dVar.get();
        }
        return null;
    }

    public final void c(String str, j jVar) {
        this.f14143b.getClass();
        this.f14142a.put(str, new d(jVar));
        a();
    }

    @Override // java.util.Map
    public final void clear() {
        this.f14142a.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f14142a.containsKey(obj) && get(obj) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Iterator it = this.f14142a.values().iterator();
        while (it.hasNext()) {
            j jVar = (j) ((d) it.next()).get();
            if ((obj instanceof j) && jVar != null && jVar.a() == ((j) obj).a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final Set entrySet() {
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : this.f14142a.entrySet()) {
            d dVar = (d) entry.getValue();
            if (dVar.get() != 0) {
                String str = (String) entry.getKey();
                j jVar = (j) dVar.get();
                this.f14143b.getClass();
                hashSet.add(new a(str, new d(jVar)));
            }
        }
        return hashSet;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        a();
        return this.f14142a.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f14142a.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        j jVar = (j) obj2;
        c((String) obj, jVar);
        return jVar;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            c((String) entry.getKey(), (j) entry.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final Object remove(Object obj) {
        d dVar = (d) this.f14142a.remove(obj);
        a();
        if (dVar != null) {
            return (j) dVar.get();
        }
        return null;
    }

    @Override // java.util.Map
    public final int size() {
        a();
        return this.f14142a.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final Collection values() {
        ArrayList arrayList = new ArrayList();
        for (d dVar : this.f14142a.values()) {
            if (dVar.get() != 0) {
                arrayList.add((j) dVar.get());
            }
        }
        return arrayList;
    }
}
