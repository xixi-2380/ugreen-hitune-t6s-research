package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Predicates$CompositionPredicate<A, B> implements w, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final p f21508f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final w f21509p;

    @Override // com.google.common.base.w
    public boolean apply(A a2) {
        return this.f21509p.apply(this.f21508f.apply(a2));
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (obj instanceof Predicates$CompositionPredicate) {
            Predicates$CompositionPredicate predicates$CompositionPredicate = (Predicates$CompositionPredicate) obj;
            if (this.f21508f.equals(predicates$CompositionPredicate.f21508f) && this.f21509p.equals(predicates$CompositionPredicate.f21509p)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f21508f.hashCode() ^ this.f21509p.hashCode();
    }

    public String toString() {
        return this.f21509p + "(" + this.f21508f + ")";
    }

    private Predicates$CompositionPredicate(w wVar, p pVar) {
        wVar.getClass();
        this.f21509p = wVar;
        pVar.getClass();
        this.f21508f = pVar;
    }
}
