package com.google.common.collect;

import com.google.common.base.Optional;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class D0 implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Optional f21653a;

    public D0() {
        this.f21653a = Optional.absent();
    }

    public static D0 a(Iterable iterable) {
        return iterable instanceof D0 ? (D0) iterable : new C0(iterable, iterable);
    }

    public final String toString() {
        return AbstractC1187a2.j0((Iterable) this.f21653a.or(this));
    }

    public D0(Iterable iterable) {
        this.f21653a = Optional.of(iterable);
    }
}
