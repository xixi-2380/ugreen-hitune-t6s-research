package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.collect.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1188a3 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1193b3 f21795b;

    public C1188a3(C1193b3 c1193b3) {
        this.f21795b = c1193b3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f21794a != 0) {
            return false;
        }
        C1193b3 c1193b3 = this.f21795b;
        return c1193b3.f21806b.map.containsKey(c1193b3.f21805a);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f21794a++;
        C1193b3 c1193b3 = this.f21795b;
        return c1193b3.f21806b.map.get(c1193b3.f21805a);
    }

    @Override // java.util.Iterator
    public final void remove() {
        AbstractC1187a2.r(this.f21794a == 1);
        this.f21794a = -1;
        C1193b3 c1193b3 = this.f21795b;
        c1193b3.f21806b.map.remove(c1193b3.f21805a);
    }
}
