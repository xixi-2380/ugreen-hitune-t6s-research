package kotlin.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class E extends p195p6.a {
    public static Map J() {
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        kotlin.jvm.internal.h.e(emptyMap, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return emptyMap;
    }

    public static Object K(Object obj, Map map) {
        kotlin.jvm.internal.h.g(map, "<this>");
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static HashMap L(Pair... pairArr) {
        HashMap map = new HashMap(M(pairArr.length));
        R(map, pairArr);
        return map;
    }

    public static int M(int i3) {
        if (i3 < 0) {
            return i3;
        }
        if (i3 < 3) {
            return i3 + 1;
        }
        if (i3 < 1073741824) {
            return (int) ((i3 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map N(Pair pair) {
        kotlin.jvm.internal.h.g(pair, "pair");
        Map mapSingletonMap = Collections.singletonMap(pair.getFirst(), pair.getSecond());
        kotlin.jvm.internal.h.f(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    public static Map O(Pair... pairArr) {
        if (pairArr.length <= 0) {
            return J();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(M(pairArr.length));
        R(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static LinkedHashMap P(Pair... pairArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(M(pairArr.length));
        R(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static LinkedHashMap Q(Map map, Map map2) {
        kotlin.jvm.internal.h.g(map, "<this>");
        kotlin.jvm.internal.h.g(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static final void R(HashMap map, Pair[] pairArr) {
        for (Pair pair : pairArr) {
            map.put(pair.component1(), pair.component2());
        }
    }

    public static Map S(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return J();
        }
        if (size == 1) {
            return N((Pair) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(M(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            linkedHashMap.put(pair.component1(), pair.component2());
        }
        return linkedHashMap;
    }

    public static Map T(Map map) {
        kotlin.jvm.internal.h.g(map, "<this>");
        int size = map.size();
        if (size == 0) {
            return J();
        }
        if (size != 1) {
            return U(map);
        }
        kotlin.jvm.internal.h.g(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        kotlin.jvm.internal.h.f(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }

    public static LinkedHashMap U(Map map) {
        kotlin.jvm.internal.h.g(map, "<this>");
        return new LinkedHashMap(map);
    }
}
