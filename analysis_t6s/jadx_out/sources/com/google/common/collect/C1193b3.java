package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.common.collect.b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1193b3 extends AbstractC1312z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f21805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Multimaps$MapMultimap f21806b;

    public C1193b3(Multimaps$MapMultimap multimaps$MapMultimap, Object obj) {
        this.f21805a = obj;
        this.f21806b = multimaps$MapMultimap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1188a3(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f21806b.map.containsKey(this.f21805a) ? 1 : 0;
    }
}
