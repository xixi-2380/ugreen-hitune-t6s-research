package kotlin.reflect.jvm.internal;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes5.dex */
public final class m0 implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f34923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34924b;
    public final Object c;

    public m0(o0 o0Var, int i3, Lazy lazy) {
        this.f34923a = o0Var;
        this.f34924b = i3;
        this.c = lazy;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p051dc.a
    public final Object invoke() {
        o0 o0Var = this.f34923a;
        t0 t0Var = o0Var.f34931b;
        Type type = t0Var != null ? (Type) t0Var.invoke() : null;
        if (type instanceof Class) {
            Class cls = (Class) type;
            Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            kotlin.jvm.internal.h.d(componentType);
            return componentType;
        }
        boolean z10 = type instanceof GenericArrayType;
        int i3 = this.f34924b;
        if (z10) {
            if (i3 == 0) {
                Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
                kotlin.jvm.internal.h.d(genericComponentType);
                return genericComponentType;
            }
            throw new KotlinReflectionInternalError("Array type has been queried for a non-0th argument: " + o0Var);
        }
        if (!(type instanceof ParameterizedType)) {
            throw new KotlinReflectionInternalError("Non-generic type has been queried for arguments: " + o0Var);
        }
        Type type2 = (Type) ((List) this.c.getValue()).get(i3);
        if (!(type2 instanceof WildcardType)) {
            return type2;
        }
        WildcardType wildcardType = (WildcardType) type2;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        kotlin.jvm.internal.h.f(lowerBounds, "getLowerBounds(...)");
        Type type3 = (Type) kotlin.collections.p.v0(lowerBounds);
        if (type3 == null) {
            Type[] upperBounds = wildcardType.getUpperBounds();
            kotlin.jvm.internal.h.f(upperBounds, "getUpperBounds(...)");
            type3 = (Type) kotlin.collections.p.u0(upperBounds);
        }
        kotlin.jvm.internal.h.d(type3);
        return type3;
    }
}
