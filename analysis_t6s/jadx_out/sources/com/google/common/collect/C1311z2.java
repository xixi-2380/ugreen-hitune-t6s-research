package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1311z2 implements InterfaceC1232j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1311z2 f21995a = new C1311z2();

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i3) {
        return new MapMakerInternalMap.WeakKeyWeakValueSegment(mapMakerInternalMap, i3);
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final InterfaceC1227i2 b(MapMakerInternalMap.Segment segment, InterfaceC1227i2 interfaceC1227i2, InterfaceC1227i2 interfaceC1227i3) {
        MapMakerInternalMap.WeakKeyWeakValueSegment weakKeyWeakValueSegment = (MapMakerInternalMap.WeakKeyWeakValueSegment) segment;
        B2 b10 = (B2) interfaceC1227i2;
        B2 b11 = (B2) interfaceC1227i3;
        T t3 = b10.get();
        if (t3 == 0 || MapMakerInternalMap.Segment.isCollected(b10)) {
            return null;
        }
        int i3 = b10.f21832a;
        B2 b12 = b11 == null ? new B2(weakKeyWeakValueSegment.queueForKeys, t3, i3) : new A2(weakKeyWeakValueSegment.queueForKeys, t3, i3, b11);
        b12.f21648b = b10.f21648b.a(weakKeyWeakValueSegment.queueForValues, b12);
        return b12;
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.WEAK;
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final void d(MapMakerInternalMap.Segment segment, InterfaceC1227i2 interfaceC1227i2, Object obj) {
        B2 b10 = (B2) interfaceC1227i2;
        D2 d10 = b10.f21648b;
        b10.f21648b = new E2(((MapMakerInternalMap.WeakKeyWeakValueSegment) segment).queueForValues, obj, b10);
        d10.clear();
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final InterfaceC1227i2 e(MapMakerInternalMap.Segment segment, Object obj, int i3, InterfaceC1227i2 interfaceC1227i2) {
        MapMakerInternalMap.WeakKeyWeakValueSegment weakKeyWeakValueSegment = (MapMakerInternalMap.WeakKeyWeakValueSegment) segment;
        B2 b10 = (B2) interfaceC1227i2;
        return b10 == null ? new B2(weakKeyWeakValueSegment.queueForKeys, obj, i3) : new A2(weakKeyWeakValueSegment.queueForKeys, obj, i3, b10);
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Strength f() {
        return MapMakerInternalMap.Strength.WEAK;
    }
}
