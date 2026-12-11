package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Predicates$InstanceOfPredicate<T> implements w, Serializable {
    private static final long serialVersionUID = 0;
    private final Class<?> clazz;

    @Override // com.google.common.base.w
    public boolean apply(T t3) {
        return this.clazz.isInstance(t3);
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        return (obj instanceof Predicates$InstanceOfPredicate) && this.clazz == ((Predicates$InstanceOfPredicate) obj).clazz;
    }

    public int hashCode() {
        return this.clazz.hashCode();
    }

    public String toString() {
        return "Predicates.instanceOf(" + this.clazz.getName() + ")";
    }

    private Predicates$InstanceOfPredicate(Class<?> cls) {
        cls.getClass();
        this.clazz = cls;
    }
}
