package com.google.common.reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends a {
    public final Constructor c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TypeToken f22055d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(TypeToken typeToken, Constructor constructor) {
        super(constructor);
        this.f22055d = typeToken;
        this.c = constructor;
    }

    @Override // com.google.common.reflect.a
    public final TypeToken a() {
        return this.f22055d;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0030  */
    public final String toString() {
        boolean z10;
        StringBuilder sb2 = new StringBuilder();
        TypeToken typeToken = this.f22055d;
        sb2.append(typeToken);
        sb2.append("(");
        com.google.common.base.t tVar = new com.google.common.base.t(", ", 0);
        j invariantTypeResolver = typeToken.getInvariantTypeResolver();
        Constructor constructor = this.c;
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        if (genericParameterTypes.length > 0) {
            Class declaringClass = constructor.getDeclaringClass();
            if (declaringClass.getEnclosingConstructor() == null) {
                Method enclosingMethod = declaringClass.getEnclosingMethod();
                if (enclosingMethod != null) {
                    z10 = !Modifier.isStatic(enclosingMethod.getModifiers());
                } else if (declaringClass.getEnclosingClass() == null || Modifier.isStatic(declaringClass.getModifiers())) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            if (z10) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                if (genericParameterTypes.length == parameterTypes.length && parameterTypes[0] == this.f22047b.getDeclaringClass().getEnclosingClass()) {
                    genericParameterTypes = (Type[]) Arrays.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length);
                }
            }
        }
        invariantTypeResolver.getClass();
        for (int i3 = 0; i3 < genericParameterTypes.length; i3++) {
            genericParameterTypes[i3] = invariantTypeResolver.b(genericParameterTypes[i3]);
        }
        sb2.append(tVar.a(Arrays.asList(genericParameterTypes)));
        sb2.append(")");
        return sb2.toString();
    }
}
