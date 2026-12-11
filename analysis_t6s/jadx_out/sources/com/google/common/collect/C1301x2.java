package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: renamed from: com.google.common.collect.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1301x2 extends C1306y2 {
    public final C1306y2 c;

    public C1301x2(ReferenceQueue referenceQueue, Object obj, int i3, C1306y2 c1306y2) {
        super(referenceQueue, obj, i3);
        this.c = c1306y2;
    }

    @Override // com.google.common.collect.AbstractC1207e2, com.google.common.collect.InterfaceC1227i2
    public final InterfaceC1227i2 getNext() {
        return this.c;
    }
}
