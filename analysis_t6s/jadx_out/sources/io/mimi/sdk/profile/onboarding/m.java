package io.mimi.sdk.profile.onboarding;

import androidx.p011lifecycle.A;
import androidx.p011lifecycle.i0;
import io.mimi.sdk.core.internal.processing.recommendation.detection.C1834b;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.G0;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends i0 implements j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f31821e = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(m.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f31822b;
    public final io.mimi.sdk.profile.usecase.l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G0 f31823d;

    public m() {
        p095h3.c cVar = new p095h3.c(16);
        Sa.e testsController = io.mimi.sdk.core.d.f31337b.d();
        io.mimi.sdk.profile.usecase.m mVar = new io.mimi.sdk.profile.usecase.m();
        kotlin.jvm.internal.h.g(testsController, "testsController");
        this.f31822b = cVar;
        this.c = mVar;
        p031c5.e eVar = Qa.b.f4319b;
        InterfaceC2082i interfaceC2082iJ = AbstractC2086k.j(new C1834b(io.mimi.sdk.common.observable.e.a(((fb.a) testsController).f30396g), this, 9));
        D0.a aVarJ = A.j(this);
        p031c5.e eVar2 = Qa.b.f4319b;
        this.f31823d = io.mimi.sdk.profile.o.a(interfaceC2082iJ, aVarJ, null, p031c5.e.y(this, f31821e[0]));
    }

    @Override // io.mimi.sdk.profile.onboarding.j
    public final void c(String str) {
        this.f31822b.c(str);
    }

    @Override // io.mimi.sdk.profile.onboarding.j
    public final void e() {
        this.f31822b.e();
    }

    @Override // io.mimi.sdk.profile.onboarding.j
    public final void g(String str) {
        this.f31822b.g(str);
    }

    @Override // io.mimi.sdk.profile.onboarding.j
    public final void h(String str) {
        this.f31822b.h(str);
    }
}
