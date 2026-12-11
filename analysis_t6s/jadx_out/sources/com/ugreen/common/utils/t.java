package com.ugreen.common.utils;

import android.view.View;
import androidx.core.view.B;
import androidx.core.view.L0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f27705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f27706b;

    public /* synthetic */ t(boolean z10, Function1 function1) {
        this.f27705a = z10;
        this.f27706b = function1;
    }

    @Override // androidx.core.view.B
    public final L0 onApplyWindowInsets(View v3, L0 l3) {
        kotlin.jvm.internal.h.g(v3, "v");
        p093h0.c cVarG = l3.f12715a.g(519);
        kotlin.jvm.internal.h.f(cVarG, "getInsets(...)");
        v3.setPadding(v3.getPaddingLeft(), cVarG.f30716b, v3.getPaddingRight(), this.f27705a ? cVarG.f30717d : v3.getPaddingBottom());
        Function1 function1 = this.f27706b;
        if (function1 != null) {
            function1.invoke(l3);
        }
        return l3;
    }
}
