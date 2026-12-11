package io.mimi.sdk.core.internal.processing.recommendation;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y[] f31505f = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(j.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.flow.internal.j f31506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Pa.a f31507b;
    public final p095h3.c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x0 f31508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f31509e;

    public j(kotlinx.coroutines.flow.internal.j jVar, Pa.a aVar, p095h3.c cVar) {
        this.f31506a = jVar;
        this.f31507b = aVar;
        this.c = cVar;
        p031c5.e eVar = Qa.b.f4319b;
    }

    public final void a(io.mimi.sdk.processing.o processingSession) {
        kotlin.jvm.internal.h.g(processingSession, "processingSession");
        x0 x0Var = this.f31508d;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f31509e = null;
        this.f31508d = D.A(D.c(this.f31507b.c), null, null, new RecommendationEngine$startImpl$1(this, processingSession, null), 3);
    }
}
