package com.ugreen.commonui.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatTextView;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import o9.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001f\b\u0016\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR$\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR$\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR$\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000bR$\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u000bR$\u0010!\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u000bR$\u0010$\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000b¨\u0006%"}, d2 = {"Lcom/ugreen/commonui/view/ShapeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "", "getCornerRadiusByPosition", "()[F", "cornerRadiusByPosition", "", TmpConstant.PROPERTY_VALUE, "getFillColor", "()I", "setFillColor", "(I)V", "fillColor", "getPressedFillColor", "setPressedFillColor", "pressedFillColor", "getStrokeColor", "setStrokeColor", "strokeColor", "getPressedStrokeColor", "setPressedStrokeColor", "pressedStrokeColor", "getSelectedStrokeColor", "setSelectedStrokeColor", "selectedStrokeColor", "getStrokeWidth", "setStrokeWidth", "strokeWidth", "getPressedStrokeWidth", "setPressedStrokeWidth", "pressedStrokeWidth", "getSelectedStrokeWidth", "setSelectedStrokeWidth", "selectedStrokeWidth", "getCornerRadius", "setCornerRadius", "cornerRadius", "commonUi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ShapeTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27759b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f27763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f27765i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f27766l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f27767m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f27768n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f27769o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f27770p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f27771q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f27772r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final GradientDrawable f27773s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final GradientDrawable f27774t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final GradientDrawable f27775u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final StateListDrawable f27776v;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShapeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        h.g(context, "context");
    }

    private final float[] getCornerRadiusByPosition() {
        float[] fArr = {CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO};
        int i3 = this.f27758a;
        int i10 = this.f27769o;
        if ((i3 | i10) == i10) {
            float f10 = this.f27768n;
            fArr[0] = f10;
            fArr[1] = f10;
        }
        if ((this.f27759b | i10) == i10) {
            float f11 = this.f27768n;
            fArr[2] = f11;
            fArr[3] = f11;
        }
        if ((this.c | i10) == i10) {
            float f12 = this.f27768n;
            fArr[4] = f12;
            fArr[5] = f12;
        }
        if ((this.f27760d | i10) == i10) {
            float f13 = this.f27768n;
            fArr[6] = f13;
            fArr[7] = f13;
        }
        return fArr;
    }

    public final void d() {
        int i3;
        GradientDrawable gradientDrawable = this.f27775u;
        GradientDrawable gradientDrawable2 = this.f27774t;
        GradientDrawable gradientDrawable3 = this.f27773s;
        int i10 = this.f27770p;
        if (i10 == -1 || (i3 = this.f27771q) == -1) {
            gradientDrawable3.setColor(this.f27761e);
            gradientDrawable2.setColor(this.f27762f);
            gradientDrawable.setColor(this.f27763g);
        } else {
            gradientDrawable3.setColors(new int[]{i10, i3});
            int i11 = this.f27772r;
            if (i11 == 0) {
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                gradientDrawable3.setOrientation(orientation);
                gradientDrawable2.setOrientation(orientation);
                gradientDrawable.setOrientation(orientation);
            } else if (i11 == 1) {
                GradientDrawable.Orientation orientation2 = GradientDrawable.Orientation.LEFT_RIGHT;
                gradientDrawable3.setOrientation(orientation2);
                gradientDrawable2.setOrientation(orientation2);
                gradientDrawable.setOrientation(orientation2);
            }
        }
        gradientDrawable3.setShape(0);
        gradientDrawable2.setShape(0);
        gradientDrawable.setShape(0);
        if (this.f27769o == -1) {
            float fApplyDimension = TypedValue.applyDimension(0, this.f27768n, getResources().getDisplayMetrics());
            gradientDrawable3.setCornerRadius(fApplyDimension);
            gradientDrawable2.setCornerRadius(fApplyDimension);
            gradientDrawable.setCornerRadius(fApplyDimension);
        } else {
            float[] cornerRadiusByPosition = getCornerRadiusByPosition();
            gradientDrawable3.setCornerRadii(cornerRadiusByPosition);
            gradientDrawable2.setCornerRadii(cornerRadiusByPosition);
            gradientDrawable.setCornerRadii(cornerRadiusByPosition);
        }
        int i12 = this.f27764h;
        if (i12 != 0) {
            gradientDrawable3.setStroke(this.k, i12);
            gradientDrawable2.setStroke(this.f27766l, this.f27765i);
            gradientDrawable.setStroke(this.f27767m, this.j);
        }
        int[] iArr = {R.attr.state_pressed};
        StateListDrawable stateListDrawable = this.f27776v;
        stateListDrawable.addState(iArr, gradientDrawable2);
        stateListDrawable.addState(new int[]{R.attr.state_selected}, gradientDrawable);
        stateListDrawable.addState(new int[0], gradientDrawable3);
        if (this.k > 0 || this.f27768n > 0 || this.f27761e != 0) {
            setBackground(stateListDrawable);
        }
    }

    /* JADX INFO: renamed from: getCornerRadius, reason: from getter */
    public final int getF27768n() {
        return this.f27768n;
    }

    /* JADX INFO: renamed from: getFillColor, reason: from getter */
    public final int getF27761e() {
        return this.f27761e;
    }

    /* JADX INFO: renamed from: getPressedFillColor, reason: from getter */
    public final int getF27762f() {
        return this.f27762f;
    }

    /* JADX INFO: renamed from: getPressedStrokeColor, reason: from getter */
    public final int getF27765i() {
        return this.f27765i;
    }

    /* JADX INFO: renamed from: getPressedStrokeWidth, reason: from getter */
    public final int getF27766l() {
        return this.f27766l;
    }

    /* JADX INFO: renamed from: getSelectedStrokeColor, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    /* JADX INFO: renamed from: getSelectedStrokeWidth, reason: from getter */
    public final int getF27767m() {
        return this.f27767m;
    }

    /* JADX INFO: renamed from: getStrokeColor, reason: from getter */
    public final int getF27764h() {
        return this.f27764h;
    }

    /* JADX INFO: renamed from: getStrokeWidth, reason: from getter */
    public final int getK() {
        return this.k;
    }

    public final void setCornerRadius(int i3) {
        this.f27768n = i3;
        d();
    }

    public final void setFillColor(int i3) {
        this.f27761e = i3;
        d();
    }

    public final void setPressedFillColor(int i3) {
        this.f27762f = i3;
        d();
    }

    public final void setPressedStrokeColor(int i3) {
        this.f27765i = i3;
        d();
    }

    public final void setPressedStrokeWidth(int i3) {
        this.f27766l = i3;
        d();
    }

    public final void setSelectedStrokeColor(int i3) {
        this.j = i3;
        d();
    }

    public final void setSelectedStrokeWidth(int i3) {
        this.f27767m = i3;
        d();
    }

    public final void setStrokeColor(int i3) {
        this.f27764h = i3;
        d();
    }

    public final void setStrokeWidth(int i3) {
        this.k = i3;
        d();
    }

    public ShapeTextView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, R.attr.textViewStyle);
        this.f27758a = 1;
        this.f27759b = 2;
        this.c = 4;
        this.f27760d = 8;
        this.f27769o = -1;
        this.f27770p = -1;
        this.f27771q = -1;
        this.f27773s = new GradientDrawable();
        this.f27774t = new GradientDrawable();
        this.f27775u = new GradientDrawable();
        this.f27776v = new StateListDrawable();
        this.f27761e = 0;
        this.f27762f = 0;
        this.f27763g = 0;
        this.f27764h = 0;
        this.f27765i = 0;
        this.j = 0;
        this.k = 0;
        this.f27766l = 0;
        this.f27767m = 0;
        this.f27768n = 0;
        this.f27769o = -1;
        this.f27770p = -1;
        this.f27771q = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f36298b, 0, 0);
        int color = typedArrayObtainStyledAttributes.getColor(3, this.f27761e);
        this.f27761e = color;
        this.f27762f = typedArrayObtainStyledAttributes.getColor(5, color);
        this.f27763g = typedArrayObtainStyledAttributes.getColor(8, this.f27761e);
        int color2 = typedArrayObtainStyledAttributes.getColor(12, this.f27764h);
        this.f27764h = color2;
        this.f27765i = typedArrayObtainStyledAttributes.getColor(6, color2);
        this.j = typedArrayObtainStyledAttributes.getColor(9, this.f27764h);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, this.k);
        this.k = dimensionPixelSize;
        this.f27766l = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, dimensionPixelSize);
        this.f27767m = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, this.k);
        this.f27768n = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, this.f27768n);
        this.f27769o = typedArrayObtainStyledAttributes.getInt(0, this.f27769o);
        this.f27770p = typedArrayObtainStyledAttributes.getColor(11, this.f27770p);
        this.f27771q = typedArrayObtainStyledAttributes.getColor(2, this.f27771q);
        this.f27772r = typedArrayObtainStyledAttributes.getColor(4, this.f27772r);
        typedArrayObtainStyledAttributes.recycle();
        d();
    }
}
