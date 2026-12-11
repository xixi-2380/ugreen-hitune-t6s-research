package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.common.util.concurrent.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1316d extends H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f22090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f22091b;
    public final AtomicReferenceFieldUpdater c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f22092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f22093e;

    public C1316d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f22090a = atomicReferenceFieldUpdater;
        this.f22091b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.f22092d = atomicReferenceFieldUpdater4;
        this.f22093e = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.common.util.concurrent.H
    public final boolean a(AbstractC1327o abstractC1327o, C1315c c1315c, C1315c c1315c2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f22092d;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1327o, c1315c, c1315c2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1327o) == c1315c);
        return false;
    }

    @Override // com.google.common.util.concurrent.H
    public final boolean b(AbstractC1327o abstractC1327o, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f22093e;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1327o, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1327o) == obj);
        return false;
    }

    @Override // com.google.common.util.concurrent.H
    public final boolean c(AbstractC1327o abstractC1327o, C1326n c1326n, C1326n c1326n2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1327o, c1326n, c1326n2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1327o) == c1326n);
        return false;
    }

    @Override // com.google.common.util.concurrent.H
    public final C1315c e(AbstractC1327o abstractC1327o) {
        return (C1315c) this.f22092d.getAndSet(abstractC1327o, C1315c.f22087d);
    }

    @Override // com.google.common.util.concurrent.H
    public final C1326n f(AbstractC1327o abstractC1327o) {
        return (C1326n) this.c.getAndSet(abstractC1327o, C1326n.c);
    }

    @Override // com.google.common.util.concurrent.H
    public final void i(C1326n c1326n, C1326n c1326n2) {
        this.f22091b.lazySet(c1326n, c1326n2);
    }

    @Override // com.google.common.util.concurrent.H
    public final void j(C1326n c1326n, Thread thread) {
        this.f22090a.lazySet(c1326n, thread);
    }
}
