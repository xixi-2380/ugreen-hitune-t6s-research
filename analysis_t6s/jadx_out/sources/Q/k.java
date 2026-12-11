package Q;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4149b;

    public k(boolean z10, boolean z11) {
        this.f4148a = z10;
        this.f4149b = z11;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f4148a);
        textPaint.setStrikeThruText(this.f4149b);
    }
}
