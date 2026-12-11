package com.google.common.collect;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class J2 extends AbstractC1303y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f21685a;

    public J2(Map.Entry entry) {
        this.f21685a = entry;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f21685a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f21685a.getValue();
    }
}
