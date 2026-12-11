package com.ugreen.common.utils;

import C4.C0168c;
import android.content.Context;
import android.view.View;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0888n0;
import androidx.core.view.L0;
import androidx.core.view.X;
import androidx.core.view.w0;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends AbstractC0888n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0168c f27698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f27699b;
    public final /* synthetic */ com.facebook.react.devsupport.f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f27700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27701e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(C0168c c0168c, View view, com.facebook.react.devsupport.f fVar, Context context, String str) {
        super(0);
        this.f27698a = c0168c;
        this.f27699b = view;
        this.c = fVar;
        this.f27700d = context;
        this.f27701e = str;
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final void onEnd(w0 w0Var) {
        if ((w0Var.f12802a.c() & 8) != 0) {
            C0168c c0168c = this.f27698a;
            if (c0168c.f591a) {
                return;
            }
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            View view = this.f27699b;
            L0 l0A = X.a(view);
            if (l0A == null || !l0A.f12715a.q(8)) {
                c0168c.f591a = true;
                q.f27702a.removeCallbacks(this.c);
                AbstractC0872f0.q(view, null);
                q.a(this.f27700d, this.f27701e);
            }
        }
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final L0 onProgress(L0 insets, List runningAnimations) {
        kotlin.jvm.internal.h.g(insets, "insets");
        kotlin.jvm.internal.h.g(runningAnimations, "runningAnimations");
        return insets;
    }
}
