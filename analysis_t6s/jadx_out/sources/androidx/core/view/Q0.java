package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0880j0 f12727a;

    public Q0(Window window, View view) {
        G1.b bVar = new G1.b(view);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            this.f12727a = new P0(window, bVar);
            return;
        }
        if (i3 >= 30) {
            this.f12727a = new O0(window, bVar);
        } else if (i3 >= 26) {
            this.f12727a = new N0(window, bVar);
        } else {
            this.f12727a = new M0(window, bVar);
        }
    }
}
