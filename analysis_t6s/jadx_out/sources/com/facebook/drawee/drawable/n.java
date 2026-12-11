package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends m {
    @Override // com.facebook.drawee.drawable.m, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        kotlin.jvm.internal.h.g(canvas, "canvas");
        p058e3.a.s();
        if (!this.f19994b && !this.c && this.f19995d <= CropImageView.DEFAULT_ASPECT_RATIO) {
            super.draw(canvas);
            p058e3.a.s();
            return;
        }
        i();
        h();
        canvas.clipPath(this.f19996e);
        super.draw(canvas);
        p058e3.a.s();
    }
}
