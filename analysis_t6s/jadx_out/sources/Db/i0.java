package Db;

import io.mimi.sdk.testflow.activity.TestType;
import java.util.HashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.analytics.b f1015a;

    public i0(int i3) {
        switch (i3) {
            case 1:
                io.mimi.sdk.core.internal.analytics.b analyticsService = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService, "analyticsService");
                this.f1015a = analyticsService;
                break;
            case 2:
                io.mimi.sdk.core.internal.analytics.b analyticsService2 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService2, "analyticsService");
                this.f1015a = analyticsService2;
                break;
            case 3:
                io.mimi.sdk.core.internal.analytics.b analyticsService3 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService3, "analyticsService");
                this.f1015a = analyticsService3;
                break;
            case 4:
                io.mimi.sdk.core.internal.analytics.b analyticsService4 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService4, "analyticsService");
                this.f1015a = analyticsService4;
                break;
            case 5:
                io.mimi.sdk.core.internal.analytics.b analyticsService5 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService5, "analyticsService");
                this.f1015a = analyticsService5;
                break;
            case 6:
                io.mimi.sdk.core.internal.analytics.b analyticsService6 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService6, "analyticsService");
                this.f1015a = analyticsService6;
                break;
            case 7:
                io.mimi.sdk.core.internal.analytics.b analyticsService7 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService7, "analyticsService");
                this.f1015a = analyticsService7;
                break;
            case 8:
                io.mimi.sdk.core.internal.analytics.b analyticsService8 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService8, "analyticsService");
                this.f1015a = analyticsService8;
                break;
            case 9:
                io.mimi.sdk.core.internal.analytics.b analyticsService9 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService9, "analyticsService");
                this.f1015a = analyticsService9;
                break;
            case 10:
                io.mimi.sdk.core.internal.analytics.b analyticsService10 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService10, "analyticsService");
                this.f1015a = analyticsService10;
                break;
            case 11:
                io.mimi.sdk.core.internal.analytics.b analyticsService11 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService11, "analyticsService");
                this.f1015a = analyticsService11;
                break;
            case 12:
                io.mimi.sdk.core.internal.analytics.b analyticsService12 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService12, "analyticsService");
                this.f1015a = analyticsService12;
                break;
            default:
                io.mimi.sdk.core.internal.analytics.b analyticsService13 = io.mimi.sdk.core.d.f31337b.a();
                kotlin.jvm.internal.h.g(analyticsService13, "analyticsService");
                this.f1015a = analyticsService13;
                break;
        }
    }

    public void a(com.bumptech.glide.c cVar) {
        HashMap map = new HashMap();
        if (cVar.equals(io.mimi.sdk.authflow.step.login.c.f31246e)) {
            map.put("fields", "email");
        } else if (cVar.equals(io.mimi.sdk.authflow.step.login.c.f31248g)) {
            map.put("fields", "password");
        } else if (cVar.equals(io.mimi.sdk.authflow.step.login.c.f31247f)) {
            map.put("fields", "email, password");
        }
        ((io.mimi.sdk.core.internal.analytics.d) this.f1015a).a(new Ja.g(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", map)), null);
    }

    public void b(TestType testType) {
        kotlin.jvm.internal.h.g(testType, "testType");
        p295yb.e eVar = new p295yb.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", com.bumptech.glide.e.V(kotlin.collections.E.J(), testType)));
        io.mimi.sdk.core.internal.analytics.d dVar = (io.mimi.sdk.core.internal.analytics.d) this.f1015a;
        dVar.getClass();
        dVar.a(eVar, eVar.c);
    }

    public void c(boolean z10) {
        p176nb.i iVar = new p176nb.i(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", kotlin.collections.E.N(new Pair("show_intro", Boolean.valueOf(z10)))));
        io.mimi.sdk.core.internal.analytics.d dVar = (io.mimi.sdk.core.internal.analytics.d) this.f1015a;
        dVar.getClass();
        dVar.a(iVar, iVar.f36154b);
    }
}
