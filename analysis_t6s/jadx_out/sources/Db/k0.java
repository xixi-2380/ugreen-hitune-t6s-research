package Db;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.analytics.b f1021a;

    public k0(int i3) {
        switch (i3) {
            case 1:
                io.mimi.sdk.core.internal.analytics.b analyticsService = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService, "analyticsService");
                this.f1021a = analyticsService;
                break;
            case 2:
                io.mimi.sdk.core.internal.analytics.b analyticsService2 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService2, "analyticsService");
                this.f1021a = analyticsService2;
                break;
            case 3:
                io.mimi.sdk.core.internal.analytics.b analyticsService3 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService3, "analyticsService");
                this.f1021a = analyticsService3;
                break;
            case 4:
                io.mimi.sdk.core.internal.analytics.b analyticsService4 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService4, "analyticsService");
                this.f1021a = analyticsService4;
                break;
            case 5:
                io.mimi.sdk.core.internal.analytics.b analyticsService5 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService5, "analyticsService");
                this.f1021a = analyticsService5;
                break;
            case 6:
                io.mimi.sdk.core.internal.analytics.b analyticsService6 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService6, "analyticsService");
                this.f1021a = analyticsService6;
                break;
            case 7:
                io.mimi.sdk.core.internal.analytics.b analyticsService7 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService7, "analyticsService");
                this.f1021a = analyticsService7;
                break;
            case 8:
                io.mimi.sdk.core.internal.analytics.b analyticsService8 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService8, "analyticsService");
                this.f1021a = analyticsService8;
                break;
            case 9:
                io.mimi.sdk.core.internal.analytics.b analyticsService9 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService9, "analyticsService");
                this.f1021a = analyticsService9;
                break;
            case 10:
                io.mimi.sdk.core.internal.analytics.b analyticsService10 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService10, "analyticsService");
                this.f1021a = analyticsService10;
                break;
            case 11:
                io.mimi.sdk.core.internal.analytics.b analyticsService11 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService11, "analyticsService");
                this.f1021a = analyticsService11;
                break;
            case 12:
                io.mimi.sdk.core.internal.analytics.b analyticsService12 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService12, "analyticsService");
                this.f1021a = analyticsService12;
                break;
            default:
                io.mimi.sdk.core.internal.analytics.b analyticsService13 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService13, "analyticsService");
                this.f1021a = analyticsService13;
                break;
        }
    }

    public void a() {
        ((io.mimi.sdk.core.internal.analytics.d) this.f1021a).a(new Ja.a(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", kotlin.collections.E.N(new Pair("flow", "signUp")))), null);
    }

    public void b(String str, boolean z10) {
        ((io.mimi.sdk.core.internal.analytics.d) this.f1021a).a(new p176nb.k(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", kotlin.collections.E.O(new Pair("show", Boolean.valueOf(z10)), new Pair("ear", str)))), null);
    }
}
