package com.facebook.imagepipeline.producers;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c0 implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20145a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f20146b;
    public final Object c;

    public c0(U inputProducer, Q threadHandoffProducerQueue) {
        kotlin.jvm.internal.h.g(inputProducer, "inputProducer");
        kotlin.jvm.internal.h.g(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        this.f20146b = inputProducer;
        this.c = threadHandoffProducerQueue;
    }

    @Override // com.facebook.imagepipeline.producers.U
    public final void b(InterfaceC1088l consumer, V context) {
        switch (this.f20145a) {
            case 0:
                kotlin.jvm.internal.h.g(consumer, "consumer");
                kotlin.jvm.internal.h.g(context, "context");
                p058e3.a.s();
                C1081e c1081e = (C1081e) context;
                W w = c1081e.c;
                c1081e.f20159l.f5128u.getClass();
                L l3 = new L(consumer, w, context, this);
                c1081e.a(new R2.c(4, l3, this));
                Q q3 = (Q) this.c;
                synchronized (q3) {
                    ((Executor) q3.f20120a).execute(l3);
                }
                return;
            default:
                ((Z) this.f20146b).b(new C1087k(this, consumer, context), context);
                return;
        }
    }

    public c0(Z z10, f0 f0Var) {
        this.f20146b = z10;
        this.c = f0Var;
    }
}
