package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1 extends C1290v1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Comparator f21651f;

    public C1(Comparator comparator) {
        super(4);
        comparator.getClass();
        this.f21651f = comparator;
    }

    @Override // com.google.common.collect.C1290v1, com.google.common.collect.Z0
    public final Z0 a(Object obj) {
        super.a(obj);
        return this;
    }

    @Override // com.google.common.collect.C1290v1
    /* JADX INFO: renamed from: g */
    public final C1290v1 a(Object obj) {
        super.a(obj);
        return this;
    }

    @Override // com.google.common.collect.C1290v1
    public final C1290v1 i(C1290v1 c1290v1) {
        super.i(c1290v1);
        return this;
    }

    public final void j(Object obj) {
        super.a(obj);
    }

    @Override // com.google.common.collect.C1290v1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final ImmutableSortedSet b() {
        ImmutableSortedSet immutableSortedSetConstruct = ImmutableSortedSet.construct(this.f21651f, this.f21783b, this.f21782a);
        this.f21783b = immutableSortedSetConstruct.size();
        this.c = true;
        return immutableSortedSetConstruct;
    }

    public final void l(C1 c10) {
        super.i(c10);
    }
}
