package io.mimi.sdk.testflow.shared.environmentmeter;

import android.content.Context;
import io.mimi.hte.AmbientLoudnessRating;
import java.util.Map;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ y[] f32152b = {k.f33897a.h(new PropertyReference1Impl(g.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.hte.c f32153a = io.mimi.hte.c.f31184a;

    public g() {
        p031c5.e eVar = Qa.b.f4319b;
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final boolean a(Context context, Integer num) {
        h.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        h.f(applicationContext, "context.applicationContext");
        this.f32153a.getClass();
        boolean zP = io.mimi.hte.c.p(applicationContext, num);
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(this, f32152b[0]).f4320a, 3, "HteAmbientMonitor setup with deviceId: " + num, null);
        return zP;
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final void b() {
        this.f32153a.getClass();
        io.mimi.hte.c.w();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final boolean c() {
        this.f32153a.getClass();
        return io.mimi.hte.c.l();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final void d() {
        this.f32153a.getClass();
        io.mimi.hte.c.x();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final boolean e() {
        this.f32153a.getClass();
        return io.mimi.hte.c.v();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final Map f() {
        this.f32153a.getClass();
        JSONObject jSONObjectI = io.mimi.hte.c.i();
        if (jSONObjectI == null) {
            return null;
        }
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(this, f32152b[0]).f4320a, 3, "Retrieved Noise Report from AmbientMonitor: " + jSONObjectI, null);
        return io.mimi.sdk.testflow.util.d.c(jSONObjectI);
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final AmbientLoudnessRating g() {
        this.f32153a.getClass();
        return io.mimi.hte.c.e();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final void h() {
        this.f32153a.getClass();
        io.mimi.hte.c.a();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final boolean i() {
        this.f32153a.getClass();
        return io.mimi.hte.c.s();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final void j() {
        this.f32153a.getClass();
        io.mimi.hte.c.t();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final float k() {
        this.f32153a.getClass();
        return io.mimi.hte.c.d();
    }
}
