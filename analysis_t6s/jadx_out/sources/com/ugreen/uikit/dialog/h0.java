package com.ugreen.uikit.dialog;

import android.R;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.AbstractC0880j0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 extends androidx.activity.p {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f29748i = {R.attr.windowIsFloating, R.attr.backgroundDimEnabled, R.attr.backgroundDimAmount};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p051dc.a f29749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j0 f29750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f29751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29753h;

    public h0(Context context, int i3, p051dc.a aVar) {
        super(context, i3);
        this.f29749d = aVar;
    }

    public final void c(View view) {
        this.f29753h = false;
        Context context = getContext();
        kotlin.jvm.internal.h.f(context, "getContext(...)");
        j0 j0Var = new j0(context);
        j0Var.setDialogContent(view);
        j0Var.setScrimAmount(this.f29751f);
        this.f29750e = j0Var;
        boolean z10 = this.f29752g;
        ZytComponentDialog$configureOutsideTouchHandler$1 zytComponentDialog$configureOutsideTouchHandler$1 = new ZytComponentDialog$configureOutsideTouchHandler$1(this);
        j0Var.c = z10;
        j0Var.f29761e = zytComponentDialog$configureOutsideTouchHandler$1;
        if (!z10) {
            j0Var.f29760d = false;
        }
        super.setContentView(j0Var, new ViewGroup.LayoutParams(-1, -1));
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setLayout(-1, -1);
        window.setWindowAnimations(0);
        window.clearFlags(201326594);
        window.addFlags(-2147417856);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.setFitInsetsTypes(0);
            attributes.setFitInsetsSides(0);
            window.setAttributes(attributes);
        }
        window.setSoftInputMode(16);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i3 >= 29) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(false);
        }
        AbstractC0880j0.k(window, false);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (((Boolean) this.f29749d.invoke()).booleanValue()) {
            return;
        }
        super.cancel();
    }

    @Override // androidx.activity.p, android.app.Dialog
    public final void setContentView(int i3) {
        View viewInflate = getLayoutInflater().inflate(i3, (ViewGroup) null);
        kotlin.jvm.internal.h.f(viewInflate, "inflate(...)");
        c(viewInflate);
    }

    @Override // androidx.activity.p, android.app.Dialog
    public final void setContentView(View view) {
        kotlin.jvm.internal.h.g(view, "view");
        c(view);
    }

    @Override // androidx.activity.p, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.h.g(view, "view");
        c(view);
    }
}
