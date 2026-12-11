package androidx.core.view;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class X {
    public static L0 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        L0 l0G = L0.g(null, rootWindowInsets);
        I0 i3 = l0G.f12715a;
        i3.t(l0G);
        i3.d(view.getRootView());
        return l0G;
    }

    public static void b(View view, int i3, int i10) {
        view.setScrollIndicators(i3, i10);
    }
}
