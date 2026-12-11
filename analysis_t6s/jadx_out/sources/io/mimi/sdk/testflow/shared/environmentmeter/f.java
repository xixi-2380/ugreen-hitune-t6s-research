package io.mimi.sdk.testflow.shared.environmentmeter;

import android.content.Context;
import io.mimi.hte.AmbientLoudnessRating;
import java.util.Map;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f32151a = new g();

    static {
        k.f33897a.h(new PropertyReference1Impl(f.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0));
    }

    public f() {
        p031c5.e eVar = Qa.b.f4319b;
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final boolean a(Context context, Integer num) {
        h.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        h.f(applicationContext, "context.applicationContext");
        return this.f32151a.a(applicationContext, num);
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final void b() {
        this.f32151a.b();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final boolean c() {
        return this.f32151a.c();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final void d() {
        this.f32151a.d();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final boolean e() {
        return this.f32151a.e();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final Map f() {
        return this.f32151a.f();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final AmbientLoudnessRating g() {
        return this.f32151a.g();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final void h() {
        this.f32151a.h();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final boolean i() {
        return this.f32151a.i();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final void j() {
        this.f32151a.j();
    }

    @Override // io.mimi.sdk.testflow.shared.environmentmeter.a
    public final float k() {
        return this.f32151a.k();
    }
}
