package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Predicates$NotPredicate<T> implements w, Serializable {
    private static final long serialVersionUID = 0;
    final w predicate;

    public Predicates$NotPredicate(w wVar) {
        wVar.getClass();
        this.predicate = wVar;
    }

    @Override // com.google.common.base.w
    public boolean apply(T t3) {
        return !this.predicate.apply(t3);
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (obj instanceof Predicates$NotPredicate) {
            return this.predicate.equals(((Predicates$NotPredicate) obj).predicate);
        }
        return false;
    }

    public int hashCode() {
        return ~this.predicate.hashCode();
    }

    public String toString() {
        return "Predicates.not(" + this.predicate + ")";
    }
}
