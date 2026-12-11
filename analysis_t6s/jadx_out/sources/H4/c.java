package H4;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.B1;
import androidx.appcompat.widget.C1;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.A0;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.B;
import androidx.core.view.B0;
import androidx.core.view.I0;
import androidx.core.view.L0;
import androidx.core.view.X;
import androidx.core.view.x0;
import androidx.core.view.y0;
import androidx.core.view.z0;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.ugreen.iot.R;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.WeakHashMap;
import p107i.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2423b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f2422a = i3;
        this.f2423b = obj;
    }

    @Override // androidx.core.view.B
    public final L0 onApplyWindowInsets(View view, L0 l3) {
        L0 l10;
        int i3;
        boolean z10;
        L0 l0B;
        B0 y0Var;
        boolean z11;
        int i10 = this.f2422a;
        boolean z12 = true;
        Object obj = this.f2423b;
        switch (i10) {
            case 0:
                boolean z13 = false;
                AppBarLayout appBarLayout = (AppBarLayout) obj;
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                l10 = appBarLayout.getFitsSystemWindows() ? l3 : null;
                if (!Objects.equals(appBarLayout.f20989g, l10)) {
                    appBarLayout.f20989g = l10;
                    if (appBarLayout.f21002v != null && appBarLayout.getTopInset() > 0) {
                        z13 = true;
                    }
                    appBarLayout.setWillNotDraw(!z13);
                    appBarLayout.requestLayout();
                }
                return l3;
            case 1:
                CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) obj;
                WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                l10 = collapsingToolbarLayout.getFitsSystemWindows() ? l3 : null;
                if (!Objects.equals(collapsingToolbarLayout.f21007A, l10)) {
                    collapsingToolbarLayout.f21007A = l10;
                    collapsingToolbarLayout.requestLayout();
                }
                return l3.f12715a.c();
            case 2:
                M4.i iVar = (M4.i) obj;
                M4.h hVar = iVar.f3383m;
                if (hVar != null) {
                    iVar.f3378f.f21081W.remove(hVar);
                }
                M4.h hVar2 = new M4.h(iVar.f3381i, l3);
                iVar.f3383m = hVar2;
                hVar2.e(iVar.getWindow());
                iVar.f3378f.w(iVar.f3383m);
                return l3;
            case 3:
                I0 i11 = l3.f12715a;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj;
                if (!Objects.equals(coordinatorLayout.f12656m, l3)) {
                    coordinatorLayout.f12656m = l3;
                    boolean z14 = l3.d() > 0;
                    coordinatorLayout.f12657n = z14;
                    coordinatorLayout.setWillNotDraw(!z14 && coordinatorLayout.getBackground() == null);
                    if (!i11.o()) {
                        int childCount = coordinatorLayout.getChildCount();
                        for (int i12 = 0; i12 < childCount; i12++) {
                            View childAt = coordinatorLayout.getChildAt(i12);
                            WeakHashMap weakHashMap3 = AbstractC0872f0.f12745a;
                            if (!childAt.getFitsSystemWindows() || ((p026c0.e) childAt.getLayoutParams()).f13951a == null || !i11.o()) {
                            }
                        }
                    }
                    coordinatorLayout.requestLayout();
                }
                return l3;
            case 4:
                p060e5.f fVar = (p060e5.f) obj;
                fVar.f30231m = l3.a();
                fVar.f30232n = l3.b();
                fVar.f30233o = l3.c();
                fVar.f();
                return l3;
            default:
                int iD = l3.d();
                y yVar = (y) obj;
                Context context = yVar.k;
                int iD2 = l3.d();
                ActionBarContextView actionBarContextView = yVar.f31044v;
                if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    i3 = 0;
                    z10 = false;
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) yVar.f31044v.getLayoutParams();
                    if (yVar.f31044v.isShown()) {
                        if (yVar.f31029c0 == null) {
                            yVar.f31029c0 = new Rect();
                            yVar.f31030d0 = new Rect();
                        }
                        Rect rect = yVar.f31029c0;
                        Rect rect2 = yVar.f31030d0;
                        rect.set(l3.b(), l3.d(), l3.c(), l3.a());
                        ViewGroup viewGroup = yVar.f31002A;
                        if (Build.VERSION.SDK_INT >= 29) {
                            boolean z15 = C1.f7615a;
                            B1.a(viewGroup, rect, rect2);
                        } else {
                            if (!C1.f7615a) {
                                C1.f7615a = true;
                                try {
                                    Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                                    C1.f7616b = declaredMethod;
                                    if (!declaredMethod.isAccessible()) {
                                        C1.f7616b.setAccessible(true);
                                    }
                                } catch (NoSuchMethodException unused) {
                                    Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                                }
                            }
                            Method method = C1.f7616b;
                            if (method != null) {
                                try {
                                    method.invoke(viewGroup, rect, rect2);
                                } catch (Exception e10) {
                                    Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e10);
                                }
                            }
                        }
                        int i13 = rect.top;
                        int i14 = rect.left;
                        int i15 = rect.right;
                        ViewGroup viewGroup2 = yVar.f31002A;
                        WeakHashMap weakHashMap4 = AbstractC0872f0.f12745a;
                        L0 l0A = X.a(viewGroup2);
                        int iB = l0A == null ? 0 : l0A.b();
                        int iC = l0A == null ? 0 : l0A.c();
                        if (marginLayoutParams.topMargin == i13 && marginLayoutParams.leftMargin == i14 && marginLayoutParams.rightMargin == i15) {
                            z11 = false;
                        } else {
                            marginLayoutParams.topMargin = i13;
                            marginLayoutParams.leftMargin = i14;
                            marginLayoutParams.rightMargin = i15;
                            z11 = true;
                        }
                        if (i13 <= 0 || yVar.f31004C != null) {
                            View view2 = yVar.f31004C;
                            if (view2 != null) {
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                                int i16 = marginLayoutParams2.height;
                                int i17 = marginLayoutParams.topMargin;
                                if (i16 != i17 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                                    marginLayoutParams2.height = i17;
                                    marginLayoutParams2.leftMargin = iB;
                                    marginLayoutParams2.rightMargin = iC;
                                    yVar.f31004C.setLayoutParams(marginLayoutParams2);
                                }
                            }
                        } else {
                            View view3 = new View(context);
                            yVar.f31004C = view3;
                            view3.setVisibility(8);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                            layoutParams.leftMargin = iB;
                            layoutParams.rightMargin = iC;
                            yVar.f31002A.addView(yVar.f31004C, -1, layoutParams);
                        }
                        View view4 = yVar.f31004C;
                        z12 = view4 != null;
                        if (z12 && view4.getVisibility() != 0) {
                            View view5 = yVar.f31004C;
                            view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                        }
                        if (!yVar.f31009H && z12) {
                            iD2 = 0;
                        }
                        z10 = z12;
                        z12 = z11;
                        i3 = 0;
                        break;
                    } else {
                        i3 = 0;
                        if (marginLayoutParams.topMargin != 0) {
                            marginLayoutParams.topMargin = 0;
                            z10 = false;
                        } else {
                            z10 = false;
                            z12 = false;
                        }
                    }
                    if (z12) {
                        yVar.f31044v.setLayoutParams(marginLayoutParams);
                    }
                }
                View view6 = yVar.f31004C;
                if (view6 != null) {
                    if (!z10) {
                        i3 = 8;
                    }
                    view6.setVisibility(i3);
                }
                if (iD != iD2) {
                    int iB2 = l3.b();
                    int iC2 = l3.c();
                    int iA = l3.a();
                    l3.getClass();
                    int i18 = Build.VERSION.SDK_INT;
                    if (i18 >= 34) {
                        y0Var = new A0(l3);
                    } else if (i18 >= 30) {
                        y0Var = new z0(l3);
                    } else {
                        y0Var = i18 >= 29 ? new y0(l3) : new x0(l3);
                    }
                    y0Var.g(p093h0.c.b(iB2, iD2, iC2, iA));
                    l0B = y0Var.b();
                } else {
                    l0B = l3;
                }
                return AbstractC0872f0.j(view, l0B);
        }
    }
}
