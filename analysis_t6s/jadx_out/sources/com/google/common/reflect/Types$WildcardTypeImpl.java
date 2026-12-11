package com.google.common.reflect;

import com.google.common.base.Optional;
import com.google.common.collect.I1;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.n4;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Types$WildcardTypeImpl implements WildcardType, Serializable {
    private static final long serialVersionUID = 0;
    private final ImmutableList<Type> lowerBounds;
    private final ImmutableList<Type> upperBounds;

    public Types$WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
        z.b("lower bound for wildcard", typeArr);
        z.b("upper bound for wildcard", typeArr2);
        Types$JavaVersion types$JavaVersion = Types$JavaVersion.CURRENT;
        this.lowerBounds = types$JavaVersion.usedInGenericType(typeArr);
        this.upperBounds = types$JavaVersion.usedInGenericType(typeArr2);
    }

    public boolean equals(Object obj) {
        if (obj instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) obj;
            if (this.lowerBounds.equals(Arrays.asList(wildcardType.getLowerBounds())) && this.upperBounds.equals(Arrays.asList(wildcardType.getUpperBounds()))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getLowerBounds() {
        ImmutableList<Type> immutableList = this.lowerBounds;
        com.google.common.base.s sVar = z.f22069a;
        return (Type[]) immutableList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getUpperBounds() {
        ImmutableList<Type> immutableList = this.upperBounds;
        com.google.common.base.s sVar = z.f22069a;
        return (Type[]) immutableList.toArray(new Type[0]);
    }

    public int hashCode() {
        return this.lowerBounds.hashCode() ^ this.upperBounds.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("?");
        n4 it = this.lowerBounds.iterator();
        while (it.hasNext()) {
            Type type = (Type) it.next();
            sb2.append(" super ");
            sb2.append(Types$JavaVersion.CURRENT.typeName(type));
        }
        ImmutableList<Type> immutableList = this.upperBounds;
        com.google.common.base.s sVar = z.f22069a;
        com.google.common.base.w wVarZ = com.google.common.base.y.z(com.google.common.base.y.v(Object.class));
        immutableList.getClass();
        Optional.absent();
        Iterator<Type> it2 = immutableList.iterator();
        it2.getClass();
        I1 i3 = new I1(it2, wVarZ);
        while (i3.hasNext()) {
            Type type2 = (Type) i3.next();
            sb2.append(" extends ");
            sb2.append(Types$JavaVersion.CURRENT.typeName(type2));
        }
        return sb2.toString();
    }
}
