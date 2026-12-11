package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1242l2 extends C1247m2 {
    public final C1247m2 c;

    public C1242l2(Object obj, int i3, C1247m2 c1247m2) {
        super(obj, i3);
        this.c = c1247m2;
    }

    @Override // com.google.common.collect.AbstractC1202d2, com.google.common.collect.InterfaceC1227i2
    public final InterfaceC1227i2 getNext() {
        return this.c;
    }

    @Override // com.google.common.collect.C1247m2, com.google.common.collect.InterfaceC1227i2
    public final Object getValue() {
        return MapMaker$Dummy.VALUE;
    }
}
