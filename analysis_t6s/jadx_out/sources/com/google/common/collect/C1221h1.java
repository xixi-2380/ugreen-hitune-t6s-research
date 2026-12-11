package com.google.common.collect;

import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1221h1 extends AbstractC1303y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f21866a;

    public C1221h1(Map.Entry entry) {
        this.f21866a = entry;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f21866a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return ImmutableSet.of(this.f21866a.getValue());
    }
}
