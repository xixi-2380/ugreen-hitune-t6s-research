package io.mimi.sdk.profile.onboarding;

import androidx.p011lifecycle.i0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Na.a f31812b;
    public final g c;

    public h() {
        Sa.f userController = io.mimi.sdk.core.d.f31337b.e();
        Na.a aVar = new Na.a(7);
        kotlin.jvm.internal.h.g(userController, "userController");
        this.f31812b = aVar;
        this.c = new g(io.mimi.sdk.common.observable.e.a(((io.mimi.sdk.core.internal.user.a) userController).f31629h), 0);
    }
}
