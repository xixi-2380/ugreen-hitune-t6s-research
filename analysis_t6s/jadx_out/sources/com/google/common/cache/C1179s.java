package com.google.common.cache;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: com.google.common.cache.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1179s implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21610b = -1;
    public LocalCache$Segment c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AtomicReferenceArray f21611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public S f21612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public L f21613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public L f21614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ M f21615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f21616i;

    public C1179s(M m2, int i3) {
        this.f21616i = i3;
        this.f21615h = m2;
        this.f21609a = m2.c.length - 1;
        a();
    }

    public final void a() {
        this.f21613f = null;
        if (e() || f()) {
            return;
        }
        while (true) {
            int i3 = this.f21609a;
            if (i3 < 0) {
                return;
            }
            LocalCache$Segment[] localCache$SegmentArr = this.f21615h.c;
            this.f21609a = i3 - 1;
            LocalCache$Segment localCache$Segment = localCache$SegmentArr[i3];
            this.c = localCache$Segment;
            if (localCache$Segment.count != 0) {
                AtomicReferenceArray<S> atomicReferenceArray = this.c.table;
                this.f21611d = atomicReferenceArray;
                this.f21610b = atomicReferenceArray.length() - 1;
                if (f()) {
                    return;
                }
            }
        }
    }

    public final boolean b(S s10) {
        Object obj;
        LocalCache$Segment localCache$Segment;
        M m2 = this.f21615h;
        try {
            long jA = m2.f21567o.a();
            Object key = s10.getKey();
            Object obj2 = null;
            if (s10.getKey() != null && (obj = s10.getValueReference().get()) != null && !m2.e(s10, jA)) {
                obj2 = obj;
            }
            if (obj2 == null) {
                return false;
            }
            this.f21613f = new L(m2, key, obj2);
            return true;
        } finally {
            this.c.postReadCleanup();
        }
    }

    public final Object c() {
        return d();
    }

    public final L d() {
        L l3 = this.f21613f;
        if (l3 == null) {
            throw new NoSuchElementException();
        }
        this.f21614g = l3;
        a();
        return this.f21614g;
    }

    public final boolean e() {
        S s10 = this.f21612e;
        if (s10 == null) {
            return false;
        }
        while (true) {
            this.f21612e = s10.getNext();
            S s11 = this.f21612e;
            if (s11 == null) {
                return false;
            }
            if (b(s11)) {
                return true;
            }
            s10 = this.f21612e;
        }
    }

    public final boolean f() {
        while (true) {
            int i3 = this.f21610b;
            if (i3 < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.f21611d;
            this.f21610b = i3 - 1;
            S s10 = (S) atomicReferenceArray.get(i3);
            this.f21612e = s10;
            if (s10 != null && (b(s10) || e())) {
                return true;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21613f != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f21616i) {
            case 1:
                return d().f21553a;
            case 2:
                return d().f21554b;
            default:
                return c();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.google.common.base.y.r(this.f21614g != null);
        this.f21615h.remove(this.f21614g.f21553a);
        this.f21614g = null;
    }
}
