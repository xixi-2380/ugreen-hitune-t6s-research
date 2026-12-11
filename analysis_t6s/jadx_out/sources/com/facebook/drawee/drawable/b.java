package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19938b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19939d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Drawable drawable, int i3) {
        super(drawable);
        drawable.getClass();
        this.c = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f19939d = false;
        this.f19937a = i3;
        this.f19938b = true;
    }

    @Override // com.facebook.drawee.drawable.f, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int iSave = canvas.save();
        Rect bounds = getBounds();
        int i3 = bounds.right;
        int i10 = bounds.left;
        int i11 = i3 - i10;
        int i12 = bounds.bottom;
        int i13 = bounds.top;
        int i14 = i12 - i13;
        float f10 = this.c;
        if (!this.f19938b) {
            f10 = 360.0f - f10;
        }
        canvas.rotate(f10, (i11 / 2) + i10, (i14 / 2) + i13);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
        if (this.f19939d) {
            return;
        }
        this.f19939d = true;
        scheduleSelf(this, SystemClock.uptimeMillis() + 20);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19939d = false;
        this.c += (int) ((20.0f / this.f19937a) * 360.0f);
        invalidateSelf();
    }
}
