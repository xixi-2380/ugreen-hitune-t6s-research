package org.apache.commons.lang3;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f36429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f36430b;
    public static final Map c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f36431d;

    static {
        String.valueOf('.');
        String.valueOf('$');
        HashMap map = new HashMap();
        Class cls = Boolean.TYPE;
        map.put("boolean", cls);
        Class cls2 = Byte.TYPE;
        map.put("byte", cls2);
        Class cls3 = Character.TYPE;
        map.put("char", cls3);
        Class cls4 = Short.TYPE;
        map.put("short", cls4);
        Class cls5 = Integer.TYPE;
        map.put("int", cls5);
        Class cls6 = Long.TYPE;
        map.put("long", cls6);
        Class cls7 = Double.TYPE;
        map.put(TmpConstant.TYPE_VALUE_DOUBLE, cls7);
        Class cls8 = Float.TYPE;
        map.put("float", cls8);
        Class cls9 = Void.TYPE;
        map.put("void", cls9);
        HashMap map2 = new HashMap();
        f36429a = map2;
        map2.put(cls, Boolean.class);
        map2.put(cls2, Byte.class);
        map2.put(cls3, Character.class);
        map2.put(cls4, Short.class);
        map2.put(cls5, Integer.class);
        map2.put(cls6, Long.class);
        map2.put(cls7, Double.class);
        map2.put(cls8, Float.class);
        map2.put(cls9, cls9);
        f36430b = new HashMap();
        for (Map.Entry entry : map2.entrySet()) {
            Class cls10 = (Class) entry.getKey();
            Class cls11 = (Class) entry.getValue();
            if (!cls10.equals(cls11)) {
                f36430b.put(cls11, cls10);
            }
        }
        HashMap mapR = androidx.media3.common.d.r("int", "I", "boolean", "Z");
        mapR.put("float", "F");
        mapR.put("long", "J");
        mapR.put("short", "S");
        mapR.put("byte", "B");
        mapR.put(TmpConstant.TYPE_VALUE_DOUBLE, "D");
        mapR.put("char", "C");
        HashMap map3 = new HashMap();
        for (Map.Entry entry2 : mapR.entrySet()) {
            map3.put(entry2.getValue(), entry2.getKey());
        }
        c = Collections.unmodifiableMap(mapR);
        f36431d = Collections.unmodifiableMap(map3);
    }

    public static void a(Class cls, LinkedHashSet linkedHashSet) {
        while (cls != null) {
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (linkedHashSet.add(cls2)) {
                    a(cls2, linkedHashSet);
                }
            }
            cls = cls.getSuperclass();
        }
    }
}
