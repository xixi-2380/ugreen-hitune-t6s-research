package com.google.common.reflect;

import java.lang.reflect.TypeVariable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TypeVariable f22051a;

    public g(TypeVariable typeVariable) {
        typeVariable.getClass();
        this.f22051a = typeVariable;
    }

    public final boolean a(TypeVariable typeVariable) {
        TypeVariable typeVariable2 = this.f22051a;
        return typeVariable2.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) && typeVariable2.getName().equals(typeVariable.getName());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return a(((g) obj).f22051a);
        }
        return false;
    }

    public final int hashCode() {
        TypeVariable typeVariable = this.f22051a;
        return Arrays.hashCode(new Object[]{typeVariable.getGenericDeclaration(), typeVariable.getName()});
    }

    public final String toString() {
        return this.f22051a.toString();
    }
}
