package androidx.compose.material3;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: androidx.compose.material3.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0558e1 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f10149b;
    public final /* synthetic */ p051dc.a c;

    public ViewOnAttachStateChangeListenerC0558e1(View view, p051dc.a aVar) {
        this.f10149b = view;
        this.c = aVar;
        view.addOnAttachStateChangeListener(this);
        if (this.f10148a || !view.isAttachedToWindow()) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        this.f10148a = true;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.c.invoke();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        if (this.f10148a) {
            return;
        }
        View view2 = this.f10149b;
        if (view2.isAttachedToWindow()) {
            view2.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f10148a = true;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        if (this.f10148a) {
            this.f10149b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.f10148a = false;
        }
    }
}
