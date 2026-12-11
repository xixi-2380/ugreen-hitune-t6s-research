package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1090n extends r {
    @Override // com.facebook.imagepipeline.producers.r
    public final int n(Z2.g encodedImage) {
        kotlin.jvm.internal.h.g(encodedImage, "encodedImage");
        return encodedImage.n();
    }

    @Override // com.facebook.imagepipeline.producers.r
    public final Z2.j o() {
        Z2.j jVar = new Z2.j();
        jVar.f6498a = 0;
        jVar.f6499b = false;
        jVar.c = false;
        return jVar;
    }

    @Override // com.facebook.imagepipeline.producers.r
    public final synchronized boolean t(Z2.g gVar, int i3) {
        return AbstractC1079c.b(i3) ? false : this.f20188h.e(gVar, i3);
    }
}
