package Y0;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final N f5958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0276b f5959b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f5958a = new O();
        } else {
            f5958a = new N();
        }
        f5959b = new C0276b("translationAlpha", 5, Float.class);
        new C0276b("clipBounds", 6, Rect.class);
    }

    public static void a(View view, int i3, int i10, int i11, int i12) {
        f5958a.Z(view, i3, i10, i11, i12);
    }

    public static void b(View view, int i3) {
        f5958a.U(view, i3);
    }
}
