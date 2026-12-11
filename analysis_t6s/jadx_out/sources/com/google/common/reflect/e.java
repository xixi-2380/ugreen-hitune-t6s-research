package com.google.common.reflect;

import com.google.common.collect.C1290v1;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends Ac.c {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f22049d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, int i3) {
        super(10);
        this.c = i3;
        this.f22049d = obj;
    }

    @Override // Ac.c
    public void A1(GenericArrayType genericArrayType) {
        switch (this.c) {
            case 1:
                x1(genericArrayType.getGenericComponentType());
                break;
            case 2:
                C1290v1 c1290v1 = (C1290v1) this.f22049d;
                Class<? super Object> rawType = TypeToken.of(genericArrayType.getGenericComponentType()).getRawType();
                com.google.common.base.s sVar = z.f22069a;
                c1290v1.a(Array.newInstance(rawType, 0).getClass());
                break;
        }
    }

    @Override // Ac.c
    public final void B1(ParameterizedType parameterizedType) {
        int i3 = this.c;
        Object obj = this.f22049d;
        switch (i3) {
            case 0:
                Class cls = (Class) parameterizedType.getRawType();
                TypeVariable[] typeParameters = cls.getTypeParameters();
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                com.google.common.base.y.r(typeParameters.length == actualTypeArguments.length);
                for (int i10 = 0; i10 < typeParameters.length; i10++) {
                    g gVar = new g(typeParameters[i10]);
                    Type type = actualTypeArguments[i10];
                    HashMap map = (HashMap) obj;
                    if (!map.containsKey(gVar)) {
                        Type type2 = type;
                        while (true) {
                            if (type2 == null) {
                                map.put(gVar, type);
                            }
                            boolean z10 = type2 instanceof TypeVariable;
                            g gVar2 = null;
                            if (z10 ? gVar.a((TypeVariable) type2) : false) {
                                while (type != null) {
                                    type = (Type) map.remove(type instanceof TypeVariable ? new g((TypeVariable) type) : null);
                                }
                            } else {
                                if (z10) {
                                    gVar2 = new g((TypeVariable) type2);
                                }
                                type2 = (Type) map.get(gVar2);
                            }
                            break;
                            break;
                        }
                    }
                }
                x1(cls);
                x1(parameterizedType.getOwnerType());
                break;
            case 1:
                x1(parameterizedType.getActualTypeArguments());
                x1(parameterizedType.getOwnerType());
                break;
            default:
                ((C1290v1) obj).a((Class) parameterizedType.getRawType());
                break;
        }
    }

    @Override // Ac.c
    public final void C1(TypeVariable typeVariable) {
        switch (this.c) {
            case 0:
                x1(typeVariable.getBounds());
                return;
            case 1:
                throw new IllegalArgumentException(((TypeToken) this.f22049d).runtimeType + "contains a type variable and is not safe for the operation");
            default:
                x1(typeVariable.getBounds());
                return;
        }
    }

    @Override // Ac.c
    public final void D1(WildcardType wildcardType) {
        switch (this.c) {
            case 0:
                x1(wildcardType.getUpperBounds());
                break;
            case 1:
                x1(wildcardType.getLowerBounds());
                x1(wildcardType.getUpperBounds());
                break;
            default:
                x1(wildcardType.getUpperBounds());
                break;
        }
    }

    @Override // Ac.c
    public void y1(Class cls) {
        switch (this.c) {
            case 0:
                x1(cls.getGenericSuperclass());
                x1(cls.getGenericInterfaces());
                break;
            case 2:
                ((C1290v1) this.f22049d).a(cls);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e() {
        super(10);
        this.c = 0;
        this.f22049d = new HashMap();
    }
}
