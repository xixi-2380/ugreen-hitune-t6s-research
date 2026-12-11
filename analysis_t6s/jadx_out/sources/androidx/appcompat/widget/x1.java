package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0874g0;
import androidx.core.view.AbstractC0881k;
import com.ugreen.iot.R;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class x1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static x1 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static x1 f7996l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f7997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f7998b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w1 f7999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w1 f8000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public y1 f8003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8004i;
    public boolean j;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.appcompat.widget.w1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.w1] */
    public x1(View view, CharSequence charSequence) {
        final int i3 = 0;
        this.f7999d = new Runnable(this) { // from class: androidx.appcompat.widget.w1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ x1 f7985b;

            {
                this.f7985b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        this.f7985b.c(false);
                        break;
                    default:
                        this.f7985b.a();
                        break;
                }
            }
        };
        final int i10 = 1;
        this.f8000e = new Runnable(this) { // from class: androidx.appcompat.widget.w1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ x1 f7985b;

            {
                this.f7985b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        this.f7985b.c(false);
                        break;
                    default:
                        this.f7985b.a();
                        break;
                }
            }
        };
        this.f7997a = view;
        this.f7998b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = AbstractC0874g0.f12750a;
        this.c = Build.VERSION.SDK_INT >= 28 ? AbstractC0881k.e(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.j = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(x1 x1Var) {
        x1 x1Var2 = k;
        if (x1Var2 != null) {
            x1Var2.f7997a.removeCallbacks(x1Var2.f7999d);
        }
        k = x1Var;
        if (x1Var != null) {
            x1Var.f7997a.postDelayed(x1Var.f7999d, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        x1 x1Var = f7996l;
        View view = this.f7997a;
        if (x1Var == this) {
            f7996l = null;
            y1 y1Var = this.f8003h;
            if (y1Var != null) {
                View view2 = (View) y1Var.f8008b;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) y1Var.f8007a).getSystemService("window")).removeView(view2);
                }
                this.f8003h = null;
                this.j = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (k == this) {
            b(null);
        }
        view.removeCallbacks(this.f8000e);
    }

    public final void c(boolean z10) {
        int height;
        int i3;
        int i10;
        int i11;
        long longPressTimeout;
        long j;
        long j2;
        View view = this.f7997a;
        if (view.isAttachedToWindow()) {
            b(null);
            x1 x1Var = f7996l;
            if (x1Var != null) {
                x1Var.a();
            }
            f7996l = this;
            this.f8004i = z10;
            Context context = view.getContext();
            y1 y1Var = new y1();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            y1Var.f8009d = layoutParams;
            y1Var.f8010e = new Rect();
            y1Var.f8011f = new int[2];
            y1Var.f8012g = new int[2];
            y1Var.f8007a = context;
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
            y1Var.f8008b = viewInflate;
            y1Var.c = (TextView) viewInflate.findViewById(R.id.message);
            layoutParams.setTitle(y1.class.getSimpleName());
            layoutParams.packageName = context.getPackageName();
            layoutParams.type = 1002;
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
            layoutParams.flags = 24;
            View view2 = (View) y1Var.f8008b;
            Context context2 = (Context) y1Var.f8007a;
            this.f8003h = y1Var;
            int width = this.f8001f;
            int i12 = this.f8002g;
            boolean z11 = this.f8004i;
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) y1Var.f8009d;
            if (view2.getParent() != null && view2.getParent() != null) {
                ((WindowManager) context2.getSystemService("window")).removeView(view2);
            }
            ((TextView) y1Var.c).setText(this.f7998b);
            int[] iArr = (int[]) y1Var.f8012g;
            int[] iArr2 = (int[]) y1Var.f8011f;
            Rect rect = (Rect) y1Var.f8010e;
            layoutParams2.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context2.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context2.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i12 + dimensionPixelOffset2;
                i3 = i12 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i3 = 0;
            }
            layoutParams2.gravity = 49;
            int dimensionPixelOffset3 = context2.getResources().getDimensionPixelOffset(z11 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams3 = rootView.getLayoutParams();
            int i13 = width;
            if (!(layoutParams3 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams3).type != 2) {
                for (Context context3 = view.getContext(); context3 instanceof ContextWrapper; context3 = ((ContextWrapper) context3).getBaseContext()) {
                    if (context3 instanceof Activity) {
                        rootView = ((Activity) context3).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i11 = 1;
            } else {
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i10 = 0;
                    i11 = 1;
                } else {
                    Resources resources = context2.getResources();
                    i11 = 1;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i10 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen(iArr);
                view.getLocationOnScreen(iArr2);
                int i14 = iArr2[i10] - iArr[i10];
                iArr2[i10] = i14;
                iArr2[i11] = iArr2[i11] - iArr[i11];
                layoutParams2.x = (i14 + i13) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, i10);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i15 = iArr2[i11];
                int iC = d1.c(i15, i3, dimensionPixelOffset3, measuredHeight);
                int i16 = i15 + height + dimensionPixelOffset3;
                if (z11) {
                    if (iC >= 0) {
                        layoutParams2.y = iC;
                    } else {
                        layoutParams2.y = i16;
                    }
                } else if (measuredHeight + i16 <= rect.height()) {
                    layoutParams2.y = i16;
                } else {
                    layoutParams2.y = iC;
                }
            }
            ((WindowManager) context2.getSystemService("window")).addView(view2, layoutParams2);
            view.addOnAttachStateChangeListener(this);
            if (this.f8004i) {
                j2 = 2500;
            } else {
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                if ((view.getWindowSystemUiVisibility() & 1) == i11) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = AbstractTrafficShapingHandler.DEFAULT_MAX_TIME;
                }
                j2 = j - longPressTimeout;
            }
            w1 w1Var = this.f8000e;
            view.removeCallbacks(w1Var);
            view.postDelayed(w1Var, j2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f8003h == null || !this.f8004i) {
            View view2 = this.f7997a;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.j = true;
                        a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.f8003h == null) {
                    int x = (int) motionEvent.getX();
                    int y6 = (int) motionEvent.getY();
                    if (this.j) {
                        this.f8001f = x;
                        this.f8002g = y6;
                        this.j = false;
                        b(this);
                    } else {
                        int iAbs = Math.abs(x - this.f8001f);
                        int i3 = this.c;
                        if (iAbs > i3 || Math.abs(y6 - this.f8002g) > i3) {
                            this.f8001f = x;
                            this.f8002g = y6;
                            this.j = false;
                            b(this);
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f8001f = view.getWidth() / 2;
        this.f8002g = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
