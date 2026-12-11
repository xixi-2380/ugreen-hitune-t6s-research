package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends w implements yc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f34108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f34109b;
    public final EmptyList c;

    /* JADX WARN: Multi-variable type inference failed */
    public i(Type type) {
        w uVar;
        w uVar2;
        this.f34108a = type;
        if (!(type instanceof GenericArrayType)) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray()) {
                    Class<?> componentType = cls.getComponentType();
                    kotlin.jvm.internal.h.f(componentType, "getComponentType(...)");
                    uVar = componentType.isPrimitive() ? new u(componentType) : ((componentType instanceof GenericArrayType) || componentType.isArray()) ? new i(componentType) : componentType instanceof WildcardType ? new z((WildcardType) componentType) : new l(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + type.getClass() + "): " + type);
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        kotlin.jvm.internal.h.f(genericComponentType, "getGenericComponentType(...)");
        boolean z10 = genericComponentType instanceof Class;
        if (z10) {
            Class cls2 = (Class) genericComponentType;
            uVar2 = cls2.isPrimitive() ? new u(cls2) : uVar2;
            this.f34109b = uVar2;
            this.c = EmptyList.INSTANCE;
        }
        uVar = ((genericComponentType instanceof GenericArrayType) || (z10 && ((Class) genericComponentType).isArray())) ? new i(genericComponentType) : genericComponentType instanceof WildcardType ? new z((WildcardType) genericComponentType) : new l(genericComponentType);
        uVar2 = uVar;
        this.f34109b = uVar2;
        this.c = EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w
    public final Type b() {
        return this.f34108a;
    }

    @Override // yc.b
    public final Collection getAnnotations() {
        return this.c;
    }
}
