package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1095t extends AbstractC1079c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1088l f20198b;

    public AbstractC1095t(InterfaceC1088l consumer) {
        kotlin.jvm.internal.h.g(consumer, "consumer");
        this.f20198b = consumer;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public void d() {
        ((AbstractC1079c) this.f20198b).c();
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public void f(Throwable t3) {
        kotlin.jvm.internal.h.g(t3, "t");
        ((AbstractC1079c) this.f20198b).e(t3);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public void j(float f10) {
        ((AbstractC1079c) this.f20198b).i(f10);
    }
}
