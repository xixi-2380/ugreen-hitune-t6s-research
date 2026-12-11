package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Functions$FunctionComposition<A, B, C> implements p, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p f21506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p f21507g;

    public Functions$FunctionComposition(p pVar, p pVar2) {
        pVar.getClass();
        this.f21507g = pVar;
        pVar2.getClass();
        this.f21506f = pVar2;
    }

    @Override // com.google.common.base.p
    public C apply(A a2) {
        return (C) this.f21507g.apply(this.f21506f.apply(a2));
    }

    @Override // com.google.common.base.p
    public boolean equals(Object obj) {
        if (obj instanceof Functions$FunctionComposition) {
            Functions$FunctionComposition functions$FunctionComposition = (Functions$FunctionComposition) obj;
            if (this.f21506f.equals(functions$FunctionComposition.f21506f) && this.f21507g.equals(functions$FunctionComposition.f21507g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f21506f.hashCode() ^ this.f21507g.hashCode();
    }

    public String toString() {
        return this.f21507g + "(" + this.f21506f + ")";
    }
}
