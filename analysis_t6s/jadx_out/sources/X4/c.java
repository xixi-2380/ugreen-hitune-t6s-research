package X4;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.Y;
import b3.s;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;
import p167n.l;
import p167n.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends FrameLayout implements w {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final int[] f5671G = {R.attr.state_checked};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final s f5672H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final b f5673I;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f5674A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f5675B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f5676C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f5677D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f5678E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public I4.a f5679F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f5681b;
    public Drawable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5687i;
    public int j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final FrameLayout f5688l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f5689m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ImageView f5690n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ViewGroup f5691o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TextView f5692p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TextView f5693q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5694r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5695s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public l f5696t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f5697u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f5698v;
    public Drawable w;
    public ValueAnimator x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public s f5699y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f5700z;

    static {
        int i3 = 7;
        f5672H = new s(i3);
        f5673I = new b(i3);
    }

    public c(Context context) {
        super(context);
        this.f5680a = false;
        this.f5694r = -1;
        this.f5695s = 0;
        this.f5699y = f5672H;
        this.f5700z = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f5674A = false;
        this.f5675B = 0;
        this.f5676C = 0;
        this.f5677D = false;
        this.f5678E = 0;
        int i3 = 1;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f5688l = (FrameLayout) findViewById(com.ugreen.iot.R.id.navigation_bar_item_icon_container);
        this.f5689m = findViewById(com.ugreen.iot.R.id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(com.ugreen.iot.R.id.navigation_bar_item_icon_view);
        this.f5690n = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(com.ugreen.iot.R.id.navigation_bar_item_labels_group);
        this.f5691o = viewGroup;
        TextView textView = (TextView) findViewById(com.ugreen.iot.R.id.navigation_bar_item_small_label_view);
        this.f5692p = textView;
        TextView textView2 = (TextView) findViewById(com.ugreen.iot.R.id.navigation_bar_item_large_label_view);
        this.f5693q = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f5682d = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f5683e = viewGroup.getPaddingBottom();
        this.f5684f = getResources().getDimensionPixelSize(com.ugreen.iot.R.dimen.m3_navigation_item_active_indicator_label_padding);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        setFocusable(true);
        a(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new K4.a((L4.a) this, i3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public static void f(TextView textView, int i3) {
        int iRound;
        textView.setTextAppearance(i3);
        Context context = textView.getContext();
        if (i3 == 0) {
            iRound = 0;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, F4.a.f1691J);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(0, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                iRound = typedValue.getComplexUnit() == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
            } else {
                iRound = 0;
            }
        }
        if (iRound != 0) {
            textView.setTextSize(0, iRound);
        }
    }

    public static void g(View view, float f10, float f11, int i3) {
        view.setScaleX(f10);
        view.setScaleY(f11);
        view.setVisibility(i3);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f5688l;
        return frameLayout != null ? frameLayout : this.f5690n;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i3 = 0;
        for (int i10 = 0; i10 < iIndexOfChild; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof c) && childAt.getVisibility() == 0) {
                i3++;
            }
        }
        return i3;
    }

    private int getSuggestedIconHeight() {
        return getIconOrContainer().getMeasuredHeight() + ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin;
    }

    private int getSuggestedIconWidth() {
        I4.a aVar = this.f5679F;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.f5679F.f2622e.f2655b.w.intValue();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.f5690n.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    public static void h(View view, int i3, int i10) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i3;
        layoutParams.bottomMargin = i3;
        layoutParams.gravity = i10;
        view.setLayoutParams(layoutParams);
    }

    public static void j(int i3, View view) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i3);
    }

    public final void a(float f10, float f11) {
        this.f5685g = f10 - f11;
        this.f5686h = (f11 * 1.0f) / f10;
        this.f5687i = (f10 * 1.0f) / f11;
    }

    public final void b() {
        l lVar = this.f5696t;
        if (lVar != null) {
            setChecked(lVar.isChecked());
        }
    }

    @Override // p167n.w
    public final void c(l lVar) {
        this.f5696t = lVar;
        setCheckable(lVar.isCheckable());
        setChecked(lVar.isChecked());
        setEnabled(lVar.isEnabled());
        setIcon(lVar.getIcon());
        setTitle(lVar.f36055e);
        setId(lVar.f36052a);
        if (!TextUtils.isEmpty(lVar.f36065q)) {
            setContentDescription(lVar.f36065q);
        }
        p000a.a.t0(this, !TextUtils.isEmpty(lVar.f36066r) ? lVar.f36066r : lVar.f36055e);
        setVisibility(lVar.isVisible() ? 0 : 8);
        this.f5680a = true;
    }

    public final void d() {
        Drawable rippleDrawable = this.c;
        ColorStateList colorStateList = this.f5681b;
        FrameLayout frameLayout = this.f5688l;
        RippleDrawable rippleDrawable2 = null;
        boolean z10 = true;
        if (colorStateList != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f5674A && getActiveIndicatorDrawable() != null && frameLayout != null && activeIndicatorDrawable != null) {
                rippleDrawable2 = new RippleDrawable(p004a5.a.c(this.f5681b), null, activeIndicatorDrawable);
                z10 = false;
            } else if (rippleDrawable == null) {
                rippleDrawable = new RippleDrawable(p004a5.a.a(this.f5681b), null, null);
            }
        }
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            frameLayout.setForeground(rippleDrawable2);
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        setBackground(rippleDrawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f5688l;
        if (frameLayout != null && this.f5674A) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(float f10, float f11) {
        View view = this.f5689m;
        if (view != null) {
            s sVar = this.f5699y;
            sVar.getClass();
            view.setScaleX(G4.a.a(0.4f, 1.0f, f10));
            view.setScaleY(sVar.h(f10, f11));
            view.setAlpha(G4.a.b(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, f11 == CropImageView.DEFAULT_ASPECT_RATIO ? 0.8f : 0.0f, f11 == CropImageView.DEFAULT_ASPECT_RATIO ? 1.0f : 0.2f, f10));
        }
        this.f5700z = f10;
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.f5689m;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public I4.a getBadge() {
        return this.f5679F;
    }

    public int getItemBackgroundResId() {
        return com.ugreen.iot.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // p167n.w
    public l getItemData() {
        return this.f5696t;
    }

    public int getItemDefaultMarginResId() {
        return com.ugreen.iot.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f5694r;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        ViewGroup viewGroup = this.f5691o;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return viewGroup.getMeasuredHeight() + getSuggestedIconHeight() + (viewGroup.getVisibility() == 0 ? this.f5684f : 0) + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        ViewGroup viewGroup = this.f5691o;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), viewGroup.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
    }

    public final void i(int i3) {
        View view = this.f5689m;
        if (view == null || i3 <= 0) {
            return;
        }
        int iMin = Math.min(this.f5675B, i3 - (this.f5678E * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.height = (this.f5677D && this.j == 2) ? iMin : this.f5676C;
        layoutParams.width = iMin;
        view.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 1);
        l lVar = this.f5696t;
        if (lVar != null && lVar.isCheckable() && this.f5696t.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f5671G);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        I4.a aVar = this.f5679F;
        if (aVar != null && aVar.isVisible()) {
            l lVar = this.f5696t;
            CharSequence charSequence = lVar.f36055e;
            if (!TextUtils.isEmpty(lVar.f36065q)) {
                charSequence = this.f5696t.f36065q;
            }
            accessibilityNodeInfo.setContentDescription(((Object) charSequence) + ", " + ((Object) this.f5679F.c()));
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) we.h.a(0, 1, getItemVisiblePosition(), 1, isSelected()).f38329a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) o0.d.f36211g.f36224a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.ugreen.iot.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i10, int i11, int i12) {
        super.onSizeChanged(i3, i10, i11, i12);
        post(new M5.e(this, i3, 1));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.f5689m;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        d();
    }

    public void setActiveIndicatorEnabled(boolean z10) {
        this.f5674A = z10;
        d();
        View view = this.f5689m;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i3) {
        this.f5676C = i3;
        i(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i3) {
        if (this.f5684f != i3) {
            this.f5684f = i3;
            b();
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i3) {
        this.f5678E = i3;
        i(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z10) {
        this.f5677D = z10;
    }

    public void setActiveIndicatorWidth(int i3) {
        this.f5675B = i3;
        i(getWidth());
    }

    public void setBadge(I4.a aVar) {
        I4.a aVar2 = this.f5679F;
        if (aVar2 == aVar) {
            return;
        }
        ImageView imageView = this.f5690n;
        if (aVar2 != null && imageView != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            if (this.f5679F != null) {
                setClipChildren(true);
                setClipToPadding(true);
                I4.a aVar3 = this.f5679F;
                if (aVar3 != null) {
                    if (aVar3.d() != null) {
                        aVar3.d().setForeground(null);
                    } else {
                        imageView.getOverlay().remove(aVar3);
                    }
                }
                this.f5679F = null;
            }
        }
        this.f5679F = aVar;
        if (imageView == null || aVar == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        I4.a aVar4 = this.f5679F;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        aVar4.setBounds(rect);
        aVar4.k(imageView, null);
        if (aVar4.d() != null) {
            aVar4.d().setForeground(aVar4);
        } else {
            imageView.getOverlay().add(aVar4);
        }
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0095  */
    public void setChecked(boolean z10) {
        TextView textView = this.f5693q;
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
        TextView textView2 = this.f5692p;
        textView2.setPivotX(textView2.getWidth() / 2);
        textView2.setPivotY(textView2.getBaseline());
        float f10 = z10 ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO;
        if (this.f5674A && this.f5680a) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            if (isAttachedToWindow()) {
                ValueAnimator valueAnimator = this.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.x = null;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f5700z, f10);
                this.x = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new a(this, f10));
                this.x.setInterpolator(p000a.a.p0(getContext(), com.ugreen.iot.R.attr.motionEasingEmphasizedInterpolator, G4.a.f2124b));
                this.x.setDuration(p000a.a.o0(getContext(), com.ugreen.iot.R.attr.motionDurationLong2, getResources().getInteger(com.ugreen.iot.R.integer.material_motion_duration_long_1)));
                this.x.start();
            } else {
                e(f10, f10);
            }
        } else {
            e(f10, f10);
        }
        int i3 = this.j;
        ViewGroup viewGroup = this.f5691o;
        if (i3 != -1) {
            if (i3 == 0) {
                if (z10) {
                    h(getIconOrContainer(), this.f5682d, 49);
                    j(this.f5683e, viewGroup);
                    textView.setVisibility(0);
                } else {
                    h(getIconOrContainer(), this.f5682d, 17);
                    j(0, viewGroup);
                    textView.setVisibility(4);
                }
                textView2.setVisibility(4);
            } else if (i3 == 1) {
                j(this.f5683e, viewGroup);
                if (z10) {
                    h(getIconOrContainer(), (int) (this.f5682d + this.f5685g), 49);
                    g(textView, 1.0f, 1.0f, 0);
                    float f11 = this.f5686h;
                    g(textView2, f11, f11, 4);
                } else {
                    h(getIconOrContainer(), this.f5682d, 49);
                    float f12 = this.f5687i;
                    g(textView, f12, f12, 4);
                    g(textView2, 1.0f, 1.0f, 0);
                }
            } else if (i3 == 2) {
                h(getIconOrContainer(), this.f5682d, 17);
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
        } else if (this.k) {
            if (z10) {
                h(getIconOrContainer(), this.f5682d, 49);
                j(this.f5683e, viewGroup);
                textView.setVisibility(0);
            } else {
                h(getIconOrContainer(), this.f5682d, 17);
                j(0, viewGroup);
                textView.setVisibility(4);
            }
            textView2.setVisibility(4);
        } else {
            j(this.f5683e, viewGroup);
            if (z10) {
                h(getIconOrContainer(), (int) (this.f5682d + this.f5685g), 49);
                g(textView, 1.0f, 1.0f, 0);
                float f13 = this.f5686h;
                g(textView2, f13, f13, 4);
            } else {
                h(getIconOrContainer(), this.f5682d, 49);
                float f14 = this.f5687i;
                g(textView, f14, f14, 4);
                g(textView2, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f5692p.setEnabled(z10);
        this.f5693q.setEnabled(z10);
        this.f5690n.setEnabled(z10);
        if (!z10) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            Y.a(this, null);
        } else {
            PointerIcon systemIcon = PointerIcon.getSystemIcon(getContext(), 1002);
            WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
            Y.a(this, systemIcon);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f5698v) {
            return;
        }
        this.f5698v = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.w = drawable;
            ColorStateList colorStateList = this.f5697u;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.f5690n.setImageDrawable(drawable);
    }

    public void setIconSize(int i3) {
        ImageView imageView = this.f5690n;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i3;
        layoutParams.height = i3;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f5697u = colorStateList;
        if (this.f5696t == null || (drawable = this.w) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.w.invalidateSelf();
    }

    public void setItemBackground(int i3) {
        setItemBackground(i3 == 0 ? null : getContext().getDrawable(i3));
    }

    public void setItemPaddingBottom(int i3) {
        if (this.f5683e != i3) {
            this.f5683e = i3;
            b();
        }
    }

    public void setItemPaddingTop(int i3) {
        if (this.f5682d != i3) {
            this.f5682d = i3;
            b();
        }
    }

    public void setItemPosition(int i3) {
        this.f5694r = i3;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f5681b = colorStateList;
        d();
    }

    public void setLabelVisibilityMode(int i3) {
        if (this.j != i3) {
            this.j = i3;
            if (this.f5677D && i3 == 2) {
                this.f5699y = f5673I;
            } else {
                this.f5699y = f5672H;
            }
            i(getWidth());
            b();
        }
    }

    public void setShifting(boolean z10) {
        if (this.k != z10) {
            this.k = z10;
            b();
        }
    }

    public void setTextAppearanceActive(int i3) {
        this.f5695s = i3;
        TextView textView = this.f5693q;
        f(textView, i3);
        a(this.f5692p.getTextSize(), textView.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z10) {
        setTextAppearanceActive(this.f5695s);
        TextView textView = this.f5693q;
        textView.setTypeface(textView.getTypeface(), z10 ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i3) {
        TextView textView = this.f5692p;
        f(textView, i3);
        a(textView.getTextSize(), this.f5693q.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f5692p.setTextColor(colorStateList);
            this.f5693q.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f5692p.setText(charSequence);
        this.f5693q.setText(charSequence);
        l lVar = this.f5696t;
        if (lVar == null || TextUtils.isEmpty(lVar.f36065q)) {
            setContentDescription(charSequence);
        }
        l lVar2 = this.f5696t;
        if (lVar2 != null && !TextUtils.isEmpty(lVar2.f36066r)) {
            charSequence = this.f5696t.f36066r;
        }
        p000a.a.t0(this, charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.c = drawable;
        d();
    }
}
