package com.airbnb.lottie.parser.moshi;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f14645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f14646b = null;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedHashTreeMap f14647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f14648e;

    public d(LinkedHashTreeMap linkedHashTreeMap, int i3) {
        this.f14648e = i3;
        this.f14647d = linkedHashTreeMap;
        this.f14645a = linkedHashTreeMap.header.f14653d;
        this.c = linkedHashTreeMap.modCount;
    }

    public final Object a() {
        return b();
    }

    public final g b() {
        g gVar = this.f14645a;
        LinkedHashTreeMap linkedHashTreeMap = this.f14647d;
        if (gVar == linkedHashTreeMap.header) {
            throw new NoSuchElementException();
        }
        if (linkedHashTreeMap.modCount != this.c) {
            throw new ConcurrentModificationException();
        }
        this.f14645a = gVar.f14653d;
        this.f14646b = gVar;
        return gVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f14645a != this.f14647d.header;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f14648e) {
            case 1:
                return b().f14655f;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        g gVar = this.f14646b;
        if (gVar == null) {
            throw new IllegalStateException();
        }
        LinkedHashTreeMap linkedHashTreeMap = this.f14647d;
        linkedHashTreeMap.removeInternal(gVar, true);
        this.f14646b = null;
        this.c = linkedHashTreeMap.modCount;
    }
}
