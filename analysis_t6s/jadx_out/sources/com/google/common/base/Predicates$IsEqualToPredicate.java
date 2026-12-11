package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Predicates$IsEqualToPredicate implements w, Serializable {
    private static final long serialVersionUID = 0;
    private final Object target;

    @Override // com.google.common.base.w
    public boolean apply(Object obj) {
        return this.target.equals(obj);
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (obj instanceof Predicates$IsEqualToPredicate) {
            return this.target.equals(((Predicates$IsEqualToPredicate) obj).target);
        }
        return false;
    }

    public int hashCode() {
        return this.target.hashCode();
    }

    public String toString() {
        return androidx.compose.foundation.text.o.s(new StringBuilder("Predicates.equalTo("), this.target, ")");
    }

    private Predicates$IsEqualToPredicate(Object obj) {
        this.target = obj;
    }

    public <T> w withNarrowedType() {
        return this;
    }
}
