package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1235k0 extends AbstractC1298x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f21901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CompactHashMap f21902g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1235k0(CompactHashMap compactHashMap, int i3) {
        super(compactHashMap);
        this.f21901f = i3;
        this.f21902g = compactHashMap;
    }

    @Override // com.google.common.collect.AbstractC1298x
    public final Object a(int i3) {
        switch (this.f21901f) {
            case 0:
                return this.f21902g.key(i3);
            case 1:
                return new Q0(this.f21902g, i3);
            default:
                return this.f21902g.value(i3);
        }
    }
}
