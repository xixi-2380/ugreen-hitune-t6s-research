package com.ugreen.uikit.widget;

import Eb.k;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.InterfaceC0898v;
import androidx.core.widget.NestedScrollView;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import ga.e;
import ga.f;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p095h3.d;
import p195p6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001-J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u0017J\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u0017J\u0017\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00042\b\b\u0001\u0010%\u001a\u00020\f¢\u0006\u0004\b&\u0010\u000fJ\u0017\u0010'\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b'\u0010$J\u0017\u0010(\u001a\u00020\u00042\b\b\u0001\u0010%\u001a\u00020\f¢\u0006\u0004\b(\u0010\u000fJ\u0017\u0010)\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b)\u0010 J\u0017\u0010*\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b*\u0010$J\u0017\u0010+\u001a\u00020\u00042\b\b\u0001\u0010%\u001a\u00020\f¢\u0006\u0004\b+\u0010\u000fJ\u0017\u0010,\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b,\u0010 ¨\u0006."}, d2 = {"Lcom/ugreen/uikit/widget/UPageTitleLayout;", "Landroid/widget/FrameLayout;", "", "text", "Lkotlin/m;", "setTitle", "(Ljava/lang/CharSequence;)V", "getTitle", "()Ljava/lang/CharSequence;", "Lcom/ugreen/uikit/widget/UTitleBar;", "getTitleBar", "()Lcom/ugreen/uikit/widget/UTitleBar;", "", ViewProps.COLOR, "setTitleBarColorInt", "(I)V", "setTitleBarContentColorInt", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "getCoordinatorLayout", "()Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "", "show", "setLargeTitleShow", "(Z)V", "collapsible", "setTitleCollapsible", ViewProps.ENABLED, "setBottomReserveEnabled", "setContentScrollEnabled", "Landroid/view/View$OnClickListener;", "listener", "setOnBackClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setLeftIcon", "(Landroid/graphics/drawable/Drawable;)V", "resId", "setLeftIconRes", "setRightFirstIcon", "setRightFirstIconRes", "setOnRightFirstClickListener", "setRightSecondIcon", "setRightSecondIconRes", "setOnRightSecondClickListener", "ga/h", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UPageTitleLayout extends FrameLayout {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f29819n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f29820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29821b;
    public CharSequence c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29825g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f29826h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f29827i;
    public float j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f29828l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AccelerateInterpolator f29829m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UPageTitleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h.g(context, "context");
        this.f29823e = true;
        this.f29825g = true;
        this.k = a.n(R.dimen.dp_8, this);
        this.f29828l = a.n(R.dimen.dp_48, this);
        this.f29829m = new AccelerateInterpolator();
        this.f29821b = true;
        LayoutInflater.from(context).inflate(R.layout.uikit_view_page_title_layout, this);
        int i3 = R.id.app_bar_layout;
        AppBarLayout appBarLayout = (AppBarLayout) d.t(R.id.app_bar_layout, this);
        if (appBarLayout != null) {
            i3 = R.id.collapsing_toolbar_layout;
            CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) d.t(R.id.collapsing_toolbar_layout, this);
            if (collapsingToolbarLayout != null) {
                i3 = R.id.coordinator_layout;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) d.t(R.id.coordinator_layout, this);
                if (coordinatorLayout != null) {
                    i3 = R.id.title_bar;
                    UTitleBar uTitleBar = (UTitleBar) d.t(R.id.title_bar, this);
                    if (uTitleBar != null) {
                        i3 = R.id.tv_large_title;
                        TextView textView = (TextView) d.t(R.id.tv_large_title, this);
                        if (textView != null) {
                            this.f29820a = new k(this, appBarLayout, collapsingToolbarLayout, coordinatorLayout, uTitleBar, textView);
                            this.f29821b = false;
                            if (attributeSet != null) {
                                TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p023ba.a.f13923f);
                                h.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
                                try {
                                    this.f29822d = typedArrayObtainStyledAttributes.getBoolean(4, false);
                                    this.f29823e = typedArrayObtainStyledAttributes.getBoolean(12, true);
                                    this.f29824f = typedArrayObtainStyledAttributes.getBoolean(1, false);
                                    this.f29825g = typedArrayObtainStyledAttributes.getBoolean(3, true);
                                    CharSequence text = typedArrayObtainStyledAttributes.getText(0);
                                    if (text != null) {
                                        setTitle(text);
                                    }
                                    if (typedArrayObtainStyledAttributes.hasValue(13)) {
                                        setTitleBarColorInt(typedArrayObtainStyledAttributes.getColor(13, 0));
                                    }
                                    if (typedArrayObtainStyledAttributes.hasValue(2)) {
                                        uTitleBar.setContentColorInt(typedArrayObtainStyledAttributes.getColor(2, uTitleBar.getF29870s()));
                                    }
                                    uTitleBar.setLeftShow(typedArrayObtainStyledAttributes.getBoolean(6, true));
                                    CharSequence text2 = typedArrayObtainStyledAttributes.getText(7);
                                    if (text2 != null) {
                                        uTitleBar.setLeftText(text2);
                                    }
                                    Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(5);
                                    if (drawable != null) {
                                        uTitleBar.setLeftIcon(drawable);
                                    }
                                    Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(8);
                                    if (drawable2 != null) {
                                        uTitleBar.setRightFirstIcon(drawable2);
                                    }
                                    Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(10);
                                    if (drawable3 != null) {
                                        uTitleBar.setRightSecondIcon(drawable3);
                                    }
                                    uTitleBar.setRightFirstShow(uTitleBar.getF29873v() || typedArrayObtainStyledAttributes.getBoolean(9, false));
                                    uTitleBar.setRightSecondShow(uTitleBar.getW() || typedArrayObtainStyledAttributes.getBoolean(11, false));
                                    typedArrayObtainStyledAttributes.recycle();
                                } catch (Throwable th) {
                                    typedArrayObtainStyledAttributes.recycle();
                                    throw th;
                                }
                            }
                            a();
                            d(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                            appBarLayout.a(new f(this, 0));
                            uTitleBar.post(new e(this, 3));
                            return;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(getResources().getResourceName(i3)));
    }

    public final void a() {
        k kVar = this.f29820a;
        TextView textView = kVar.c;
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) kVar.f1401f;
        textView.setVisibility((this.f29823e || this.f29822d) ? 0 : 8);
        ViewGroup.LayoutParams layoutParams = collapsingToolbarLayout.getLayoutParams();
        h.e(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        H4.d dVar = (H4.d) layoutParams;
        dVar.f2424a = this.f29823e ? 19 : 0;
        collapsingToolbarLayout.setLayoutParams(dVar);
        b();
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i3, ViewGroup.LayoutParams layoutParams) {
        h.g(child, "child");
        if (this.f29821b) {
            super.addView(child, i3, layoutParams);
            return;
        }
        if (this.f29826h != null) {
            throw new IllegalStateException("UPageTitleLayout supports only one content child.");
        }
        if (this.f29825g && !(child instanceof InterfaceC0898v)) {
            NestedScrollView nestedScrollView = new NestedScrollView(getContext(), null);
            nestedScrollView.setFillViewport(true);
            nestedScrollView.setClipToPadding(false);
            nestedScrollView.addView(child, new FrameLayout.LayoutParams(layoutParams != null ? layoutParams.width : -1, layoutParams != null ? layoutParams.height : -1));
            child = nestedScrollView;
        }
        p026c0.e eVar = new p026c0.e(layoutParams != null ? layoutParams.width : -1, layoutParams != null ? layoutParams.height : -1);
        eVar.b(new AppBarLayout.ScrollingViewBehavior());
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) eVar).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) eVar).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = marginLayoutParams.bottomMargin;
            eVar.setMarginStart(marginLayoutParams.getMarginStart());
            eVar.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        ((CoordinatorLayout) this.f29820a.f1399d).addView(child, eVar);
        this.f29826h = child;
        this.f29827i = child.getPaddingBottom();
        child.post(new e(this, 2));
    }

    public final void b() {
        k kVar = this.f29820a;
        int height = ((UTitleBar) kVar.f1402g).getHeight() > 0 ? ((UTitleBar) kVar.f1402g).getHeight() : a.n(R.dimen.dp_56, this);
        ((CollapsingToolbarLayout) kVar.f1401f).setMinimumHeight(height);
        TextView textView = kVar.c;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i3 = this.k;
        marginLayoutParams.topMargin = height + i3;
        marginLayoutParams.bottomMargin = i3;
        textView.setLayoutParams(marginLayoutParams);
        ((AppBarLayout) kVar.f1400e).post(new e(this, 0));
    }

    public final void c() {
        int totalScrollRange;
        int i3 = 0;
        if (this.f29824f && this.f29823e && (totalScrollRange = ((AppBarLayout) this.f29820a.f1400e).getTotalScrollRange()) >= 0) {
            i3 = totalScrollRange;
        }
        View view = this.f29826h;
        if (view == null) {
            return;
        }
        view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), this.f29827i + i3);
    }

    public final void d(float f10, float f11) {
        boolean z10 = this.f29823e;
        k kVar = this.f29820a;
        if (!z10 && !this.f29822d) {
            this.j = 1.0f;
            ((UTitleBar) kVar.f1402g).setTitleShow(true);
            ((UTitleBar) kVar.f1402g).setTitleAlpha(1.0f);
            kVar.c.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
            return;
        }
        if (!z10) {
            this.j = CropImageView.DEFAULT_ASPECT_RATIO;
            ((UTitleBar) kVar.f1402g).setTitleShow(false);
            kVar.c.setAlpha(1.0f);
        } else {
            this.j = p000a.a.o(f10, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
            float interpolation = this.f29829m.getInterpolation(p000a.a.o(f11, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
            ((UTitleBar) kVar.f1402g).setTitleShow(true);
            ((UTitleBar) kVar.f1402g).setTitleAlpha(interpolation);
            kVar.c.setAlpha(1.0f - interpolation);
        }
    }

    public final CoordinatorLayout getCoordinatorLayout() {
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f29820a.f1399d;
        h.f(coordinatorLayout, "coordinatorLayout");
        return coordinatorLayout;
    }

    /* JADX INFO: renamed from: getTitle, reason: from getter */
    public final CharSequence getC() {
        return this.c;
    }

    public final UTitleBar getTitleBar() {
        UTitleBar titleBar = (UTitleBar) this.f29820a.f1402g;
        h.f(titleBar, "titleBar");
        return titleBar;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ga.h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ga.h hVar = (ga.h) parcelable;
        super.onRestoreInstanceState(hVar.getSuperState());
        if (this.f29823e && hVar.f30650a) {
            ((AppBarLayout) this.f29820a.f1400e).post(new e(this, 1));
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ga.h hVar = new ga.h(super.onSaveInstanceState());
        hVar.f30650a = this.f29823e && this.j >= 1.0f;
        return hVar;
    }

    public final void setBottomReserveEnabled(boolean enabled) {
        if (this.f29824f == enabled) {
            return;
        }
        this.f29824f = enabled;
        c();
    }

    public final void setContentScrollEnabled(boolean enabled) {
        if (this.f29825g == enabled) {
            return;
        }
        this.f29825g = enabled;
        if (enabled) {
            return;
        }
        View view = this.f29826h;
        NestedScrollView nestedScrollView = view instanceof NestedScrollView ? (NestedScrollView) view : null;
        if (nestedScrollView != null && nestedScrollView.getChildCount() == 1) {
            View childAt = nestedScrollView.getChildAt(0);
            ViewGroup.LayoutParams layoutParams = nestedScrollView.getLayoutParams();
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f29820a.f1399d;
            int iIndexOfChild = coordinatorLayout.indexOfChild(nestedScrollView);
            if (iIndexOfChild < 0) {
                return;
            }
            nestedScrollView.removeView(childAt);
            coordinatorLayout.removeView(nestedScrollView);
            coordinatorLayout.addView(childAt, iIndexOfChild, layoutParams);
            h.d(childAt);
            this.f29826h = childAt;
            this.f29827i = childAt.getPaddingBottom();
            childAt.post(new e(this, 2));
            c();
        }
    }

    public final void setLargeTitleShow(boolean show) {
        if (this.f29822d != show || this.f29823e) {
            this.f29822d = show;
            this.f29823e = false;
            a();
            ((AppBarLayout) this.f29820a.f1400e).f(true, false, true);
            d(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            c();
        }
    }

    public final void setLeftIcon(Drawable drawable) {
        ((UTitleBar) this.f29820a.f1402g).setLeftIcon(drawable);
    }

    public final void setLeftIconRes(int resId) {
        ((UTitleBar) this.f29820a.f1402g).setLeftIcon(resId == 0 ? null : kotlin.reflect.full.a.v(resId, getContext()));
    }

    public final void setOnBackClickListener(View.OnClickListener listener) {
        ((UTitleBar) this.f29820a.f1402g).setOnBackClickListener(listener);
    }

    public final void setOnRightFirstClickListener(View.OnClickListener listener) {
        ((UTitleBar) this.f29820a.f1402g).setOnRightFirstClickListener(listener);
    }

    public final void setOnRightSecondClickListener(View.OnClickListener listener) {
        ((UTitleBar) this.f29820a.f1402g).setOnRightSecondClickListener(listener);
    }

    public final void setRightFirstIcon(Drawable drawable) {
        ((UTitleBar) this.f29820a.f1402g).setRightFirstIcon(drawable);
    }

    public final void setRightFirstIconRes(int resId) {
        ((UTitleBar) this.f29820a.f1402g).setRightFirstIcon(resId == 0 ? null : kotlin.reflect.full.a.v(resId, getContext()));
    }

    public final void setRightSecondIcon(Drawable drawable) {
        ((UTitleBar) this.f29820a.f1402g).setRightSecondIcon(drawable);
    }

    public final void setRightSecondIconRes(int resId) {
        ((UTitleBar) this.f29820a.f1402g).setRightSecondIcon(resId == 0 ? null : kotlin.reflect.full.a.v(resId, getContext()));
    }

    public final void setTitle(CharSequence text) {
        this.c = text;
        k kVar = this.f29820a;
        kVar.c.setText(text);
        ((UTitleBar) kVar.f1402g).setTitle(text);
    }

    public final void setTitleBarColorInt(int color) {
        ((UTitleBar) this.f29820a.f1402g).setBackgroundColor(color);
    }

    public final void setTitleBarContentColorInt(int color) {
        ((UTitleBar) this.f29820a.f1402g).setContentColorInt(color);
    }

    public final void setTitleCollapsible(boolean collapsible) {
        if (this.f29823e == collapsible) {
            return;
        }
        this.f29823e = collapsible;
        a();
        ((AppBarLayout) this.f29820a.f1400e).f(true, false, true);
        d(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
        c();
    }
}
