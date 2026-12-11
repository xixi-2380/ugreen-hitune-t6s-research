package Q;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4146b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4147d;

    public j(float f10, float f11, float f12, int i3) {
        this.f4145a = i3;
        this.f4146b = f10;
        this.c = f11;
        this.f4147d = f12;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f4147d, this.f4146b, this.c, this.f4145a);
    }
}
