package io.mimi.sdk.profile.cards;

import androidx.p011lifecycle.A;
import androidx.p011lifecycle.i0;
import com.ugreen.uikit.dialog.C1708g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.G0;
import kotlinx.coroutines.flow.z0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f31761d = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(o.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Na.c f31762b;
    public final G0 c;

    public o() {
        io.mimi.sdk.core.d dVar = io.mimi.sdk.core.d.f31337b;
        Sa.b personalizationController = (Sa.b) dVar.f31338a.f31369a.f31372b.c(io.mimi.sdk.core.internal.core.b.f31370n[1]);
        kotlin.jvm.internal.h.g(personalizationController, "personalizationController");
        Sa.e testsController = dVar.d();
        kotlin.jvm.internal.h.g(testsController, "testsController");
        this.f31762b = new Na.c(6);
        p031c5.e eVar = Qa.b.f4319b;
        z0 z0Var = new z0(new C1708g(new C1708g(new io.mimi.sdk.profile.onboarding.g(io.mimi.sdk.common.observable.e.a(((ab.a) personalizationController).f7376a), 11), 6), 7), new io.mimi.sdk.profile.usecase.h(new C1708g(new io.mimi.sdk.profile.onboarding.g(io.mimi.sdk.common.observable.e.a(((fb.a) testsController).f30396g), 12), 8), 0), new YourPersonalizationCardViewModel$uiState$1(this, null));
        D0.a aVarJ = A.j(this);
        p031c5.e eVar2 = Qa.b.f4319b;
        this.c = io.mimi.sdk.profile.o.a(z0Var, aVarJ, l.f31759a, p031c5.e.y(this, f31761d[0]));
    }
}
