package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1196c1 extends Y0 {
    @Override // com.google.common.collect.Z0
    public final Z0 a(Object obj) {
        d(obj);
        return this;
    }

    @Override // com.google.common.collect.Z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final ImmutableList b() {
        this.c = true;
        return ImmutableList.asImmutableList(this.f21782a, this.f21783b);
    }
}
