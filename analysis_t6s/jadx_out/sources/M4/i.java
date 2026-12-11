package M4;

import A4.m;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.W;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.common.reflect.x;
import com.ugreen.iot.R;
import java.util.WeakHashMap;
import p107i.A;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class i extends A {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BottomSheetBehavior f3378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FrameLayout f3379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CoordinatorLayout f3380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout f3381i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3382l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h f3383m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f3384n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public x f3385o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final g f3386p;

    public i(Context context, int i3) {
        if (i3 == 0) {
            TypedValue typedValue = new TypedValue();
            i3 = context.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog;
        }
        super(context, i3);
        this.j = true;
        this.k = true;
        this.f3386p = new g(this, 0);
        c().k(1);
        this.f3384n = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (this.f3378f == null) {
            f();
        }
        super.cancel();
    }

    public final void f() {
        if (this.f3379g == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.f3379g = frameLayout;
            this.f3380h = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f3379g.findViewById(R.id.design_bottom_sheet);
            this.f3381i = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorC = BottomSheetBehavior.C(frameLayout2);
            this.f3378f = bottomSheetBehaviorC;
            bottomSheetBehaviorC.w(this.f3386p);
            this.f3378f.L(this.j);
            this.f3385o = new x(this.f3378f, this.f3381i);
        }
    }

    public final FrameLayout g(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        f();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f3379g.findViewById(R.id.coordinator);
        int i10 = 0;
        if (i3 != 0 && view == null) {
            view = getLayoutInflater().inflate(i3, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f3384n) {
            FrameLayout frameLayout = this.f3381i;
            H4.c cVar = new H4.c(this, 2);
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            W.m(frameLayout, cVar);
        }
        this.f3381i.removeAllViews();
        if (layoutParams == null) {
            this.f3381i.addView(view);
        } else {
            this.f3381i.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new m(this, 1));
        AbstractC0872f0.o(this.f3381i, new e(this, i10));
        this.f3381i.setOnTouchListener(new f(0));
        return this.f3379g;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z10 = this.f3384n && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f3379g;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z10);
            }
            CoordinatorLayout coordinatorLayout = this.f3380h;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z10);
            }
            AbstractC0880j0.k(window, !z10);
            h hVar = this.f3383m;
            if (hVar != null) {
                hVar.e(window);
            }
        }
        x xVar = this.f3385o;
        if (xVar == null) {
            return;
        }
        View view = (View) xVar.f22066d;
        W4.d dVar = (W4.d) xVar.f22065b;
        if (this.j) {
            if (dVar != null) {
                dVar.b((W4.b) xVar.c, view, false);
            }
        } else if (dVar != null) {
            dVar.c(view);
        }
    }

    @Override // p107i.A, androidx.activity.p, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        W4.d dVar;
        h hVar = this.f3383m;
        if (hVar != null) {
            hVar.e(null);
        }
        x xVar = this.f3385o;
        if (xVar == null || (dVar = (W4.d) xVar.f22065b) == null) {
            return;
        }
        dVar.c((View) xVar.f22066d);
    }

    @Override // androidx.activity.p, android.app.Dialog
    public void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f3378f;
        if (bottomSheetBehavior == null || bottomSheetBehavior.f21071L != 5) {
            return;
        }
        bottomSheetBehavior.N(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z10) {
        x xVar;
        super.setCancelable(z10);
        if (this.j != z10) {
            this.j = z10;
            BottomSheetBehavior bottomSheetBehavior = this.f3378f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.L(z10);
            }
            if (getWindow() == null || (xVar = this.f3385o) == null) {
                return;
            }
            View view = (View) xVar.f22066d;
            W4.d dVar = (W4.d) xVar.f22065b;
            if (this.j) {
                if (dVar != null) {
                    dVar.b((W4.b) xVar.c, view, false);
                }
            } else if (dVar != null) {
                dVar.c(view);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
        if (z10 && !this.j) {
            this.j = true;
        }
        this.k = z10;
        this.f3382l = true;
    }

    @Override // p107i.A, androidx.activity.p, android.app.Dialog
    public final void setContentView(int i3) {
        super.setContentView(g(null, i3, null));
    }

    @Override // p107i.A, androidx.activity.p, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(g(view, 0, null));
    }

    @Override // p107i.A, androidx.activity.p, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(g(view, 0, layoutParams));
    }
}
