package androidx.compose.ui.text.android;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f12187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f12188b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f12189d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12190e = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BoringLayout.Metrics f12191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12192g;

    public i(CharSequence charSequence, TextPaint textPaint, int i3) {
        this.f12187a = charSequence;
        this.f12188b = textPaint;
        this.c = i3;
    }

    public final BoringLayout.Metrics a() {
        if (!this.f12192g) {
            TextDirectionHeuristic textDirectionHeuristicA = u.a(this.c);
            int i3 = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.f12187a;
            TextPaint textPaint = this.f12188b;
            this.f12191f = i3 >= 33 ? b.b(charSequence, textPaint, textDirectionHeuristicA) : c.b(charSequence, textPaint, textDirectionHeuristicA);
            this.f12192g = true;
        }
        return this.f12191f;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    public final float b() {
        if (!Float.isNaN(this.f12189d)) {
            return this.f12189d;
        }
        BoringLayout.Metrics metricsA = a();
        Float fValueOf = metricsA != null ? Float.valueOf(metricsA.width) : null;
        TextPaint textPaint = this.f12188b;
        CharSequence charSequence = this.f12187a;
        if (fValueOf == null) {
            fValueOf = Float.valueOf((float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), textPaint)));
        }
        if (fValueOf.floatValue() != CropImageView.DEFAULT_ASPECT_RATIO) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (spanned.nextSpanTransition(-1, spanned.length(), Q.f.class) != spanned.length() || spanned.nextSpanTransition(-1, spanned.length(), Q.e.class) != spanned.length()) {
                    fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
                } else if (textPaint.getLetterSpacing() != CropImageView.DEFAULT_ASPECT_RATIO) {
                    fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
                }
            } else if (textPaint.getLetterSpacing() != CropImageView.DEFAULT_ASPECT_RATIO) {
                fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
            }
        }
        float fFloatValue = fValueOf.floatValue();
        this.f12189d = fFloatValue;
        return fFloatValue;
    }
}
