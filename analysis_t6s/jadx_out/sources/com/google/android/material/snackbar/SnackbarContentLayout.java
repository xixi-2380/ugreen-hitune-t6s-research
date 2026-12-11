package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC0872f0;
import com.ugreen.iot.R;
import java.util.WeakHashMap;
import p000a.a;
import p060e5.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SnackbarContentLayout extends LinearLayout implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f21357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Button f21358b;
    public final TimeInterpolator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21359d;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = a.p0(context, R.attr.motionEasingEmphasizedInterpolator, G4.a.f2124b);
    }

    public final boolean a(int i3, int i10, int i11) {
        boolean z10;
        if (i3 != getOrientation()) {
            setOrientation(i3);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f21357a.getPaddingTop() == i10 && this.f21357a.getPaddingBottom() == i11) {
            return z10;
        }
        TextView textView = this.f21357a;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i10, textView.getPaddingEnd(), i11);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i10, textView.getPaddingRight(), i11);
        return true;
    }

    public Button getActionView() {
        return this.f21358b;
    }

    public TextView getMessageView() {
        return this.f21357a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f21357a = (TextView) findViewById(R.id.snackbar_text);
        this.f21358b = (Button) findViewById(R.id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        super.onMeasure(i3, i10);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        Layout layout = this.f21357a.getLayout();
        boolean z10 = layout != null && layout.getLineCount() > 1;
        if (!z10 || this.f21359d <= 0 || this.f21358b.getMeasuredWidth() <= this.f21359d) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!a(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i3, i10);
    }

    public void setMaxInlineActionWidth(int i3) {
        this.f21359d = i3;
    }
}
