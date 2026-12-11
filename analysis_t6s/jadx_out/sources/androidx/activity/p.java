package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.Lifecycle$Event;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class p extends Dialog implements androidx.p011lifecycle.C, H, androidx.p012savedstate.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.p011lifecycle.E f7478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.p012savedstate.g f7479b;
    public final F c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, int i3) {
        super(context, i3);
        kotlin.jvm.internal.h.g(context, "context");
        this.f7479b = new androidx.p012savedstate.g(this);
        this.c = new F(new RunnableC0310m(this, 3));
    }

    public static void a(p pVar) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.h.g(view, "view");
        b();
        super.addContentView(view, layoutParams);
    }

    public final void b() {
        Window window = getWindow();
        kotlin.jvm.internal.h.d(window);
        View decorView = window.getDecorView();
        kotlin.jvm.internal.h.f(decorView, "window!!.decorView");
        androidx.p011lifecycle.A.m(decorView, this);
        Window window2 = getWindow();
        kotlin.jvm.internal.h.d(window2);
        View decorView2 = window2.getDecorView();
        kotlin.jvm.internal.h.f(decorView2, "window!!.decorView");
        Q3.l.V(decorView2, this);
        Window window3 = getWindow();
        kotlin.jvm.internal.h.d(window3);
        View decorView3 = window3.getDecorView();
        kotlin.jvm.internal.h.f(decorView3, "window!!.decorView");
        androidx.p012savedstate.i.b(decorView3, this);
    }

    @Override // androidx.p011lifecycle.C
    public final AbstractC0960s getLifecycle() {
        androidx.p011lifecycle.E e10 = this.f7478a;
        if (e10 != null) {
            return e10;
        }
        androidx.p011lifecycle.E e11 = new androidx.p011lifecycle.E(this);
        this.f7478a = e11;
        return e11;
    }

    @Override // androidx.activity.H
    public final F getOnBackPressedDispatcher() {
        return this.c;
    }

    @Override // androidx.p012savedstate.h
    public final androidx.p012savedstate.f getSavedStateRegistry() {
        return this.f7479b.f13664b;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.c.c();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            kotlin.jvm.internal.h.f(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            F f10 = this.c;
            f10.f7430e = onBackInvokedDispatcher;
            f10.d(f10.f7432g);
        }
        this.f7479b.b(bundle);
        androidx.p011lifecycle.E e10 = this.f7478a;
        if (e10 == null) {
            e10 = new androidx.p011lifecycle.E(this);
            this.f7478a = e10;
        }
        e10.f(Lifecycle$Event.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        kotlin.jvm.internal.h.f(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f7479b.c(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        androidx.p011lifecycle.E e10 = this.f7478a;
        if (e10 == null) {
            e10 = new androidx.p011lifecycle.E(this);
            this.f7478a = e10;
        }
        e10.f(Lifecycle$Event.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        androidx.p011lifecycle.E e10 = this.f7478a;
        if (e10 == null) {
            e10 = new androidx.p011lifecycle.E(this);
            this.f7478a = e10;
        }
        e10.f(Lifecycle$Event.ON_DESTROY);
        this.f7478a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i3) {
        b();
        super.setContentView(i3);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        kotlin.jvm.internal.h.g(view, "view");
        b();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.h.g(view, "view");
        b();
        super.setContentView(view, layoutParams);
    }
}
