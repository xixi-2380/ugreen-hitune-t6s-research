package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class L0 extends G0 implements H0 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final Method f7672D;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public com.google.android.exoplayer2.P f7673C;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f7672D = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // androidx.appcompat.widget.H0
    public final void k(p167n.j jVar, MenuItem menuItem) {
        com.google.android.exoplayer2.P p3 = this.f7673C;
        if (p3 != null) {
            p3.k(jVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.H0
    public final void n(p167n.j jVar, p167n.l lVar) {
        com.google.android.exoplayer2.P p3 = this.f7673C;
        if (p3 != null) {
            p3.n(jVar, lVar);
        }
    }

    @Override // androidx.appcompat.widget.G0
    public final C0354u0 o(Context context, boolean z10) {
        K0 k0 = new K0(context, z10);
        k0.setHoverListener(this);
        return k0;
    }
}
