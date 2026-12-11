package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1296w2 implements InterfaceC1232j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1296w2 f21977a = new C1296w2();

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i3) {
        return new MapMakerInternalMap.WeakKeyStrongValueSegment(mapMakerInternalMap, i3);
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final InterfaceC1227i2 b(MapMakerInternalMap.Segment segment, InterfaceC1227i2 interfaceC1227i2, InterfaceC1227i2 interfaceC1227i3) {
        MapMakerInternalMap.WeakKeyStrongValueSegment weakKeyStrongValueSegment = (MapMakerInternalMap.WeakKeyStrongValueSegment) segment;
        C1306y2 c1306y2 = (C1306y2) interfaceC1227i2;
        C1306y2 c1306y3 = (C1306y2) interfaceC1227i3;
        T t3 = c1306y2.get();
        if (t3 == 0) {
            return null;
        }
        int i3 = c1306y2.f21832a;
        C1306y2 c1306y4 = c1306y3 == null ? new C1306y2(weakKeyStrongValueSegment.queueForKeys, t3, i3) : new C1301x2(weakKeyStrongValueSegment.queueForKeys, t3, i3, c1306y3);
        c1306y4.f21987b = c1306y2.f21987b;
        return c1306y4;
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final void d(MapMakerInternalMap.Segment segment, InterfaceC1227i2 interfaceC1227i2, Object obj) {
        ((C1306y2) interfaceC1227i2).f21987b = obj;
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final InterfaceC1227i2 e(MapMakerInternalMap.Segment segment, Object obj, int i3, InterfaceC1227i2 interfaceC1227i2) {
        MapMakerInternalMap.WeakKeyStrongValueSegment weakKeyStrongValueSegment = (MapMakerInternalMap.WeakKeyStrongValueSegment) segment;
        C1306y2 c1306y2 = (C1306y2) interfaceC1227i2;
        return c1306y2 == null ? new C1306y2(weakKeyStrongValueSegment.queueForKeys, obj, i3) : new C1301x2(weakKeyStrongValueSegment.queueForKeys, obj, i3, c1306y2);
    }

    @Override // com.google.common.collect.InterfaceC1232j2
    public final MapMakerInternalMap.Strength f() {
        return MapMakerInternalMap.Strength.WEAK;
    }
}
