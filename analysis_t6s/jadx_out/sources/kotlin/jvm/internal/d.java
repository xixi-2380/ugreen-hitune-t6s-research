package kotlin.jvm.internal;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.t;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.InterfaceC1944d;
import p051dc.p;
import p051dc.q;
import p051dc.r;
import p051dc.s;
import p051dc.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements InterfaceC1944d, c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f33892b;
    public static final HashMap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f33893d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f33894a;

    static {
        List listB0 = t.b0(p051dc.a.class, Function1.class, Function2.class, p051dc.o.class, p.class, q.class, r.class, s.class, p051dc.t.class, u.class, p051dc.b.class, p051dc.c.class, p051dc.d.class, p051dc.e.class, p051dc.f.class, p051dc.g.class, p051dc.h.class, p051dc.i.class, p051dc.j.class, p051dc.k.class, p051dc.l.class, p051dc.m.class, p051dc.n.class);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(listB0));
        int i3 = 0;
        for (Object obj : listB0) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                t.g0();
                throw null;
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i3)));
            i3 = i10;
        }
        f33892b = E.S(arrayList);
        HashMap mapR = androidx.media3.common.d.r("boolean", "kotlin.Boolean", "char", "kotlin.Char");
        mapR.put("byte", "kotlin.Byte");
        mapR.put("short", "kotlin.Short");
        mapR.put("int", "kotlin.Int");
        mapR.put("float", "kotlin.Float");
        mapR.put("long", "kotlin.Long");
        mapR.put(TmpConstant.TYPE_VALUE_DOUBLE, "kotlin.Double");
        HashMap map = new HashMap();
        map.put("java.lang.Boolean", "kotlin.Boolean");
        map.put("java.lang.Character", "kotlin.Char");
        map.put("java.lang.Byte", "kotlin.Byte");
        map.put("java.lang.Short", "kotlin.Short");
        map.put("java.lang.Integer", "kotlin.Int");
        map.put("java.lang.Float", "kotlin.Float");
        map.put("java.lang.Long", "kotlin.Long");
        map.put("java.lang.Double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Object", "kotlin.Any");
        map2.put("java.lang.String", "kotlin.String");
        map2.put("java.lang.CharSequence", "kotlin.CharSequence");
        map2.put("java.lang.Throwable", "kotlin.Throwable");
        map2.put("java.lang.Cloneable", "kotlin.Cloneable");
        map2.put("java.lang.Number", "kotlin.Number");
        map2.put("java.lang.Comparable", "kotlin.Comparable");
        map2.put("java.lang.Enum", "kotlin.Enum");
        map2.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map2.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map2.put("java.util.Iterator", "kotlin.collections.Iterator");
        map2.put("java.util.Collection", "kotlin.collections.Collection");
        map2.put("java.util.List", "kotlin.collections.List");
        map2.put("java.util.Set", "kotlin.collections.Set");
        map2.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map2.put("java.util.Map", "kotlin.collections.Map");
        map2.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map2.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map2.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map2.putAll(mapR);
        map2.putAll(map);
        Collection<String> collectionValues = mapR.values();
        h.f(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb2 = new StringBuilder("kotlin.jvm.internal.");
            h.d(str);
            sb2.append(kotlin.text.q.e1('.', str, str));
            sb2.append("CompanionObject");
            Pair pair = new Pair(sb2.toString(), str.concat(".Companion"));
            map2.put(pair.getFirst(), pair.getSecond());
        }
        for (Map.Entry entry : f33892b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map2.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        c = map2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(E.M(map2.size()));
        for (Map.Entry entry2 : map2.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            h.d(str2);
            linkedHashMap.put(key, kotlin.text.q.e1('.', str2, str2));
        }
        f33893d = linkedHashMap;
    }

    public d(Class jClass) {
        h.g(jClass, "jClass");
        this.f33894a = jClass;
    }

    public static void b() {
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // kotlin.jvm.internal.c
    public final Class a() {
        return this.f33894a;
    }

    @Override // kotlin.reflect.InterfaceC1944d
    public final boolean e() {
        b();
        throw null;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && ve.a.D(this).equals(ve.a.D((InterfaceC1944d) obj));
    }

    @Override // kotlin.reflect.InterfaceC1942b
    public final List getAnnotations() {
        throw null;
    }

    public final int hashCode() {
        return ve.a.D(this).hashCode();
    }

    @Override // kotlin.reflect.InterfaceC1944d
    public final boolean isAbstract() {
        b();
        throw null;
    }

    @Override // kotlin.reflect.InterfaceC1944d
    public final boolean q() {
        b();
        throw null;
    }

    @Override // kotlin.reflect.InterfaceC1944d
    public final List r() {
        b();
        throw null;
    }

    @Override // kotlin.reflect.InterfaceC1944d
    public final Object s() {
        b();
        throw null;
    }

    @Override // kotlin.reflect.InterfaceC1944d
    public final boolean t() {
        b();
        throw null;
    }

    public final String toString() {
        return this.f33894a + " (Kotlin reflection is not available)";
    }

    @Override // kotlin.reflect.InterfaceC1944d
    public final boolean u(Object obj) {
        Class jClass = this.f33894a;
        h.g(jClass, "jClass");
        Map map = f33892b;
        h.e(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(jClass);
        if (num != null) {
            return n.f(num.intValue(), obj);
        }
        if (jClass.isPrimitive()) {
            jClass = ve.a.D(ve.a.F(jClass));
        }
        return jClass.isInstance(obj);
    }

    @Override // kotlin.reflect.InterfaceC1944d
    public final String v() {
        String str;
        Class jClass = this.f33894a;
        h.g(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
            return null;
        }
        boolean zIsArray = jClass.isArray();
        HashMap map = c;
        if (!zIsArray) {
            String str2 = (String) map.get(jClass.getName());
            return str2 == null ? jClass.getCanonicalName() : str2;
        }
        Class<?> componentType = jClass.getComponentType();
        if (componentType.isPrimitive() && (str = (String) map.get(componentType.getName())) != null) {
            strConcat = str.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    @Override // kotlin.reflect.InterfaceC1944d
    public final String w() {
        String str;
        Class jClass = this.f33894a;
        h.g(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass()) {
            return null;
        }
        if (!jClass.isLocalClass()) {
            boolean zIsArray = jClass.isArray();
            LinkedHashMap linkedHashMap = f33893d;
            if (!zIsArray) {
                String str2 = (String) linkedHashMap.get(jClass.getName());
                return str2 == null ? jClass.getSimpleName() : str2;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = jClass.getSimpleName();
        Method enclosingMethod = jClass.getEnclosingMethod();
        if (enclosingMethod != null) {
            return kotlin.text.q.d1(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return kotlin.text.q.c1(simpleName);
        }
        return kotlin.text.q.d1(simpleName, enclosingConstructor.getName() + '$');
    }
}
