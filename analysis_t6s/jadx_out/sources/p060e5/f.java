package p060e5;

import B0.a;
import J.c;
import M4.e;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import com.bumptech.glide.load.engine.D;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.k;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.ugreen.iot.R;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30223b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f30224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f30225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f30226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ViewGroup f30227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f30228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f30229i;
    public final g j;
    public int k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f30231m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f30232n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f30233o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f30234p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f30235q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f30236r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AccessibilityManager f30237s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f30218u = G4.a.f2124b;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final LinearInterpolator f30219v = G4.a.f2123a;
    public static final a w = G4.a.f2125d;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f30220y = {R.attr.snackbarStyle};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f30221z = f.class.getSimpleName();
    public static final Handler x = new Handler(Looper.getMainLooper(), new D(1));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f30230l = new c(this, 0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d f30238t = new d(this);

    public f(Context context, ViewGroup viewGroup, View view, g gVar) {
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (gVar == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f30227g = viewGroup;
        this.j = gVar;
        this.f30228h = context;
        k.c(context, k.f21324a, "Theme.AppCompat");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f30220y);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        e eVar = (e) layoutInflaterFrom.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
        this.f30229i = eVar;
        eVar.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            float actionTextColorAlpha = eVar.getActionTextColorAlpha();
            if (actionTextColorAlpha != 1.0f) {
                snackbarContentLayout.f21358b.setTextColor(c.N(c.x(R.attr.colorSurface, snackbarContentLayout), actionTextColorAlpha, snackbarContentLayout.f21358b.getCurrentTextColor()));
            }
            snackbarContentLayout.setMaxInlineActionWidth(eVar.getMaxInlineActionWidth());
        }
        eVar.addView(view);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        eVar.setAccessibilityLiveRegion(1);
        eVar.setImportantForAccessibility(1);
        eVar.setFitsSystemWindows(true);
        W.m(eVar, new H4.c(this, 4));
        AbstractC0872f0.o(eVar, new e(this, 5));
        this.f30237s = (AccessibilityManager) context.getSystemService("accessibility");
        this.c = p000a.a.o0(context, R.attr.motionDurationLong2, 250);
        this.f30222a = p000a.a.o0(context, R.attr.motionDurationLong2, 150);
        this.f30223b = p000a.a.o0(context, R.attr.motionDurationMedium1, 75);
        this.f30224d = p000a.a.p0(context, R.attr.motionEasingEmphasizedInterpolator, f30219v);
        this.f30226f = p000a.a.p0(context, R.attr.motionEasingEmphasizedInterpolator, w);
        this.f30225e = p000a.a.p0(context, R.attr.motionEasingEmphasizedInterpolator, f30218u);
    }

    public final void a(int i3) {
        D1.e eVarD = D1.e.D();
        d dVar = this.f30238t;
        synchronized (eVarD.f801b) {
            try {
                if (eVarD.E(dVar)) {
                    eVarD.p((i) eVarD.f802d, i3);
                } else {
                    i iVar = (i) eVarD.f803e;
                    if (iVar != null && iVar.f30241a.get() == dVar) {
                        eVarD.p((i) eVarD.f803e, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.f30229i.getRootWindowInsets()) == null) {
            return;
        }
        this.f30234p = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
        f();
    }

    public final void c() {
        D1.e eVarD = D1.e.D();
        d dVar = this.f30238t;
        synchronized (eVarD.f801b) {
            try {
                if (eVarD.E(dVar)) {
                    eVarD.f802d = null;
                    if (((i) eVarD.f803e) != null) {
                        eVarD.P();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ViewParent parent = this.f30229i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f30229i);
        }
    }

    public final void d() {
        D1.e eVarD = D1.e.D();
        d dVar = this.f30238t;
        synchronized (eVarD.f801b) {
            try {
                if (eVarD.E(dVar)) {
                    eVarD.N((i) eVarD.f802d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        e eVar = this.f30229i;
        AccessibilityManager accessibilityManager = this.f30237s;
        if (accessibilityManager == null || ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) != null && enabledAccessibilityServiceList.isEmpty())) {
            eVar.post(new c(this, 2));
            return;
        }
        if (eVar.getParent() != null) {
            eVar.setVisibility(0);
        }
        d();
    }

    public final void f() {
        e eVar = this.f30229i;
        ViewGroup.LayoutParams layoutParams = eVar.getLayoutParams();
        boolean z10 = layoutParams instanceof ViewGroup.MarginLayoutParams;
        String str = f30221z;
        if (!z10) {
            Log.w(str, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (eVar.j == null) {
            Log.w(str, "Unable to update margins because original view margins are not set");
            return;
        }
        if (eVar.getParent() == null) {
            return;
        }
        int i3 = this.f30231m;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rect = eVar.j;
        int i10 = rect.bottom + i3;
        int i11 = rect.left + this.f30232n;
        int i12 = rect.right + this.f30233o;
        int i13 = rect.top;
        boolean z11 = (marginLayoutParams.bottomMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12 && marginLayoutParams.topMargin == i13) ? false : true;
        if (z11) {
            marginLayoutParams.bottomMargin = i10;
            marginLayoutParams.leftMargin = i11;
            marginLayoutParams.rightMargin = i12;
            marginLayoutParams.topMargin = i13;
            eVar.requestLayout();
        }
        if ((z11 || this.f30235q != this.f30234p) && Build.VERSION.SDK_INT >= 29 && this.f30234p > 0) {
            ViewGroup.LayoutParams layoutParams2 = eVar.getLayoutParams();
            if ((layoutParams2 instanceof p026c0.e) && (((p026c0.e) layoutParams2).f13951a instanceof SwipeDismissBehavior)) {
                c cVar = this.f30230l;
                eVar.removeCallbacks(cVar);
                eVar.post(cVar);
            }
        }
    }
}
