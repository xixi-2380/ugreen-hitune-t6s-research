package com.google.android.material.appbar;

import H4.f;
import H4.h;
import H4.i;
import H4.n;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.L0;
import androidx.core.view.U;
import androidx.core.view.W;
import com.google.android.material.internal.k;
import com.th3rdwave.safeareacontext.g;
import com.ugreen.iot.R;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public L0 f21007A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f21008B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f21009C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f21010D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f21011E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21013b;
    public ViewGroup c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f21014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f21015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21019i;
    public final Rect j;
    public final com.google.android.material.internal.b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final U4.a f21020l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f21021m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f21022n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f21023o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f21024p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f21025q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f21026r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ValueAnimator f21027s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f21028t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TimeInterpolator f21029u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TimeInterpolator f21030v;
    public int w;
    public h x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f21031y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f21032z;

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        int i3;
        ColorStateList colorStateListU;
        ColorStateList colorStateListU2;
        super(p112i5.a.a(context, attributeSet, R.attr.collapsingToolbarLayoutStyle, R.style.Widget_Design_CollapsingToolbar), attributeSet, R.attr.collapsingToolbarLayoutStyle);
        int i10 = 1;
        this.f21012a = true;
        this.j = new Rect();
        this.w = -1;
        this.f21008B = 0;
        this.f21010D = 0;
        Context context2 = getContext();
        com.google.android.material.internal.b bVar = new com.google.android.material.internal.b(this);
        this.k = bVar;
        bVar.f21266W = G4.a.f2126e;
        bVar.i(false);
        bVar.f21254J = false;
        this.f21020l = new U4.a(context2);
        k.a(context2, attributeSet, R.attr.collapsingToolbarLayoutStyle, R.style.Widget_Design_CollapsingToolbar);
        int[] iArr = F4.a.k;
        k.b(context2, attributeSet, iArr, R.attr.collapsingToolbarLayoutStyle, R.style.Widget_Design_CollapsingToolbar, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.collapsingToolbarLayoutStyle, R.style.Widget_Design_CollapsingToolbar);
        int i11 = typedArrayObtainStyledAttributes.getInt(4, 8388691);
        if (bVar.j != i11) {
            bVar.j = i11;
            bVar.i(false);
        }
        bVar.l(typedArrayObtainStyledAttributes.getInt(0, 8388627));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.f21019i = dimensionPixelSize;
        this.f21018h = dimensionPixelSize;
        this.f21017g = dimensionPixelSize;
        this.f21016f = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            this.f21016f = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            this.f21018h = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(9)) {
            this.f21017g = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f21019i = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        }
        this.f21021m = typedArrayObtainStyledAttributes.getBoolean(20, true);
        setTitle(typedArrayObtainStyledAttributes.getText(18));
        bVar.n(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        bVar.k(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayObtainStyledAttributes.hasValue(10)) {
            bVar.n(typedArrayObtainStyledAttributes.getResourceId(10, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            bVar.k(typedArrayObtainStyledAttributes.getResourceId(1, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(22)) {
            int i12 = typedArrayObtainStyledAttributes.getInt(22, -1);
            setTitleEllipsize(i12 != 0 ? i12 != 1 ? i12 != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE : TextUtils.TruncateAt.MIDDLE : TextUtils.TruncateAt.START);
        }
        if (typedArrayObtainStyledAttributes.hasValue(11) && bVar.f21292n != (colorStateListU2 = com.ugreen.unisdk.h6magic.custom.ota.a.u(context2, typedArrayObtainStyledAttributes, 11))) {
            bVar.f21292n = colorStateListU2;
            bVar.i(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2) && bVar.f21294o != (colorStateListU = com.ugreen.unisdk.h6magic.custom.ota.a.u(context2, typedArrayObtainStyledAttributes, 2))) {
            bVar.f21294o = colorStateListU;
            bVar.i(false);
        }
        this.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, -1);
        if (typedArrayObtainStyledAttributes.hasValue(14) && (i3 = typedArrayObtainStyledAttributes.getInt(14, 1)) != bVar.f21293n0) {
            bVar.f21293n0 = i3;
            Bitmap bitmap = bVar.f21255K;
            if (bitmap != null) {
                bitmap.recycle();
                bVar.f21255K = null;
            }
            bVar.i(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            bVar.V = AnimationUtils.loadInterpolator(context2, typedArrayObtainStyledAttributes.getResourceId(21, 0));
            bVar.i(false);
        }
        this.f21028t = typedArrayObtainStyledAttributes.getInt(15, 600);
        this.f21029u = p000a.a.p0(context2, R.attr.motionEasingStandardInterpolator, G4.a.c);
        this.f21030v = p000a.a.p0(context2, R.attr.motionEasingStandardInterpolator, G4.a.f2125d);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(3));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(17));
        setTitleCollapseMode(typedArrayObtainStyledAttributes.getInt(19, 0));
        this.f21013b = typedArrayObtainStyledAttributes.getResourceId(23, -1);
        this.f21009C = typedArrayObtainStyledAttributes.getBoolean(13, false);
        this.f21011E = typedArrayObtainStyledAttributes.getBoolean(12, false);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        H4.c cVar = new H4.c(this, i10);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        W.m(this, cVar);
    }

    public static n b(View view) {
        n nVar = (n) view.getTag(R.id.view_offset_helper);
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = new n(view);
        view.setTag(R.id.view_offset_helper, nVar2);
        return nVar2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
        ColorStateList colorStateListValueOf;
        Context context = getContext();
        TypedValue typedValueQ = g.Q(R.attr.colorSurfaceContainer, context);
        if (typedValueQ != null) {
            int i3 = typedValueQ.resourceId;
            if (i3 != 0) {
                colorStateListValueOf = T4.c.d(i3, context);
            } else {
                int i10 = typedValueQ.data;
                if (i10 != 0) {
                    colorStateListValueOf = ColorStateList.valueOf(i10);
                } else {
                    colorStateListValueOf = null;
                }
            }
        } else {
            colorStateListValueOf = null;
        }
        if (colorStateListValueOf != null) {
            return colorStateListValueOf.getDefaultColor();
        }
        float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
        U4.a aVar = this.f21020l;
        int i11 = aVar.f5210d;
        return (aVar.f5208a && p093h0.b.i(i11, 255) == aVar.f5210d) ? aVar.a(dimension, i11) : i11;
    }

    public final void a() {
        View view;
        if (this.f21012a) {
            ViewGroup viewGroup = null;
            this.c = null;
            this.f21014d = null;
            int i3 = this.f21013b;
            if (i3 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i3);
                this.c = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    while (true) {
                        if (parent == this) {
                            view = viewGroup2;
                            break;
                        } else {
                            if (parent == null) {
                                break;
                            }
                            if (parent instanceof View) {
                                view = (View) parent;
                            }
                            parent = parent.getParent();
                            view = view;
                        }
                    }
                    this.f21014d = view;
                }
            }
            if (this.c == null) {
                int childCount = getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = getChildAt(i10);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.c = viewGroup;
            }
            c();
            this.f21012a = false;
        }
    }

    public final void c() {
        View view;
        if (!this.f21021m && (view = this.f21015e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f21015e);
            }
        }
        if (!this.f21021m || this.c == null) {
            return;
        }
        if (this.f21015e == null) {
            this.f21015e = new View(getContext());
        }
        if (this.f21015e.getParent() == null) {
            this.c.addView(this.f21015e, -1, -1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof H4.g;
    }

    public final void d() {
        if (this.f21023o == null && this.f21024p == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f21031y < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        a();
        if (this.c == null && (drawable = this.f21023o) != null && this.f21025q > 0) {
            drawable.mutate().setAlpha(this.f21025q);
            this.f21023o.draw(canvas);
        }
        if (this.f21021m && this.f21022n) {
            ViewGroup viewGroup = this.c;
            com.google.android.material.internal.b bVar = this.k;
            if (viewGroup == null || this.f21023o == null || this.f21025q <= 0 || this.f21032z != 1 || bVar.f21272b >= bVar.f21277e) {
                bVar.d(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.f21023o.getBounds(), Region.Op.DIFFERENCE);
                bVar.d(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.f21024p == null || this.f21025q <= 0) {
            return;
        }
        L0 l3 = this.f21007A;
        int iD = l3 != null ? l3.d() : 0;
        if (iD > 0) {
            this.f21024p.setBounds(0, -this.f21031y, getWidth(), iD - this.f21031y);
            this.f21024p.mutate().setAlpha(this.f21025q);
            this.f21024p.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z10;
        View view2;
        Drawable drawable = this.f21023o;
        if (drawable == null || this.f21025q <= 0 || ((view2 = this.f21014d) == null || view2 == this ? view != this.c : view != view2)) {
            z10 = false;
        } else {
            int width = getWidth();
            int height = getHeight();
            if (this.f21032z == 1 && view != null && this.f21021m) {
                height = view.getBottom();
            }
            drawable.setBounds(0, 0, width, height);
            this.f21023o.mutate().setAlpha(this.f21025q);
            this.f21023o.draw(canvas);
            z10 = true;
        }
        return super.drawChild(canvas, view, j) || z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        ColorStateList colorStateList;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f21024p;
        boolean z10 = false;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f21023o;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        com.google.android.material.internal.b bVar = this.k;
        if (bVar != null) {
            bVar.f21262R = drawableState;
            ColorStateList colorStateList2 = bVar.f21294o;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = bVar.f21292n) != null && colorStateList.isStateful())) {
                bVar.i(false);
                z10 = true;
            }
            state |= z10;
        }
        if (state) {
            invalidate();
        }
    }

    public final void e(int i3, int i10, int i11, int i12, boolean z10) {
        View view;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        if (!this.f21021m || (view = this.f21015e) == null) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int titleMarginStart = 0;
        boolean z11 = view.isAttachedToWindow() && this.f21015e.getVisibility() == 0;
        this.f21022n = z11;
        if (z11 || z10) {
            boolean z12 = getLayoutDirection() == 1;
            View view2 = this.f21014d;
            if (view2 == null) {
                view2 = this.c;
            }
            int height = ((getHeight() - b(view2).f2446b) - view2.getHeight()) - ((FrameLayout.LayoutParams) ((H4.g) view2.getLayoutParams())).bottomMargin;
            View view3 = this.f21015e;
            Rect rect = this.j;
            com.google.android.material.internal.c.a(this, view3, rect);
            ViewGroup viewGroup = this.c;
            if (viewGroup instanceof Toolbar) {
                Toolbar toolbar = (Toolbar) viewGroup;
                titleMarginStart = toolbar.getTitleMarginStart();
                titleMarginEnd = toolbar.getTitleMarginEnd();
                titleMarginTop = toolbar.getTitleMarginTop();
                titleMarginBottom = toolbar.getTitleMarginBottom();
            } else if (viewGroup instanceof android.widget.Toolbar) {
                android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                titleMarginStart = toolbar2.getTitleMarginStart();
                titleMarginEnd = toolbar2.getTitleMarginEnd();
                titleMarginTop = toolbar2.getTitleMarginTop();
                titleMarginBottom = toolbar2.getTitleMarginBottom();
            } else {
                titleMarginBottom = 0;
                titleMarginEnd = 0;
                titleMarginTop = 0;
            }
            int i13 = rect.left + (z12 ? titleMarginEnd : titleMarginStart);
            int i14 = rect.top + height + titleMarginTop;
            int i15 = rect.right;
            if (!z12) {
                titleMarginStart = titleMarginEnd;
            }
            int i16 = i15 - titleMarginStart;
            int i17 = (rect.bottom + height) - titleMarginBottom;
            com.google.android.material.internal.b bVar = this.k;
            Rect rect2 = bVar.f21283h;
            if (rect2.left != i13 || rect2.top != i14 || rect2.right != i16 || rect2.bottom != i17) {
                rect2.set(i13, i14, i16, i17);
                bVar.f21263S = true;
            }
            int i18 = z12 ? this.f21018h : this.f21016f;
            int i19 = rect.top + this.f21017g;
            int i20 = (i11 - i3) - (z12 ? this.f21016f : this.f21018h);
            int i21 = (i12 - i10) - this.f21019i;
            Rect rect3 = bVar.f21281g;
            if (rect3.left != i18 || rect3.top != i19 || rect3.right != i20 || rect3.bottom != i21) {
                rect3.set(i18, i19, i20, i21);
                bVar.f21263S = true;
            }
            bVar.i(z10);
        }
    }

    public final void f() {
        CharSequence title;
        if (this.c != null && this.f21021m && TextUtils.isEmpty(this.k.f21251G)) {
            ViewGroup viewGroup = this.c;
            if (viewGroup instanceof Toolbar) {
                title = ((Toolbar) viewGroup).getTitle();
            } else {
                title = viewGroup instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup).getTitle() : null;
            }
            setTitle(title);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        H4.g gVar = new H4.g(-1, -1);
        gVar.f2428a = 0;
        gVar.f2429b = 0.5f;
        return gVar;
    }

    public int getCollapsedTitleGravity() {
        return this.k.k;
    }

    public float getCollapsedTitleTextSize() {
        return this.k.f21290m;
    }

    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.k.w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public Drawable getContentScrim() {
        return this.f21023o;
    }

    public int getExpandedTitleGravity() {
        return this.k.j;
    }

    public int getExpandedTitleMarginBottom() {
        return this.f21019i;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f21018h;
    }

    public int getExpandedTitleMarginStart() {
        return this.f21016f;
    }

    public int getExpandedTitleMarginTop() {
        return this.f21017g;
    }

    public float getExpandedTitleTextSize() {
        return this.k.f21288l;
    }

    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.k.f21306z;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getHyphenationFrequency() {
        return this.k.f21299q0;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.k.f21286i0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float getLineSpacingAdd() {
        return this.k.f21286i0.getSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.k.f21286i0.getSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.k.f21293n0;
    }

    public int getScrimAlpha() {
        return this.f21025q;
    }

    public long getScrimAnimationDuration() {
        return this.f21028t;
    }

    public int getScrimVisibleHeightTrigger() {
        int i3 = this.w;
        if (i3 >= 0) {
            return i3 + this.f21008B + this.f21010D;
        }
        L0 l3 = this.f21007A;
        int iD = l3 != null ? l3.d() : 0;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + iD, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f21024p;
    }

    public CharSequence getTitle() {
        if (this.f21021m) {
            return this.k.f21251G;
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.f21032z;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.k.V;
    }

    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.k.f21250F;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.f21032z == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            setFitsSystemWindows(appBarLayout.getFitsSystemWindows());
            if (this.x == null) {
                this.x = new h(this);
            }
            appBarLayout.a(this.x);
            U.c(this);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.k.h(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        ViewParent parent = getParent();
        h hVar = this.x;
        if (hVar != null && (parent instanceof AppBarLayout) && (arrayList = ((AppBarLayout) parent).f20990h) != null) {
            arrayList.remove(hVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        L0 l3 = this.f21007A;
        if (l3 != null) {
            int iD = l3.d();
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < iD) {
                    childAt.offsetTopAndBottom(iD);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            n nVarB = b(getChildAt(i14));
            View view = nVarB.f2445a;
            nVarB.f2446b = view.getTop();
            nVarB.c = view.getLeft();
        }
        e(i3, i10, i11, i12, false);
        f();
        d();
        int childCount3 = getChildCount();
        for (int i15 = 0; i15 < childCount3; i15++) {
            b(getChildAt(i15)).a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007f  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        CollapsingToolbarLayout collapsingToolbarLayout;
        int measuredHeight;
        int measuredHeight2;
        a();
        super.onMeasure(i3, i10);
        int mode = View.MeasureSpec.getMode(i10);
        L0 l3 = this.f21007A;
        int iD = l3 != null ? l3.d() : 0;
        if ((mode == 0 || this.f21009C) && iD > 0) {
            this.f21008B = iD;
            super.onMeasure(i3, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iD, Pow2.MAX_POW2));
        }
        if (this.f21011E) {
            com.google.android.material.internal.b bVar = this.k;
            if (bVar.f21293n0 > 1) {
                f();
                collapsingToolbarLayout = this;
                collapsingToolbarLayout.e(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
                int i11 = bVar.f21296p;
                if (i11 > 1) {
                    TextPaint textPaint = bVar.f21265U;
                    textPaint.setTextSize(bVar.f21288l);
                    textPaint.setTypeface(bVar.f21306z);
                    textPaint.setLetterSpacing(bVar.f21282g0);
                    collapsingToolbarLayout.f21010D = (i11 - 1) * Math.round(textPaint.descent() + (-textPaint.ascent()));
                    super.onMeasure(i3, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + collapsingToolbarLayout.f21010D, Pow2.MAX_POW2));
                }
            } else {
                collapsingToolbarLayout = this;
            }
        } else {
            collapsingToolbarLayout = this;
        }
        ViewGroup viewGroup = collapsingToolbarLayout.c;
        if (viewGroup != null) {
            View view = collapsingToolbarLayout.f21014d;
            if (view == null || view == collapsingToolbarLayout) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    measuredHeight = viewGroup.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    measuredHeight = viewGroup.getMeasuredHeight();
                }
                setMinimumHeight(measuredHeight);
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                measuredHeight2 = view.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            } else {
                measuredHeight2 = view.getMeasuredHeight();
            }
            setMinimumHeight(measuredHeight2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i10, int i11, int i12) {
        super.onSizeChanged(i3, i10, i11, i12);
        Drawable drawable = this.f21023o;
        if (drawable != null) {
            ViewGroup viewGroup = this.c;
            if (this.f21032z == 1 && viewGroup != null && this.f21021m) {
                i10 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i3, i10);
        }
    }

    public void setCollapsedTitleGravity(int i3) {
        this.k.l(i3);
    }

    public void setCollapsedTitleTextAppearance(int i3) {
        this.k.k(i3);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        com.google.android.material.internal.b bVar = this.k;
        if (bVar.f21294o != colorStateList) {
            bVar.f21294o = colorStateList;
            bVar.i(false);
        }
    }

    public void setCollapsedTitleTextSize(float f10) {
        com.google.android.material.internal.b bVar = this.k;
        if (bVar.f21290m != f10) {
            bVar.f21290m = f10;
            bVar.i(false);
        }
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        com.google.android.material.internal.b bVar = this.k;
        if (bVar.m(typeface)) {
            bVar.i(false);
        }
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f21023o;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f21023o = drawableMutate;
            if (drawableMutate != null) {
                int width = getWidth();
                int height = getHeight();
                ViewGroup viewGroup = this.c;
                if (this.f21032z == 1 && viewGroup != null && this.f21021m) {
                    height = viewGroup.getBottom();
                }
                drawableMutate.setBounds(0, 0, width, height);
                this.f21023o.setCallback(this);
                this.f21023o.setAlpha(this.f21025q);
            }
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            postInvalidateOnAnimation();
        }
    }

    public void setContentScrimColor(int i3) {
        setContentScrim(new ColorDrawable(i3));
    }

    public void setContentScrimResource(int i3) {
        setContentScrim(getContext().getDrawable(i3));
    }

    public void setExpandedTitleColor(int i3) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i3));
    }

    public void setExpandedTitleGravity(int i3) {
        com.google.android.material.internal.b bVar = this.k;
        if (bVar.j != i3) {
            bVar.j = i3;
            bVar.i(false);
        }
    }

    public void setExpandedTitleMarginBottom(int i3) {
        this.f21019i = i3;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i3) {
        this.f21018h = i3;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i3) {
        this.f21016f = i3;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i3) {
        this.f21017g = i3;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i3) {
        this.k.n(i3);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        com.google.android.material.internal.b bVar = this.k;
        if (bVar.f21292n != colorStateList) {
            bVar.f21292n = colorStateList;
            bVar.i(false);
        }
    }

    public void setExpandedTitleTextSize(float f10) {
        com.google.android.material.internal.b bVar = this.k;
        if (bVar.f21288l != f10) {
            bVar.f21288l = f10;
            bVar.i(false);
        }
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        com.google.android.material.internal.b bVar = this.k;
        if (bVar.o(typeface)) {
            bVar.i(false);
        }
    }

    public void setExtraMultilineHeightEnabled(boolean z10) {
        this.f21011E = z10;
    }

    public void setForceApplySystemWindowInsetTop(boolean z10) {
        this.f21009C = z10;
    }

    public void setHyphenationFrequency(int i3) {
        this.k.f21299q0 = i3;
    }

    public void setLineSpacingAdd(float f10) {
        this.k.f21295o0 = f10;
    }

    public void setLineSpacingMultiplier(float f10) {
        this.k.f21297p0 = f10;
    }

    public void setMaxLines(int i3) {
        com.google.android.material.internal.b bVar = this.k;
        if (i3 != bVar.f21293n0) {
            bVar.f21293n0 = i3;
            Bitmap bitmap = bVar.f21255K;
            if (bitmap != null) {
                bitmap.recycle();
                bVar.f21255K = null;
            }
            bVar.i(false);
        }
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z10) {
        this.k.f21254J = z10;
    }

    public void setScrimAlpha(int i3) {
        ViewGroup viewGroup;
        if (i3 != this.f21025q) {
            if (this.f21023o != null && (viewGroup = this.c) != null) {
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                viewGroup.postInvalidateOnAnimation();
            }
            this.f21025q = i3;
            WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(long j) {
        this.f21028t = j;
    }

    public void setScrimVisibleHeightTrigger(int i3) {
        if (this.w != i3) {
            this.w = i3;
            d();
        }
    }

    public void setScrimsShown(boolean z10) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        boolean z11 = isLaidOut() && !isInEditMode();
        if (this.f21026r != z10) {
            if (z11) {
                int i3 = z10 ? 255 : 0;
                a();
                ValueAnimator valueAnimator = this.f21027s;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.f21027s = valueAnimator2;
                    valueAnimator2.setInterpolator(i3 > this.f21025q ? this.f21029u : this.f21030v);
                    this.f21027s.addUpdateListener(new f(this, 0));
                } else if (valueAnimator.isRunning()) {
                    this.f21027s.cancel();
                }
                this.f21027s.setDuration(this.f21028t);
                this.f21027s.setIntValues(this.f21025q, i3);
                this.f21027s.start();
            } else {
                setScrimAlpha(z10 ? 255 : 0);
            }
            this.f21026r = z10;
        }
    }

    public void setStaticLayoutBuilderConfigurer(i iVar) {
        com.google.android.material.internal.b bVar = this.k;
        if (iVar != null) {
            bVar.i(true);
        } else {
            bVar.getClass();
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f21024p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f21024p = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f21024p.setState(getDrawableState());
                }
                Drawable drawable3 = this.f21024p;
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.f21024p.setVisible(getVisibility() == 0, false);
                this.f21024p.setCallback(this);
                this.f21024p.setAlpha(this.f21025q);
            }
            WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarScrimColor(int i3) {
        setStatusBarScrim(new ColorDrawable(i3));
    }

    public void setStatusBarScrimResource(int i3) {
        setStatusBarScrim(getContext().getDrawable(i3));
    }

    public void setTitle(CharSequence charSequence) {
        com.google.android.material.internal.b bVar = this.k;
        if (charSequence == null || !TextUtils.equals(bVar.f21251G, charSequence)) {
            bVar.f21251G = charSequence;
            bVar.f21252H = null;
            Bitmap bitmap = bVar.f21255K;
            if (bitmap != null) {
                bitmap.recycle();
                bVar.f21255K = null;
            }
            bVar.i(false);
        }
        setContentDescription(getTitle());
    }

    public void setTitleCollapseMode(int i3) {
        this.f21032z = i3;
        boolean z10 = i3 == 1;
        this.k.c = z10;
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.f21032z == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
        }
        if (z10 && this.f21023o == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(TextUtils.TruncateAt truncateAt) {
        com.google.android.material.internal.b bVar = this.k;
        bVar.f21250F = truncateAt;
        bVar.i(false);
    }

    public void setTitleEnabled(boolean z10) {
        if (z10 != this.f21021m) {
            this.f21021m = z10;
            setContentDescription(getTitle());
            c();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        com.google.android.material.internal.b bVar = this.k;
        bVar.V = timeInterpolator;
        bVar.i(false);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z10 = i3 == 0;
        Drawable drawable = this.f21024p;
        if (drawable != null && drawable.isVisible() != z10) {
            this.f21024p.setVisible(z10, false);
        }
        Drawable drawable2 = this.f21023o;
        if (drawable2 == null || drawable2.isVisible() == z10) {
            return;
        }
        this.f21023o.setVisible(z10, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f21023o || drawable == this.f21024p;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        H4.g gVar = new H4.g(context, attributeSet);
        gVar.f2428a = 0;
        gVar.f2429b = 0.5f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F4.a.f1703l);
        gVar.f2428a = typedArrayObtainStyledAttributes.getInt(0, 0);
        gVar.f2429b = typedArrayObtainStyledAttributes.getFloat(1, 0.5f);
        typedArrayObtainStyledAttributes.recycle();
        return gVar;
    }

    public void setCollapsedTitleTextColor(int i3) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i3));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        H4.g gVar = new H4.g(-1, -1);
        gVar.f2428a = 0;
        gVar.f2429b = 0.5f;
        return gVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        H4.g gVar = new H4.g(layoutParams);
        gVar.f2428a = 0;
        gVar.f2429b = 0.5f;
        return gVar;
    }
}
