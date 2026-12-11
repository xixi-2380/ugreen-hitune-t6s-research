package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1281t2 implements InterfaceC1232j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1281t2 f21964a = new C1281t2();

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i3) {
        return new MapMakerInternalMap.WeakKeyDummyValueSegment(mapMakerInternalMap, i3);
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final InterfaceC1227i2 b(MapMakerInternalMap.Segment segment, InterfaceC1227i2 interfaceC1227i2, InterfaceC1227i2 interfaceC1227i3) {
        MapMakerInternalMap.WeakKeyDummyValueSegment weakKeyDummyValueSegment = (MapMakerInternalMap.WeakKeyDummyValueSegment) segment;
        C1291v2 c1291v2 = (C1291v2) interfaceC1227i2;
        C1291v2 c1291v3 = (C1291v2) interfaceC1227i3;
        T t3 = c1291v2.get();
        if (t3 == 0) {
            return null;
        }
        int i3 = c1291v2.f21832a;
        return c1291v3 == null ? new C1291v2(weakKeyDummyValueSegment.queueForKeys, t3, i3) : new C1286u2(weakKeyDummyValueSegment.queueForKeys, t3, i3, c1291v3);
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final /* bridge */ /* synthetic */ void d(MapMakerInternalMap.Segment segment, InterfaceC1227i2 interfaceC1227i2, Object obj) {
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final InterfaceC1227i2 e(MapMakerInternalMap.Segment segment, Object obj, int i3, InterfaceC1227i2 interfaceC1227i2) {
        MapMakerInternalMap.WeakKeyDummyValueSegment weakKeyDummyValueSegment = (MapMakerInternalMap.WeakKeyDummyValueSegment) segment;
        C1291v2 c1291v2 = (C1291v2) interfaceC1227i2;
        return c1291v2 == null ? new C1291v2(weakKeyDummyValueSegment.queueForKeys, obj, i3) : new C1286u2(weakKeyDummyValueSegment.queueForKeys, obj, i3, c1291v2);
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Strength f() {
        return MapMakerInternalMap.Strength.WEAK;
    }
}
