package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Predicates$ContainsPatternPredicate implements w, Serializable {
    private static final long serialVersionUID = 0;
    final j pattern;

    public Predicates$ContainsPatternPredicate(j jVar) {
        jVar.getClass();
        this.pattern = jVar;
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (obj instanceof Predicates$ContainsPatternPredicate) {
            Predicates$ContainsPatternPredicate predicates$ContainsPatternPredicate = (Predicates$ContainsPatternPredicate) obj;
            if (y.u(this.pattern.pattern(), predicates$ContainsPatternPredicate.pattern.pattern()) && this.pattern.flags() == predicates$ContainsPatternPredicate.pattern.flags()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.pattern.pattern(), Integer.valueOf(this.pattern.flags())});
    }

    public String toString() {
        com.google.common.reflect.x xVarC = y.C(this.pattern);
        xVarC.l(this.pattern.pattern(), "pattern");
        xVarC.m("pattern.flags", String.valueOf(this.pattern.flags()));
        return androidx.compose.foundation.text.o.C("Predicates.contains(", xVarC.toString(), ")");
    }

    @Override // com.google.common.base.w
    public boolean apply(CharSequence charSequence) {
        return ((r) this.pattern.matcher(charSequence)).f21525a.find();
    }
}
