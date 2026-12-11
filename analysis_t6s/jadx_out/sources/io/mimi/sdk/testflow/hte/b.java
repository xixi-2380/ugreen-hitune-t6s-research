package io.mimi.sdk.testflow.hte;

import androidx.fragment.app.M;
import io.mimi.hte.EarSideType;
import io.mimi.hte.TestScriptType;
import io.mimi.hte.TestStatusType;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f32099d = {k.f33897a.h(new PropertyReference1Impl(b.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f32100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f32101b;
    public final Wa.a c;

    public b(j jVar, i iVar, Wa.a aVar) {
        this.f32100a = jVar;
        this.f32101b = iVar;
        this.c = aVar;
        p031c5.e eVar = Qa.b.f4319b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ca, code lost:
    
        if (r9 == r1) goto L29;
     */
    @Override // io.mimi.sdk.testflow.hte.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.testflow.hte.b.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final TestStatusType b() {
        return this.f32100a.b();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final double c() {
        return this.f32100a.c();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void d(Function1 function1) {
        this.f32100a.d(function1);
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final JSONObject e() {
        return this.f32100a.e();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final Object f() {
        Object objF = this.f32100a.f();
        Function1 function1 = new Function1() { // from class: io.mimi.sdk.testflow.hte.ConnectedHeadphoneSequenceHearingTestEngine$stop$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m622invoke(((Result) obj).getValue());
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m622invoke(Object obj) {
                b bVar = this.this$0;
                y[] yVarArr = b.f32099d;
                bVar.getClass();
                p031c5.e eVar = Qa.b.f4319b;
                p031c5.e.t(p031c5.e.y(bVar, b.f32099d[0]).f4320a, 4, "HtApplicatorSequenceExecutor stop result: " + ((Object) Result.m716toStringimpl(obj)), null);
            }
        };
        i iVar = this.f32101b;
        p031c5.e.t(iVar.a().f4320a, 3, "Performing HtEndSequence. Cancelling end sequence job if it exists. - Job: " + iVar.c, null);
        x0 x0Var = iVar.c;
        if (x0Var != null) {
            x0Var.a(null);
        }
        p031c5.e.t(iVar.a().f4320a, 3, "Creating new end sequence job.", null);
        iVar.c = D.A(iVar.f32115b, null, null, new HtSequenceExecutorOrchestrator$performHtEndSequence$2(iVar, function1, this.c, null), 3);
        return objF;
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void g(io.mimi.hte.e mode) {
        kotlin.jvm.internal.h.g(mode, "mode");
        this.f32100a.g(mode);
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final String getVersion() {
        return this.f32100a.getVersion();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void h(boolean z10) {
        this.f32100a.h(z10);
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final float i() {
        return this.f32100a.i();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void j(M m2, TestScriptType testScriptType, EarSideType earSideType) throws Exception {
        kotlin.jvm.internal.h.g(testScriptType, "testScriptType");
        kotlin.jvm.internal.h.g(earSideType, "earSideType");
        this.f32100a.j(m2, testScriptType, earSideType);
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void reset() {
        this.f32100a.reset();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void shutdown() {
        this.f32100a.shutdown();
    }
}
