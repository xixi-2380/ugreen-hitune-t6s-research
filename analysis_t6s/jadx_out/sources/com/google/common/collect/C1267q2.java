package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1267q2 implements InterfaceC1232j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1267q2 f21949a = new C1267q2();

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i3) {
        return new MapMakerInternalMap.StrongKeyWeakValueSegment(mapMakerInternalMap, i3);
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final InterfaceC1227i2 b(MapMakerInternalMap.Segment segment, InterfaceC1227i2 interfaceC1227i2, InterfaceC1227i2 interfaceC1227i3) {
        MapMakerInternalMap.StrongKeyWeakValueSegment strongKeyWeakValueSegment = (MapMakerInternalMap.StrongKeyWeakValueSegment) segment;
        C1276s2 c1276s2 = (C1276s2) interfaceC1227i2;
        C1276s2 c1276s3 = (C1276s2) interfaceC1227i3;
        if (MapMakerInternalMap.Segment.isCollected(c1276s2)) {
            return null;
        }
        Object obj = c1276s2.f21822a;
        int i3 = c1276s2.f21823b;
        C1276s2 c1276s4 = c1276s3 == null ? new C1276s2(obj, i3) : new C1271r2(obj, i3, c1276s3);
        c1276s4.c = c1276s2.c.a(strongKeyWeakValueSegment.queueForValues, c1276s4);
        return c1276s4;
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.WEAK;
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final void d(MapMakerInternalMap.Segment segment, InterfaceC1227i2 interfaceC1227i2, Object obj) {
        C1276s2 c1276s2 = (C1276s2) interfaceC1227i2;
        D2 d10 = c1276s2.c;
        c1276s2.c = new E2(((MapMakerInternalMap.StrongKeyWeakValueSegment) segment).queueForValues, obj, c1276s2);
        d10.clear();
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final InterfaceC1227i2 e(MapMakerInternalMap.Segment segment, Object obj, int i3, InterfaceC1227i2 interfaceC1227i2) {
        C1276s2 c1276s2 = (C1276s2) interfaceC1227i2;
        return c1276s2 == null ? new C1276s2(obj, i3) : new C1271r2(obj, i3, c1276s2);
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Strength f() {
        return MapMakerInternalMap.Strength.STRONG;
    }
}
