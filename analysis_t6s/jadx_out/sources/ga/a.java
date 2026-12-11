package ga;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30636a;

    public a(int i3) {
        this.f30636a = i3;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i10, float f10, int i11, int i12, int i13, Paint paint) {
        Paint paint2;
        kotlin.jvm.internal.h.g(canvas, "canvas");
        kotlin.jvm.internal.h.g(paint, "paint");
        if (charSequence == null) {
            return;
        }
        float f11 = i12;
        if (charSequence instanceof Spanned) {
            TextPaint textPaint = new TextPaint(paint);
            Object[] spans = ((Spanned) charSequence).getSpans(i3, i10, CharacterStyle.class);
            kotlin.jvm.internal.h.f(spans, "getSpans(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : spans) {
                if (!(((CharacterStyle) obj) instanceof ReplacementSpan)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((CharacterStyle) it.next()).updateDrawState(textPaint);
            }
            paint2 = textPaint;
        } else {
            paint2 = paint;
        }
        canvas.drawText(charSequence, i3, i10, f10, f11, paint2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i3, int i10, Paint.FontMetricsInt fontMetricsInt) {
        kotlin.jvm.internal.h.g(paint, "paint");
        return this.f30636a;
    }
}
