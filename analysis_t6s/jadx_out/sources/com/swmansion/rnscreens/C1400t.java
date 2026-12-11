package com.swmansion.rnscreens;

import androidx.core.view.AbstractC0888n0;
import androidx.core.view.C0886m0;
import androidx.core.view.I0;
import androidx.core.view.L0;
import androidx.core.view.w0;
import java.util.List;

/* JADX INFO: renamed from: com.swmansion.rnscreens.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1400t extends AbstractC0888n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1401u f26201a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1400t(C1401u c1401u) {
        super(0);
        this.f26201a = c1401u;
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final void onEnd(w0 w0Var) {
        this.f26201a.c = false;
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final L0 onProgress(L0 insets, List runningAnimations) {
        kotlin.jvm.internal.h.g(insets, "insets");
        kotlin.jvm.internal.h.g(runningAnimations, "runningAnimations");
        I0 i3 = insets.f12715a;
        int i10 = i3.g(8).f30717d - i3.g(2).f30717d;
        C1401u c1401u = this.f26201a;
        c1401u.f26205e = i10;
        c1401u.d(c1401u.f26203b, c1401u.getReactHeight(), C1401u.c(c1401u, c1401u.f26204d), c1401u.f26205e);
        return insets;
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final C0886m0 onStart(w0 w0Var, C0886m0 c0886m0) {
        this.f26201a.c = true;
        return c0886m0;
    }
}
