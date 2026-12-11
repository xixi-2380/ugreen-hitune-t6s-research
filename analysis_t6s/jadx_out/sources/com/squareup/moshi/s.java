package com.squareup.moshi;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v f26015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v f26016b = null;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedHashTreeMap f26017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f26018e;

    public s(LinkedHashTreeMap linkedHashTreeMap, int i3) {
        this.f26018e = i3;
        this.f26017d = linkedHashTreeMap;
        this.f26015a = linkedHashTreeMap.header.f26023d;
        this.c = linkedHashTreeMap.modCount;
    }

    public final Object a() {
        return b();
    }

    public final v b() {
        v vVar = this.f26015a;
        LinkedHashTreeMap linkedHashTreeMap = this.f26017d;
        if (vVar == linkedHashTreeMap.header) {
            throw new NoSuchElementException();
        }
        if (linkedHashTreeMap.modCount != this.c) {
            throw new ConcurrentModificationException();
        }
        this.f26015a = vVar.f26023d;
        this.f26016b = vVar;
        return vVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f26015a != this.f26017d.header;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f26018e) {
            case 1:
                return b().f26025f;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        v vVar = this.f26016b;
        if (vVar == null) {
            throw new IllegalStateException();
        }
        LinkedHashTreeMap linkedHashTreeMap = this.f26017d;
        linkedHashTreeMap.removeInternal(vVar, true);
        this.f26016b = null;
        this.c = linkedHashTreeMap.modCount;
    }
}
