package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends w implements yc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WildcardType f34127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EmptyList f34128b = EmptyList.INSTANCE;

    public z(WildcardType wildcardType) {
        this.f34127a = wildcardType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w
    public final Type b() {
        return this.f34127a;
    }

    public final w c() {
        WildcardType wildcardType = this.f34127a;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + wildcardType);
        }
        if (lowerBounds.length == 1) {
            Object objK0 = kotlin.collections.p.K0(lowerBounds);
            kotlin.jvm.internal.h.f(objK0, "single(...)");
            Type type = (Type) objK0;
            boolean z10 = type instanceof Class;
            if (z10) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new u(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z10 && ((Class) type).isArray())) {
                return new i(type);
            }
            return type instanceof WildcardType ? new z((WildcardType) type) : new l(type);
        }
        if (upperBounds.length != 1) {
            return null;
        }
        Type type2 = (Type) kotlin.collections.p.K0(upperBounds);
        if (kotlin.jvm.internal.h.b(type2, Object.class)) {
            return null;
        }
        kotlin.jvm.internal.h.d(type2);
        boolean z11 = type2 instanceof Class;
        if (z11) {
            Class cls2 = (Class) type2;
            if (cls2.isPrimitive()) {
                return new u(cls2);
            }
        }
        if ((type2 instanceof GenericArrayType) || (z11 && ((Class) type2).isArray())) {
            return new i(type2);
        }
        return type2 instanceof WildcardType ? new z((WildcardType) type2) : new l(type2);
    }

    @Override // yc.b
    public final Collection getAnnotations() {
        return this.f34128b;
    }
}
