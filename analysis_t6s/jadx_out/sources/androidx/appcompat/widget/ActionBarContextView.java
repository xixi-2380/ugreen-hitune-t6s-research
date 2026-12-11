package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.C0882k0;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0311a f7549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f7550b;
    public ActionMenuView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0338m f7551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0882k0 f7553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f7556i;
    public CharSequence j;
    public View k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f7557l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f7558m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinearLayout f7559n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f7560o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f7561p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f7562q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f7563r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f7564s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f7565t;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet, R.attr.actionModeStyle);
        this.f7549a = new C0311a(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f7550b = context;
        } else {
            this.f7550b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p092h.a.f30693d, R.attr.actionModeStyle, 0);
        setBackground((!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : kotlin.reflect.full.a.v(resourceId, context));
        this.f7562q = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f7563r = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f7552e = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f7565t = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static int f(View view, int i3, int i10) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), i10);
        return Math.max(0, i3 - view.getMeasuredWidth());
    }

    public static int g(View view, int i3, int i10, int i11, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i12 = ((i11 - measuredHeight) / 2) + i10;
        if (z10) {
            view.layout(i3 - measuredWidth, i12, i3, measuredHeight + i12);
        } else {
            view.layout(i3, i12, i3 + measuredWidth, measuredHeight + i12);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    public final void c(p154m.b bVar) {
        View view = this.k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f7565t, (ViewGroup) this, false);
            this.k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.k);
        }
        View viewFindViewById = this.k.findViewById(R.id.action_mode_close_button);
        this.f7557l = viewFindViewById;
        viewFindViewById.setOnClickListener(new A4.m(bVar, 4));
        p167n.j jVarC = bVar.c();
        C0338m c0338m = this.f7551d;
        if (c0338m != null) {
            c0338m.l();
            C0326g c0326g = c0338m.f7906u;
            if (c0326g != null && c0326g.b()) {
                c0326g.f36090i.dismiss();
            }
        }
        C0338m c0338m2 = new C0338m(getContext());
        this.f7551d = c0338m2;
        c0338m2.f7898m = true;
        c0338m2.f7899n = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        jVarC.b(this.f7551d, this.f7550b);
        C0338m c0338m3 = this.f7551d;
        p167n.x xVar = c0338m3.f7895h;
        if (xVar == null) {
            p167n.x xVar2 = (p167n.x) c0338m3.f7891d.inflate(c0338m3.f7893f, (ViewGroup) this, false);
            c0338m3.f7895h = xVar2;
            xVar2.a(c0338m3.c);
            c0338m3.g(true);
        }
        p167n.x xVar3 = c0338m3.f7895h;
        if (xVar != xVar3) {
            ((ActionMenuView) xVar3).setPresenter(c0338m3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) xVar3;
        this.c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.c, layoutParams);
    }

    public final void d() {
        if (this.f7559n == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f7559n = linearLayout;
            this.f7560o = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f7561p = (TextView) this.f7559n.findViewById(R.id.action_bar_subtitle);
            int i3 = this.f7562q;
            if (i3 != 0) {
                this.f7560o.setTextAppearance(getContext(), i3);
            }
            int i10 = this.f7563r;
            if (i10 != 0) {
                this.f7561p.setTextAppearance(getContext(), i10);
            }
        }
        this.f7560o.setText(this.f7556i);
        this.f7561p.setText(this.j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f7556i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.j);
        this.f7561p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f7559n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f7559n.getParent() == null) {
            addView(this.f7559n);
        }
    }

    public final void e() {
        removeAllViews();
        this.f7558m = null;
        this.c = null;
        this.f7551d = null;
        View view = this.f7557l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f7553f != null ? this.f7549a.f7788a : getVisibility();
    }

    public int getContentHeight() {
        return this.f7552e;
    }

    public CharSequence getSubtitle() {
        return this.j;
    }

    public CharSequence getTitle() {
        return this.f7556i;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i3) {
        if (i3 != getVisibility()) {
            C0882k0 c0882k0 = this.f7553f;
            if (c0882k0 != null) {
                c0882k0.b();
            }
            super.setVisibility(i3);
        }
    }

    public final C0882k0 i(int i3, long j) {
        C0882k0 c0882k0 = this.f7553f;
        if (c0882k0 != null) {
            c0882k0.b();
        }
        C0311a c0311a = this.f7549a;
        if (i3 != 0) {
            C0882k0 c0882k0A = AbstractC0872f0.a(this);
            c0882k0A.a(CropImageView.DEFAULT_ASPECT_RATIO);
            c0882k0A.c(j);
            ((ActionBarContextView) c0311a.c).f7553f = c0882k0A;
            c0311a.f7788a = i3;
            c0882k0A.d(c0311a);
            return c0882k0A;
        }
        if (getVisibility() != 0) {
            setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
        }
        C0882k0 c0882k0A2 = AbstractC0872f0.a(this);
        c0882k0A2.a(1.0f);
        c0882k0A2.c(j);
        ((ActionBarContextView) c0311a.c).f7553f = c0882k0A2;
        c0311a.f7788a = i3;
        c0882k0A2.d(c0311a);
        return c0882k0A2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i3;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, p092h.a.f30691a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        C0338m c0338m = this.f7551d;
        if (c0338m != null) {
            Configuration configuration2 = c0338m.f7890b.getResources().getConfiguration();
            int i10 = configuration2.screenWidthDp;
            int i11 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i10 > 600 || ((i10 > 960 && i11 > 720) || (i10 > 720 && i11 > 960))) {
                i3 = 5;
            } else if (i10 >= 500 || ((i10 > 640 && i11 > 480) || (i10 > 480 && i11 > 640))) {
                i3 = 4;
            } else {
                i3 = i10 >= 360 ? 3 : 2;
            }
            c0338m.f7902q = i3;
            p167n.j jVar = c0338m.c;
            if (jVar != null) {
                jVar.p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0338m c0338m = this.f7551d;
        if (c0338m != null) {
            c0338m.l();
            C0326g c0326g = this.f7551d.f7906u;
            if (c0326g == null || !c0326g.b()) {
                return;
            }
            c0326g.f36090i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f7555h = false;
        }
        if (!this.f7555h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f7555h = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f7555h = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        boolean z11 = C1.f7615a;
        boolean z12 = getLayoutDirection() == 1;
        int paddingRight = z12 ? (i11 - i3) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i12 - i10) - getPaddingTop()) - getPaddingBottom();
        View view = this.k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.k.getLayoutParams();
            int i13 = z12 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i14 = z12 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i15 = z12 ? paddingRight - i13 : paddingRight + i13;
            int iG = g(this.k, i15, paddingTop, paddingTop2, z12) + i15;
            paddingRight = z12 ? iG - i14 : iG + i14;
        }
        LinearLayout linearLayout = this.f7559n;
        if (linearLayout != null && this.f7558m == null && linearLayout.getVisibility() != 8) {
            paddingRight += g(this.f7559n, paddingRight, paddingTop, paddingTop2, z12);
        }
        View view2 = this.f7558m;
        if (view2 != null) {
            g(view2, paddingRight, paddingTop, paddingTop2, z12);
        }
        int paddingLeft = z12 ? getPaddingLeft() : (i11 - i3) - getPaddingRight();
        ActionMenuView actionMenuView = this.c;
        if (actionMenuView != null) {
            g(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z12);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        int mode = View.MeasureSpec.getMode(i3);
        int i11 = Pow2.MAX_POW2;
        if (mode != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i10) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i3);
        int size2 = this.f7552e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i10);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.k;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.k.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.f7559n;
        if (linearLayout != null && this.f7558m == null) {
            if (this.f7564s) {
                this.f7559n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f7559n.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f7559n.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f7558m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i12 = layoutParams.width;
            int i13 = i12 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i12 >= 0) {
                paddingLeft = Math.min(i12, paddingLeft);
            }
            int i14 = layoutParams.height;
            if (i14 == -2) {
                i11 = Integer.MIN_VALUE;
            }
            if (i14 >= 0) {
                iMin = Math.min(i14, iMin);
            }
            this.f7558m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i13), View.MeasureSpec.makeMeasureSpec(iMin, i11));
        }
        if (this.f7552e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            int measuredHeight = getChildAt(i16).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i15) {
                i15 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i15);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f7554g = false;
        }
        if (!this.f7554g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f7554g = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f7554g = false;
        return true;
    }

    public void setContentHeight(int i3) {
        this.f7552e = i3;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f7558m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f7558m = view;
        if (view != null && (linearLayout = this.f7559n) != null) {
            removeView(linearLayout);
            this.f7559n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.j = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f7556i = charSequence;
        d();
        AbstractC0872f0.p(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f7564s) {
            requestLayout();
        }
        this.f7564s = z10;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
