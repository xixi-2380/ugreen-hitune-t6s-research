package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1252n2 implements InterfaceC1232j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1252n2 f21931a = new C1252n2();

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i3) {
        return new MapMakerInternalMap.StrongKeyStrongValueSegment(mapMakerInternalMap, i3);
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final InterfaceC1227i2 b(MapMakerInternalMap.Segment segment, InterfaceC1227i2 interfaceC1227i2, InterfaceC1227i2 interfaceC1227i3) {
        C1262p2 c1262p2 = (C1262p2) interfaceC1227i2;
        C1262p2 c1262p3 = (C1262p2) interfaceC1227i3;
        Object obj = c1262p2.f21822a;
        int i3 = c1262p2.f21823b;
        C1262p2 c1262p4 = c1262p3 == null ? new C1262p2(obj, i3) : new C1257o2(obj, i3, c1262p3);
        c1262p4.c = c1262p2.c;
        return c1262p4;
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final void d(MapMakerInternalMap.Segment segment, InterfaceC1227i2 interfaceC1227i2, Object obj) {
        ((C1262p2) interfaceC1227i2).c = obj;
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final InterfaceC1227i2 e(MapMakerInternalMap.Segment segment, Object obj, int i3, InterfaceC1227i2 interfaceC1227i2) {
        C1262p2 c1262p2 = (C1262p2) interfaceC1227i2;
        return c1262p2 == null ? new C1262p2(obj, i3) : new C1257o2(obj, i3, c1262p2);
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Strength f() {
        return MapMakerInternalMap.Strength.STRONG;
    }
}
