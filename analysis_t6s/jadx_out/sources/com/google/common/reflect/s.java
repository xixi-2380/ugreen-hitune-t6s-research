package com.google.common.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class s extends Ac.c {
    public final /* synthetic */ AtomicReference c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AtomicReference atomicReference) {
        super(10);
        this.c = atomicReference;
    }

    @Override // Ac.c
    public final void A1(GenericArrayType genericArrayType) {
        this.c.set(genericArrayType.getGenericComponentType());
    }

    @Override // Ac.c
    public final void C1(TypeVariable typeVariable) {
        this.c.set(z.a(typeVariable.getBounds()));
    }

    @Override // Ac.c
    public final void D1(WildcardType wildcardType) {
        this.c.set(z.a(wildcardType.getUpperBounds()));
    }

    @Override // Ac.c
    public final void y1(Class cls) {
        this.c.set(cls.getComponentType());
    }
}
