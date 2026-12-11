package coil.request;

import androidx.appcompat.widget.d1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Iterable, p065ec.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f14426b = new n(E.J());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f14427a;

    public n(Map map) {
        this.f14427a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            return kotlin.jvm.internal.h.b(this.f14427a, ((n) obj).f14427a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f14427a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Map map = this.f14427a;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (entry.getValue() != null) {
                throw new ClassCastException();
            }
            arrayList.add(new Pair(str, null));
        }
        return arrayList.iterator();
    }

    public final String toString() {
        return d1.t(new StringBuilder("Parameters(entries="), this.f14427a, ')');
    }
}
