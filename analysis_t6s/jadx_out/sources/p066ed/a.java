package p066ed;

import androidx.media3.common.d;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.apache.commons.lang3.ObjectUtils$Null;
import org.apache.commons.lang3.b;
import org.apache.commons.lang3.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    static {
        ObjectUtils$Null objectUtils$Null = f.f36433a;
    }

    public static Type a(Class cls, Class cls2) {
        Class clsE;
        if (cls2.isInterface()) {
            Type type = null;
            for (Type type2 : cls.getGenericInterfaces()) {
                if (type2 instanceof ParameterizedType) {
                    clsE = e((ParameterizedType) type2);
                } else {
                    if (!(type2 instanceof Class)) {
                        throw new IllegalStateException(d.j("Unexpected generic interface type found: ", type2));
                    }
                    clsE = (Class) type2;
                }
                if (h(clsE, cls2) && j(type, clsE)) {
                    type = type2;
                }
            }
            if (type != null) {
                return type;
            }
        }
        return cls.getGenericSuperclass();
    }

    public static Type[] b(TypeVariable typeVariable) {
        b.a(typeVariable, "typeVariable", new Object[0]);
        Type[] bounds = typeVariable.getBounds();
        return bounds.length == 0 ? new Type[]{Object.class} : k(bounds);
    }

    public static Type[] c(WildcardType wildcardType) {
        b.a(wildcardType, "wildcardType", new Object[0]);
        Type[] lowerBounds = wildcardType.getLowerBounds();
        return lowerBounds.length == 0 ? new Type[]{null} : lowerBounds;
    }

    public static Type[] d(WildcardType wildcardType) {
        b.a(wildcardType, "wildcardType", new Object[0]);
        Type[] upperBounds = wildcardType.getUpperBounds();
        return upperBounds.length == 0 ? new Type[]{Object.class} : k(upperBounds);
    }

    public static Class e(ParameterizedType parameterizedType) {
        Type rawType = parameterizedType.getRawType();
        if (rawType instanceof Class) {
            return (Class) rawType;
        }
        throw new IllegalStateException(d.j("Wait... What!? Type of rawType: ", rawType));
    }

    public static Map f(ParameterizedType parameterizedType, Class cls, Map map) {
        Map map2;
        Class clsE = e(parameterizedType);
        if (!h(clsE, cls)) {
            return null;
        }
        Type ownerType = parameterizedType.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            ParameterizedType parameterizedType2 = (ParameterizedType) ownerType;
            map2 = f(parameterizedType2, e(parameterizedType2), map);
        } else {
            map2 = map == null ? new HashMap() : new HashMap(map);
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        TypeVariable[] typeParameters = clsE.getTypeParameters();
        for (int i3 = 0; i3 < typeParameters.length; i3++) {
            Type type = actualTypeArguments[i3];
            map2.put(typeParameters[i3], map2.getOrDefault(type, type));
        }
        return cls.equals(clsE) ? map2 : g(a(clsE, cls), cls, map2);
    }

    public static Map g(Type type, Class cls, Map map) {
        if (type instanceof Class) {
            Class cls2 = (Class) type;
            if (!h(cls2, cls)) {
                return null;
            }
            if (cls2.isPrimitive()) {
                if (cls.isPrimitive()) {
                    return new HashMap();
                }
                HashMap map2 = org.apache.commons.lang3.d.f36429a;
                if (cls2.isPrimitive()) {
                    cls2 = (Class) org.apache.commons.lang3.d.f36429a.get(cls2);
                }
            }
            HashMap map3 = map == null ? new HashMap() : new HashMap(map);
            return cls.equals(cls2) ? map3 : g(a(cls2, cls), cls, map3);
        }
        if (type instanceof ParameterizedType) {
            return f((ParameterizedType) type, cls, map);
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            if (cls.isArray()) {
                cls = cls.getComponentType();
            }
            return g(genericComponentType, cls, map);
        }
        int i3 = 0;
        if (type instanceof WildcardType) {
            Type[] typeArrD = d((WildcardType) type);
            int length = typeArrD.length;
            while (i3 < length) {
                Type type2 = typeArrD[i3];
                if (h(type2, cls)) {
                    return g(type2, cls, map);
                }
                i3++;
            }
            return null;
        }
        if (!(type instanceof TypeVariable)) {
            throw new IllegalStateException(d.j("found an unhandled type: ", type));
        }
        Type[] typeArrB = b((TypeVariable) type);
        int length2 = typeArrB.length;
        while (i3 < length2) {
            Type type3 = typeArrB[i3];
            if (h(type3, cls)) {
                return g(type3, cls, map);
            }
            i3++;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012b  */
    /* JADX WARN: Code duplicated, block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x003f A[PHI: r7
  0x003f: PHI (r7v15 java.lang.Class<?>) = (r7v14 java.lang.Class<?>), (r7v14 java.lang.Class<?>), (r7v59 java.lang.Class<?>) binds: [B:16:0x0025, B:18:0x002b, B:22:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0057 A[PHI: r7
  0x0057: PHI (r7v16 java.lang.Class<?>) = (r7v15 java.lang.Class<?>), (r7v15 java.lang.Class<?>), (r7v58 java.lang.Class<?>) binds: [B:25:0x0043, B:27:0x0049, B:29:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x0104  */
    /* JADX WARN: Code duplicated, block: B:89:0x010c  */
    public static boolean h(Type type, Class cls) {
        Class cls2;
        boolean zEquals;
        Class cls3;
        Class cls4;
        Class cls5;
        Class cls6;
        if (type == null) {
            if (cls == null || !cls.isPrimitive()) {
                return true;
            }
        } else if (cls != null) {
            if (cls.equals(type)) {
                return true;
            }
            if (type instanceof Class) {
                Class<?> cls7 = (Class) type;
                HashMap map = org.apache.commons.lang3.d.f36429a;
                if (cls7.isPrimitive() && !cls.isPrimitive()) {
                    if (cls7.isPrimitive()) {
                        cls7 = (Class) org.apache.commons.lang3.d.f36429a.get(cls7);
                    }
                    if (cls7 != null) {
                        if (cls.isPrimitive()) {
                            if (cls7.equals(cls)) {
                                return true;
                            }
                            if (!cls7.isPrimitive()) {
                                return cls.isAssignableFrom(cls7);
                            }
                            if (cls.isPrimitive()) {
                                cls2 = Integer.TYPE;
                                zEquals = cls2.equals(cls7);
                                cls3 = Long.TYPE;
                                cls4 = Double.TYPE;
                                cls5 = Float.TYPE;
                                if (zEquals) {
                                    if (cls3.equals(cls)) {
                                        return true;
                                    }
                                    return true;
                                }
                                if (cls3.equals(cls7)) {
                                    if (cls5.equals(cls)) {
                                        return true;
                                    }
                                    return true;
                                }
                                if (!Boolean.TYPE.equals(cls7)) {
                                    if (cls5.equals(cls7)) {
                                        return cls4.equals(cls);
                                    }
                                    if (!Character.TYPE.equals(cls7)) {
                                        if (cls2.equals(cls)) {
                                            return true;
                                        }
                                        return true;
                                    }
                                    cls6 = Short.TYPE;
                                    if (!cls6.equals(cls7)) {
                                        if (cls2.equals(cls)) {
                                            return true;
                                        }
                                        return true;
                                    }
                                    if (!Byte.TYPE.equals(cls7)) {
                                    }
                                }
                            }
                        } else {
                            if (cls7.equals(cls)) {
                                return true;
                            }
                            if (!cls7.isPrimitive()) {
                                return cls.isAssignableFrom(cls7);
                            }
                            if (cls.isPrimitive()) {
                                cls2 = Integer.TYPE;
                                zEquals = cls2.equals(cls7);
                                cls3 = Long.TYPE;
                                cls4 = Double.TYPE;
                                cls5 = Float.TYPE;
                                if (zEquals) {
                                    if (cls3.equals(cls)) {
                                        return true;
                                    }
                                    return true;
                                }
                                if (cls3.equals(cls7)) {
                                    if (cls5.equals(cls)) {
                                        return true;
                                    }
                                    return true;
                                }
                                if (!Boolean.TYPE.equals(cls7)) {
                                    if (cls5.equals(cls7)) {
                                        return cls4.equals(cls);
                                    }
                                    if (!Character.TYPE.equals(cls7)) {
                                        if (cls2.equals(cls)) {
                                            return true;
                                        }
                                        return true;
                                    }
                                    cls6 = Short.TYPE;
                                    if (!cls6.equals(cls7)) {
                                        if (cls2.equals(cls)) {
                                            return true;
                                        }
                                        return true;
                                    }
                                    if (!Byte.TYPE.equals(cls7)) {
                                    }
                                }
                            }
                        }
                    }
                } else if (cls.isPrimitive() || cls7.isPrimitive() || (cls7 = (Class) org.apache.commons.lang3.d.f36430b.get(cls7)) != null) {
                    if (cls7.equals(cls)) {
                        return true;
                    }
                    if (!cls7.isPrimitive()) {
                        return cls.isAssignableFrom(cls7);
                    }
                    if (cls.isPrimitive()) {
                        cls2 = Integer.TYPE;
                        zEquals = cls2.equals(cls7);
                        cls3 = Long.TYPE;
                        cls4 = Double.TYPE;
                        cls5 = Float.TYPE;
                        if (zEquals) {
                            if (cls3.equals(cls) || cls5.equals(cls) || cls4.equals(cls)) {
                                return true;
                            }
                        } else if (cls3.equals(cls7)) {
                            if (cls5.equals(cls) || cls4.equals(cls)) {
                                return true;
                            }
                        } else if (!Boolean.TYPE.equals(cls7) && !cls4.equals(cls7)) {
                            if (cls5.equals(cls7)) {
                                return cls4.equals(cls);
                            }
                            if (!Character.TYPE.equals(cls7)) {
                                cls6 = Short.TYPE;
                                if (!cls6.equals(cls7)) {
                                    if (!Byte.TYPE.equals(cls7) && (cls6.equals(cls) || cls2.equals(cls) || cls3.equals(cls) || cls5.equals(cls) || cls4.equals(cls))) {
                                        return true;
                                    }
                                } else if (cls2.equals(cls) || cls3.equals(cls) || cls5.equals(cls) || cls4.equals(cls)) {
                                    return true;
                                }
                            } else if (cls2.equals(cls) || cls3.equals(cls) || cls5.equals(cls) || cls4.equals(cls)) {
                                return true;
                            }
                        }
                    }
                }
            } else {
                if (type instanceof ParameterizedType) {
                    return h(e((ParameterizedType) type), cls);
                }
                if (type instanceof TypeVariable) {
                    for (Type type2 : ((TypeVariable) type).getBounds()) {
                        if (h(type2, cls)) {
                            return true;
                        }
                    }
                } else {
                    if (!(type instanceof GenericArrayType)) {
                        if (type instanceof WildcardType) {
                            return false;
                        }
                        throw new IllegalStateException(d.j("found an unhandled type: ", type));
                    }
                    if (cls.equals(Object.class)) {
                        return true;
                    }
                    if (cls.isArray() && h(((GenericArrayType) type).getGenericComponentType(), cls.getComponentType())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean i(Type type, TypeVariable typeVariable) {
        if (type == null) {
            return true;
        }
        if (typeVariable == null) {
            return false;
        }
        if (typeVariable.equals(type)) {
            return true;
        }
        if (type instanceof TypeVariable) {
            for (Type type2 : b((TypeVariable) type)) {
                if (i(type2, typeVariable)) {
                    return true;
                }
            }
        }
        if ((type instanceof Class) || (type instanceof ParameterizedType) || (type instanceof GenericArrayType) || (type instanceof WildcardType)) {
            return false;
        }
        throw new IllegalStateException(d.j("found an unhandled type: ", type));
    }

    public static boolean j(Type type, Type type2) {
        Type type3;
        Type type4;
        if (type2 == null || (type2 instanceof Class)) {
            return h(type, (Class) type2);
        }
        if (type2 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type2;
            if (type == null) {
                return true;
            }
            if (type instanceof GenericArrayType) {
                return false;
            }
            if (parameterizedType.equals(type)) {
                return true;
            }
            Class clsE = e(parameterizedType);
            Map mapG = g(type, clsE, null);
            if (mapG != null) {
                if (mapG.isEmpty()) {
                    return true;
                }
                Map mapF = f(parameterizedType, clsE, null);
                for (TypeVariable typeVariable : mapF.keySet()) {
                    TypeVariable typeVariable2 = typeVariable;
                    while (true) {
                        type3 = (Type) mapF.get(typeVariable2);
                        if (!(type3 instanceof TypeVariable) || type3.equals(typeVariable2)) {
                            break;
                        }
                        typeVariable2 = (TypeVariable) type3;
                    }
                    while (true) {
                        type4 = (Type) mapG.get(typeVariable);
                        if (!(type4 instanceof TypeVariable) || type4.equals(typeVariable)) {
                            break;
                        }
                        typeVariable = (TypeVariable) type4;
                    }
                    if (type3 != null || !(type4 instanceof Class)) {
                        if (type4 == null || type3 == null || type3.equals(type4) || ((type3 instanceof WildcardType) && j(type4, type3))) {
                        }
                    }
                }
                return true;
            }
        } else {
            if (!(type2 instanceof GenericArrayType)) {
                if (!(type2 instanceof WildcardType)) {
                    if (type2 instanceof TypeVariable) {
                        return i(type, (TypeVariable) type2);
                    }
                    throw new IllegalStateException(d.j("found an unhandled type: ", type2));
                }
                WildcardType wildcardType = (WildcardType) type2;
                if (type == null || wildcardType.equals(type)) {
                    return true;
                }
                Type[] typeArrD = d(wildcardType);
                Type[] typeArrC = c(wildcardType);
                if (!(type instanceof WildcardType)) {
                    for (Type type5 : typeArrD) {
                        if (j(type, type5)) {
                        }
                    }
                    for (Type type6 : typeArrC) {
                        if (j(type6, type)) {
                        }
                    }
                    return true;
                }
                WildcardType wildcardType2 = (WildcardType) type;
                Type[] typeArrD2 = d(wildcardType2);
                Type[] typeArrC2 = c(wildcardType2);
                for (Type type7 : typeArrD) {
                    for (Type type8 : typeArrD2) {
                        if (j(type8, type7)) {
                        }
                    }
                }
                for (Type type9 : typeArrC) {
                    for (Type type10 : typeArrC2) {
                        if (j(type9, type10)) {
                        }
                    }
                }
                return true;
            }
            GenericArrayType genericArrayType = (GenericArrayType) type2;
            if (type == null || genericArrayType.equals(type)) {
                return true;
            }
            Type genericComponentType = genericArrayType.getGenericComponentType();
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray() && j(cls.getComponentType(), genericComponentType)) {
                    return true;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    return j(((GenericArrayType) type).getGenericComponentType(), genericComponentType);
                }
                if (type instanceof WildcardType) {
                    for (Type type11 : d((WildcardType) type)) {
                        if (j(type11, genericArrayType)) {
                            return true;
                        }
                    }
                } else {
                    if (!(type instanceof TypeVariable)) {
                        if (type instanceof ParameterizedType) {
                            return false;
                        }
                        throw new IllegalStateException(d.j("found an unhandled type: ", type));
                    }
                    for (Type type12 : b((TypeVariable) type)) {
                        if (j(type12, genericArrayType)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static Type[] k(Type[] typeArr) {
        b.a(typeArr, "bounds", new Object[0]);
        if (typeArr.length < 2) {
            return typeArr;
        }
        HashSet hashSet = new HashSet(typeArr.length);
        for (Type type : typeArr) {
            int length = typeArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    hashSet.add(type);
                    break;
                }
                Type type2 = typeArr[i3];
                if (type != type2 && j(type2, type)) {
                    break;
                }
                i3++;
            }
        }
        return (Type[]) hashSet.toArray(b.f36423l);
    }
}
