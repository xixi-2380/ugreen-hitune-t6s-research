package com.th3rdwave.safeareacontext;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.react.views.view.ReactViewGroup;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends ReactViewGroup implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f26793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f26794b;
    public c c;

    public final void b() {
        a aVarB;
        o oVar = this.f26793a;
        if (oVar == null || (aVarB = h.b(this)) == null) {
            return;
        }
        View rootView = getRootView();
        kotlin.jvm.internal.h.e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        c cVarA = h.a((ViewGroup) rootView, this);
        if (cVarA == null) {
            return;
        }
        if (kotlin.jvm.internal.h.b(this.f26794b, aVarB) && kotlin.jvm.internal.h.b(this.c, cVarA)) {
            return;
        }
        oVar.invoke(this, aVarB, cVarA);
        this.f26794b = aVarB;
        this.c = cVarA;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        b();
        return true;
    }

    public final void setOnInsetsChangeHandler(o oVar) {
        this.f26793a = oVar;
        b();
    }
}
