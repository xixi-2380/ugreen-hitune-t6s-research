package com.google.android.material.radiobutton;

import J.c;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.D;
import com.google.android.material.internal.k;
import p112i5.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class MaterialRadioButton extends D {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[][] f21333g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f21334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21335f;

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, com.ugreen.iot.R.attr.radioButtonStyle, com.ugreen.iot.R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayH = k.h(context2, attributeSet, F4.a.w, com.ugreen.iot.R.attr.radioButtonStyle, com.ugreen.iot.R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayH.hasValue(0)) {
            setButtonTintList(com.ugreen.unisdk.h6magic.custom.ota.a.u(context2, typedArrayH, 0));
        }
        this.f21335f = typedArrayH.getBoolean(1, false);
        typedArrayH.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f21334e == null) {
            int iX = c.x(com.ugreen.iot.R.attr.colorControlActivated, this);
            int iX2 = c.x(com.ugreen.iot.R.attr.colorOnSurface, this);
            int iX3 = c.x(com.ugreen.iot.R.attr.colorSurface, this);
            this.f21334e = new ColorStateList(f21333g, new int[]{c.N(iX3, 1.0f, iX), c.N(iX3, 0.54f, iX2), c.N(iX3, 0.38f, iX2), c.N(iX3, 0.38f, iX2)});
        }
        return this.f21334e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f21335f && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f21335f = z10;
        if (z10) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
