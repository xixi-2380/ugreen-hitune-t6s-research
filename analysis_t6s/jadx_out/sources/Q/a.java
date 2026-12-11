package Q;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4127b;

    public /* synthetic */ a(float f10, int i3) {
        this.f4126a = i3;
        this.f4127b = f10;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f4126a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f4127b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f4127b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f4126a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f4127b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f4127b);
                break;
        }
    }
}
