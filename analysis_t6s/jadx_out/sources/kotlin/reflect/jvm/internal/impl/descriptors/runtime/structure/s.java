package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends r implements yc.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f34118a;

    public s(Method method) {
        this.f34118a = method;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.r
    public final Member b() {
        return this.f34118a;
    }

    public final w f() {
        Type genericReturnType = this.f34118a.getGenericReturnType();
        kotlin.jvm.internal.h.f(genericReturnType, "getGenericReturnType(...)");
        boolean z10 = genericReturnType instanceof Class;
        if (z10) {
            Class cls = (Class) genericReturnType;
            if (cls.isPrimitive()) {
                return new u(cls);
            }
        }
        if ((genericReturnType instanceof GenericArrayType) || (z10 && ((Class) genericReturnType).isArray())) {
            return new i(genericReturnType);
        }
        return genericReturnType instanceof WildcardType ? new z((WildcardType) genericReturnType) : new l(genericReturnType);
    }

    public final List g() {
        Method method = this.f34118a;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        kotlin.jvm.internal.h.f(genericParameterTypes, "getGenericParameterTypes(...)");
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        kotlin.jvm.internal.h.f(parameterAnnotations, "getParameterAnnotations(...)");
        return d(genericParameterTypes, parameterAnnotations, method.isVarArgs());
    }

    @Override // yc.e
    public final ArrayList getTypeParameters() {
        TypeVariable<Method>[] typeParameters = this.f34118a.getTypeParameters();
        kotlin.jvm.internal.h.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new x(typeVariable));
        }
        return arrayList;
    }
}
