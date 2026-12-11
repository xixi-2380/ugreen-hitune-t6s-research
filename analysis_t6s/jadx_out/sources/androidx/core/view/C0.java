package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class C0 extends I0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f12689i = false;
    public static Method j;
    public static Class k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f12690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Field f12691m;
    public final WindowInsets c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p093h0.c[] f12692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p093h0.c f12693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public L0 f12694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p093h0.c f12695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12696h;

    public C0(L0 l3, WindowInsets windowInsets) {
        super(l3);
        this.f12693e = null;
        this.c = windowInsets;
    }

    @SuppressLint({"PrivateApi"})
    private static void B() {
        try {
            j = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            k = cls;
            f12690l = cls.getDeclaredField("mVisibleInsets");
            f12691m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f12690l.setAccessible(true);
            f12691m.setAccessible(true);
        } catch (ReflectiveOperationException e10) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
        }
        f12689i = true;
    }

    public static boolean C(int i3, int i10) {
        return (i3 & 6) == (i10 & 6);
    }

    @SuppressLint({"WrongConstant"})
    private p093h0.c w(int i3, boolean z10) {
        p093h0.c cVarA = p093h0.c.f30714e;
        for (int i10 = 1; i10 <= 512; i10 <<= 1) {
            if ((i3 & i10) != 0) {
                cVarA = p093h0.c.a(cVarA, x(i10, z10));
            }
        }
        return cVarA;
    }

    private p093h0.c y() {
        L0 l3 = this.f12694f;
        return l3 != null ? l3.f12715a.j() : p093h0.c.f30714e;
    }

    private p093h0.c z(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f12689i) {
            B();
        }
        Method method = j;
        if (method != null && k != null && f12690l != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f12690l.get(f12691m.get(objInvoke));
                if (rect != null) {
                    return p093h0.c.b(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e10) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
        }
        return null;
    }

    public boolean A(int i3) {
        if (i3 != 1 && i3 != 2) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 8 && i3 != 128) {
                return true;
            }
        }
        return !x(i3, false).equals(p093h0.c.f30714e);
    }

    @Override // androidx.core.view.I0
    public void d(View view) {
        p093h0.c cVarZ = z(view);
        if (cVarZ == null) {
            cVarZ = p093h0.c.f30714e;
        }
        s(cVarZ);
    }

    @Override // androidx.core.view.I0
    public void e(L0 l3) {
        l3.f12715a.t(this.f12694f);
        p093h0.c cVar = this.f12695g;
        I0 i3 = l3.f12715a;
        i3.s(cVar);
        i3.v(this.f12696h);
    }

    @Override // androidx.core.view.I0
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        C0 c10 = (C0) obj;
        return Objects.equals(this.f12695g, c10.f12695g) && C(this.f12696h, c10.f12696h);
    }

    @Override // androidx.core.view.I0
    public p093h0.c g(int i3) {
        return w(i3, false);
    }

    @Override // androidx.core.view.I0
    public p093h0.c h(int i3) {
        return w(i3, true);
    }

    @Override // androidx.core.view.I0
    public final p093h0.c l() {
        if (this.f12693e == null) {
            WindowInsets windowInsets = this.c;
            this.f12693e = p093h0.c.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f12693e;
    }

    @Override // androidx.core.view.I0
    public L0 n(int i3, int i10, int i11, int i12) {
        B0 y0Var;
        L0 l0G = L0.g(null, this.c);
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 34) {
            y0Var = new A0(l0G);
        } else if (i13 >= 30) {
            y0Var = new z0(l0G);
        } else {
            y0Var = i13 >= 29 ? new y0(l0G) : new x0(l0G);
        }
        y0Var.g(L0.e(l(), i3, i10, i11, i12));
        y0Var.e(L0.e(j(), i3, i10, i11, i12));
        return y0Var.b();
    }

    @Override // androidx.core.view.I0
    public boolean p() {
        return this.c.isRound();
    }

    @Override // androidx.core.view.I0
    @SuppressLint({"WrongConstant"})
    public boolean q(int i3) {
        for (int i10 = 1; i10 <= 512; i10 <<= 1) {
            if ((i3 & i10) != 0 && !A(i10)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.view.I0
    public void r(p093h0.c[] cVarArr) {
        this.f12692d = cVarArr;
    }

    @Override // androidx.core.view.I0
    public void s(p093h0.c cVar) {
        this.f12695g = cVar;
    }

    @Override // androidx.core.view.I0
    public void t(L0 l3) {
        this.f12694f = l3;
    }

    @Override // androidx.core.view.I0
    public void v(int i3) {
        this.f12696h = i3;
    }

    public p093h0.c x(int i3, boolean z10) {
        p093h0.c cVarJ;
        int i10;
        p093h0.c cVar = p093h0.c.f30714e;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 8) {
                    p093h0.c[] cVarArr = this.f12692d;
                    cVarJ = cVarArr != null ? cVarArr[AbstractC0880j0.f(8)] : null;
                    if (cVarJ != null) {
                        return cVarJ;
                    }
                    p093h0.c cVarL = l();
                    p093h0.c cVarY = y();
                    int i11 = cVarL.f30717d;
                    if (i11 > cVarY.f30717d) {
                        return p093h0.c.b(0, 0, 0, i11);
                    }
                    p093h0.c cVar2 = this.f12695g;
                    if (cVar2 != null && !cVar2.equals(cVar) && (i10 = this.f12695g.f30717d) > cVarY.f30717d) {
                        return p093h0.c.b(0, 0, 0, i10);
                    }
                } else {
                    if (i3 == 16) {
                        return k();
                    }
                    if (i3 == 32) {
                        return i();
                    }
                    if (i3 == 64) {
                        return m();
                    }
                    if (i3 == 128) {
                        L0 l3 = this.f12694f;
                        C0885m c0885mF = l3 != null ? l3.f12715a.f() : f();
                        if (c0885mF != null) {
                            int i12 = Build.VERSION.SDK_INT;
                            return p093h0.c.b(i12 >= 28 ? AbstractC0881k.b(c0885mF.f12766a) : 0, i12 >= 28 ? AbstractC0881k.d(c0885mF.f12766a) : 0, i12 >= 28 ? AbstractC0881k.c(c0885mF.f12766a) : 0, i12 >= 28 ? AbstractC0881k.a(c0885mF.f12766a) : 0);
                        }
                    }
                }
            } else {
                if (z10) {
                    p093h0.c cVarY2 = y();
                    p093h0.c cVarJ2 = j();
                    return p093h0.c.b(Math.max(cVarY2.f30715a, cVarJ2.f30715a), 0, Math.max(cVarY2.c, cVarJ2.c), Math.max(cVarY2.f30717d, cVarJ2.f30717d));
                }
                if ((this.f12696h & 2) == 0) {
                    p093h0.c cVarL2 = l();
                    L0 l10 = this.f12694f;
                    cVarJ = l10 != null ? l10.f12715a.j() : null;
                    int iMin = cVarL2.f30717d;
                    if (cVarJ != null) {
                        iMin = Math.min(iMin, cVarJ.f30717d);
                    }
                    return p093h0.c.b(cVarL2.f30715a, 0, cVarL2.c, iMin);
                }
            }
        } else {
            if (z10) {
                return p093h0.c.b(0, Math.max(y().f30716b, l().f30716b), 0, 0);
            }
            if ((this.f12696h & 4) == 0) {
                return p093h0.c.b(0, l().f30716b, 0, 0);
            }
        }
        return cVar;
    }

    public C0(L0 l3, C0 c10) {
        this(l3, new WindowInsets(c10.c));
    }
}
