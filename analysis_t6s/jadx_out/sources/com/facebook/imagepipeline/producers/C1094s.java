package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.core.DownsampleMode;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1094s implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b3.n f20190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f20191b;
    public final X2.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G1.d f20192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DownsampleMode f20193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f20194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U f20195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f20196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Ac.e f20197i;

    public C1094s(b3.n byteArrayPool, Executor executor, X2.a imageDecoder, G1.d progressiveJpegConfig, DownsampleMode downsampleMode, boolean z10, U inputProducer, int i3, Ac.e closeableReferenceFactory) {
        kotlin.jvm.internal.h.g(byteArrayPool, "byteArrayPool");
        kotlin.jvm.internal.h.g(executor, "executor");
        kotlin.jvm.internal.h.g(imageDecoder, "imageDecoder");
        kotlin.jvm.internal.h.g(progressiveJpegConfig, "progressiveJpegConfig");
        kotlin.jvm.internal.h.g(downsampleMode, "downsampleMode");
        kotlin.jvm.internal.h.g(inputProducer, "inputProducer");
        kotlin.jvm.internal.h.g(closeableReferenceFactory, "closeableReferenceFactory");
        this.f20190a = byteArrayPool;
        this.f20191b = executor;
        this.c = imageDecoder;
        this.f20192d = progressiveJpegConfig;
        this.f20193e = downsampleMode;
        this.f20194f = z10;
        this.f20195g = inputProducer;
        this.f20196h = i3;
        this.f20197i = closeableReferenceFactory;
    }

    @Override // com.facebook.imagepipeline.producers.U
    public final void b(InterfaceC1088l consumer, V context) {
        C1094s c1094s;
        V v3;
        InterfaceC1088l c1091o;
        kotlin.jvm.internal.h.g(consumer, "consumer");
        kotlin.jvm.internal.h.g(context, "context");
        p058e3.a.s();
        com.facebook.imagepipeline.request.b bVar = ((C1081e) context).f20151a;
        if (B2.b.c(bVar.getSourceUri()) || com.facebook.imagepipeline.request.c.c(bVar.getSourceUri())) {
            c1094s = this;
            v3 = context;
            c1091o = new C1091o(c1094s, consumer, v3, new X2.b(this.f20190a), this.f20192d, this.f20196h);
        } else {
            c1091o = new C1090n(this, consumer, context, this.f20196h);
            c1094s = this;
            v3 = context;
        }
        c1094s.f20195g.b(c1091o, v3);
    }
}
