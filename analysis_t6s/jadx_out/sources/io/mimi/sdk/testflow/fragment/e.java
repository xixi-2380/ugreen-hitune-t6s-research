package io.mimi.sdk.testflow.fragment;

import Sa.f;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.d0;
import androidx.p011lifecycle.i0;
import io.mimi.sdk.testflow.activity.usecase.h;
import io.mimi.sdk.testflow.activity.usecase.j;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import kotlinx.coroutines.D;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.C2072d;
import kotlinx.coroutines.flow.G0;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f32089b;
    public final io.mimi.sdk.testflow.activity.usecase.c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f32090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U0 f32091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G0 f32092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.channels.f f32093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C2072d f32094h;
    public static final /* synthetic */ y[] j = {k.f33897a.h(new PropertyReference1Impl(e.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final w2.c f32088i = new w2.c(22);
    public static final d0 k = new d0(2);

    public e() {
        this(0);
    }

    public final void i() {
        U0 u3 = this.f32091e;
        u3.getClass();
        u3.l(null, b.f32085a);
        D.A(A.j(this), null, null, new TestFlowInitializationViewModel$fetch$1(this, null), 3);
    }

    public e(int i3) {
        io.mimi.sdk.core.d dVar = io.mimi.sdk.core.d.f31337b;
        f userController = dVar.e();
        io.mimi.sdk.testflow.activity.usecase.e eVar = new io.mimi.sdk.testflow.activity.usecase.e(dVar.d());
        j jVar = new j();
        p031c5.e eVar2 = Qa.b.f4319b;
        kotlin.jvm.internal.h.g(userController, "userController");
        this.f32089b = userController;
        this.c = eVar;
        this.f32090d = jVar;
        U0 u0C = AbstractC2086k.c(b.f32085a);
        this.f32091e = u0C;
        this.f32092f = new G0(u0C);
        kotlinx.coroutines.channels.c cVarA = l.a(-2, 6, null);
        this.f32093g = cVarA;
        this.f32094h = AbstractC2086k.q(cVarA);
        i();
    }
}
