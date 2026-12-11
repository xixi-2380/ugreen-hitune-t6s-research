package com.google.common.collect;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.common.collect.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1261p1 extends n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f21940b;
    public final /* synthetic */ Iterator c;

    public C1261p1(n4 n4Var) {
        this.c = n4Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21939a > 0 || this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f21939a <= 0) {
            InterfaceC1203d3 interfaceC1203d3 = (InterfaceC1203d3) this.c.next();
            this.f21940b = interfaceC1203d3.getElement();
            this.f21939a = interfaceC1203d3.getCount();
        }
        this.f21939a--;
        Object obj = this.f21940b;
        Objects.requireNonNull(obj);
        return obj;
    }
}
