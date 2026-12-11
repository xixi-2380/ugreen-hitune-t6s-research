package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Equivalence$EquivalentToPredicate<T> implements w, Serializable {
    private static final long serialVersionUID = 0;
    private final o equivalence;
    private final T target;

    public Equivalence$EquivalentToPredicate(o oVar, T t3) {
        oVar.getClass();
        this.equivalence = oVar;
        this.target = t3;
    }

    @Override // com.google.common.base.w
    public boolean apply(T t3) {
        return this.equivalence.equivalent(t3, this.target);
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Equivalence$EquivalentToPredicate) {
            Equivalence$EquivalentToPredicate equivalence$EquivalentToPredicate = (Equivalence$EquivalentToPredicate) obj;
            if (this.equivalence.equals(equivalence$EquivalentToPredicate.equivalence) && y.u(this.target, equivalence$EquivalentToPredicate.target)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.equivalence, this.target});
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.equivalence);
        sb2.append(".equivalentTo(");
        return androidx.compose.foundation.text.o.s(sb2, this.target, ")");
    }
}
