package com.google.android.material.internal;

import Y0.G;
import Y0.x;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends x {
    @Override // Y0.x
    public final void e(G g3) {
        View view = g3.f5957b;
        if (view instanceof TextView) {
            g3.f5956a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // Y0.x
    public final void h(G g3) {
        View view = g3.f5957b;
        if (view instanceof TextView) {
            g3.f5956a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // Y0.x
    public final Animator l(ViewGroup viewGroup, G g3, G g10) {
        if (g3 == null || g10 == null || !(g3.f5957b instanceof TextView)) {
            return null;
        }
        View view = g10.f5957b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        HashMap map = g3.f5956a;
        HashMap map2 = g10.f5956a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new H4.f(textView, 2));
        return valueAnimatorOfFloat;
    }
}
