package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AbstractC0872f0;
import com.ugreen.iot.R;
import java.util.WeakHashMap;
import p031c5.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e extends ConstraintLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.facebook.react.packagerconnection.a f21496q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f21497r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p031c5.g f21498s;

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        p031c5.g gVar = new p031c5.g();
        this.f21498s = gVar;
        p031c5.h hVar = new p031c5.h(0.5f);
        j jVarE = gVar.f14079a.f14066a.e();
        jVarE.f14102e = hVar;
        jVarE.f14103f = hVar;
        jVarE.f14104g = hVar;
        jVarE.f14105h = hVar;
        gVar.setShapeAppearanceModel(jVarE.a());
        this.f21498s.k(ColorStateList.valueOf(-1));
        p031c5.g gVar2 = this.f21498s;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        setBackground(gVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F4.a.f1685D, R.attr.materialClockStyle, 0);
        this.f21497r = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f21496q = new com.facebook.react.packagerconnection.a(this, 10);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i3, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            com.facebook.react.packagerconnection.a aVar = this.f21496q;
            handler.removeCallbacks(aVar);
            handler.post(aVar);
        }
    }

    public abstract void g();

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        g();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            com.facebook.react.packagerconnection.a aVar = this.f21496q;
            handler.removeCallbacks(aVar);
            handler.post(aVar);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i3) {
        this.f21498s.k(ColorStateList.valueOf(i3));
    }
}
