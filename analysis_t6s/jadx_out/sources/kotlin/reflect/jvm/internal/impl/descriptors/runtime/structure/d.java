package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f34101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f34102b;
    public static final Map c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f34103d;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        int i3 = 0;
        List<InterfaceC1944d> listB0 = kotlin.collections.t.b0(lVar.b(Boolean.TYPE), lVar.b(Byte.TYPE), lVar.b(Character.TYPE), lVar.b(Double.TYPE), lVar.b(Float.TYPE), lVar.b(Integer.TYPE), lVar.b(Long.TYPE), lVar.b(Short.TYPE));
        f34101a = listB0;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(listB0));
        for (InterfaceC1944d interfaceC1944d : listB0) {
            arrayList.add(new Pair(ve.a.D(interfaceC1944d), ve.a.E(interfaceC1944d)));
        }
        f34102b = E.S(arrayList);
        List<InterfaceC1944d> list = f34101a;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(list));
        for (InterfaceC1944d interfaceC1944d2 : list) {
            arrayList2.add(new Pair(ve.a.E(interfaceC1944d2), ve.a.D(interfaceC1944d2)));
        }
        c = E.S(arrayList2);
        List listB1 = kotlin.collections.t.b0(p051dc.a.class, Function1.class, Function2.class, p051dc.o.class, p051dc.p.class, p051dc.q.class, p051dc.r.class, p051dc.s.class, p051dc.t.class, p051dc.u.class, p051dc.b.class, p051dc.c.class, p051dc.d.class, p051dc.e.class, p051dc.f.class, p051dc.g.class, p051dc.h.class, p051dc.i.class, p051dc.j.class, p051dc.k.class, p051dc.l.class, p051dc.m.class, p051dc.n.class);
        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(listB1));
        for (Object obj : listB1) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            arrayList3.add(new Pair((Class) obj, Integer.valueOf(i3)));
            i3 = i10;
        }
        f34103d = E.S(arrayList3);
    }

    public static final kotlin.reflect.jvm.internal.impl.name.b a(Class cls) {
        kotlin.jvm.internal.h.g(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.o.k(cls, "Can't compute ClassId for primitive type: "));
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.o.k(cls, "Can't compute ClassId for array type: "));
        }
        if (cls.getEnclosingMethod() != null || cls.getEnclosingConstructor() != null || cls.getSimpleName().length() == 0) {
            kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c(cls.getName());
            return new kotlin.reflect.jvm.internal.impl.name.b(cVar.e(), kotlin.reflect.jvm.internal.impl.name.c.j(cVar.f()), true);
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return a(declaringClass).d(kotlin.reflect.jvm.internal.impl.name.h.e(cls.getSimpleName()));
        }
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = new kotlin.reflect.jvm.internal.impl.name.c(cls.getName());
        kotlin.reflect.jvm.internal.impl.name.c cVarE = cVar2.e();
        kotlin.reflect.jvm.internal.impl.name.h hVarF = cVar2.f();
        kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
        return new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String b(Class cls) {
        kotlin.jvm.internal.h.g(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                return kotlin.text.x.r0('.', cls.getName(), '/');
            }
            return "L" + kotlin.text.x.r0('.', cls.getName(), '/') + ';';
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals(TmpConstant.TYPE_VALUE_DOUBLE)) {
                    return "D";
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    return "S";
                }
                break;
        }
        throw new IllegalArgumentException(androidx.compose.foundation.text.o.k(cls, "Unsupported primitive type: "));
    }

    public static final List c(Type type) {
        kotlin.jvm.internal.h.g(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return EmptyList.INSTANCE;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return kotlin.sequences.m.d0(kotlin.sequences.m.W(kotlin.sequences.m.Z(c.f34097b, type), c.c));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        kotlin.jvm.internal.h.f(actualTypeArguments, "getActualTypeArguments(...)");
        return kotlin.collections.p.Q0(actualTypeArguments);
    }

    public static final ClassLoader d(Class cls) {
        kotlin.jvm.internal.h.g(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        kotlin.jvm.internal.h.f(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }
}
