package J7;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.appcompat.widget.d1;
import androidx.core.view.A0;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.B;
import androidx.core.view.B0;
import androidx.core.view.I0;
import androidx.core.view.L0;
import androidx.core.view.W;
import androidx.core.view.x0;
import androidx.core.view.y0;
import androidx.core.view.z0;
import androidx.fragment.app.H;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;
import com.facebook.react.uimanager.ThemedReactContext;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.C1388g;
import com.swmansion.rnscreens.C1389h;
import com.swmansion.rnscreens.C1390i;
import com.swmansion.rnscreens.C1391j;
import com.swmansion.rnscreens.C1395n;
import com.swmansion.rnscreens.C1396o;
import com.swmansion.rnscreens.C1401u;
import com.swmansion.rnscreens.r;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements InterfaceC0966y, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1395n f2952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2953b;
    public p000a.b c = C1390i.c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f2955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f2956f;

    public i(C1395n c1395n) {
        this.f2952a = c1395n;
        this.f2954d = c1395n.getSheetInitialDetentIndex();
        ve.a.T(c1395n.getSheetInitialDetentIndex(), c1395n.getSheetDetents().size());
        g gVar = new g(this, 1);
        this.f2955e = gVar;
        this.f2956f = new g(this, 0);
        c1395n.getFragment();
        H fragment = c1395n.getFragment();
        kotlin.jvm.internal.h.d(fragment);
        fragment.getLifecycle().a(this);
        BottomSheetBehavior<C1395n> sheetBehavior = c1395n.getSheetBehavior();
        if (sheetBehavior == null) {
            throw new IllegalStateException("[RNScreens] Sheet delegate accepts screen with initialized sheet behaviour only.");
        }
        sheetBehavior.w(gVar);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    public static void b(i iVar, BottomSheetBehavior bottomSheetBehavior, p000a.b bVar, int i3) {
        Integer numValueOf;
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        DisplayMetrics displayMetrics;
        if ((i3 & 2) != 0) {
            bVar = C1390i.c;
        }
        int i10 = iVar.f2954d;
        g gVar = iVar.f2956f;
        C1395n c1395n = iVar.f2952a;
        C1396o container = c1395n.getContainer();
        Integer numValueOf2 = null;
        if (container != null) {
            numValueOf = Integer.valueOf(container.getHeight());
        } else {
            ThemedReactContext reactContext = c1395n.getReactContext();
            Resources resources = reactContext.getResources();
            if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                numValueOf = Integer.valueOf(displayMetrics.heightPixels);
            } else if (Build.VERSION.SDK_INT >= 30) {
                Object systemService = reactContext.getSystemService("window");
                WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
                if (windowManager == null || (currentWindowMetrics = windowManager.getCurrentWindowMetrics()) == null || (bounds = currentWindowMetrics.getBounds()) == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(bounds.height());
                }
            } else {
                numValueOf = null;
            }
        }
        if (numValueOf == null) {
            throw new IllegalStateException("[RNScreens] Failed to find window height during bottom sheet behaviour configuration");
        }
        bottomSheetBehavior.L(true);
        bottomSheetBehavior.f21070K = true;
        bottomSheetBehavior.w(iVar.f2955e);
        C1401u footer = c1395n.getFooter();
        if (footer != null) {
            footer.f(bottomSheetBehavior);
        }
        if (bVar instanceof C1390i) {
            int size = c1395n.getSheetDetents().size();
            if (size != 1) {
                if (size == 2) {
                    p195p6.a.I(bottomSheetBehavior, Integer.valueOf(ve.a.T(i10, c1395n.getSheetDetents().size())), Integer.valueOf((int) (c1395n.getSheetDetents().get(0).doubleValue() * ((double) numValueOf.intValue()))), Integer.valueOf((int) (c1395n.getSheetDetents().get(1).doubleValue() * ((double) numValueOf.intValue()))));
                    return;
                } else {
                    if (size != 3) {
                        throw new IllegalStateException(d1.m(c1395n.getSheetDetents().size(), "[RNScreens] Invalid detent count ", ". Expected at most 3."));
                    }
                    p195p6.a.G(bottomSheetBehavior, Integer.valueOf(ve.a.T(i10, c1395n.getSheetDetents().size())), Integer.valueOf((int) (c1395n.getSheetDetents().get(0).doubleValue() * ((double) numValueOf.intValue()))), Float.valueOf((float) (c1395n.getSheetDetents().get(1).doubleValue() / c1395n.getSheetDetents().get(2).doubleValue())), Integer.valueOf((int) ((((double) 1) - c1395n.getSheetDetents().get(2).doubleValue()) * ((double) numValueOf.intValue()))));
                    return;
                }
            }
            if (p289y3.a.G(c1395n)) {
                r contentWrapper = c1395n.getContentWrapper();
                if (contentWrapper != null) {
                    Integer numValueOf3 = Integer.valueOf(contentWrapper.getHeight());
                    if (contentWrapper.isLaidOut() || contentWrapper.getHeight() > 0 || contentWrapper.getWidth() > 0) {
                        numValueOf2 = numValueOf3;
                    }
                }
            } else {
                numValueOf2 = Integer.valueOf((int) (((Number) s.C0(c1395n.getSheetDetents())).doubleValue() * ((double) numValueOf.intValue())));
            }
            bottomSheetBehavior.f21069J = true;
            bottomSheetBehavior.J(true);
            bottomSheetBehavior.N(3);
            if (numValueOf2 != null) {
                bottomSheetBehavior.f21098l = numValueOf2.intValue();
                return;
            }
            return;
        }
        if (bVar instanceof C1391j) {
            int size2 = c1395n.getSheetDetents().size();
            if (size2 == 1) {
                bottomSheetBehavior.w(gVar);
                return;
            }
            if (size2 == 2) {
                p195p6.a.I(bottomSheetBehavior, 3, null, null);
                bottomSheetBehavior.w(gVar);
                return;
            } else {
                if (size2 != 3) {
                    throw new IllegalStateException(d1.m(c1395n.getSheetDetents().size(), "[RNScreens] Invalid detent count ", ". Expected at most 3."));
                }
                p195p6.a.H(bottomSheetBehavior, null, null, null, 14);
                bottomSheetBehavior.w(gVar);
                return;
            }
        }
        if (!(bVar instanceof C1389h)) {
            throw new NoWhenBranchMatchedException();
        }
        bottomSheetBehavior.f21081W.remove(gVar);
        int size3 = c1395n.getSheetDetents().size();
        if (size3 == 1) {
            int iDoubleValue = (int) (((Number) s.C0(c1395n.getSheetDetents())).doubleValue() * ((double) numValueOf.intValue()));
            bottomSheetBehavior.f21069J = true;
            bottomSheetBehavior.J(true);
            bottomSheetBehavior.f21098l = iDoubleValue;
            return;
        }
        if (size3 == 2) {
            p195p6.a.I(bottomSheetBehavior, null, Integer.valueOf((int) (c1395n.getSheetDetents().get(0).doubleValue() * ((double) numValueOf.intValue()))), Integer.valueOf((int) (c1395n.getSheetDetents().get(1).doubleValue() * ((double) numValueOf.intValue()))));
        } else {
            if (size3 != 3) {
                throw new IllegalStateException(d1.m(c1395n.getSheetDetents().size(), "[RNScreens] Invalid detent count ", ". Expected at most 3."));
            }
            p195p6.a.H(bottomSheetBehavior, Integer.valueOf((int) (c1395n.getSheetDetents().get(0).doubleValue() * ((double) numValueOf.intValue()))), Float.valueOf((float) (c1395n.getSheetDetents().get(1).doubleValue() / c1395n.getSheetDetents().get(2).doubleValue())), Integer.valueOf((int) ((((double) 1) - c1395n.getSheetDetents().get(2).doubleValue()) * ((double) numValueOf.intValue()))), 1);
        }
    }

    @Override // androidx.core.view.B
    public final L0 onApplyWindowInsets(View v3, L0 l3) {
        B0 y0Var;
        B0 y0Var2;
        kotlin.jvm.internal.h.g(v3, "v");
        I0 i3 = l3.f12715a;
        boolean zQ = i3.q(8);
        kotlin.jvm.internal.h.f(i3.g(8), "getInsets(...)");
        C1395n c1395n = this.f2952a;
        if (zQ) {
            this.f2953b = true;
            this.c = new C1391j();
            BottomSheetBehavior<C1395n> sheetBehavior = c1395n.getSheetBehavior();
            if (sheetBehavior != null) {
                b(this, sheetBehavior, this.c, 4);
            }
            p093h0.c cVarG = i3.g(2);
            kotlin.jvm.internal.h.f(cVarG, "getInsets(...)");
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                y0Var2 = new A0(l3);
            } else if (i10 >= 30) {
                y0Var2 = new z0(l3);
            } else {
                y0Var2 = i10 >= 29 ? new y0(l3) : new x0(l3);
            }
            y0Var2.c(2, p093h0.c.b(cVarG.f30715a, cVarG.f30716b, cVarG.c, 0));
            L0 l0B = y0Var2.b();
            kotlin.jvm.internal.h.f(l0B, "build(...)");
            return l0B;
        }
        BottomSheetBehavior<C1395n> sheetBehavior2 = c1395n.getSheetBehavior();
        C1390i c1390i = C1390i.c;
        if (sheetBehavior2 != null) {
            if (this.f2953b) {
                b(this, sheetBehavior2, C1389h.c, 4);
            } else if (!this.c.equals(c1390i)) {
                b(this, sheetBehavior2, c1390i, 4);
            }
        }
        this.c = c1390i;
        this.f2953b = false;
        p093h0.c cVarG2 = i3.g(2);
        kotlin.jvm.internal.h.f(cVarG2, "getInsets(...)");
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 34) {
            y0Var = new A0(l3);
        } else if (i11 >= 30) {
            y0Var = new z0(l3);
        } else {
            y0Var = i11 >= 29 ? new y0(l3) : new x0(l3);
        }
        y0Var.c(2, p093h0.c.b(cVarG2.f30715a, cVarG2.f30716b, cVarG2.c, 0));
        L0 l0B2 = y0Var.b();
        kotlin.jvm.internal.h.f(l0B2, "build(...)");
        return l0B2;
    }

    @Override // androidx.p011lifecycle.InterfaceC0966y
    public final void onStateChanged(C c, Lifecycle$Event lifecycle$Event) {
        int i3 = h.f2951a[lifecycle$Event.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                C1388g c1388g = C1388g.f26166a;
                C1388g.f26167b.add(this);
                return;
            } else {
                if (i3 != 3) {
                    return;
                }
                C1388g.f26167b.remove(this);
                return;
            }
        }
        C1388g c1388g2 = C1388g.f26166a;
        Activity currentActivity = this.f2952a.getReactContext().getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("[RNScreens] Attempt to access activity on detached context");
        }
        View decorView = currentActivity.getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView, "getDecorView(...)");
        if (!C1388g.f26168d || C1388g.c.get() == null) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            W.m(decorView, c1388g2);
            C1388g.c = new WeakReference(decorView);
            C1388g.f26168d = true;
        }
    }
}
