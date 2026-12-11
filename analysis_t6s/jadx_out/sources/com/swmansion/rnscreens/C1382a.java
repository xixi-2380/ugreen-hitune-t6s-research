package com.swmansion.rnscreens;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AbstractC0319c1;
import androidx.appcompat.widget.X0;
import androidx.appcompat.widget.k1;

/* JADX INFO: renamed from: com.swmansion.rnscreens.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1382a extends AbstractC0319c1 {
    public X0 k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public View.OnClickListener f26132l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final k1 f26133m0;

    public C1382a(Context context, H h10) {
        super(context);
        androidx.activity.G g3 = new androidx.activity.G(this, 1);
        k1 k1Var = new k1();
        k1Var.c = h10;
        k1Var.f7887d = g3;
        k1Var.f7886b = true;
        this.f26133m0 = k1Var;
        super.setOnSearchClickListener(new J7.b(this, 3));
        super.setOnCloseListener(new D4.k(this, 22));
        setMaxWidth(Integer.MAX_VALUE);
    }

    public final boolean getOverrideBackAction() {
        return this.f26133m0.f7886b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f7817P) {
            return;
        }
        this.f26133m0.e();
    }

    @Override // androidx.appcompat.widget.AbstractC0319c1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k1 k1Var = this.f26133m0;
        if (k1Var.f7885a) {
            ((androidx.activity.G) k1Var.f7887d).remove();
            k1Var.f7885a = false;
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0319c1
    public void setOnCloseListener(X0 x1) {
        this.k0 = x1;
    }

    @Override // androidx.appcompat.widget.AbstractC0319c1
    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f26132l0 = onClickListener;
    }

    public final void setOverrideBackAction(boolean z10) {
        this.f26133m0.f7886b = z10;
    }

    public final void setText(String text) {
        kotlin.jvm.internal.h.g(text, "text");
        r(text);
    }
}
