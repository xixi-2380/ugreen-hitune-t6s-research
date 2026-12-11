package p071f2;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f30301a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f30302b;
    public long c;

    public j(long j) {
        this.f30302b = j;
    }

    public final synchronized Object a(Object obj) {
        i iVar;
        iVar = (i) this.f30301a.get(obj);
        return iVar != null ? iVar.f30299a : null;
    }

    public int b(Object obj) {
        return 1;
    }

    public final synchronized Object d(Object obj, Object obj2) {
        int iB = b(obj2);
        long j = iB;
        if (j >= this.f30302b) {
            c(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.c += j;
        }
        i iVar = (i) this.f30301a.put(obj, obj2 == null ? null : new i(obj2, iB));
        if (iVar != null) {
            this.c -= (long) iVar.f30300b;
            if (!iVar.f30299a.equals(obj2)) {
                c(obj, iVar.f30299a);
            }
        }
        e(this.f30302b);
        return iVar != null ? iVar.f30299a : null;
    }

    public final synchronized void e(long j) {
        while (this.c > j) {
            Iterator it = this.f30301a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            i iVar = (i) entry.getValue();
            this.c -= (long) iVar.f30300b;
            Object key = entry.getKey();
            it.remove();
            c(key, iVar.f30299a);
        }
    }

    public void c(Object obj, Object obj2) {
    }
}
