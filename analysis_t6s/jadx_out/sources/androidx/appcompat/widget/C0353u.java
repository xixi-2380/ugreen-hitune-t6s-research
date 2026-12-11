package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* JADX INFO: renamed from: androidx.appcompat.widget.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0353u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f7956b = PorterDuff.Mode.SRC_IN;
    public static C0353u c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public N0 f7957a;

    public static synchronized C0353u a() {
        try {
            if (c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized PorterDuffColorFilter c(int i3, PorterDuff.Mode mode) {
        return N0.e(i3, mode);
    }

    public static synchronized void d() {
        if (c == null) {
            C0353u c0353u = new C0353u();
            c = c0353u;
            c0353u.f7957a = N0.b();
            N0 n6 = c.f7957a;
            He.d dVar = new He.d(6);
            synchronized (n6) {
                n6.f7696e = dVar;
            }
        }
    }

    public static void e(Drawable drawable, k1 k1Var, int[] iArr) {
        PorterDuff.Mode mode = N0.f7690f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z10 = k1Var.f7886b;
        if (!z10 && !k1Var.f7885a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterE = null;
        ColorStateList colorStateList = z10 ? (ColorStateList) k1Var.c : null;
        PorterDuff.Mode mode2 = k1Var.f7885a ? (PorterDuff.Mode) k1Var.f7887d : N0.f7690f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterE = N0.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterE);
    }

    public final synchronized Drawable b(int i3, Context context) {
        return this.f7957a.c(i3, context);
    }
}
