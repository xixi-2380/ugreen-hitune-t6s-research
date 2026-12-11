package io.mimi.sdk.core.internal.analytics;

import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f31347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31348b;
    public final p095h3.c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f31349d;

    public c(a aVar, io.mimi.sdk.core.internal.user.b userRepository, f fVar) {
        kotlin.jvm.internal.h.g(userRepository, "userRepository");
        this.f31347a = aVar;
        this.f31348b = "21265E7CE3696FF67A2CF572EC79C5D663E0A9FDDBC27E900A9198B0546AD121";
        this.c = new p095h3.c(userRepository, fVar);
        this.f31349d = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.analytics.AnalyticsServiceFactory$analyticsServiceInstance$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final d invoke() {
                c cVar = this.this$0;
                return new d(cVar.f31347a, cVar.c);
            }
        });
    }
}
