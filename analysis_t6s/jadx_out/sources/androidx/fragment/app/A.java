package androidx.fragment.app;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H f12870a;

    public A(H h10) {
        this.f12870a = h10;
    }

    @Override // androidx.fragment.app.P
    public final View b(int i3) {
        H h10 = this.f12870a;
        View view = h10.mView;
        if (view != null) {
            return view.findViewById(i3);
        }
        throw new IllegalStateException("Fragment " + h10 + " does not have a view");
    }

    @Override // androidx.fragment.app.P
    public final boolean c() {
        return this.f12870a.mView != null;
    }
}
