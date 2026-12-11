package com.facebook.imagepipeline.producers;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class B implements p002a3.d, W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p002a3.e f20077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p002a3.b f20078b;
    public final p002a3.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p002a3.d f20079d;

    public B(p002a3.c cVar, p002a3.b bVar) {
        this.f20077a = cVar;
        this.f20078b = bVar;
        this.c = cVar;
        this.f20079d = bVar;
    }

    @Override // com.facebook.imagepipeline.producers.W
    public final void a(V context) {
        kotlin.jvm.internal.h.g(context, "context");
        p002a3.e eVar = this.f20077a;
        if (eVar != null) {
            eVar.onProducerEvent(((C1081e) context).f20152b, "NetworkFetchProducer", "intermediate_result");
        }
        p002a3.b bVar = this.f20078b;
        if (bVar != null) {
            bVar.a(context);
        }
    }

    @Override // com.facebook.imagepipeline.producers.W
    public final void b(V context, String str, boolean z10) {
        kotlin.jvm.internal.h.g(context, "context");
        p002a3.e eVar = this.f20077a;
        if (eVar != null) {
            eVar.onUltimateProducerReached(((C1081e) context).f20152b, str, z10);
        }
        p002a3.b bVar = this.f20078b;
        if (bVar != null) {
            bVar.b(context, str, z10);
        }
    }

    @Override // com.facebook.imagepipeline.producers.W
    public final void c(V context, String str) {
        kotlin.jvm.internal.h.g(context, "context");
        p002a3.e eVar = this.f20077a;
        if (eVar != null) {
            eVar.onProducerStart(((C1081e) context).f20152b, str);
        }
        p002a3.b bVar = this.f20078b;
        if (bVar != null) {
            bVar.c(context, str);
        }
    }

    @Override // p002a3.d
    public final void d(V producerContext) {
        kotlin.jvm.internal.h.g(producerContext, "producerContext");
        p002a3.e eVar = this.c;
        if (eVar != null) {
            C1081e c1081e = (C1081e) producerContext;
            eVar.onRequestSuccess(c1081e.f20151a, c1081e.f20152b, c1081e.g());
        }
        p002a3.d dVar = this.f20079d;
        if (dVar != null) {
            dVar.d(producerContext);
        }
    }

    @Override // com.facebook.imagepipeline.producers.W
    public final boolean e(V context, String str) {
        kotlin.jvm.internal.h.g(context, "context");
        p002a3.e eVar = this.f20077a;
        Boolean boolValueOf = eVar != null ? Boolean.valueOf(eVar.requiresExtraMap(((C1081e) context).f20152b)) : null;
        if (!kotlin.jvm.internal.h.b(boolValueOf, Boolean.TRUE)) {
            p002a3.b bVar = this.f20078b;
            boolValueOf = bVar != null ? Boolean.valueOf(bVar.e(context, str)) : null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // p002a3.d
    public final void f(V producerContext) {
        kotlin.jvm.internal.h.g(producerContext, "producerContext");
        p002a3.e eVar = this.c;
        if (eVar != null) {
            eVar.onRequestCancellation(((C1081e) producerContext).f20152b);
        }
        p002a3.d dVar = this.f20079d;
        if (dVar != null) {
            dVar.f(producerContext);
        }
    }

    @Override // com.facebook.imagepipeline.producers.W
    public final void g(V context, String str) {
        kotlin.jvm.internal.h.g(context, "context");
        p002a3.e eVar = this.f20077a;
        if (eVar != null) {
            eVar.onProducerFinishWithCancellation(((C1081e) context).f20152b, str, null);
        }
        p002a3.b bVar = this.f20078b;
        if (bVar != null) {
            bVar.g(context, str);
        }
    }

    @Override // p002a3.d
    public final void h(V producerContext, Throwable th) {
        kotlin.jvm.internal.h.g(producerContext, "producerContext");
        p002a3.e eVar = this.c;
        if (eVar != null) {
            C1081e c1081e = (C1081e) producerContext;
            eVar.onRequestFailure(c1081e.f20151a, c1081e.f20152b, th, c1081e.g());
        }
        p002a3.d dVar = this.f20079d;
        if (dVar != null) {
            dVar.h(producerContext, th);
        }
    }

    @Override // com.facebook.imagepipeline.producers.W
    public final void i(V context, String str, Map map) {
        kotlin.jvm.internal.h.g(context, "context");
        p002a3.e eVar = this.f20077a;
        if (eVar != null) {
            eVar.onProducerFinishWithSuccess(((C1081e) context).f20152b, str, map);
        }
        p002a3.b bVar = this.f20078b;
        if (bVar != null) {
            bVar.i(context, str, map);
        }
    }

    @Override // p002a3.d
    public final void j(a0 a0Var) {
        p002a3.e eVar = this.c;
        if (eVar != null) {
            eVar.onRequestStart(a0Var.f20151a, a0Var.f20153d, a0Var.f20152b, a0Var.g());
        }
        p002a3.d dVar = this.f20079d;
        if (dVar != null) {
            dVar.j(a0Var);
        }
    }

    @Override // com.facebook.imagepipeline.producers.W
    public final void k(V context, String str, Throwable th, Map map) {
        kotlin.jvm.internal.h.g(context, "context");
        p002a3.e eVar = this.f20077a;
        if (eVar != null) {
            eVar.onProducerFinishWithFailure(((C1081e) context).f20152b, str, th, map);
        }
        p002a3.b bVar = this.f20078b;
        if (bVar != null) {
            bVar.k(context, str, th, map);
        }
    }
}
