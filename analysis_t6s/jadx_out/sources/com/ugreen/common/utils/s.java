package com.ugreen.common.utils;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import android.widget.Toast;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Toast f27704a;

    public static void a(Context context, String message) {
        int color = Color.parseColor("#B3000000");
        Float fValueOf = Float.valueOf(12.0f);
        Float fValueOf2 = Float.valueOf(16.0f);
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(message, "message");
        Toast toast = f27704a;
        if (toast != null) {
            toast.cancel();
        }
        f27704a = null;
        Toast toast2 = new Toast(context);
        toast2.setGravity(17, 0, 0);
        TextView textView = new TextView(context);
        textView.setText(message);
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setPadding((int) g.b(fValueOf2, context), (int) g.b(fValueOf, context), (int) g.b(fValueOf2, context), (int) g.b(fValueOf, context));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(g.b(fValueOf2, context));
        gradientDrawable.setColor(color);
        textView.setBackground(gradientDrawable);
        toast2.setDuration(0);
        toast2.setView(textView);
        toast2.show();
        f27704a = toast2;
        new Handler(Looper.getMainLooper()).postDelayed(new Ha.a(4), 2000L);
    }
}
