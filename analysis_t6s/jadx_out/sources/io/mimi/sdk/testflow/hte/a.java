package io.mimi.sdk.testflow.hte;

import androidx.fragment.app.M;
import com.google.android.exoplayer2.P;
import com.swmansion.rnscreens.Y;
import io.mimi.hte.EarSideType;
import io.mimi.hte.TestScriptType;
import io.mimi.hte.TestStatusType;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import org.json.JSONObject;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f32095e = {k.f33897a.h(new PropertyReference1Impl(a.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f32096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lambda f32097b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final P f32098d;

    /* JADX WARN: Multi-variable type inference failed */
    public a(j jVar, p051dc.a aVar, int i3, P p3) {
        this.f32096a = jVar;
        this.f32097b = (Lambda) aVar;
        this.c = i3;
        this.f32098d = p3;
        p031c5.e eVar = Qa.b.f4319b;
        Qa.b bVarK = k();
        p031c5.e.t(bVarK.f4320a, 3, B.b(i3, "Creating with original volume: "), null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v4, types: [dc.a, kotlin.jvm.internal.Lambda] */
    @Override // io.mimi.sdk.testflow.hte.c
    public final Object a(ContinuationImpl continuationImpl) {
        AutomaticVolumeAdjustingHearingTestEngine$start$1 automaticVolumeAdjustingHearingTestEngine$start$1;
        if (continuationImpl instanceof AutomaticVolumeAdjustingHearingTestEngine$start$1) {
            automaticVolumeAdjustingHearingTestEngine$start$1 = (AutomaticVolumeAdjustingHearingTestEngine$start$1) continuationImpl;
            int i3 = automaticVolumeAdjustingHearingTestEngine$start$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                automaticVolumeAdjustingHearingTestEngine$start$1.label = i3 - Integer.MIN_VALUE;
            } else {
                automaticVolumeAdjustingHearingTestEngine$start$1 = new AutomaticVolumeAdjustingHearingTestEngine$start$1(this, continuationImpl);
            }
        } else {
            automaticVolumeAdjustingHearingTestEngine$start$1 = new AutomaticVolumeAdjustingHearingTestEngine$start$1(this, continuationImpl);
        }
        Object obj = automaticVolumeAdjustingHearingTestEngine$start$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = automaticVolumeAdjustingHearingTestEngine$start$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        p031c5.e.t(k().f4320a, 3, "start()", null);
        Qa.b bVarK = k();
        StringBuilder sb2 = new StringBuilder("setHearingTestVolume() - changing from current: ");
        P p3 = this.f32098d;
        sb2.append(((Y) p3.f20693b).d());
        sb2.append(" -> desiredVolume: ");
        ?? r8 = this.f32097b;
        sb2.append(((Number) r8.invoke()).intValue());
        p031c5.e.t(bVarK.f4320a, 3, sb2.toString(), null);
        p3.j(((Number) r8.invoke()).intValue());
        automaticVolumeAdjustingHearingTestEngine$start$1.label = 1;
        Object objA = this.f32096a.a(automaticVolumeAdjustingHearingTestEngine$start$1);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final TestStatusType b() {
        return this.f32096a.b();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final double c() {
        return this.f32096a.c();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void d(Function1 function1) {
        this.f32096a.d(function1);
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final JSONObject e() {
        return this.f32096a.e();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final Object f() {
        p031c5.e.t(k().f4320a, 3, "stop()", null);
        Object objF = this.f32096a.f();
        Qa.b bVarK = k();
        StringBuilder sb2 = new StringBuilder("restoreOriginalVolume() - reset current: ");
        P p3 = this.f32098d;
        sb2.append(((Y) p3.f20693b).d());
        sb2.append(" -> originalVolume: ");
        int i3 = this.c;
        sb2.append(i3);
        p031c5.e.t(bVarK.f4320a, 3, sb2.toString(), null);
        p3.j(i3);
        return objF;
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void g(io.mimi.hte.e mode) {
        kotlin.jvm.internal.h.g(mode, "mode");
        this.f32096a.g(mode);
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final String getVersion() {
        return this.f32096a.getVersion();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void h(boolean z10) {
        this.f32096a.h(z10);
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final float i() {
        return this.f32096a.i();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void j(M m2, TestScriptType testScriptType, EarSideType earSideType) throws Exception {
        kotlin.jvm.internal.h.g(testScriptType, "testScriptType");
        kotlin.jvm.internal.h.g(earSideType, "earSideType");
        this.f32096a.j(m2, testScriptType, earSideType);
    }

    public final Qa.b k() {
        p031c5.e eVar = Qa.b.f4319b;
        return p031c5.e.y(this, f32095e[0]);
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void reset() {
        this.f32096a.reset();
    }

    @Override // io.mimi.sdk.testflow.hte.c
    public final void shutdown() {
        this.f32096a.shutdown();
    }
}
