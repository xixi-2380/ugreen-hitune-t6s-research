package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p183o6.a f21169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p183o6.a f21170b;

    public c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(com.th3rdwave.safeareacontext.g.S(context, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()).data, F4.a.f1711t);
        p183o6.a.d(typedArrayObtainStyledAttributes.getResourceId(4, 0), context);
        p183o6.a.d(typedArrayObtainStyledAttributes.getResourceId(2, 0), context);
        p183o6.a.d(typedArrayObtainStyledAttributes.getResourceId(3, 0), context);
        p183o6.a.d(typedArrayObtainStyledAttributes.getResourceId(5, 0), context);
        ColorStateList colorStateListU = com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 7);
        this.f21169a = p183o6.a.d(typedArrayObtainStyledAttributes.getResourceId(9, 0), context);
        p183o6.a.d(typedArrayObtainStyledAttributes.getResourceId(8, 0), context);
        this.f21170b = p183o6.a.d(typedArrayObtainStyledAttributes.getResourceId(10, 0), context);
        new Paint().setColor(colorStateListU.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
