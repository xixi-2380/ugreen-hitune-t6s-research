package com.ugreen.iot.base;

import F9.g0;
import F9.h0;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import androidx.fragment.app.M;
import com.ugreen.uikit.widget.UPageTitleLayout;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ugreen/iot/base/p;", "Lb1/a;", "T", "Lcom/ugreen/iot/ui/fragment/c;", "LF9/h0;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class p<T extends p015b1.a> extends com.ugreen.iot.ui.fragment.c<h0> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g0 f28373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f28374g = kotlin.d.b(new j(this, 3));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p015b1.a f28375h;

    @Override // com.ugreen.iot.ui.fragment.c
    public final p015b1.a l(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return h0.a(layoutInflater, viewGroup);
    }

    @Override // com.ugreen.iot.ui.fragment.c
    public void n() {
        this.f28373f = g0.a(getLayoutInflater());
        p015b1.a aVar = this.f28679b;
        kotlin.jvm.internal.h.d(aVar);
        FrameLayout frameLayout = ((h0) aVar).c;
        g0 g0Var = this.f28373f;
        if (g0Var == null) {
            kotlin.jvm.internal.h.n("actionBinding");
            throw null;
        }
        frameLayout.addView(g0Var.f1919a);
        p015b1.a aVar2 = this.f28679b;
        kotlin.jvm.internal.h.d(aVar2);
        LinearLayout linearLayout = ((h0) aVar2).f1924a;
        l lVar = new l(this, 1);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        W.m(linearLayout, lVar);
        LayoutInflater layoutInflater = getLayoutInflater();
        kotlin.jvm.internal.h.f(layoutInflater, "getLayoutInflater(...)");
        p015b1.a aVarQ = q(layoutInflater);
        this.f28375h = aVarQ;
        g0 g0Var2 = this.f28373f;
        if (g0Var2 == null) {
            kotlin.jvm.internal.h.n("actionBinding");
            throw null;
        }
        g0Var2.f1920b.addView(aVarQ.getRoot());
        ((UPageTitleLayout) this.f28374g.getValue()).setOnBackClickListener(new m(this, 2));
    }

    @Override // com.ugreen.iot.ui.fragment.c, androidx.fragment.app.H
    public final void onDestroyView() {
        this.f28375h = null;
        super.onDestroyView();
    }

    public abstract p015b1.a q(LayoutInflater layoutInflater);

    public void r() {
        M activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
