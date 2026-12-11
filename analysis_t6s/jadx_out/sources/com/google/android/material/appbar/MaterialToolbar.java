package com.google.android.material.appbar;

import Q3.l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import com.google.android.material.internal.k;
import com.ugreen.iot.R;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import p031c5.g;
import p167n.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final ImageView.ScaleType[] f21033c0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Integer f21034U;
    public boolean V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f21035W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ImageView.ScaleType f21036a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Boolean f21037b0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        super(p112i5.a.a(context, attributeSet, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar), attributeSet, 0);
        Context context2 = getContext();
        TypedArray typedArrayH = k.h(context2, attributeSet, F4.a.f1682A, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar, new int[0]);
        if (typedArrayH.hasValue(2)) {
            setNavigationIconTint(typedArrayH.getColor(2, -1));
        }
        this.V = typedArrayH.getBoolean(4, false);
        this.f21035W = typedArrayH.getBoolean(3, false);
        int i3 = typedArrayH.getInt(1, -1);
        if (i3 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f21033c0;
            if (i3 < scaleTypeArr.length) {
                this.f21036a0 = scaleTypeArr[i3];
            }
        }
        if (typedArrayH.hasValue(0)) {
            this.f21037b0 = Boolean.valueOf(typedArrayH.getBoolean(0, false));
        }
        typedArrayH.recycle();
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : T4.c.e(background);
        if (colorStateListValueOf != null) {
            g gVar = new g();
            gVar.k(colorStateListValueOf);
            gVar.i(context2);
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            gVar.j(W.e(this));
            setBackground(gVar);
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f21036a0;
    }

    public Integer getNavigationIconTint() {
        return this.f21034U;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void m(int i3) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof j;
        if (z10) {
            ((j) menu).w();
        }
        super.m(i3);
        if (z10) {
            ((j) menu).v();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        l.Y(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z10, i3, i10, i11, i12);
        P0.a aVar = k.c;
        ImageView imageView2 = null;
        if (this.V || this.f21035W) {
            ArrayList arrayListF = k.f(this, getTitle());
            TextView textView = arrayListF.isEmpty() ? null : (TextView) Collections.min(arrayListF, aVar);
            ArrayList arrayListF2 = k.f(this, getSubtitle());
            TextView textView2 = arrayListF2.isEmpty() ? null : (TextView) Collections.max(arrayListF2, aVar);
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i13 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i14 = 0; i14 < getChildCount(); i14++) {
                    View childAt = getChildAt(i14);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i13 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i13 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.V && textView != null) {
                    x(textView, pair);
                }
                if (this.f21035W && textView2 != null) {
                    x(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            for (int i15 = 0; i15 < getChildCount(); i15++) {
                View childAt2 = getChildAt(i15);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.f21037b0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f21036a0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        l.W(this, f10);
    }

    public void setLogoAdjustViewBounds(boolean z10) {
        Boolean bool = this.f21037b0;
        if (bool == null || bool.booleanValue() != z10) {
            this.f21037b0 = Boolean.valueOf(z10);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f21036a0 != scaleType) {
            this.f21036a0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f21034U != null) {
            drawable = drawable.mutate();
            drawable.setTint(this.f21034U.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i3) {
        this.f21034U = Integer.valueOf(i3);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z10) {
        if (this.f21035W != z10) {
            this.f21035W = z10;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z10) {
        if (this.V != z10) {
            this.V = z10;
            requestLayout();
        }
    }

    public final void x(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i3 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i10 = measuredWidth2 + i3;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i3, 0), Math.max(i10 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i3 += iMax;
            i10 -= iMax;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i10 - i3, Pow2.MAX_POW2), textView.getMeasuredHeightAndState());
        }
        textView.layout(i3, textView.getTop(), i10, textView.getBottom());
    }
}
