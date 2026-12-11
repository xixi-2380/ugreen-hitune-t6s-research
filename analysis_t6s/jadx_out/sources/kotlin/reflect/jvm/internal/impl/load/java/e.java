package kotlin.reflect.jvm.internal.impl.load.java;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f34168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f34169b;
    public static final Set c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f34170d;

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Object, java.util.Map] */
    static {
        kotlin.reflect.jvm.internal.impl.name.e eVar = p152lc.n.j;
        Pair pair = new Pair(eVar.b(kotlin.reflect.jvm.internal.impl.name.h.e("name")).g(), p152lc.o.f35751d);
        Pair pair2 = new Pair(eVar.b(kotlin.reflect.jvm.internal.impl.name.h.e("ordinal")).g(), kotlin.reflect.jvm.internal.impl.name.h.e("ordinal"));
        Pair pair3 = new Pair(p152lc.n.f35701C.c(kotlin.reflect.jvm.internal.impl.name.h.e(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE)), kotlin.reflect.jvm.internal.impl.name.h.e(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE));
        kotlin.reflect.jvm.internal.impl.name.c cVar = p152lc.n.f35705G;
        Map mapO = E.O(pair, pair2, pair3, new Pair(cVar.c(kotlin.reflect.jvm.internal.impl.name.h.e(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE)), kotlin.reflect.jvm.internal.impl.name.h.e(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE)), new Pair(p152lc.n.f35731e.b(kotlin.reflect.jvm.internal.impl.name.h.e("length")).g(), kotlin.reflect.jvm.internal.impl.name.h.e("length")), new Pair(cVar.c(kotlin.reflect.jvm.internal.impl.name.h.e("keys")), kotlin.reflect.jvm.internal.impl.name.h.e("keySet")), new Pair(cVar.c(kotlin.reflect.jvm.internal.impl.name.h.e("values")), kotlin.reflect.jvm.internal.impl.name.h.e("values")), new Pair(cVar.c(kotlin.reflect.jvm.internal.impl.name.h.e("entries")), kotlin.reflect.jvm.internal.impl.name.h.e("entrySet")));
        f34168a = mapO;
        Set<Map.Entry> setEntrySet = mapO.entrySet();
        ArrayList<Pair> arrayList = new ArrayList(kotlin.collections.u.h0(setEntrySet));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new Pair(((kotlin.reflect.jvm.internal.impl.name.c) entry.getKey()).f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair4 : arrayList) {
            kotlin.reflect.jvm.internal.impl.name.h hVar = (kotlin.reflect.jvm.internal.impl.name.h) pair4.getSecond();
            Object arrayList2 = linkedHashMap.get(hVar);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(hVar, arrayList2);
            }
            ((List) arrayList2).add((kotlin.reflect.jvm.internal.impl.name.h) pair4.getFirst());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(E.M(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), kotlin.collections.s.y0((Iterable) entry2.getValue()));
        }
        f34169b = linkedHashMap2;
        ?? r3 = f34168a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r3.entrySet()) {
            String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f33999a;
            kotlin.reflect.jvm.internal.impl.name.e eVarI = ((kotlin.reflect.jvm.internal.impl.name.c) entry3.getKey()).e().i();
            kotlin.jvm.internal.h.f(eVarI, "toUnsafe(...)");
            kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f(eVarI);
            kotlin.jvm.internal.h.d(bVarF);
            linkedHashSet.add(bVarF.a().c((kotlin.reflect.jvm.internal.impl.name.h) entry3.getValue()));
        }
        Set setKeySet = f34168a.keySet();
        c = setKeySet;
        Set set = setKeySet;
        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(set));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList3.add(((kotlin.reflect.jvm.internal.impl.name.c) it.next()).f());
        }
        f34170d = kotlin.collections.s.j1(arrayList3);
    }
}
