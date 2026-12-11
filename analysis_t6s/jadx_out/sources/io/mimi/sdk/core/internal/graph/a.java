package io.mimi.sdk.core.internal.graph;

import android.content.Context;
import io.mimi.sdk.core.internal.analytics.AnalyticsEnvironment;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AnalyticsEnvironment f31385b;
    public final p051dc.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f31386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f31387e;

    public a(Context context, AnalyticsEnvironment analyticsEnvironment, p051dc.a aVar, k kVar) {
        kotlin.jvm.internal.h.g(analyticsEnvironment, "analyticsEnvironment");
        this.f31384a = context;
        this.f31385b = analyticsEnvironment;
        this.c = aVar;
        this.f31386d = kVar;
        this.f31387e = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.AnalyticsModule$analyticsServiceFactory$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.analytics.c invoke() {
                String strT = kotlin.reflect.full.a.t(this.this$0.f31384a);
                if (strT == null) {
                    strT = "";
                }
                String packageName = this.this$0.f31384a.getPackageName();
                kotlin.jvm.internal.h.f(packageName, "context.packageName");
                io.mimi.sdk.core.internal.analytics.f fVar = new io.mimi.sdk.core.internal.analytics.f(strT, packageName);
                a aVar2 = this.this$0;
                aVar2.getClass();
                return new io.mimi.sdk.core.internal.analytics.c(new io.mimi.sdk.core.internal.analytics.a(aVar2.f31385b, aVar2.c, new io.mimi.sdk.core.internal.analytics.i(aVar2.f31384a)), this.this$0.f31386d.b(), fVar);
            }
        });
    }
}
