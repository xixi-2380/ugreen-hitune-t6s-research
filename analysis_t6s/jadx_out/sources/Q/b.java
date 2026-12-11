package Q;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4129b;

    public /* synthetic */ b(Object obj, int i3) {
        this.f4128a = i3;
        this.f4129b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f4128a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f4129b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f4129b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f4128a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f4129b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f4129b);
                break;
        }
    }
}
