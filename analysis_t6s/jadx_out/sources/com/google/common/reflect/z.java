package com.google.common.reflect;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.common.base.s f22069a;

    static {
        com.google.common.base.t tVar = new com.google.common.base.t(", ", 0);
        f22069a = new com.google.common.base.s(tVar, tVar);
    }

    public static Type a(Type[] typeArr) {
        for (Type type : typeArr) {
            Type typeC = c(type);
            if (typeC != null) {
                if (typeC instanceof Class) {
                    Class cls = (Class) typeC;
                    if (cls.isPrimitive()) {
                        return cls;
                    }
                }
                return new Types$WildcardTypeImpl(new Type[0], new Type[]{typeC});
            }
        }
        return null;
    }

    public static void b(String str, Type[] typeArr) {
        for (Type type : typeArr) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                com.google.common.base.y.j(!cls.isPrimitive(), "Primitive type '%s' used as %s", cls, str);
            }
        }
    }

    public static Type c(Type type) {
        type.getClass();
        AtomicReference atomicReference = new AtomicReference();
        new s(atomicReference).x1(type);
        return (Type) atomicReference.get();
    }

    public static Type d(Type type) {
        if (!(type instanceof WildcardType)) {
            return Types$JavaVersion.CURRENT.newArrayType(type);
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        com.google.common.base.y.g(lowerBounds.length <= 1, "Wildcard cannot have more than one lower bounds.");
        if (lowerBounds.length == 1) {
            return new Types$WildcardTypeImpl(new Type[]{d(lowerBounds[0])}, new Type[]{Object.class});
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        com.google.common.base.y.g(upperBounds.length == 1, "Wildcard should have only one upper bound.");
        return new Types$WildcardTypeImpl(new Type[0], new Type[]{d(upperBounds[0])});
    }

    public static TypeVariable e(GenericDeclaration genericDeclaration, String str, Type... typeArr) {
        if (typeArr.length == 0) {
            typeArr = new Type[]{Object.class};
        }
        y yVar = new y(new x(genericDeclaration, str, typeArr));
        com.google.common.base.y.i(TypeVariable.class.isInterface(), "%s is not an interface", TypeVariable.class);
        return (TypeVariable) TypeVariable.class.cast(Proxy.newProxyInstance(TypeVariable.class.getClassLoader(), new Class[]{TypeVariable.class}, yVar));
    }

    public static ParameterizedType f(Type type, Class cls, Type... typeArr) {
        if (type == null) {
            return new Types$ParameterizedTypeImpl(Types$ClassOwnership.JVM_BEHAVIOR.getOwnerType(cls), cls, typeArr);
        }
        typeArr.getClass();
        com.google.common.base.y.i(cls.getEnclosingClass() != null, "Owner type for unenclosed %s", cls);
        return new Types$ParameterizedTypeImpl(type, cls, typeArr);
    }
}
