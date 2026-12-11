package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: com.google.common.collect.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1222h2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21868b = -1;
    public MapMakerInternalMap.Segment c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AtomicReferenceArray f21869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC1227i2 f21870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F2 f21871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public F2 f21872g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MapMakerInternalMap f21873h;

    public AbstractC1222h2(MapMakerInternalMap mapMakerInternalMap) {
        this.f21873h = mapMakerInternalMap;
        this.f21867a = mapMakerInternalMap.segments.length - 1;
        a();
    }

    public final void a() {
        this.f21871f = null;
        if (d() || e()) {
            return;
        }
        while (true) {
            int i3 = this.f21867a;
            if (i3 < 0) {
                return;
            }
            MapMakerInternalMap.Segment[] segmentArr = this.f21873h.segments;
            this.f21867a = i3 - 1;
            MapMakerInternalMap.Segment segment = segmentArr[i3];
            this.c = segment;
            if (segment.count != 0) {
                AtomicReferenceArray<E> atomicReferenceArray = this.c.table;
                this.f21869d = atomicReferenceArray;
                this.f21868b = atomicReferenceArray.length() - 1;
                if (e()) {
                    return;
                }
            }
        }
    }

    public final boolean b(InterfaceC1227i2 interfaceC1227i2) {
        MapMakerInternalMap.Segment segment;
        MapMakerInternalMap mapMakerInternalMap = this.f21873h;
        try {
            Object key = interfaceC1227i2.getKey();
            Object liveValue = mapMakerInternalMap.getLiveValue(interfaceC1227i2);
            if (liveValue == null) {
                return false;
            }
            this.f21871f = new F2(mapMakerInternalMap, key, liveValue);
            return true;
        } finally {
            this.c.postReadCleanup();
        }
    }

    public final F2 c() {
        F2 f10 = this.f21871f;
        if (f10 == null) {
            throw new NoSuchElementException();
        }
        this.f21872g = f10;
        a();
        return this.f21872g;
    }

    public final boolean d() {
        InterfaceC1227i2 interfaceC1227i2 = this.f21870e;
        if (interfaceC1227i2 == null) {
            return false;
        }
        while (true) {
            this.f21870e = interfaceC1227i2.getNext();
            InterfaceC1227i2 interfaceC1227i3 = this.f21870e;
            if (interfaceC1227i3 == null) {
                return false;
            }
            if (b(interfaceC1227i3)) {
                return true;
            }
            interfaceC1227i2 = this.f21870e;
        }
    }

    public final boolean e() {
        while (true) {
            int i3 = this.f21868b;
            if (i3 < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.f21869d;
            this.f21868b = i3 - 1;
            InterfaceC1227i2 interfaceC1227i2 = (InterfaceC1227i2) atomicReferenceArray.get(i3);
            this.f21870e = interfaceC1227i2;
            if (interfaceC1227i2 != null && (b(interfaceC1227i2) || d())) {
                return true;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21871f != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        return c();
    }

    @Override // java.util.Iterator
    public final void remove() {
        AbstractC1187a2.r(this.f21872g != null);
        this.f21873h.remove(this.f21872g.f21664a);
        this.f21872g = null;
    }
}
