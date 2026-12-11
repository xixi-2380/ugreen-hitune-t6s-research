package androidx.core.view;

import Y0.C0290p;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: androidx.core.view.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0882k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f12765a;

    public C0882k0(View view) {
        this.f12765a = new WeakReference(view);
    }

    public final void a(float f10) {
        View view = (View) this.f12765a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
    }

    public final void b() {
        View view = (View) this.f12765a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j) {
        View view = (View) this.f12765a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    public final void d(InterfaceC0884l0 interfaceC0884l0) {
        View view = (View) this.f12765a.get();
        if (view != null) {
            if (interfaceC0884l0 != null) {
                view.animate().setListener(new C0290p(interfaceC0884l0, 1, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(float f10) {
        View view = (View) this.f12765a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
    }
}
