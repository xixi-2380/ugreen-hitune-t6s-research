package com.google.android.material.internal;

import android.view.View;
import androidx.core.view.B;
import androidx.core.view.L0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f21327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f21328b;

    public l(n nVar, o oVar) {
        this.f21327a = nVar;
        this.f21328b = oVar;
    }

    @Override // androidx.core.view.B
    public final L0 onApplyWindowInsets(View view, L0 l3) {
        o oVar = new o();
        o oVar2 = this.f21328b;
        oVar.f21330a = oVar2.f21330a;
        oVar.f21331b = oVar2.f21331b;
        oVar.c = oVar2.c;
        oVar.f21332d = oVar2.f21332d;
        return this.f21327a.e(view, l3, oVar);
    }
}
