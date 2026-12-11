package com.google.android.material.button;

import B4.C0165e;
import N4.a;
import N4.b;
import N4.c;
import Q3.l;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.AbstractC0872f0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.material.internal.k;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p031c5.j;
import p031c5.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class MaterialButton extends AppCompatButton implements Checkable, u {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f21111r = {R.attr.state_checkable};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f21112s = {R.attr.state_checked};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f21113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f21114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f21115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f21116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f21117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f21118i;
    public String j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f21119l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f21120m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f21121n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f21122o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f21123p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f21124q;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(p112i5.a.a(context, attributeSet, com.ugreen.iot.R.attr.materialButtonStyle, com.ugreen.iot.R.style.Widget_MaterialComponents_Button), attributeSet, com.ugreen.iot.R.attr.materialButtonStyle);
        this.f21114e = new LinkedHashSet();
        this.f21122o = false;
        this.f21123p = false;
        Context context2 = getContext();
        TypedArray typedArrayH = k.h(context2, attributeSet, F4.a.f1709r, com.ugreen.iot.R.attr.materialButtonStyle, com.ugreen.iot.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f21121n = typedArrayH.getDimensionPixelSize(12, 0);
        int i3 = typedArrayH.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f21116g = k.j(i3, mode);
        this.f21117h = com.ugreen.unisdk.h6magic.custom.ota.a.u(getContext(), typedArrayH, 14);
        this.f21118i = com.ugreen.unisdk.h6magic.custom.ota.a.y(getContext(), typedArrayH, 10);
        this.f21124q = typedArrayH.getInteger(11, 1);
        this.k = typedArrayH.getDimensionPixelSize(13, 0);
        c cVar = new c(this, p031c5.k.b(context2, attributeSet, com.ugreen.iot.R.attr.materialButtonStyle, com.ugreen.iot.R.style.Widget_MaterialComponents_Button).a());
        this.f21113d = cVar;
        cVar.c = typedArrayH.getDimensionPixelOffset(1, 0);
        cVar.f3724d = typedArrayH.getDimensionPixelOffset(2, 0);
        cVar.f3725e = typedArrayH.getDimensionPixelOffset(3, 0);
        cVar.f3726f = typedArrayH.getDimensionPixelOffset(4, 0);
        if (typedArrayH.hasValue(8)) {
            int dimensionPixelSize = typedArrayH.getDimensionPixelSize(8, -1);
            cVar.f3727g = dimensionPixelSize;
            float f10 = dimensionPixelSize;
            j jVarE = cVar.f3723b.e();
            jVarE.f14102e = new p031c5.a(f10);
            jVarE.f14103f = new p031c5.a(f10);
            jVarE.f14104g = new p031c5.a(f10);
            jVarE.f14105h = new p031c5.a(f10);
            cVar.c(jVarE.a());
            cVar.f3734p = true;
        }
        cVar.f3728h = typedArrayH.getDimensionPixelSize(20, 0);
        cVar.f3729i = k.j(typedArrayH.getInt(7, -1), mode);
        cVar.j = com.ugreen.unisdk.h6magic.custom.ota.a.u(getContext(), typedArrayH, 6);
        cVar.k = com.ugreen.unisdk.h6magic.custom.ota.a.u(getContext(), typedArrayH, 19);
        cVar.f3730l = com.ugreen.unisdk.h6magic.custom.ota.a.u(getContext(), typedArrayH, 16);
        cVar.f3735q = typedArrayH.getBoolean(5, false);
        cVar.f3738t = typedArrayH.getDimensionPixelSize(9, 0);
        cVar.f3736r = typedArrayH.getBoolean(21, true);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayH.hasValue(0)) {
            cVar.f3733o = true;
            setSupportBackgroundTintList(cVar.j);
            setSupportBackgroundTintMode(cVar.f3729i);
        } else {
            cVar.e();
        }
        setPaddingRelative(paddingStart + cVar.c, paddingTop + cVar.f3725e, paddingEnd + cVar.f3724d, paddingBottom + cVar.f3726f);
        typedArrayH.recycle();
        setCompoundDrawablePadding(this.f21121n);
        c(this.f21118i != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = CropImageView.DEFAULT_ASPECT_RATIO;
        for (int i3 = 0; i3 < lineCount; i3++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i3));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean a() {
        c cVar = this.f21113d;
        return (cVar == null || cVar.f3733o) ? false : true;
    }

    public final void b() {
        int i3 = this.f21124q;
        if (i3 == 1 || i3 == 2) {
            setCompoundDrawablesRelative(this.f21118i, null, null, null);
            return;
        }
        if (i3 == 3 || i3 == 4) {
            setCompoundDrawablesRelative(null, null, this.f21118i, null);
        } else if (i3 == 16 || i3 == 32) {
            setCompoundDrawablesRelative(null, this.f21118i, null, null);
        }
    }

    public final void c(boolean z10) {
        Drawable drawable = this.f21118i;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f21118i = drawableMutate;
            drawableMutate.setTintList(this.f21117h);
            PorterDuff.Mode mode = this.f21116g;
            if (mode != null) {
                this.f21118i.setTintMode(mode);
            }
            int intrinsicWidth = this.k;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f21118i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.k;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f21118i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f21118i;
            int i3 = this.f21119l;
            int i10 = this.f21120m;
            drawable2.setBounds(i3, i10, intrinsicWidth + i3, intrinsicHeight + i10);
            this.f21118i.setVisible(true, z10);
        }
        if (z10) {
            b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i11 = this.f21124q;
        if (((i11 == 1 || i11 == 2) && drawable3 != this.f21118i) || (((i11 == 3 || i11 == 4) && drawable5 != this.f21118i) || ((i11 == 16 || i11 == 32) && drawable4 != this.f21118i))) {
            b();
        }
    }

    public final void d(int i3, int i10) {
        if (this.f21118i == null || getLayout() == null) {
            return;
        }
        int i11 = this.f21124q;
        if (i11 != 1 && i11 != 2 && i11 != 3 && i11 != 4) {
            if (i11 == 16 || i11 == 32) {
                this.f21119l = 0;
                if (i11 == 16) {
                    this.f21120m = 0;
                    c(false);
                    return;
                }
                int intrinsicHeight = this.k;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f21118i.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i10 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f21121n) - getPaddingBottom()) / 2);
                if (this.f21120m != iMax) {
                    this.f21120m = iMax;
                    c(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f21120m = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i12 = this.f21124q;
        if (i12 == 1 || i12 == 3 || ((i12 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i12 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f21119l = 0;
            c(false);
            return;
        }
        int intrinsicWidth = this.k;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f21118i.getIntrinsicWidth();
        }
        int textLayoutWidth = i3 - getTextLayoutWidth();
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - intrinsicWidth) - this.f21121n) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.f21124q == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f21119l != paddingEnd) {
            this.f21119l = paddingEnd;
            c(false);
        }
    }

    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.j)) {
            return this.j;
        }
        c cVar = this.f21113d;
        return ((cVar == null || !cVar.f3735q) ? Button.class : CompoundButton.class).getName();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.f21113d.f3727g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f21118i;
    }

    public int getIconGravity() {
        return this.f21124q;
    }

    public int getIconPadding() {
        return this.f21121n;
    }

    public int getIconSize() {
        return this.k;
    }

    public ColorStateList getIconTint() {
        return this.f21117h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f21116g;
    }

    public int getInsetBottom() {
        return this.f21113d.f3726f;
    }

    public int getInsetTop() {
        return this.f21113d.f3725e;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.f21113d.f3730l;
        }
        return null;
    }

    public p031c5.k getShapeAppearanceModel() {
        if (a()) {
            return this.f21113d.f3723b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.f21113d.k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.f21113d.f3728h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return a() ? this.f21113d.j : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return a() ? this.f21113d.f3729i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f21122o;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            l.X(this, this.f21113d.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 2);
        c cVar = this.f21113d;
        if (cVar != null && cVar.f3735q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f21111r);
        }
        if (this.f21122o) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f21112s);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f21122o);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        c cVar = this.f21113d;
        accessibilityNodeInfo.setCheckable(cVar != null && cVar.f3735q);
        accessibilityNodeInfo.setChecked(this.f21122o);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.f37714a);
        setChecked(bVar.c);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.c = this.f21122o;
        return bVar;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i3, int i10, int i11) {
        super.onTextChanged(charSequence, i3, i10, i11);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f21113d.f3736r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f21118i != null) {
            if (this.f21118i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.j = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        if (!a()) {
            super.setBackgroundColor(i3);
            return;
        }
        c cVar = this.f21113d;
        if (cVar.b(false) != null) {
            cVar.b(false).setTint(i3);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        c cVar = this.f21113d;
        cVar.f3733o = true;
        MaterialButton materialButton = cVar.f3722a;
        materialButton.setSupportBackgroundTintList(cVar.j);
        materialButton.setSupportBackgroundTintMode(cVar.f3729i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i3) {
        setBackgroundDrawable(i3 != 0 ? kotlin.reflect.full.a.v(i3, getContext()) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (a()) {
            this.f21113d.f3735q = z10;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        c cVar = this.f21113d;
        if (cVar == null || !cVar.f3735q || !isEnabled() || this.f21122o == z10) {
            return;
        }
        this.f21122o = z10;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z11 = this.f21122o;
            if (!materialButtonToggleGroup.f21129f) {
                materialButtonToggleGroup.b(getId(), z11);
            }
        }
        if (this.f21123p) {
            return;
        }
        this.f21123p = true;
        Iterator it = this.f21114e.iterator();
        if (it.hasNext()) {
            throw AbstractC1141j.j(it);
        }
        this.f21123p = false;
    }

    public void setCornerRadius(int i3) {
        if (a()) {
            c cVar = this.f21113d;
            if (cVar.f3734p && cVar.f3727g == i3) {
                return;
            }
            cVar.f3727g = i3;
            cVar.f3734p = true;
            float f10 = i3;
            j jVarE = cVar.f3723b.e();
            jVarE.f14102e = new p031c5.a(f10);
            jVarE.f14103f = new p031c5.a(f10);
            jVarE.f14104g = new p031c5.a(f10);
            jVarE.f14105h = new p031c5.a(f10);
            cVar.c(jVarE.a());
        }
    }

    public void setCornerRadiusResource(int i3) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i3));
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (a()) {
            this.f21113d.b(false).j(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f21118i != drawable) {
            this.f21118i = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i3) {
        if (this.f21124q != i3) {
            this.f21124q = i3;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i3) {
        if (this.f21121n != i3) {
            this.f21121n = i3;
            setCompoundDrawablePadding(i3);
        }
    }

    public void setIconResource(int i3) {
        setIcon(i3 != 0 ? kotlin.reflect.full.a.v(i3, getContext()) : null);
    }

    public void setIconSize(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.k != i3) {
            this.k = i3;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f21117h != colorStateList) {
            this.f21117h = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f21116g != mode) {
            this.f21116g = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i3) {
        setIconTint(T4.c.d(i3, getContext()));
    }

    public void setInsetBottom(int i3) {
        c cVar = this.f21113d;
        cVar.d(cVar.f3725e, i3);
    }

    public void setInsetTop(int i3) {
        c cVar = this.f21113d;
        cVar.d(i3, cVar.f3726f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(a aVar) {
        this.f21115f = aVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        a aVar = this.f21115f;
        if (aVar != null) {
            ((MaterialButtonToggleGroup) ((C0165e) aVar).f234b).invalidate();
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.f21113d;
            MaterialButton materialButton = cVar.f3722a;
            if (cVar.f3730l != colorStateList) {
                cVar.f3730l = colorStateList;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(p004a5.a.c(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i3) {
        if (a()) {
            setRippleColor(T4.c.d(i3, getContext()));
        }
    }

    @Override // p031c5.u
    public void setShapeAppearanceModel(p031c5.k kVar) {
        if (!a()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f21113d.c(kVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (a()) {
            c cVar = this.f21113d;
            cVar.f3732n = z10;
            cVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.f21113d;
            if (cVar.k != colorStateList) {
                cVar.k = colorStateList;
                cVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i3) {
        if (a()) {
            setStrokeColor(T4.c.d(i3, getContext()));
        }
    }

    public void setStrokeWidth(int i3) {
        if (a()) {
            c cVar = this.f21113d;
            if (cVar.f3728h != i3) {
                cVar.f3728h = i3;
                cVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i3) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i3));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        c cVar = this.f21113d;
        if (cVar.j != colorStateList) {
            cVar.j = colorStateList;
            if (cVar.b(false) != null) {
                cVar.b(false).setTintList(cVar.j);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        c cVar = this.f21113d;
        if (cVar.f3729i != mode) {
            cVar.f3729i = mode;
            if (cVar.b(false) == null || cVar.f3729i == null) {
                return;
            }
            cVar.b(false).setTintMode(cVar.f3729i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i3) {
        super.setTextAlignment(i3);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z10) {
        this.f21113d.f3736r = z10;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f21122o);
    }
}
