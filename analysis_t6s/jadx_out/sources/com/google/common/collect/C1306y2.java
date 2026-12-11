package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: renamed from: com.google.common.collect.y2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1306y2 extends AbstractC1207e2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f21987b;

    public C1306y2(ReferenceQueue referenceQueue, Object obj, int i3) {
        super(referenceQueue, obj, i3);
        this.f21987b = null;
    }

    @Override // com.google.common.collect.InterfaceC1227i2
    public final Object getValue() {
        return this.f21987b;
    }
}
