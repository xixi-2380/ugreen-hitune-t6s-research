package io.mimi.sdk.profile.cards;

import androidx.p011lifecycle.A;
import androidx.p011lifecycle.i0;
import com.ugreen.uikit.dialog.C1708g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.G0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f31754d = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(i.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Na.c f31755b;
    public final G0 c;

    public i() {
        Sa.e testsController = io.mimi.sdk.core.d.f31337b.d();
        kotlin.jvm.internal.h.g(testsController, "testsController");
        this.f31755b = new Na.c(6);
        p031c5.e eVar = Qa.b.f4319b;
        h hVar = new h(new io.mimi.sdk.profile.usecase.h(new C1708g(new io.mimi.sdk.profile.onboarding.g(io.mimi.sdk.common.observable.e.a(((fb.a) testsController).f30396g), 12), 8), 1), this);
        D0.a aVarJ = A.j(this);
        p031c5.e eVar2 = Qa.b.f4319b;
        this.c = io.mimi.sdk.profile.o.a(hVar, aVarJ, d.f31749a, p031c5.e.y(this, f31754d[0]));
    }
}
