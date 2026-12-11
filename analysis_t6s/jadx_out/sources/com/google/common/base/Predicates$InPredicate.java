package com.google.common.base;

import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Predicates$InPredicate<T> implements w, Serializable {
    private static final long serialVersionUID = 0;
    private final Collection<?> target;

    @Override // com.google.common.base.w
    public boolean apply(T t3) {
        try {
            return this.target.contains(t3);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (obj instanceof Predicates$InPredicate) {
            return this.target.equals(((Predicates$InPredicate) obj).target);
        }
        return false;
    }

    public int hashCode() {
        return this.target.hashCode();
    }

    public String toString() {
        return "Predicates.in(" + this.target + ")";
    }

    private Predicates$InPredicate(Collection<?> collection) {
        collection.getClass();
        this.target = collection;
    }
}
