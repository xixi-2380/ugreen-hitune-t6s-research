package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.core.view.AbstractC0872f0;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p001a0.j;
import p001a0.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class ClockFaceView extends e implements d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final float[] f21468A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f21469B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f21470C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f21471D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final int f21472E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final String[] f21473F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public float f21474G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final ColorStateList f21475H;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ClockHandView f21476t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f21477u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f21478v;
    public final Rect w;
    public final SparseArray x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final c f21479y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int[] f21480z;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21477u = new Rect();
        this.f21478v = new RectF();
        this.w = new Rect();
        SparseArray sparseArray = new SparseArray();
        this.x = sparseArray;
        this.f21468A = new float[]{CropImageView.DEFAULT_ASPECT_RATIO, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F4.a.f1702i, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListU = com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 1);
        this.f21475H = colorStateListU;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f21476t = clockHandView;
        this.f21469B = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = colorStateListU.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListU.getDefaultColor());
        this.f21480z = new int[]{colorForState, colorForState, colorStateListU.getDefaultColor()};
        clockHandView.c.add(this);
        int defaultColor = T4.c.d(R.color.material_timepicker_clockface, context).getDefaultColor();
        ColorStateList colorStateListU2 = com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 0);
        setBackgroundColor(colorStateListU2 != null ? colorStateListU2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new b(this));
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f21479y = new c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f21473F = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z10 = false;
        for (int i3 = 0; i3 < Math.max(this.f21473F.length, size); i3++) {
            TextView textView = (TextView) sparseArray.get(i3);
            if (i3 >= this.f21473F.length) {
                removeView(textView);
                sparseArray.remove(i3);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i3, textView);
                    addView(textView);
                }
                textView.setText(this.f21473F[i3]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i3));
                int i10 = (i3 / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i10));
                z10 = i10 > 1 ? true : z10;
                AbstractC0872f0.o(textView, this.f21479y);
                textView.setTextColor(this.f21475H);
            }
        }
        ClockHandView clockHandView2 = this.f21476t;
        if (clockHandView2.f21482b && !z10) {
            clockHandView2.f21490m = 1;
        }
        clockHandView2.f21482b = z10;
        clockHandView2.invalidate();
        this.f21470C = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f21471D = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f21472E = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // com.google.android.material.timepicker.e
    public final void g() {
        n nVar = new n();
        nVar.b(this);
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int i10 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i10 == null) {
                    i10 = 1;
                }
                if (!map.containsKey(i10)) {
                    map.put(i10, new ArrayList());
                }
                ((List) map.get(i10)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            int iRound = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.f21497r * 0.66f) : this.f21497r;
            Iterator it = list.iterator();
            float size = CropImageView.DEFAULT_ASPECT_RATIO;
            while (it.hasNext()) {
                j jVar = nVar.f(((View) it.next()).getId()).f6999d;
                jVar.f7062z = R.id.circle_center;
                jVar.f7003A = iRound;
                jVar.f7004B = size;
                size += 360.0f / list.size();
            }
        }
        nVar.a(this);
        setConstraintSet(null);
        requestLayout();
        int i11 = 0;
        while (true) {
            SparseArray sparseArray = this.x;
            if (i11 >= sparseArray.size()) {
                return;
            }
            ((TextView) sparseArray.get(i11)).setVisibility(0);
            i11++;
        }
    }

    public final void h() {
        SparseArray sparseArray;
        Rect rect;
        RectF rectF;
        RectF rectF2 = this.f21476t.f21486g;
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        int i3 = 0;
        while (true) {
            sparseArray = this.x;
            int size = sparseArray.size();
            rect = this.f21477u;
            rectF = this.f21478v;
            if (i3 >= size) {
                break;
            }
            TextView textView2 = (TextView) sparseArray.get(i3);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float fHeight = rectF.height() * rectF.width();
                if (fHeight < f10) {
                    textView = textView2;
                    f10 = fHeight;
                }
            }
            i3++;
        }
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            TextView textView3 = (TextView) sparseArray.get(i10);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                Rect rect2 = this.w;
                textView3.getLineBounds(0, rect2);
                rectF.inset(rect2.left, rect2.top);
                textView3.getPaint().setShader(RectF.intersects(rectF2, rectF) ? new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.f21480z, this.f21468A, Shader.TileMode.CLAMP) : null);
                textView3.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) com.ugreen.unisdk.h6magic.custom.ota.e.n(1, this.f21473F.length, 1, false).f29885b);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        h();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.f21472E / Math.max(Math.max(this.f21470C / displayMetrics.heightPixels, this.f21471D / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, Pow2.MAX_POW2);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }
}
