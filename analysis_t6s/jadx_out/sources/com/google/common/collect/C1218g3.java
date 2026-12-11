package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.common.collect.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1218g3 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1208e3 f21859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f21860b;
    public InterfaceC1203d3 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21863f;

    public C1218g3(InterfaceC1208e3 interfaceC1208e3, Iterator it) {
        this.f21859a = interfaceC1208e3;
        this.f21860b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21861d > 0 || this.f21860b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        if (this.f21861d == 0) {
            InterfaceC1203d3 interfaceC1203d3 = (InterfaceC1203d3) this.f21860b.next();
            this.c = interfaceC1203d3;
            int count = interfaceC1203d3.getCount();
            this.f21861d = count;
            this.f21862e = count;
        }
        this.f21861d--;
        this.f21863f = true;
        InterfaceC1203d3 interfaceC1203d4 = this.c;
        Objects.requireNonNull(interfaceC1203d4);
        return interfaceC1203d4.getElement();
    }

    @Override // java.util.Iterator
    public final void remove() {
        AbstractC1187a2.r(this.f21863f);
        if (this.f21862e == 1) {
            this.f21860b.remove();
        } else {
            InterfaceC1203d3 interfaceC1203d3 = this.c;
            Objects.requireNonNull(interfaceC1203d3);
            this.f21859a.remove(interfaceC1203d3.getElement());
        }
        this.f21862e--;
        this.f21863f = false;
    }
}
