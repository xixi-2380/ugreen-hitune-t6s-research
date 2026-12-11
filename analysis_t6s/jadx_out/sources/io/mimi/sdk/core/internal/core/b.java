package io.mimi.sdk.core.internal.core;

import Sa.f;
import Zc.e;
import android.content.Context;
import com.aliyun.alink.linksdk.tools.BuildConfig;
import com.google.android.exoplayer2.P;
import io.mimi.sdk.core.Environment;
import io.mimi.sdk.core.api.ClientCredentials;
import io.mimi.sdk.core.internal.analytics.j;
import io.mimi.sdk.core.internal.graph.g;
import io.mimi.sdk.core.internal.graph.i;
import io.mimi.sdk.core.internal.usecase.C;
import io.mimi.sdk.core.internal.usecase.InterfaceC1850l;
import kotlin.Lazy;
import kotlin.collections.E;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.reflect.y;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.android.d;
import kotlinx.coroutines.internal.m;
import p082g1.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements B {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ y[] f31370n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f31371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f31372b;
    public final c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f31373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f31374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f31375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f31376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f31377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f31378i;
    public final h j;
    public io.mimi.sdk.core.c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Environment f31379l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f31380m;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(b.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0);
        l lVar = k.f33897a;
        f31370n = new y[]{lVar.h(propertyReference1Impl), lVar.h(new PropertyReference1Impl(b.class, "personalizationController", "getPersonalizationController()Lio/mimi/sdk/core/controller/PersonalizationController;", 0)), lVar.h(new PropertyReference1Impl(b.class, "processingController", "getProcessingController()Lio/mimi/sdk/core/controller/ProcessingController;", 0)), lVar.h(new PropertyReference1Impl(b.class, "testsController", "getTestsController()Lio/mimi/sdk/core/controller/TestsController;", 0)), lVar.h(new PropertyReference1Impl(b.class, "userController", "getUserController()Lio/mimi/sdk/core/controller/UserController;", 0)), lVar.h(new PropertyReference1Impl(b.class, "groupController", "getGroupController()Lio/mimi/sdk/core/controller/GroupController;", 0)), lVar.h(new PropertyReference1Impl(b.class, "startScenariosUseCase", "getStartScenariosUseCase()Lio/mimi/sdk/core/internal/usecase/StartScenariosUseCase;", 0)), lVar.h(new PropertyReference1Impl(b.class, "clearCoreDataUseCase", "getClearCoreDataUseCase()Lio/mimi/sdk/core/internal/usecase/ClearCoreDataUseCase;", 0)), lVar.h(new PropertyReference1Impl(b.class, "analyticsServiceFactory", "getAnalyticsServiceFactory()Lio/mimi/sdk/core/internal/analytics/AnalyticsServiceFactory;", 0)), lVar.h(new PropertyReference1Impl(b.class, BuildConfig.BUILD_TYPE, "getDebug()Lio/mimi/sdk/core/internal/debug/MimiCoreDebugControls;", 0))};
    }

    public b() {
        e eVar = L.f35054a;
        d Main = m.f35302a;
        Zc.d IO = L.f35055b;
        e Default = L.f35054a;
        kotlin.jvm.internal.h.g(Main, "Main");
        kotlin.jvm.internal.h.g(IO, "IO");
        kotlin.jvm.internal.h.g(Default, "Default");
        p031c5.e eVar2 = Qa.b.f4319b;
        this.f31372b = b(new Function1() { // from class: io.mimi.sdk.core.internal.core.MimiCoreImpl$personalizationController$2
            @Override // kotlin.jvm.functions.Function1
            public final Sa.b invoke(g it) {
                kotlin.jvm.internal.h.g(it, "it");
                return (Sa.b) ((i) it).f31415e.getValue();
            }
        });
        this.c = b(new Function1() { // from class: io.mimi.sdk.core.internal.core.MimiCoreImpl$processingController$2
            @Override // kotlin.jvm.functions.Function1
            public final Sa.c invoke(g it) {
                kotlin.jvm.internal.h.g(it, "it");
                return (Sa.c) ((i) it).f31414d.getValue();
            }
        });
        this.f31373d = b(new Function1() { // from class: io.mimi.sdk.core.internal.core.MimiCoreImpl$testsController$2
            @Override // kotlin.jvm.functions.Function1
            public final Sa.e invoke(g it) {
                kotlin.jvm.internal.h.g(it, "it");
                return (Sa.e) ((i) it).c.getValue();
            }
        });
        this.f31374e = b(new Function1() { // from class: io.mimi.sdk.core.internal.core.MimiCoreImpl$userController$2
            @Override // kotlin.jvm.functions.Function1
            public final f invoke(g it) {
                kotlin.jvm.internal.h.g(it, "it");
                return (f) ((i) it).f31413b.getValue();
            }
        });
        b(new Function1() { // from class: io.mimi.sdk.core.internal.core.MimiCoreImpl$groupController$2
            @Override // kotlin.jvm.functions.Function1
            public final Sa.a invoke(g it) {
                kotlin.jvm.internal.h.g(it, "it");
                return (Sa.a) ((i) it).f31416f.getValue();
            }
        });
        this.f31375f = b(new Function1() { // from class: io.mimi.sdk.core.internal.core.MimiCoreImpl$startScenariosUseCase$2
            @Override // kotlin.jvm.functions.Function1
            public final C invoke(g it) {
                kotlin.jvm.internal.h.g(it, "it");
                return (C) ((i) it).f31412a.getValue();
            }
        });
        this.f31376g = b(new Function1() { // from class: io.mimi.sdk.core.internal.core.MimiCoreImpl$clearCoreDataUseCase$2
            @Override // kotlin.jvm.functions.Function1
            public final InterfaceC1850l invoke(g it) {
                kotlin.jvm.internal.h.g(it, "it");
                return (InterfaceC1850l) ((i) it).f31417g.getValue();
            }
        });
        this.f31377h = b(new Function1() { // from class: io.mimi.sdk.core.internal.core.MimiCoreImpl$analyticsServiceFactory$2
            @Override // kotlin.jvm.functions.Function1
            public final io.mimi.sdk.core.internal.analytics.c invoke(g it) {
                kotlin.jvm.internal.h.g(it, "it");
                return (io.mimi.sdk.core.internal.analytics.c) ((i) it).f31418h.getValue();
            }
        });
        this.f31378i = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.core.MimiCoreImpl$trackCoreStartUseCase$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final j invoke() {
                b bVar = this.this$0;
                y[] yVarArr = b.f31370n;
                return new j(bVar.a());
            }
        });
        b(new Function1() { // from class: io.mimi.sdk.core.internal.core.MimiCoreImpl$debug$2
            @Override // kotlin.jvm.functions.Function1
            public final io.mimi.sdk.core.internal.debug.c invoke(g it) {
                kotlin.jvm.internal.h.g(it, "it");
                return (io.mimi.sdk.core.internal.debug.c) ((i) it).f31419i.getValue();
            }
        });
        this.j = G2.a.H(IO, D.e());
        this.k = new io.mimi.sdk.core.c(null, 15);
        this.f31380m = true;
    }

    @Override // kotlinx.coroutines.B
    public final h J() {
        return this.j;
    }

    public final io.mimi.sdk.core.internal.analytics.b a() {
        io.mimi.sdk.core.internal.analytics.c cVar = (io.mimi.sdk.core.internal.analytics.c) this.f31377h.c(f31370n[8]);
        cVar.getClass();
        if (cVar.f31348b.equals("21265E7CE3696FF67A2CF572EC79C5D663E0A9FDDBC27E900A9198B0546AD121")) {
            return (io.mimi.sdk.core.internal.analytics.b) cVar.f31349d.getValue();
        }
        throw new IllegalStateException("This client is not permitted to use Analytics");
    }

    public final c b(Function1 initializer) {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(this) { // from class: io.mimi.sdk.core.internal.core.MimiCoreImpl$requireGraph$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.jvm.internal.MutablePropertyReference0
            public Object get() {
                return ((b) this.receiver).f31371a;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.jvm.internal.MutablePropertyReference0
            public void set(Object obj) {
                ((b) this.receiver).f31371a = (g) obj;
            }
        };
        MimiCoreImpl$requireGraph$2 lazyMessage = new p051dc.a() { // from class: io.mimi.sdk.core.internal.core.MimiCoreImpl$requireGraph$2
            @Override // p051dc.a
            public final String invoke() {
                return "You need to call start(context, environment, clientId, clientSecret) on MimiCore.";
            }
        };
        kotlin.jvm.internal.h.g(lazyMessage, "lazyMessage");
        kotlin.jvm.internal.h.g(initializer, "initializer");
        c cVar = new c();
        cVar.f30464a = mutablePropertyReference0Impl;
        cVar.f30465b = lazyMessage;
        cVar.c = initializer;
        return cVar;
    }

    public final void c(Context context, io.mimi.sdk.core.c cVar, Environment environment, io.mimi.sdk.core.internal.debug.a aVar) {
        kotlin.jvm.internal.h.g(environment, "environment");
        ClientCredentials clientCredentials = new ClientCredentials("api-client-ugreen-android", "91f0290521cd1914b20dfdf4d7982a8270367ce8529a7051a14ff7dadd75e38f");
        p051dc.a aVar2 = new p051dc.a() { // from class: io.mimi.sdk.core.internal.core.MimiCoreImpl$start$graph$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.f31380m);
            }
        };
        io.mimi.sdk.core.internal.graph.e eVar = new io.mimi.sdk.core.internal.graph.e(context);
        io.mimi.sdk.core.internal.graph.k kVar = new io.mimi.sdk.core.internal.graph.k(eVar);
        io.mimi.sdk.core.internal.graph.c cVar2 = new io.mimi.sdk.core.internal.graph.c(context, clientCredentials, environment, eVar);
        io.mimi.sdk.core.internal.graph.b bVar = new io.mimi.sdk.core.internal.graph.b(clientCredentials, context, cVar2, kVar, new p103hb.a());
        io.mimi.sdk.core.internal.graph.m mVar = new io.mimi.sdk.core.internal.graph.m(kVar, bVar);
        p095h3.c cVar3 = new p095h3.c(bVar, 11, kVar, false);
        i iVar = new i(new io.mimi.sdk.core.internal.graph.h(eVar, cVar2), new io.mimi.sdk.core.internal.graph.d(mVar, bVar, kVar, new io.mimi.sdk.core.internal.graph.j(eVar, kVar, new P(cVar3, 15)), cVar3), new io.mimi.sdk.core.internal.graph.l(kVar, mVar), new io.mimi.sdk.core.internal.graph.a(context, aVar.f31381a, aVar2, kVar), new io.mimi.sdk.core.internal.debug.b(cVar2));
        p031c5.e eVar2 = Qa.b.f4319b;
        y[] yVarArr = f31370n;
        p031c5.e.t(p031c5.e.y(this, yVarArr[0]).f4320a, 4, "Starting MimiCore with env: " + environment + ", configuration: " + cVar, null);
        Environment environment2 = this.f31379l;
        boolean z10 = (environment2 == null || environment2 == environment) ? false : true;
        this.f31379l = environment;
        this.k = cVar;
        this.f31371a = iVar;
        if (z10) {
            io.mimi.sdk.core.internal.usecase.m mVar2 = (io.mimi.sdk.core.internal.usecase.m) ((InterfaceC1850l) this.f31376g.c(yVarArr[7]));
            mVar2.f31607a.clear();
            Xa.b bVar2 = (Xa.b) mVar2.f31608b;
            bVar2.getClass();
            p031c5.e.t(p031c5.e.y(bVar2, Xa.b.f5763d[0]).f4320a, 2, "clear()", null);
            bVar2.f5765b.f31366a.setItem(null);
        }
        ((io.mimi.sdk.core.internal.usecase.D) ((C) this.f31375f.c(yVarArr[6]))).a(this);
        j jVar = (j) this.f31378i.getValue();
        jVar.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) jVar.f31362a).a(new io.mimi.sdk.core.internal.analytics.g(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.core", E.J())), null);
    }
}
