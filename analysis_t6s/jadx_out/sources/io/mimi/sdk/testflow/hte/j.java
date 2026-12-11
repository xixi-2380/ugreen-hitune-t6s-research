package io.mimi.sdk.testflow.hte;

import androidx.fragment.app.M;
import io.mimi.hte.EarSideType;
import io.mimi.hte.TestScriptType;
import io.mimi.hte.TestStatusType;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.y;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ y[] f32116b = {k.f33897a.h(new PropertyReference1Impl(j.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.hte.c f32117a = io.mimi.hte.c.f31184a;

    public j() {
        p031c5.e eVar = Qa.b.f4319b;
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final Object a(ContinuationImpl continuationImpl) {
        this.f32117a.getClass();
        boolean zR = io.mimi.hte.c.r();
        if (!zR) {
            p031c5.e eVar = Qa.b.f4319b;
            p031c5.e.t(p031c5.e.y(this, f32116b[0]).f4320a, 5, "Failed to start HTE", null);
        }
        return Result.m708constructorimpl(Boolean.valueOf(zR));
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final TestStatusType b() {
        this.f32117a.getClass();
        return io.mimi.hte.c.b();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final double c() {
        this.f32117a.getClass();
        return io.mimi.hte.c.c();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void d(Function1 function1) {
        this.f32117a.getClass();
        io.mimi.hte.c.f31185b = function1;
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final JSONObject e() {
        this.f32117a.getClass();
        return io.mimi.hte.c.f();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final Object f() {
        this.f32117a.getClass();
        io.mimi.hte.c.u();
        return Result.m708constructorimpl(m.f33901a);
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void g(io.mimi.hte.e mode) {
        kotlin.jvm.internal.h.g(mode, "mode");
        this.f32117a.getClass();
        io.mimi.hte.c.n(mode);
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final String getVersion() {
        this.f32117a.getClass();
        return io.mimi.hte.c.j();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void h(boolean z10) {
        this.f32117a.getClass();
        io.mimi.hte.c.o(z10);
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final float i() {
        this.f32117a.getClass();
        return io.mimi.hte.c.g();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void j(M m2, TestScriptType testScriptType, EarSideType earSideType) throws Exception {
        kotlin.jvm.internal.h.g(testScriptType, "testScriptType");
        kotlin.jvm.internal.h.g(earSideType, "earSideType");
        try {
            io.mimi.hte.c.k(this.f32117a, m2, testScriptType, earSideType);
        } catch (Exception e10) {
            p031c5.e eVar = Qa.b.f4319b;
            p031c5.e.t(p031c5.e.y(this, f32116b[0]).f4320a, 5, "Failed to initialize HTE", e10);
            throw e10;
        }
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void reset() {
        this.f32117a.getClass();
        io.mimi.hte.c.m();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void shutdown() {
        this.f32117a.getClass();
        io.mimi.hte.c.q();
    }
}
