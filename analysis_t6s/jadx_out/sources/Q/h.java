package Q;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements LineHeightSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4135b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4138f = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4139g = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4140h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4141i = Integer.MIN_VALUE;
    public int j;
    public int k;

    public h(float f10, int i3, boolean z10, boolean z11, float f11) {
        this.f4134a = f10;
        this.f4135b = i3;
        this.c = z10;
        this.f4136d = z11;
        this.f4137e = f11;
        if ((CropImageView.DEFAULT_ASPECT_RATIO > f11 || f11 > 1.0f) && f11 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i3, int i10, int i11, int i12, Paint.FontMetricsInt fontMetricsInt) {
        int i13 = fontMetricsInt.descent;
        int i14 = fontMetricsInt.ascent;
        if (i13 - i14 <= 0) {
            return;
        }
        boolean z10 = i3 == 0;
        boolean z11 = i10 == this.f4135b;
        boolean z12 = this.f4136d;
        boolean z13 = this.c;
        if (z10 && z11 && z13 && z12) {
            return;
        }
        if (this.f4138f == Integer.MIN_VALUE) {
            int i15 = i13 - i14;
            int iCeil = (int) Math.ceil(this.f4134a);
            int i16 = iCeil - i15;
            float fAbs = this.f4137e;
            if (fAbs == -1.0f) {
                fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
            }
            int iCeil2 = (int) (i16 <= 0 ? Math.ceil(i16 * fAbs) : Math.ceil((1.0f - fAbs) * i16));
            int i17 = fontMetricsInt.descent;
            int i18 = iCeil2 + i17;
            this.f4140h = i18;
            int i19 = i18 - iCeil;
            this.f4139g = i19;
            if (z13) {
                i19 = fontMetricsInt.ascent;
            }
            this.f4138f = i19;
            if (z12) {
                i18 = i17;
            }
            this.f4141i = i18;
            this.j = fontMetricsInt.ascent - i19;
            this.k = i18 - i17;
        }
        fontMetricsInt.ascent = z10 ? this.f4138f : this.f4139g;
        fontMetricsInt.descent = z11 ? this.f4141i : this.f4140h;
    }
}
