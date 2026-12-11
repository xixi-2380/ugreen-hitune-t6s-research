package p307zc;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f39636a;

    public m(LinkedHashMap linkedHashMap) {
        this.f39636a = linkedHashMap;
    }

    public final m a() {
        LinkedHashMap linkedHashMap = this.f39636a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(E.M(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            d dVar = (d) entry.getValue();
            linkedHashMap2.put(key, new d(dVar.f39614a, dVar.f39615b, dVar.c, true));
        }
        return new m(linkedHashMap2);
    }
}
