package io.mimi.sdk.profile.usecase;

import com.ugreen.uikit.dialog.C1708g;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.z0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.unisdk.h6magic.utlis.f f32027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.ugreen.unisdk.h6magic.utlis.g f32028b;

    public r() {
        io.mimi.sdk.core.d dVar = io.mimi.sdk.core.d.f31337b;
        com.ugreen.unisdk.h6magic.utlis.f fVar = new com.ugreen.unisdk.h6magic.utlis.f(dVar.d());
        com.ugreen.unisdk.h6magic.utlis.g gVar = new com.ugreen.unisdk.h6magic.utlis.g(dVar.e());
        this.f32027a = fVar;
        this.f32028b = gVar;
    }

    public final InterfaceC2082i a() {
        return AbstractC2086k.j(new z0(new C1708g(new io.mimi.sdk.profile.onboarding.g(io.mimi.sdk.common.observable.e.a(((io.mimi.sdk.core.internal.user.a) ((Sa.f) this.f32028b.f29948b)).f31629h), 13), 9), new C1708g(new io.mimi.sdk.profile.onboarding.g(io.mimi.sdk.common.observable.e.a(((fb.a) ((Sa.e) this.f32027a.f29946b)).f30396g), 12), 8), new OnboardingDetectionUseCaseImpl$invoke$1(this, null)));
    }
}
