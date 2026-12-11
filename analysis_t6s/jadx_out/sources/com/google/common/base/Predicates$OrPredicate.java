package com.google.common.base;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Predicates$OrPredicate<T> implements w, Serializable {
    private static final long serialVersionUID = 0;
    private final List<? extends w> components;

    @Override // com.google.common.base.w
    public boolean apply(T t3) {
        for (int i3 = 0; i3 < this.components.size(); i3++) {
            if (this.components.get(i3).apply(t3)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (obj instanceof Predicates$OrPredicate) {
            return this.components.equals(((Predicates$OrPredicate) obj).components);
        }
        return false;
    }

    public int hashCode() {
        return this.components.hashCode() + 87855567;
    }

    public String toString() {
        return y.a(this.components, "or");
    }

    private Predicates$OrPredicate(List<? extends w> list) {
        this.components = list;
    }
}
