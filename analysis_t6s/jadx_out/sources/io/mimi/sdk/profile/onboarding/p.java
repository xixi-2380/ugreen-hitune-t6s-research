package io.mimi.sdk.profile.onboarding;

import androidx.p011lifecycle.A;
import androidx.p011lifecycle.i0;
import io.mimi.sdk.core.internal.processing.recommendation.detection.C1834b;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Sa.f f31827b;
    public final p176nb.l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1834b f31828d;

    public p() {
        Sa.f userController = io.mimi.sdk.core.d.f31337b.e();
        p176nb.l lVar = new p176nb.l();
        kotlin.jvm.internal.h.g(userController, "userController");
        this.f31827b = userController;
        this.c = lVar;
        this.f31828d = new C1834b(io.mimi.sdk.common.observable.e.a(((io.mimi.sdk.core.internal.user.a) userController).f31629h), this, 10);
    }

    public final void i() {
        D.A(A.j(this), null, null, new UserForcedLogOutViewModel$resolve$1(this, null), 3);
    }
}
