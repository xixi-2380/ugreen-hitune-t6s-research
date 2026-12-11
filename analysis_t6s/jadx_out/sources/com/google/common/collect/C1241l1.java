package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1241l1 extends n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n4 f21912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n4 f21913b;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21913b.hasNext() || this.f21912a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f21913b.hasNext()) {
            this.f21913b = ((ImmutableCollection) this.f21912a.next()).iterator();
        }
        return this.f21913b.next();
    }
}
