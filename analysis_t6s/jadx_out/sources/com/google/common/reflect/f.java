package com.google.common.reflect;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends G1.d {
    public final /* synthetic */ TypeVariable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ G1.d f22050d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(TypeVariable typeVariable, G1.d dVar) {
        super(29);
        this.c = typeVariable;
        this.f22050d = dVar;
    }

    @Override // G1.d
    public final Type m(TypeVariable typeVariable, f fVar) {
        return typeVariable.getGenericDeclaration().equals(this.c.getGenericDeclaration()) ? typeVariable : this.f22050d.m(typeVariable, fVar);
    }
}
