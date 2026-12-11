package androidx.activity;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.M0;
import androidx.core.view.N0;
import androidx.core.view.O0;
import androidx.core.view.P0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class u extends t {
    @Override // androidx.activity.s, F0.a
    public void c0(M statusBarStyle, M navigationBarStyle, Window window, View view, boolean z10, boolean z11) {
        AbstractC0880j0 n6;
        kotlin.jvm.internal.h.g(statusBarStyle, "statusBarStyle");
        kotlin.jvm.internal.h.g(navigationBarStyle, "navigationBarStyle");
        kotlin.jvm.internal.h.g(window, "window");
        kotlin.jvm.internal.h.g(view, "view");
        AbstractC0880j0.k(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(true);
        G1.b bVar = new G1.b(view);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            n6 = new P0(window, bVar);
        } else if (i3 >= 30) {
            n6 = new O0(window, bVar);
        } else {
            n6 = i3 >= 26 ? new N0(window, bVar) : new M0(window, bVar);
        }
        n6.j(!z10);
        n6.i(true ^ z11);
    }
}
