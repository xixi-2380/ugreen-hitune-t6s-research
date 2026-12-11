package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1237k2 implements InterfaceC1232j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1237k2 f21905a = new C1237k2();

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i3) {
        return new MapMakerInternalMap.StrongKeyDummyValueSegment(mapMakerInternalMap, i3);
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final InterfaceC1227i2 b(MapMakerInternalMap.Segment segment, InterfaceC1227i2 interfaceC1227i2, InterfaceC1227i2 interfaceC1227i3) {
        C1247m2 c1247m2 = (C1247m2) interfaceC1227i2;
        C1247m2 c1247m3 = (C1247m2) interfaceC1227i3;
        Object obj = c1247m2.f21822a;
        int i3 = c1247m2.f21823b;
        return c1247m3 == null ? new C1247m2(obj, i3) : new C1242l2(obj, i3, c1247m3);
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
        C1247m2 c1247m2 = (C1247m2) interfaceC1227i2;
        return c1247m2 == null ? new C1247m2(obj, i3) : new C1242l2(obj, i3, c1247m2);
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Strength f() {
        return MapMakerInternalMap.Strength.STRONG;
    }
}
