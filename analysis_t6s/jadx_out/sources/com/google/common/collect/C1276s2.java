package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1276s2 extends AbstractC1202d2 implements C2 {
    public volatile D2 c;

    public C1276s2(Object obj, int i3) {
        super(obj, i3);
        this.c = MapMakerInternalMap.unsetWeakValueReference();
    }

    @Override // com.google.common.collect.InterfaceC1227i2
    public final Object getValue() {
        return this.c.get();
    }

    @Override // com.google.common.collect.C2
    public final D2 getValueReference() {
        return this.c;
    }
}
