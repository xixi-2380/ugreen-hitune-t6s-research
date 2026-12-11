package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1212f2 extends AbstractC1222h2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f21839i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1212f2(MapMakerInternalMap mapMakerInternalMap, int i3) {
        super(mapMakerInternalMap);
        this.f21839i = i3;
    }

    @Override // com.google.common.collect.AbstractC1222h2, java.util.Iterator
    public Object next() {
        switch (this.f21839i) {
            case 1:
                return c().f21664a;
            case 2:
                return c().f21665b;
            default:
                return super.next();
        }
    }
}
