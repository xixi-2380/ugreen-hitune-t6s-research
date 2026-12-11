package H7;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.C0878i0;
import androidx.core.view.C0896t;
import com.facebook.react.uimanager.PixelUtil;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends ViewGroup implements G7.m {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static b f2465u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static b f2466v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f2467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f2468b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f2471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2472g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2474i;
    public float j;
    public Integer k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f2475l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2476m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2477n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2478o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f2479p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2480q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2481r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2482s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final TypedValue f2464t = new TypedValue();
    public static final a w = new a();

    private final boolean getHasBorderRadii() {
        return (this.f2470e == CropImageView.DEFAULT_ASPECT_RATIO && this.f2471f == CropImageView.DEFAULT_ASPECT_RATIO && this.f2472g == CropImageView.DEFAULT_ASPECT_RATIO && this.f2473h == CropImageView.DEFAULT_ASPECT_RATIO && this.f2474i == CropImageView.DEFAULT_ASPECT_RATIO) ? false : true;
    }

    public static boolean j(C0878i0 c0878i0) {
        Iterator it = c0878i0.iterator();
        while (true) {
            C0896t c0896t = (C0896t) it;
            if (!c0896t.hasNext()) {
                return false;
            }
            View view = (View) c0896t.next();
            if (view instanceof b) {
                b bVar = (b) view;
                if (bVar.f2482s || bVar.isPressed()) {
                    return true;
                }
            }
            if ((view instanceof ViewGroup) && j(new C0878i0((ViewGroup) view, 0))) {
                return true;
            }
        }
    }

    @Override // G7.m
    public final boolean a() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:65:0x009d A[EDGE_INSN: B:65:0x009d->B:58:0x009d BREAK  A[LOOP:0: B:10:0x0019->B:44:0x0081], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x004b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // G7.m
    public final boolean b(MotionEvent motionEvent) {
        C0896t c0896t;
        boolean z10;
        View view;
        b bVar;
        boolean z11 = false;
        if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getActionMasked() != 6) {
            int i3 = 0;
            while (true) {
                if (!(i3 < getChildCount())) {
                    b bVar2 = f2465u;
                    if (bVar2 != null) {
                        if (!this.f2476m ? !bVar2.f2476m : bVar2 == this) {
                            break;
                            break;
                        }
                        break;
                    }
                    f2465u = this;
                    z11 = true;
                    break;
                }
                int i10 = i3 + 1;
                View childAt = getChildAt(i3);
                if (childAt == null) {
                    throw new IndexOutOfBoundsException();
                }
                if (childAt instanceof b) {
                    b bVar3 = (b) childAt;
                    if (bVar3.f2482s || bVar3.isPressed()) {
                        break;
                    }
                    if (childAt instanceof ViewGroup) {
                        c0896t = new C0896t((ViewGroup) childAt, 1);
                        while (true) {
                            if (c0896t.hasNext()) {
                                z10 = false;
                                break;
                            }
                            view = (View) c0896t.next();
                            if (view instanceof b) {
                                bVar = (b) view;
                                if (bVar.f2482s && !bVar.isPressed()) {
                                    if ((view instanceof ViewGroup) || !j(new C0878i0((ViewGroup) view, 0))) {
                                    }
                                }
                            } else if (view instanceof ViewGroup) {
                            }
                            z10 = true;
                            break;
                        }
                        if (z10) {
                            break;
                        }
                    }
                    i3 = i10;
                } else {
                    if (childAt instanceof ViewGroup) {
                        c0896t = new C0896t((ViewGroup) childAt, 1);
                        while (true) {
                            if (c0896t.hasNext()) {
                                z10 = false;
                                break;
                            }
                            view = (View) c0896t.next();
                            if (view instanceof b) {
                                bVar = (b) view;
                                if (bVar.f2482s) {
                                }
                            } else if (view instanceof ViewGroup) {
                            }
                            z10 = true;
                            break;
                        }
                        if (z10) {
                            break;
                            break;
                        }
                    }
                    i3 = i10;
                }
            }
            if (z11) {
                this.f2482s = true;
            }
        }
        return z11;
    }

    @Override // G7.m
    public final boolean c() {
        return false;
    }

    @Override // G7.m
    public final boolean d(View view) {
        return p195p6.a.g(view);
    }

    @Override // android.view.View
    public final void drawableHotspotChanged(float f10, float f11) {
        b bVar = f2465u;
        if (bVar == null || bVar == this) {
            super.drawableHotspotChanged(f10, f11);
        }
    }

    @Override // G7.m
    public final Boolean e(View view, MotionEvent motionEvent) {
        if (view != null) {
            return Boolean.valueOf(view.onTouchEvent(motionEvent));
        }
        return null;
    }

    @Override // G7.m
    public final Boolean f(G7.e handler) {
        kotlin.jvm.internal.h.g(handler, "handler");
        return null;
    }

    public final float getBorderBottomLeftRadius() {
        return this.f2473h;
    }

    public final float getBorderBottomRightRadius() {
        return this.f2474i;
    }

    public final Integer getBorderColor() {
        return this.k;
    }

    public final float getBorderRadius() {
        return this.f2470e;
    }

    public final String getBorderStyle() {
        return this.f2475l;
    }

    public final float getBorderTopLeftRadius() {
        return this.f2471f;
    }

    public final float getBorderTopRightRadius() {
        return this.f2472g;
    }

    public final float getBorderWidth() {
        return this.j;
    }

    public final boolean getExclusive() {
        return this.f2476m;
    }

    public final Integer getRippleColor() {
        return this.f2467a;
    }

    public final Integer getRippleRadius() {
        return this.f2468b;
    }

    public final boolean getUseBorderlessDrawable() {
        return this.f2469d;
    }

    public final boolean getUseDrawableOnForeground() {
        return this.c;
    }

    @Override // G7.m
    public final void h(MotionEvent motionEvent) {
        if (f2465u == this) {
            f2465u = null;
            f2466v = this;
        }
        this.f2482s = false;
    }

    public final float[] i() {
        float f10 = this.f2471f;
        float f11 = this.f2472g;
        float f12 = this.f2474i;
        float f13 = this.f2473h;
        float[] fArr = {f10, f10, f11, f11, f12, f12, f13, f13};
        ArrayList arrayList = new ArrayList(8);
        for (int i3 = 0; i3 < 8; i3++) {
            float f14 = fArr[i3];
            if (f14 == CropImageView.DEFAULT_ASPECT_RATIO) {
                f14 = this.f2470e;
            }
            arrayList.add(Float.valueOf(f14));
        }
        return s.c1(arrayList);
    }

    public final void k() {
        ColorStateList colorStateList;
        RippleDrawable rippleDrawable;
        PathEffect dashPathEffect;
        if (this.f2478o) {
            this.f2478o = false;
            if (this.f2477n == 0) {
                setBackground(null);
            }
            setForeground(null);
            Integer num = this.f2467a;
            if (num != null && num.intValue() == 0) {
                rippleDrawable = null;
            } else {
                int[][] iArr = {new int[]{R.attr.state_enabled}};
                Integer num2 = this.f2468b;
                Integer num3 = this.f2467a;
                if (num3 != null) {
                    colorStateList = new ColorStateList(iArr, new int[]{num3.intValue()});
                } else {
                    Resources.Theme theme = getContext().getTheme();
                    TypedValue typedValue = f2464t;
                    theme.resolveAttribute(R.attr.colorControlHighlight, typedValue, true);
                    colorStateList = new ColorStateList(iArr, new int[]{typedValue.data});
                }
                rippleDrawable = new RippleDrawable(colorStateList, null, this.f2469d ? null : new ShapeDrawable(new RectShape()));
                if (num2 != null) {
                    rippleDrawable.setRadius((int) PixelUtil.toPixelFromDIP(num2.intValue()));
                }
            }
            PaintDrawable paintDrawable = new PaintDrawable(0);
            if (getHasBorderRadii()) {
                paintDrawable.setCornerRadii(i());
            }
            if (this.j > CropImageView.DEFAULT_ASPECT_RATIO) {
                Paint paint = paintDrawable.getPaint();
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(this.j);
                Integer num4 = this.k;
                paint.setColor(num4 != null ? num4.intValue() : -16777216);
                String str = this.f2475l;
                if (kotlin.jvm.internal.h.b(str, "dotted")) {
                    float f10 = this.j;
                    dashPathEffect = new DashPathEffect(new float[]{f10, f10, f10, f10}, CropImageView.DEFAULT_ASPECT_RATIO);
                } else if (kotlin.jvm.internal.h.b(str, "dashed")) {
                    float f11 = this.j * 3;
                    dashPathEffect = new DashPathEffect(new float[]{f11, f11, f11, f11}, CropImageView.DEFAULT_ASPECT_RATIO);
                } else {
                    dashPathEffect = null;
                }
                paint.setPathEffect(dashPathEffect);
            }
            if (getHasBorderRadii() && rippleDrawable != null) {
                PaintDrawable paintDrawable2 = new PaintDrawable(-1);
                paintDrawable2.setCornerRadii(i());
                rippleDrawable.setDrawableByLayerId(R.id.mask, paintDrawable2);
            }
            if (this.c) {
                setForeground(rippleDrawable);
                int i3 = this.f2477n;
                if (i3 != 0) {
                    l(i3, paintDrawable, null);
                    return;
                }
                return;
            }
            int i10 = this.f2477n;
            if (i10 == 0 && this.f2467a == null) {
                setBackground(new LayerDrawable(new Drawable[]{rippleDrawable, paintDrawable}));
            } else {
                l(i10, paintDrawable, rippleDrawable);
            }
        }
    }

    public final void l(int i3, PaintDrawable paintDrawable, RippleDrawable rippleDrawable) {
        PaintDrawable paintDrawable2 = new PaintDrawable(i3);
        if (getHasBorderRadii()) {
            paintDrawable2.setCornerRadii(i());
        }
        setBackground(new LayerDrawable(rippleDrawable != null ? new Drawable[]{paintDrawable2, rippleDrawable, paintDrawable} : new Drawable[]{paintDrawable2, paintDrawable}));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        kotlin.jvm.internal.h.g(info, "info");
        super.onInitializeAccessibilityNodeInfo(info);
        Object tag = getTag(com.facebook.react.R.id.react_test_id);
        if (tag instanceof String) {
            info.setViewIdResourceName((String) tag);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.h.g(event, "event");
        if (super.onInterceptTouchEvent(event)) {
            return true;
        }
        onTouchEvent(event);
        return isPressed();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i3, KeyEvent keyEvent) {
        this.f2481r = true;
        return super.onKeyUp(i3, keyEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.h.g(event, "event");
        long eventTime = event.getEventTime();
        int action = event.getAction();
        b bVar = f2465u;
        if (bVar != null && bVar != this && bVar.f2476m) {
            if (isPressed()) {
                setPressed(false);
            }
            this.f2479p = eventTime;
            this.f2480q = action;
            return false;
        }
        if (event.getAction() == 3 && f2465u == this) {
            f2465u = null;
            f2466v = this;
        }
        if (this.f2479p == eventTime && this.f2480q == action && action != 3) {
            return false;
        }
        this.f2479p = eventTime;
        this.f2480q = action;
        return super.onTouchEvent(event);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    @Override // android.view.View
    public final boolean performClick() {
        int i3 = 0;
        while (true) {
            boolean z10 = true;
            if (!(i3 < getChildCount())) {
                Context context = getContext();
                kotlin.jvm.internal.h.f(context, "getContext(...)");
                Object systemService = context.getSystemService("accessibility");
                kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                if (((AccessibilityManager) systemService).isTouchExplorationEnabled()) {
                    l lVar = null;
                    for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                        if (parent instanceof l) {
                            lVar = (l) parent;
                        }
                    }
                    if (lVar != null) {
                        lVar.b(this);
                    }
                } else if (this.f2481r) {
                    l lVar2 = null;
                    for (ViewParent parent2 = getParent(); parent2 != null; parent2 = parent2.getParent()) {
                        if (parent2 instanceof l) {
                            lVar2 = (l) parent2;
                        }
                    }
                    if (lVar2 != null) {
                        lVar2.b(this);
                    }
                    this.f2481r = false;
                }
                if (f2466v != this) {
                    return false;
                }
                if (f2465u == this) {
                    f2465u = null;
                    f2466v = this;
                }
                f2466v = null;
                return super.performClick();
            }
            int i10 = i3 + 1;
            View childAt = getChildAt(i3);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt instanceof b) {
                b bVar = (b) childAt;
                if (bVar.f2482s || bVar.isPressed()) {
                    return false;
                }
            }
            if (childAt instanceof ViewGroup) {
                C0896t c0896t = new C0896t((ViewGroup) childAt, 1);
                while (true) {
                    if (!c0896t.hasNext()) {
                        z10 = false;
                        break;
                    }
                    View view = (View) c0896t.next();
                    if (view instanceof b) {
                        b bVar2 = (b) view;
                        if (!bVar2.f2482s && !bVar2.isPressed()) {
                            if (!(view instanceof ViewGroup) && j(new C0878i0((ViewGroup) view, 0))) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else if (!(view instanceof ViewGroup)) {
                    }
                }
                if (z10) {
                    return false;
                }
            }
            i3 = i10;
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        this.f2477n = i3;
        this.f2478o = true;
    }

    public final void setBorderBottomLeftRadius(float f10) {
        this.f2473h = f10 * getResources().getDisplayMetrics().density;
        this.f2478o = true;
    }

    public final void setBorderBottomRightRadius(float f10) {
        this.f2474i = f10 * getResources().getDisplayMetrics().density;
        this.f2478o = true;
    }

    public final void setBorderColor(Integer num) {
        this.k = num;
        this.f2478o = true;
    }

    public final void setBorderRadius(float f10) {
        this.f2470e = f10 * getResources().getDisplayMetrics().density;
        this.f2478o = true;
    }

    public final void setBorderStyle(String str) {
        this.f2475l = str;
        this.f2478o = true;
    }

    public final void setBorderTopLeftRadius(float f10) {
        this.f2471f = f10 * getResources().getDisplayMetrics().density;
        this.f2478o = true;
    }

    public final void setBorderTopRightRadius(float f10) {
        this.f2472g = f10 * getResources().getDisplayMetrics().density;
        this.f2478o = true;
    }

    public final void setBorderWidth(float f10) {
        this.j = f10 * getResources().getDisplayMetrics().density;
        this.f2478o = true;
    }

    public final void setExclusive(boolean z10) {
        this.f2476m = z10;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0036  */
    /* JADX WARN: Code duplicated, block: B:26:0x003a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0048  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080 A[EDGE_INSN: B:47:0x0080->B:48:0x0081 BREAK  A[LOOP:0: B:10:0x0011->B:44:0x0078]] */
    /* JADX WARN: Code duplicated, block: B:62:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0042 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // android.view.View
    public void setPressed(boolean z10) {
        boolean z11;
        C0896t c0896t;
        boolean z12;
        View view;
        b bVar;
        if (!this.f2476m) {
            b bVar2 = f2465u;
            z11 = true;
            if (bVar2 != null && bVar2.f2476m) {
                z11 = false;
                break;
            }
            int i3 = 0;
            while (true) {
                if (!(i3 < getChildCount())) {
                    break;
                }
                int i10 = i3 + 1;
                View childAt = getChildAt(i3);
                if (childAt == null) {
                    throw new IndexOutOfBoundsException();
                }
                if (childAt instanceof b) {
                    b bVar3 = (b) childAt;
                    if (!bVar3.f2482s && !bVar3.isPressed()) {
                        if (childAt instanceof ViewGroup) {
                            c0896t = new C0896t((ViewGroup) childAt, 1);
                            while (true) {
                                if (c0896t.hasNext()) {
                                    z12 = false;
                                    break;
                                }
                                view = (View) c0896t.next();
                                if (view instanceof b) {
                                    bVar = (b) view;
                                    if (bVar.f2482s && !bVar.isPressed()) {
                                        if ((view instanceof ViewGroup) || !j(new C0878i0((ViewGroup) view, 0))) {
                                        }
                                    }
                                } else if (view instanceof ViewGroup) {
                                }
                                z12 = true;
                                break;
                            }
                            if (z12) {
                            }
                        }
                        i3 = i10;
                    }
                } else {
                    if (childAt instanceof ViewGroup) {
                        c0896t = new C0896t((ViewGroup) childAt, 1);
                        while (true) {
                            if (c0896t.hasNext()) {
                                z12 = false;
                                break;
                            }
                            view = (View) c0896t.next();
                            if (view instanceof b) {
                                bVar = (b) view;
                                if (bVar.f2482s) {
                                }
                            } else if (view instanceof ViewGroup) {
                            }
                            z12 = true;
                            break;
                        }
                        if (z12) {
                        }
                    }
                    i3 = i10;
                }
                z11 = false;
                break;
            }
        }
        z11 = false;
        break;
        if (!z10 || f2465u == this || z11) {
            this.f2482s = z10;
            super.setPressed(z10);
        }
        if (z10 || f2465u != this) {
            return;
        }
        this.f2482s = false;
    }

    public final void setRippleColor(Integer num) {
        this.f2467a = num;
        this.f2478o = true;
    }

    public final void setRippleRadius(Integer num) {
        this.f2468b = num;
        this.f2478o = true;
    }

    public final void setTouched(boolean z10) {
        this.f2482s = z10;
    }

    public final void setUseBorderlessDrawable(boolean z10) {
        this.f2469d = z10;
    }

    public final void setUseDrawableOnForeground(boolean z10) {
        this.c = z10;
        this.f2478o = true;
    }

    @Override // G7.m
    public final void g(MotionEvent motionEvent) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDrawableHotspotChanged(float f10, float f11) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
    }
}
