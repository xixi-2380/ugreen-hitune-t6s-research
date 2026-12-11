package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.appcompat.widget.C0361y;
import androidx.core.view.AbstractC0872f0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class CheckableImageButton extends C0361y implements Checkable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f21230g = {R.attr.state_checked};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21233f;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.ugreen.iot.R.attr.imageButtonStyle);
        this.f21232e = true;
        this.f21233f = true;
        AbstractC0872f0.o(this, new M4.e(this, 3));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f21231d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        return this.f21231d ? View.mergeDrawableStates(super.onCreateDrawableState(i3 + 1), f21230g) : super.onCreateDrawableState(i3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f37714a);
        setChecked(aVar.c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.c = this.f21231d;
        return aVar;
    }

    public void setCheckable(boolean z10) {
        if (this.f21232e != z10) {
            this.f21232e = z10;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (!this.f21232e || this.f21231d == z10) {
            return;
        }
        this.f21231d = z10;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z10) {
        this.f21233f = z10;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        if (this.f21233f) {
            super.setPressed(z10);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f21231d);
    }
}
