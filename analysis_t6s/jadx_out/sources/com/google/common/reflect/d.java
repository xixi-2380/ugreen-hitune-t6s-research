package com.google.common.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends Ac.c {
    public final /* synthetic */ HashMap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Type f22048d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(HashMap map, Type type) {
        super(10);
        this.c = map;
        this.f22048d = type;
    }

    @Override // Ac.c
    public final void A1(GenericArrayType genericArrayType) {
        Type type = this.f22048d;
        if (type instanceof WildcardType) {
            return;
        }
        Type typeC = z.c(type);
        com.google.common.base.y.i(typeC != null, "%s is not an array type.", type);
        j.a(this.c, genericArrayType.getGenericComponentType(), typeC);
    }

    @Override // Ac.c
    public final void B1(ParameterizedType parameterizedType) {
        Type type = this.f22048d;
        if (type instanceof WildcardType) {
            return;
        }
        try {
            ParameterizedType parameterizedType2 = (ParameterizedType) ParameterizedType.class.cast(type);
            Type ownerType = parameterizedType.getOwnerType();
            HashMap map = this.c;
            if (ownerType != null && parameterizedType2.getOwnerType() != null) {
                j.a(map, parameterizedType.getOwnerType(), parameterizedType2.getOwnerType());
            }
            com.google.common.base.y.j(parameterizedType.getRawType().equals(parameterizedType2.getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType, type);
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
            com.google.common.base.y.j(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", parameterizedType, parameterizedType2);
            for (int i3 = 0; i3 < actualTypeArguments.length; i3++) {
                j.a(map, actualTypeArguments[i3], actualTypeArguments2[i3]);
            }
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException(type + " is not a ParameterizedType");
        }
    }

    @Override // Ac.c
    public final void C1(TypeVariable typeVariable) {
        this.c.put(new g(typeVariable), this.f22048d);
    }

    @Override // Ac.c
    public final void D1(WildcardType wildcardType) {
        HashMap map;
        Type type = this.f22048d;
        if (type instanceof WildcardType) {
            WildcardType wildcardType2 = (WildcardType) type;
            Type[] upperBounds = wildcardType.getUpperBounds();
            Type[] upperBounds2 = wildcardType2.getUpperBounds();
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] lowerBounds2 = wildcardType2.getLowerBounds();
            com.google.common.base.y.j(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", wildcardType, type);
            int i3 = 0;
            while (true) {
                int length = upperBounds.length;
                map = this.c;
                if (i3 >= length) {
                    break;
                }
                j.a(map, upperBounds[i3], upperBounds2[i3]);
                i3++;
            }
            for (int i10 = 0; i10 < lowerBounds.length; i10++) {
                j.a(map, lowerBounds[i10], lowerBounds2[i10]);
            }
        }
    }

    @Override // Ac.c
    public final void y1(Class cls) {
        Type type = this.f22048d;
        if (type instanceof WildcardType) {
            return;
        }
        throw new IllegalArgumentException("No type mapping from " + cls + " to " + type);
    }
}
