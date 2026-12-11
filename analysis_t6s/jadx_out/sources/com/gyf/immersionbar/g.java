package com.gyf.immersionbar;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.Fragment;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import com.realsil.sdk.dfu.DfuException;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f22279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Window f22280b;
    public ViewGroup c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewGroup f22281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f22282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f22283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f22284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f22285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f22286i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f22287l;

    public g(Activity activity) {
        this.f22283f = false;
        this.f22284g = false;
        this.j = 0;
        this.k = 0;
        new HashMap();
        this.f22287l = false;
        this.f22279a = activity;
        e(activity.getWindow());
    }

    public static boolean a(View view) {
        if (view == null) {
            return false;
        }
        if (view.getFitsSystemWindows()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (((childAt instanceof androidx.drawerlayout.widget.h) && a(childAt)) || childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void b() {
        if (this.f22282e == null) {
            this.f22282e = m.f22291a.a(this.f22279a);
        }
        g gVar = this.f22282e;
        if (gVar == null || gVar.f22287l) {
            return;
        }
        gVar.d();
    }

    public final void c() {
        if (OSUtils.isEMUI3_x()) {
            this.f22285h.getClass();
            g();
        } else if (a(this.c.findViewById(R.id.content))) {
            i(0, 0, 0);
        } else {
            this.f22285h.getClass();
            this.f22285h.getClass();
            i(0, 0, 0);
        }
        if (this.f22285h.k) {
            int i3 = this.f22286i.f22256a;
        }
    }

    public final void d() {
        b bVar = this.f22285h;
        if (bVar.f22272o) {
            p093h0.b.c(0, CropImageView.DEFAULT_ASPECT_RATIO, bVar.f22267h);
            this.f22285h.getClass();
            b bVar2 = this.f22285h;
            p093h0.b.c(bVar2.f22261a, bVar2.c, bVar2.f22268i);
            this.f22285h.getClass();
            boolean z10 = this.f22287l;
            boolean z11 = this.f22283f;
            if (!z10 || z11) {
                k();
            }
            g gVar = this.f22282e;
            if (gVar != null) {
                if (z11) {
                    gVar.f22285h = this.f22285h;
                }
                boolean z12 = this.f22284g;
            }
            h();
            c();
            if (z11) {
                g gVar2 = this.f22282e;
                if (gVar2 != null) {
                    gVar2.f22285h.getClass();
                }
            } else {
                this.f22285h.getClass();
            }
            if (this.f22285h.j.size() != 0) {
                for (Map.Entry entry : this.f22285h.j.entrySet()) {
                    View view = (View) entry.getKey();
                    Map map = (Map) entry.getValue();
                    this.f22285h.getClass();
                    Integer num = 0;
                    Integer numValueOf = Integer.valueOf(this.f22285h.f22267h);
                    for (Map.Entry entry2 : map.entrySet()) {
                        Integer num2 = (Integer) entry2.getKey();
                        numValueOf = (Integer) entry2.getValue();
                        num = num2;
                    }
                    if (view != null) {
                        this.f22285h.getClass();
                        if (Math.abs(CropImageView.DEFAULT_ASPECT_RATIO) == CropImageView.DEFAULT_ASPECT_RATIO) {
                            int iIntValue = num.intValue();
                            int iIntValue2 = numValueOf.intValue();
                            this.f22285h.getClass();
                            view.setBackgroundColor(p093h0.b.c(iIntValue, CropImageView.DEFAULT_ASPECT_RATIO, iIntValue2));
                        } else {
                            int iIntValue3 = num.intValue();
                            int iIntValue4 = numValueOf.intValue();
                            this.f22285h.getClass();
                            view.setBackgroundColor(p093h0.b.c(iIntValue3, CropImageView.DEFAULT_ASPECT_RATIO, iIntValue4));
                        }
                    }
                }
            }
            this.f22287l = true;
        }
    }

    public final void e(Window window) {
        this.f22280b = window;
        b bVar = new b();
        bVar.f22261a = -16777216;
        bVar.f22262b = -16777216;
        bVar.c = CropImageView.DEFAULT_ASPECT_RATIO;
        bVar.f22263d = BarHide.FLAG_SHOW_BAR;
        bVar.f22264e = false;
        bVar.f22265f = false;
        bVar.f22266g = true;
        bVar.f22267h = -16777216;
        bVar.f22268i = -16777216;
        bVar.j = new HashMap();
        bVar.k = true;
        bVar.f22269l = true;
        bVar.f22270m = true;
        bVar.f22271n = true;
        bVar.f22272o = true;
        this.f22285h = bVar;
        ViewGroup viewGroup = (ViewGroup) this.f22280b.getDecorView();
        this.c = viewGroup;
        this.f22281d = (ViewGroup) viewGroup.findViewById(R.id.content);
    }

    public final void f() {
        this.f22285h.f22265f = true;
        if (!OSUtils.isMIUI6Later() && Build.VERSION.SDK_INT < 26) {
            this.f22285h.c = 0.2f;
            return;
        }
        b bVar = this.f22285h;
        bVar.getClass();
        bVar.c = CropImageView.DEFAULT_ASPECT_RATIO;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    public final void g() {
        int i3;
        int i10;
        Uri uriFor;
        if (a(this.c.findViewById(R.id.content))) {
            i(0, 0, 0);
        } else {
            this.f22285h.getClass();
            this.f22285h.getClass();
            a aVar = this.f22286i;
            if (aVar.f22257b) {
                b bVar = this.f22285h;
                if (bVar.f22269l && bVar.f22270m) {
                    if (aVar.c()) {
                        i10 = this.f22286i.c;
                        i3 = 0;
                    } else {
                        i3 = this.f22286i.f22258d;
                        i10 = 0;
                    }
                    this.f22285h.getClass();
                    if (!this.f22286i.c()) {
                        i3 = this.f22286i.f22258d;
                    }
                } else {
                    i3 = 0;
                    i10 = 0;
                }
            } else {
                i3 = 0;
                i10 = 0;
            }
            i(0, i3, i10);
        }
        if (this.f22283f || !OSUtils.isEMUI3_x()) {
            return;
        }
        View viewFindViewById = this.c.findViewById(com.ugreen.iot.R.id.immersion_navigation_bar_view);
        b bVar2 = this.f22285h;
        if (!bVar2.f22269l || !bVar2.f22270m) {
            int i11 = d.f22274d;
            ArrayList arrayList = c.f22273a.f22275a;
            if (arrayList != null) {
                arrayList.remove(this);
            }
            viewFindViewById.setVisibility(8);
            return;
        }
        if (viewFindViewById != null) {
            int i12 = d.f22274d;
            d dVar = c.f22273a;
            if (dVar.f22275a == null) {
                dVar.f22275a = new ArrayList();
            }
            if (!dVar.f22275a.contains(this)) {
                dVar.f22275a.add(this);
            }
            Application application = this.f22279a.getApplication();
            dVar.f22276b = application;
            if (application == null || application.getContentResolver() == null || dVar.c.booleanValue() || (uriFor = Settings.System.getUriFor("navigationbar_is_min")) == null) {
                return;
            }
            dVar.f22276b.getContentResolver().registerContentObserver(uriFor, true, dVar);
            dVar.c = Boolean.TRUE;
        }
    }

    public final void h() {
        FrameLayout.LayoutParams layoutParams;
        int i3;
        WindowInsetsController windowInsetsController;
        int i10 = Build.VERSION.SDK_INT;
        boolean zIsEMUI3_x = OSUtils.isEMUI3_x();
        Activity activity = this.f22279a;
        if (zIsEMUI3_x) {
            this.f22280b.addFlags(67108864);
            View viewFindViewById = this.c.findViewById(com.ugreen.iot.R.id.immersion_status_bar_view);
            if (viewFindViewById == null) {
                viewFindViewById = new View(activity);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, this.f22286i.f22256a);
                layoutParams2.gravity = 48;
                viewFindViewById.setLayoutParams(layoutParams2);
                viewFindViewById.setVisibility(0);
                viewFindViewById.setId(com.ugreen.iot.R.id.immersion_status_bar_view);
                this.c.addView(viewFindViewById);
            }
            b bVar = this.f22285h;
            if (bVar.f22266g) {
                viewFindViewById.setBackgroundColor(p093h0.b.c(0, CropImageView.DEFAULT_ASPECT_RATIO, bVar.f22267h));
            } else {
                viewFindViewById.setBackgroundColor(p093h0.b.c(0, CropImageView.DEFAULT_ASPECT_RATIO, 0));
            }
            if (this.f22286i.f22257b || OSUtils.isEMUI3_x()) {
                b bVar2 = this.f22285h;
                if (bVar2.f22269l && bVar2.f22270m) {
                    this.f22280b.addFlags(134217728);
                } else {
                    this.f22280b.clearFlags(134217728);
                }
                if (this.j == 0) {
                    this.j = this.f22286i.c;
                }
                if (this.k == 0) {
                    this.k = this.f22286i.f22258d;
                }
                View viewFindViewById2 = this.c.findViewById(com.ugreen.iot.R.id.immersion_navigation_bar_view);
                if (viewFindViewById2 == null) {
                    viewFindViewById2 = new View(activity);
                    viewFindViewById2.setId(com.ugreen.iot.R.id.immersion_navigation_bar_view);
                    this.c.addView(viewFindViewById2);
                }
                if (this.f22286i.c()) {
                    layoutParams = new FrameLayout.LayoutParams(-1, this.f22286i.c);
                    layoutParams.gravity = 80;
                } else {
                    layoutParams = new FrameLayout.LayoutParams(this.f22286i.f22258d, -1);
                    layoutParams.gravity = 8388613;
                }
                viewFindViewById2.setLayoutParams(layoutParams);
                b bVar3 = this.f22285h;
                viewFindViewById2.setBackgroundColor(p093h0.b.c(bVar3.f22261a, bVar3.c, bVar3.f22268i));
                b bVar4 = this.f22285h;
                if (bVar4.f22269l && bVar4.f22270m) {
                    viewFindViewById2.setVisibility(0);
                } else {
                    viewFindViewById2.setVisibility(8);
                }
            }
            i3 = 256;
        } else {
            if (i10 >= 28 && !this.f22287l) {
                try {
                    WindowManager.LayoutParams attributes = this.f22280b.getAttributes();
                    attributes.layoutInDisplayCutoutMode = 1;
                    this.f22280b.setAttributes(attributes);
                } catch (Exception unused) {
                }
            }
            if (!this.f22287l) {
                this.f22285h.f22262b = this.f22280b.getNavigationBarColor();
            }
            this.f22285h.getClass();
            this.f22280b.clearFlags(67108864);
            if (this.f22286i.f22257b) {
                this.f22280b.clearFlags(134217728);
            }
            this.f22280b.addFlags(Integer.MIN_VALUE);
            if (this.f22285h.f22266g) {
                if (Build.VERSION.SDK_INT >= 29) {
                    this.f22280b.setStatusBarContrastEnforced(false);
                }
                Window window = this.f22280b;
                this.f22285h.getClass();
                window.setStatusBarColor(p093h0.b.c(0, CropImageView.DEFAULT_ASPECT_RATIO, this.f22285h.f22267h));
            } else {
                this.f22280b.setStatusBarColor(p093h0.b.c(0, CropImageView.DEFAULT_ASPECT_RATIO, 0));
            }
            b bVar5 = this.f22285h;
            if (bVar5.f22269l) {
                if (Build.VERSION.SDK_INT >= 29) {
                    this.f22280b.setNavigationBarContrastEnforced(false);
                }
                Window window2 = this.f22280b;
                b bVar6 = this.f22285h;
                window2.setNavigationBarColor(p093h0.b.c(bVar6.f22261a, bVar6.c, bVar6.f22268i));
            } else {
                this.f22280b.setNavigationBarColor(bVar5.f22262b);
            }
            b bVar7 = this.f22285h;
            i3 = bVar7.f22264e ? 9472 : 1280;
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 26 && bVar7.f22265f) {
                i3 |= 16;
            }
            if (i11 >= 30) {
                WindowInsetsController windowInsetsController2 = this.f22281d.getWindowInsetsController();
                if (this.f22285h.f22264e) {
                    Window window3 = this.f22280b;
                    if (window3 != null) {
                        View decorView = window3.getDecorView();
                        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
                    }
                    windowInsetsController2.setSystemBarsAppearance(8, 8);
                } else {
                    windowInsetsController2.setSystemBarsAppearance(0, 8);
                }
                WindowInsetsController windowInsetsController3 = this.f22281d.getWindowInsetsController();
                if (this.f22285h.f22265f) {
                    windowInsetsController3.setSystemBarsAppearance(16, 16);
                } else {
                    windowInsetsController3.setSystemBarsAppearance(0, 16);
                }
            }
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 30) {
            int i13 = f.f22278a[this.f22285h.f22263d.ordinal()];
            if (i13 == 1) {
                i3 |= 518;
            } else if (i13 == 2) {
                i3 |= DfuException.ERROR_GATT_INVALID_PDU;
            } else if (i13 == 3) {
                i3 |= 514;
            }
            i3 |= 4096;
        }
        this.c.setSystemUiVisibility(i3);
        if (OSUtils.isMIUI6Later()) {
            SpecialBarFontUtils.setMIUIBarDark(this.f22280b, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.f22285h.f22264e);
            b bVar8 = this.f22285h;
            if (bVar8.f22269l) {
                SpecialBarFontUtils.setMIUIBarDark(this.f22280b, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", bVar8.f22265f);
            }
        }
        if (OSUtils.isFlymeOS4Later()) {
            this.f22285h.getClass();
            SpecialBarFontUtils.setStatusBarDarkIcon(activity, this.f22285h.f22264e);
        }
        if (i12 >= 30 && (windowInsetsController = this.f22281d.getWindowInsetsController()) != null) {
            int i14 = f.f22278a[this.f22285h.f22263d.ordinal()];
            if (i14 == 1) {
                windowInsetsController.hide(WindowInsets.Type.statusBars());
                windowInsetsController.hide(WindowInsets.Type.navigationBars());
            } else if (i14 == 2) {
                windowInsetsController.hide(WindowInsets.Type.statusBars());
            } else if (i14 == 3) {
                windowInsetsController.hide(WindowInsets.Type.navigationBars());
            } else if (i14 == 4) {
                windowInsetsController.show(WindowInsets.Type.statusBars());
                windowInsetsController.show(WindowInsets.Type.navigationBars());
            }
            windowInsetsController.setSystemBarsBehavior(2);
        }
        this.f22285h.getClass();
    }

    public final void i(int i3, int i10, int i11) {
        ViewGroup viewGroup = this.f22281d;
        if (viewGroup != null) {
            viewGroup.setPadding(0, i3, i10, i11);
        }
    }

    public final void j() {
        this.f22285h.f22264e = true;
        if (!OSUtils.isMIUI6Later()) {
            OSUtils.isFlymeOS4Later();
        }
        this.f22285h.getClass();
        this.f22285h.getClass();
    }

    public final void k() {
        this.f22286i = new a(this.f22279a);
    }

    @Override // java.lang.Runnable
    public final void run() {
        g();
    }

    public g(H h10) {
        this.f22283f = false;
        this.f22284g = false;
        this.j = 0;
        this.k = 0;
        new HashMap();
        this.f22287l = false;
        this.f22283f = true;
        M activity = h10.getActivity();
        this.f22279a = activity;
        b();
        e(activity.getWindow());
    }

    public g(Fragment fragment) {
        this.f22283f = false;
        this.f22284g = false;
        this.j = 0;
        this.k = 0;
        new HashMap();
        this.f22287l = false;
        this.f22283f = true;
        Activity activity = fragment.getActivity();
        this.f22279a = activity;
        b();
        e(activity.getWindow());
    }

    public g(DialogInterfaceOnCancelListenerC0938w dialogInterfaceOnCancelListenerC0938w) {
        this.f22283f = false;
        this.f22284g = false;
        this.j = 0;
        this.k = 0;
        new HashMap();
        this.f22287l = false;
        this.f22284g = true;
        this.f22279a = dialogInterfaceOnCancelListenerC0938w.getActivity();
        Dialog dialog = dialogInterfaceOnCancelListenerC0938w.getDialog();
        b();
        e(dialog.getWindow());
    }

    public g(DialogFragment dialogFragment) {
        this.f22283f = false;
        this.f22284g = false;
        this.j = 0;
        this.k = 0;
        new HashMap();
        this.f22287l = false;
        this.f22284g = true;
        this.f22279a = dialogFragment.getActivity();
        Dialog dialog = dialogFragment.getDialog();
        b();
        e(dialog.getWindow());
    }
}
