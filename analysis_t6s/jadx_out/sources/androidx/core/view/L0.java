package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class L0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final L0 f12714b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I0 f12715a;

    static {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            f12714b = H0.f12706s;
        } else if (i3 >= 30) {
            f12714b = G0.f12705r;
        } else {
            f12714b = I0.f12709b;
        }
    }

    public L0(WindowInsets windowInsets) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            this.f12715a = new H0(this, windowInsets);
            return;
        }
        if (i3 >= 30) {
            this.f12715a = new G0(this, windowInsets);
            return;
        }
        if (i3 >= 29) {
            this.f12715a = new F0(this, windowInsets);
        } else if (i3 >= 28) {
            this.f12715a = new E0(this, windowInsets);
        } else {
            this.f12715a = new D0(this, windowInsets);
        }
    }

    public static p093h0.c e(p093h0.c cVar, int i3, int i10, int i11, int i12) {
        int iMax = Math.max(0, cVar.f30715a - i3);
        int iMax2 = Math.max(0, cVar.f30716b - i10);
        int iMax3 = Math.max(0, cVar.c - i11);
        int iMax4 = Math.max(0, cVar.f30717d - i12);
        return (iMax == i3 && iMax2 == i10 && iMax3 == i11 && iMax4 == i12) ? cVar : p093h0.c.b(iMax, iMax2, iMax3, iMax4);
    }

    public static L0 g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        L0 l3 = new L0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            L0 l0A = X.a(view);
            I0 i3 = l3.f12715a;
            i3.t(l0A);
            i3.d(view.getRootView());
            i3.v(view.getWindowSystemUiVisibility());
        }
        return l3;
    }

    public final int a() {
        return this.f12715a.l().f30717d;
    }

    public final int b() {
        return this.f12715a.l().f30715a;
    }

    public final int c() {
        return this.f12715a.l().c;
    }

    public final int d() {
        return this.f12715a.l().f30716b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof L0) {
            return Objects.equals(this.f12715a, ((L0) obj).f12715a);
        }
        return false;
    }

    public final WindowInsets f() {
        I0 i3 = this.f12715a;
        if (i3 instanceof C0) {
            return ((C0) i3).c;
        }
        return null;
    }

    public final int hashCode() {
        I0 i3 = this.f12715a;
        if (i3 == null) {
            return 0;
        }
        return i3.hashCode();
    }

    public L0(L0 l3) {
        if (l3 != null) {
            I0 i3 = l3.f12715a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34 && (i3 instanceof H0)) {
                this.f12715a = new H0(this, (H0) i3);
            } else if (i10 >= 30 && (i3 instanceof G0)) {
                this.f12715a = new G0(this, (G0) i3);
            } else if (i10 >= 29 && (i3 instanceof F0)) {
                this.f12715a = new F0(this, (F0) i3);
            } else if (i10 >= 28 && (i3 instanceof E0)) {
                this.f12715a = new E0(this, (E0) i3);
            } else if (i3 instanceof D0) {
                this.f12715a = new D0(this, (D0) i3);
            } else if (i3 instanceof C0) {
                this.f12715a = new C0(this, (C0) i3);
            } else {
                this.f12715a = new I0(this);
            }
            i3.e(this);
            return;
        }
        this.f12715a = new I0(this);
    }
}
