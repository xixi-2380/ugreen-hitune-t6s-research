package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f34172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f34173b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f34172a = linkedHashMap;
        b(kotlin.reflect.jvm.internal.impl.name.k.w, a("java.util.ArrayList", "java.util.LinkedList"));
        b(kotlin.reflect.jvm.internal.impl.name.k.x, a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        b(kotlin.reflect.jvm.internal.impl.name.k.f34481y, a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c("java.util.function.Function");
        kotlin.reflect.jvm.internal.impl.name.c cVarE = cVar.e();
        kotlin.reflect.jvm.internal.impl.name.h hVarF = cVar.f();
        kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
        b(new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF), a("java.util.function.UnaryOperator"));
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = new kotlin.reflect.jvm.internal.impl.name.c("java.util.function.BiFunction");
        kotlin.reflect.jvm.internal.impl.name.c cVarE2 = cVar2.e();
        kotlin.reflect.jvm.internal.impl.name.h hVarF2 = cVar2.f();
        kotlin.jvm.internal.h.f(hVarF2, "shortName(...)");
        b(new kotlin.reflect.jvm.internal.impl.name.b(cVarE2, hVarF2), a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(((kotlin.reflect.jvm.internal.impl.name.b) entry.getKey()).a(), ((kotlin.reflect.jvm.internal.impl.name.b) entry.getValue()).a()));
        }
        f34173b = E.S(arrayList);
    }

    public static ArrayList a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c(str);
            kotlin.reflect.jvm.internal.impl.name.c cVarE = cVar.e();
            kotlin.reflect.jvm.internal.impl.name.h hVarF = cVar.f();
            kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
            arrayList.add(new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF));
        }
        return arrayList;
    }

    public static void b(kotlin.reflect.jvm.internal.impl.name.b bVar, ArrayList arrayList) {
        for (Object obj : arrayList) {
            f34172a.put(obj, bVar);
        }
    }
}
