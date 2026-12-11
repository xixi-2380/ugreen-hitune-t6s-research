package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i4 extends E0 implements Set {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Collection f21883a;

    public i4(Collection collection) {
        this.f21883a = collection;
    }

    @Override // com.google.common.collect.K0
    public final Object delegate() {
        return this.f21883a;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return AbstractC1187a2.z(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return AbstractC1187a2.G(this);
    }

    @Override // com.google.common.collect.E0, com.google.common.collect.K0
    public final Collection delegate() {
        return this.f21883a;
    }
}
