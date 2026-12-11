package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Functions$PredicateFunction<T> implements p, Serializable {
    private static final long serialVersionUID = 0;
    private final w predicate;

    @Override // com.google.common.base.p
    public boolean equals(Object obj) {
        if (obj instanceof Functions$PredicateFunction) {
            return this.predicate.equals(((Functions$PredicateFunction) obj).predicate);
        }
        return false;
    }

    public int hashCode() {
        return this.predicate.hashCode();
    }

    public String toString() {
        return "Functions.forPredicate(" + this.predicate + ")";
    }

    private Functions$PredicateFunction(w wVar) {
        wVar.getClass();
        this.predicate = wVar;
    }

    @Override // com.google.common.base.p
    public Boolean apply(T t3) {
        return Boolean.valueOf(this.predicate.apply(t3));
    }
}
