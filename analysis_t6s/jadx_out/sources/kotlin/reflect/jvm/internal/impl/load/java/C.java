package kotlin.reflect.jvm.internal.impl.load.java;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.J;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f34141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f34142b;
    public static final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f34143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set f34144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f34145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final B f34146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f34147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final LinkedHashMap f34148i;
    public static final HashSet j;
    public static final LinkedHashMap k;

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.lang.Object, java.util.Map] */
    static {
        Set<String> setU0 = kotlin.collections.p.U0(new String[]{"containsAll", "removeAll", "retainAll"});
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(setU0));
        for (String str : setU0) {
            String desc = JvmPrimitiveType.BOOLEAN.getDesc();
            kotlin.jvm.internal.h.f(desc, "getDesc(...)");
            arrayList.add(k.a("java/util/Collection", str, "Ljava/util/Collection;", desc));
        }
        f34141a = arrayList;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((B) it.next()).f34140e);
        }
        f34142b = arrayList2;
        ArrayList arrayList3 = f34141a;
        ArrayList arrayList4 = new ArrayList(kotlin.collections.u.h0(arrayList3));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((B) it2.next()).f34138b.b());
        }
        String strConcat = "java/util/".concat("Collection");
        JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.BOOLEAN;
        String desc2 = jvmPrimitiveType.getDesc();
        kotlin.jvm.internal.h.f(desc2, "getDesc(...)");
        B bA = k.a(strConcat, "contains", "Ljava/lang/Object;", desc2);
        SpecialGenericSignatures$TypeSafeBarrierDescription specialGenericSignatures$TypeSafeBarrierDescription = SpecialGenericSignatures$TypeSafeBarrierDescription.FALSE;
        Pair pair = new Pair(bA, specialGenericSignatures$TypeSafeBarrierDescription);
        String strConcat2 = "java/util/".concat("Collection");
        String desc3 = jvmPrimitiveType.getDesc();
        kotlin.jvm.internal.h.f(desc3, "getDesc(...)");
        Pair pair2 = new Pair(k.a(strConcat2, "remove", "Ljava/lang/Object;", desc3), specialGenericSignatures$TypeSafeBarrierDescription);
        String strConcat3 = "java/util/".concat("Map");
        String desc4 = jvmPrimitiveType.getDesc();
        kotlin.jvm.internal.h.f(desc4, "getDesc(...)");
        Pair pair3 = new Pair(k.a(strConcat3, "containsKey", "Ljava/lang/Object;", desc4), specialGenericSignatures$TypeSafeBarrierDescription);
        String strConcat4 = "java/util/".concat("Map");
        String desc5 = jvmPrimitiveType.getDesc();
        kotlin.jvm.internal.h.f(desc5, "getDesc(...)");
        Pair pair4 = new Pair(k.a(strConcat4, "containsValue", "Ljava/lang/Object;", desc5), specialGenericSignatures$TypeSafeBarrierDescription);
        String strConcat5 = "java/util/".concat("Map");
        String desc6 = jvmPrimitiveType.getDesc();
        kotlin.jvm.internal.h.f(desc6, "getDesc(...)");
        Pair pair5 = new Pair(k.a(strConcat5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", desc6), specialGenericSignatures$TypeSafeBarrierDescription);
        Pair pair6 = new Pair(k.a("java/util/".concat("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), SpecialGenericSignatures$TypeSafeBarrierDescription.MAP_GET_OR_DEFAULT);
        B bA2 = k.a("java/util/".concat("Map"), TmpConstant.PROPERTY_IDENTIFIER_GET, "Ljava/lang/Object;", "Ljava/lang/Object;");
        SpecialGenericSignatures$TypeSafeBarrierDescription specialGenericSignatures$TypeSafeBarrierDescription2 = SpecialGenericSignatures$TypeSafeBarrierDescription.NULL;
        Pair pair7 = new Pair(bA2, specialGenericSignatures$TypeSafeBarrierDescription2);
        Pair pair8 = new Pair(k.a("java/util/".concat("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), specialGenericSignatures$TypeSafeBarrierDescription2);
        String strConcat6 = "java/util/".concat("List");
        JvmPrimitiveType jvmPrimitiveType2 = JvmPrimitiveType.INT;
        String desc7 = jvmPrimitiveType2.getDesc();
        kotlin.jvm.internal.h.f(desc7, "getDesc(...)");
        B bA3 = k.a(strConcat6, "indexOf", "Ljava/lang/Object;", desc7);
        SpecialGenericSignatures$TypeSafeBarrierDescription specialGenericSignatures$TypeSafeBarrierDescription3 = SpecialGenericSignatures$TypeSafeBarrierDescription.INDEX;
        Pair pair9 = new Pair(bA3, specialGenericSignatures$TypeSafeBarrierDescription3);
        String strConcat7 = "java/util/".concat("List");
        String desc8 = jvmPrimitiveType2.getDesc();
        kotlin.jvm.internal.h.f(desc8, "getDesc(...)");
        Map mapO = E.O(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(k.a(strConcat7, "lastIndexOf", "Ljava/lang/Object;", desc8), specialGenericSignatures$TypeSafeBarrierDescription3));
        c = mapO;
        LinkedHashMap linkedHashMap = new LinkedHashMap(E.M(mapO.size()));
        for (Map.Entry entry : mapO.entrySet()) {
            linkedHashMap.put(((B) entry.getKey()).f34140e, entry.getValue());
        }
        f34143d = linkedHashMap;
        LinkedHashSet linkedHashSetV = J.V(c.keySet(), f34141a);
        ArrayList arrayList5 = new ArrayList(kotlin.collections.u.h0(linkedHashSetV));
        Iterator it3 = linkedHashSetV.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((B) it3.next()).f34138b);
        }
        f34144e = kotlin.collections.s.j1(arrayList5);
        ArrayList arrayList6 = new ArrayList(kotlin.collections.u.h0(linkedHashSetV));
        Iterator it4 = linkedHashSetV.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((B) it4.next()).f34140e);
        }
        f34145f = kotlin.collections.s.j1(arrayList6);
        JvmPrimitiveType jvmPrimitiveType3 = JvmPrimitiveType.INT;
        String desc9 = jvmPrimitiveType3.getDesc();
        kotlin.jvm.internal.h.f(desc9, "getDesc(...)");
        B bA4 = k.a("java/util/List", "removeAt", desc9, "Ljava/lang/Object;");
        f34146g = bA4;
        String strConcat8 = "java/lang/".concat("Number");
        String desc10 = JvmPrimitiveType.BYTE.getDesc();
        kotlin.jvm.internal.h.f(desc10, "getDesc(...)");
        Pair pair10 = new Pair(k.a(strConcat8, "toByte", "", desc10), kotlin.reflect.jvm.internal.impl.name.h.e("byteValue"));
        String strConcat9 = "java/lang/".concat("Number");
        String desc11 = JvmPrimitiveType.SHORT.getDesc();
        kotlin.jvm.internal.h.f(desc11, "getDesc(...)");
        Pair pair11 = new Pair(k.a(strConcat9, "toShort", "", desc11), kotlin.reflect.jvm.internal.impl.name.h.e("shortValue"));
        String strConcat10 = "java/lang/".concat("Number");
        String desc12 = jvmPrimitiveType3.getDesc();
        kotlin.jvm.internal.h.f(desc12, "getDesc(...)");
        Pair pair12 = new Pair(k.a(strConcat10, "toInt", "", desc12), kotlin.reflect.jvm.internal.impl.name.h.e("intValue"));
        String strConcat11 = "java/lang/".concat("Number");
        String desc13 = JvmPrimitiveType.LONG.getDesc();
        kotlin.jvm.internal.h.f(desc13, "getDesc(...)");
        Pair pair13 = new Pair(k.a(strConcat11, "toLong", "", desc13), kotlin.reflect.jvm.internal.impl.name.h.e("longValue"));
        String strConcat12 = "java/lang/".concat("Number");
        String desc14 = JvmPrimitiveType.FLOAT.getDesc();
        kotlin.jvm.internal.h.f(desc14, "getDesc(...)");
        Pair pair14 = new Pair(k.a(strConcat12, "toFloat", "", desc14), kotlin.reflect.jvm.internal.impl.name.h.e("floatValue"));
        String strConcat13 = "java/lang/".concat("Number");
        String desc15 = JvmPrimitiveType.DOUBLE.getDesc();
        kotlin.jvm.internal.h.f(desc15, "getDesc(...)");
        Pair pair15 = new Pair(k.a(strConcat13, "toDouble", "", desc15), kotlin.reflect.jvm.internal.impl.name.h.e("doubleValue"));
        Pair pair16 = new Pair(bA4, kotlin.reflect.jvm.internal.impl.name.h.e("remove"));
        String strConcat14 = "java/lang/".concat("CharSequence");
        String desc16 = jvmPrimitiveType3.getDesc();
        kotlin.jvm.internal.h.f(desc16, "getDesc(...)");
        String desc17 = JvmPrimitiveType.CHAR.getDesc();
        kotlin.jvm.internal.h.f(desc17, "getDesc(...)");
        Map mapO2 = E.O(pair10, pair11, pair12, pair13, pair14, pair15, pair16, new Pair(k.a(strConcat14, TmpConstant.PROPERTY_IDENTIFIER_GET, desc16, desc17), kotlin.reflect.jvm.internal.impl.name.h.e("charAt")));
        f34147h = mapO2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(E.M(mapO2.size()));
        for (Map.Entry entry2 : mapO2.entrySet()) {
            linkedHashMap2.put(((B) entry2.getKey()).f34140e, entry2.getValue());
        }
        f34148i = linkedHashMap2;
        ?? r3 = f34147h;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r3.entrySet()) {
            B b10 = (B) entry3.getKey();
            kotlin.reflect.jvm.internal.impl.name.h name = (kotlin.reflect.jvm.internal.impl.name.h) entry3.getValue();
            String classInternalName = b10.f34137a;
            String str2 = b10.c;
            String str3 = b10.f34139d;
            kotlin.jvm.internal.h.g(classInternalName, "classInternalName");
            kotlin.jvm.internal.h.g(name, "name");
            String jvmDescriptor = name + '(' + str2 + ')' + str3;
            kotlin.jvm.internal.h.g(jvmDescriptor, "jvmDescriptor");
            linkedHashSet.add(classInternalName + '.' + jvmDescriptor);
        }
        Set setKeySet = f34147h.keySet();
        HashSet hashSet = new HashSet();
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            hashSet.add(((B) it5.next()).f34138b);
        }
        j = hashSet;
        Set<Map.Entry> setEntrySet = f34147h.entrySet();
        ArrayList<Pair> arrayList7 = new ArrayList(kotlin.collections.u.h0(setEntrySet));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList7.add(new Pair(((B) entry4.getKey()).f34138b, entry4.getValue()));
        }
        int iM = E.M(kotlin.collections.u.h0(arrayList7));
        if (iM < 16) {
            iM = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iM);
        for (Pair pair17 : arrayList7) {
            linkedHashMap3.put((kotlin.reflect.jvm.internal.impl.name.h) pair17.getSecond(), (kotlin.reflect.jvm.internal.impl.name.h) pair17.getFirst());
        }
        k = linkedHashMap3;
    }
}
