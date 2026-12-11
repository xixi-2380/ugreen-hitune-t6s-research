package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f21315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f21316b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21317d;
    public boolean k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Layout.Alignment f21318e = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21319f = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f21320g = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f21321h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21322i = 1;
    public boolean j = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextUtils.TruncateAt f21323l = null;

    public g(CharSequence charSequence, TextPaint textPaint, int i3) {
        this.f21315a = charSequence;
        this.f21316b = textPaint;
        this.c = i3;
        this.f21317d = charSequence.length();
    }

    public final StaticLayout a() {
        if (this.f21315a == null) {
            this.f21315a = "";
        }
        int iMax = Math.max(0, this.c);
        CharSequence charSequenceEllipsize = this.f21315a;
        int i3 = this.f21319f;
        TextPaint textPaint = this.f21316b;
        if (i3 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.f21323l);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f21317d);
        this.f21317d = iMin;
        if (this.k && this.f21319f == 1) {
            this.f21318e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.f21318e);
        builderObtain.setIncludePad(this.j);
        builderObtain.setTextDirection(this.k ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f21323l;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f21319f);
        float f10 = this.f21320g;
        if (f10 != CropImageView.DEFAULT_ASPECT_RATIO || this.f21321h != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f21321h);
        }
        if (this.f21319f > 1) {
            builderObtain.setHyphenationFrequency(this.f21322i);
        }
        return builderObtain.build();
    }
}
