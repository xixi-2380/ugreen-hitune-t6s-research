package com.flyco.tablayout.widget;

import E3.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class MsgView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GradientDrawable f20460b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f20465h;

    public MsgView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f20460b = new GradientDrawable();
        this.f20459a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f1238a);
        this.c = typedArrayObtainStyledAttributes.getColor(0, 0);
        this.f20461d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f20462e = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.f20463f = typedArrayObtainStyledAttributes.getColor(4, 0);
        this.f20464g = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.f20465h = typedArrayObtainStyledAttributes.getBoolean(3, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        int i3 = this.c;
        int i10 = this.f20463f;
        GradientDrawable gradientDrawable = this.f20460b;
        gradientDrawable.setColor(i3);
        gradientDrawable.setCornerRadius(this.f20461d);
        gradientDrawable.setStroke(this.f20462e, i10);
        stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
        setBackground(stateListDrawable);
    }

    public int getBackgroundColor() {
        return this.c;
    }

    public int getCornerRadius() {
        return this.f20461d;
    }

    public int getStrokeColor() {
        return this.f20463f;
    }

    public int getStrokeWidth() {
        return this.f20462e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        if (this.f20464g) {
            setCornerRadius(getHeight() / 2);
        } else {
            a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i3, int i10) {
        if (!this.f20465h || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i3, i10);
        } else {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), Pow2.MAX_POW2);
            super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        this.c = i3;
        a();
    }

    public void setCornerRadius(int i3) {
        this.f20461d = (int) ((i3 * this.f20459a.getResources().getDisplayMetrics().density) + 0.5f);
        a();
    }

    public void setIsRadiusHalfHeight(boolean z10) {
        this.f20464g = z10;
        a();
    }

    public void setIsWidthHeightEqual(boolean z10) {
        this.f20465h = z10;
        a();
    }

    public void setStrokeColor(int i3) {
        this.f20463f = i3;
        a();
    }

    public void setStrokeWidth(int i3) {
        this.f20462e = (int) ((i3 * this.f20459a.getResources().getDisplayMetrics().density) + 0.5f);
        a();
    }
}
