package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class T implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f12948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U f12949b;

    public T(U u3, t0 t0Var) {
        this.f12949b = u3;
        this.f12948a = t0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        t0 t0Var = this.f12948a;
        H h10 = t0Var.c;
        t0Var.k();
        C0933q.j((ViewGroup) h10.mView.getParent(), this.f12949b.f12950a).i();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
